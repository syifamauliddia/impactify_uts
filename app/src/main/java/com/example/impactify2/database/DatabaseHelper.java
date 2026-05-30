package com.example.impactify2.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "impactify.db";
    private static final int DATABASE_VERSION = 14;

    // Table User
    public static final String TABLE_USER = "user_profile";
    public static final String COLUMN_USER_EMAIL = "email";
    public static final String COLUMN_USER_PASSWORD = "password";
    public static final String COLUMN_USER_FULLNAME = "full_name";
    public static final String COLUMN_USER_IMAGE = "profile_image";
    public static final String COLUMN_USER_JAM = "jam_sosial";
    public static final String COLUMN_USER_LEVEL = "level";
    public static final String COLUMN_USER_PHONE = "phone";
    public static final String COLUMN_USER_BIRTH = "birth_date";
    public static final String COLUMN_USER_ADDRESS = "address";
    public static final String COLUMN_USER_EDUCATION = "education";
    public static final String COLUMN_USER_GENDER = "gender";

    // Table Registrations
    public static final String TABLE_REGISTRATIONS = "registrations";
    public static final String COLUMN_NAME = "nama";
    public static final String COLUMN_STATUS = "status";

    // Table Saved Events (Penting untuk EventTersimpanActivity)
    public static final String TABLE_SAVED_EVENTS = "saved_events";
    public static final String COLUMN_EVENT_NAME = "event_name";
    public static final String COLUMN_LOKASI = "lokasi";
    public static final String COLUMN_TANGGAL = "tanggal";
    public static final String COLUMN_HARGA = "harga";
    public static final String COLUMN_DESKRIPSI = "deskripsi";
    public static final String COLUMN_IMAGE_URL = "image_url";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USER + " (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_USER_FULLNAME + " TEXT, " +
                COLUMN_USER_EMAIL + " TEXT UNIQUE, " +
                COLUMN_USER_PASSWORD + " TEXT, " +
                COLUMN_USER_PHONE + " TEXT, " +
                COLUMN_USER_BIRTH + " TEXT, " +
                COLUMN_USER_ADDRESS + " TEXT, " +
                COLUMN_USER_EDUCATION + " TEXT, " +
                COLUMN_USER_GENDER + " TEXT, " +
                COLUMN_USER_JAM + " INTEGER DEFAULT 0, " +
                COLUMN_USER_LEVEL + " INTEGER DEFAULT 0, " +
                COLUMN_USER_IMAGE + " TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_REGISTRATIONS + " (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_EVENT_NAME + " TEXT, " + COLUMN_NAME + " TEXT, " + COLUMN_STATUS + " TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_SAVED_EVENTS + " (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_EVENT_NAME + " TEXT UNIQUE, " +
                COLUMN_LOKASI + " TEXT, " +
                COLUMN_TANGGAL + " TEXT, " +
                COLUMN_HARGA + " TEXT, " +
                COLUMN_DESKRIPSI + " TEXT, " +
                COLUMN_IMAGE_URL + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REGISTRATIONS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SAVED_EVENTS);
        onCreate(db);
    }

    public void registerUser(String fullName, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_FULLNAME, fullName);
        values.put(COLUMN_USER_EMAIL, email.toLowerCase().trim());
        values.put(COLUMN_USER_PASSWORD, password);
        db.insertWithOnConflict(TABLE_USER, null, values, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
    }

    public boolean checkLogin(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USER + " WHERE " + COLUMN_USER_EMAIL + "=? AND " + COLUMN_USER_PASSWORD + "=?", 
                new String[]{email.toLowerCase().trim(), password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public void updatePassword(String email, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_PASSWORD, newPassword);
        db.update(TABLE_USER, values, COLUMN_USER_EMAIL + "=?", new String[]{email.toLowerCase().trim()});
        db.close();
    }

    public Cursor getUserProfile(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USER + " WHERE " + COLUMN_USER_EMAIL + "=?", new String[]{email.toLowerCase().trim()});
    }

    public void updateProfileImage(String email, String imagePath) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_IMAGE, imagePath);
        db.update(TABLE_USER, values, COLUMN_USER_EMAIL + "=?", new String[]{email.toLowerCase().trim()});
        db.close();
    }

    public void saveUserProfile(String fullName, String email, String phone, String birth, String address, String education, String gender) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_FULLNAME, fullName);
        values.put(COLUMN_USER_PHONE, phone);
        values.put(COLUMN_USER_BIRTH, birth);
        values.put(COLUMN_USER_ADDRESS, address);
        values.put(COLUMN_USER_EDUCATION, education);
        values.put(COLUMN_USER_GENDER, gender);
        db.update(TABLE_USER, values, COLUMN_USER_EMAIL + "=?", new String[]{email.toLowerCase().trim()});
        db.close();
    }

    public void addRegistration(String eventName, String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_EVENT_NAME, eventName);
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_STATUS, "Sedang Proses");
        db.insert(TABLE_REGISTRATIONS, null, values);
        db.close();
    }

    public Cursor getRegistrationsByStatus(String status) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_REGISTRATIONS + " WHERE " + COLUMN_STATUS + "=?", new String[]{status});
    }

    public void saveEvent(String name, String lokasi, String tanggal, String harga, String deskripsi, String imageUrl) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_EVENT_NAME, name);
        values.put(COLUMN_LOKASI, lokasi);
        values.put(COLUMN_TANGGAL, tanggal);
        values.put(COLUMN_HARGA, harga);
        values.put(COLUMN_DESKRIPSI, deskripsi);
        values.put(COLUMN_IMAGE_URL, imageUrl);
        db.insertWithOnConflict(TABLE_SAVED_EVENTS, null, values, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
    }

    public void unsaveEvent(String eventName) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_SAVED_EVENTS, COLUMN_EVENT_NAME + "=?", new String[]{eventName});
        db.close();
    }

    public Cursor getAllSavedEvents() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_SAVED_EVENTS, null);
    }

    public boolean isEventSaved(String eventName) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_SAVED_EVENTS + " WHERE " + COLUMN_EVENT_NAME + "=?", new String[]{eventName});
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        return exists;
    }
}