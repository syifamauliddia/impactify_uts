package com.example.impactify2.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.example.impactify2.R;
import com.example.impactify2.database.DatabaseHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

import de.hdodenhof.circleimageview.CircleImageView;

public class EditProfileActivity extends AppCompatActivity {

    private EditText etEmail, etPhone, etBirth, etAddress, etEducation;
    private RadioGroup rgGender;
    private RadioButton rbLaki, rbPerempuan;
    private Button btnSimpan;
    private ImageButton btnBack;
    private TextView tvNamaDisplay;
    private CircleImageView imgEditProfile;
    private DatabaseHelper dbHelper;
    private String currentUserEmail;
    private String imagePath = "";

    // Launcher untuk mengambil gambar dari galeri
    private final ActivityResultLauncher<Intent> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Uri selectedImageUri = result.getData().getData();
                    if (selectedImageUri != null) {
                        saveImageToInternalStorage(selectedImageUri);
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        dbHelper = new DatabaseHelper(this);

        etEmail = findViewById(R.id.etEmailProfile);
        etPhone = findViewById(R.id.etPhoneProfile);
        etBirth = findViewById(R.id.etBirthProfile);
        etAddress = findViewById(R.id.etAddressProfile);
        etEducation = findViewById(R.id.etEducationProfile);
        rgGender = findViewById(R.id.rgGender);
        rbLaki = findViewById(R.id.rbLaki);
        rbPerempuan = findViewById(R.id.rbPerempuan);
        btnSimpan = findViewById(R.id.btnSimpanProfile);
        btnBack = findViewById(R.id.btnBack);
        tvNamaDisplay = findViewById(R.id.tvNamaDisplay);
        imgEditProfile = findViewById(R.id.imgEditProfile);

        SharedPreferences sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        currentUserEmail = sharedPref.getString("email_user", "");
        
        loadUserProfile();

        btnBack.setOnClickListener(v -> onBackPressed());

        // Klik foto untuk ubah
        imgEditProfile.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            galleryLauncher.launch(intent);
        });

        btnSimpan.setOnClickListener(v -> {
            saveProfile();
        });
    }

    private void saveImageToInternalStorage(Uri uri) {
        try {
            InputStream inputStream = getContentResolver().openInputStream(uri);
            File file = new File(getFilesDir(), "profile_" + System.currentTimeMillis() + ".jpg");
            OutputStream outputStream = new FileOutputStream(file);
            
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
            
            outputStream.close();
            inputStream.close();
            
            imagePath = file.getAbsolutePath();
            
            Glide.with(this)
                    .load(imagePath)
                    .diskCacheStrategy(DiskCacheStrategy.NONE)
                    .skipMemoryCache(true)
                    .into(imgEditProfile);
                    
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Gagal memproses gambar", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadUserProfile() {
        if (currentUserEmail.isEmpty()) return;

        Cursor cursor = dbHelper.getUserProfile(currentUserEmail);
        if (cursor != null && cursor.moveToFirst()) {
            String fullName = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_FULLNAME));
            tvNamaDisplay.setText(fullName);
            
            etEmail.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_EMAIL)));
            etPhone.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_PHONE)));
            etBirth.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_BIRTH)));
            etAddress.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_ADDRESS)));
            etEducation.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_EDUCATION)));
            
            imagePath = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_IMAGE));
            if (imagePath != null && !imagePath.isEmpty()) {
                Glide.with(this)
                        .load(imagePath)
                        .placeholder(R.drawable.ic_launcher_foreground)
                        .into(imgEditProfile);
            }

            String gender = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USER_GENDER));
            if ("Laki-Laki".equals(gender)) {
                rbLaki.setChecked(true);
            } else if ("Perempuan".equals(gender)) {
                rbPerempuan.setChecked(true);
            }
            cursor.close();
        }
    }

    private void saveProfile() {
        String phone = etPhone.getText().toString();
        String birth = etBirth.getText().toString();
        String address = etAddress.getText().toString();
        String education = etEducation.getText().toString();
        
        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        String gender = "";
        if (selectedGenderId == R.id.rbLaki) {
            gender = "Laki-Laki";
        } else if (selectedGenderId == R.id.rbPerempuan) {
            gender = "Perempuan";
        }

        String fullName = tvNamaDisplay.getText().toString();

        dbHelper.saveUserProfile(fullName, currentUserEmail, phone, birth, address, education, gender);
        dbHelper.updateProfileImage(currentUserEmail, imagePath);
        
        Toast.makeText(this, "Profil Berhasil Diperbarui", Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }
}