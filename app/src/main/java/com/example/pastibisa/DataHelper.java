package com.example.pastibisa;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DataHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "RuangMurid.db";
    private static final int DATABASE_VERSION = 1;

    // ===== Users =====
    private static final String TABLE_USERS = "users";
    private static final String COL_USER_ID = "id";
    private static final String COL_USER_NAME = "username";
    private static final String COL_USER_PASS = "password";

    // ===== Kelas =====
    private static final String TABLE_KELAS = "kelas";
    private static final String COL_KELAS_ID = "id";
    private static final String COL_KELAS_NAME = "name";

    // ===== Materi =====
    private static final String TABLE_MATERI = "materi";
    private static final String COL_MATERI_ID = "id";
    private static final String COL_MATERI_TITLE = "title";

    // ===== Forum =====
    private static final String TABLE_FORUM = "forum";
    private static final String COL_FORUM_ID = "id";
    private static final String COL_FORUM_CONTENT = "content";

    public DataHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Users table
        db.execSQL("CREATE TABLE " + TABLE_USERS + "(" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COL_USER_NAME + " TEXT," +
                COL_USER_PASS + " TEXT)");

        // Kelas table
        db.execSQL("CREATE TABLE " + TABLE_KELAS + "(" +
                COL_KELAS_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COL_KELAS_NAME + " TEXT)");

        // Materi table
        db.execSQL("CREATE TABLE " + TABLE_MATERI + "(" +
                COL_MATERI_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COL_MATERI_TITLE + " TEXT)");

        // Forum table
        db.execSQL("CREATE TABLE " + TABLE_FORUM + "(" +
                COL_FORUM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COL_FORUM_CONTENT + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_KELAS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MATERI);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FORUM);
        onCreate(db);
    }

    // ===== Users CRUD / Auth =====
    public long insertUser(String username, String password){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USER_NAME, username);
        values.put(COL_USER_PASS, password);
        return db.insert(TABLE_USERS, null, values);
    }

    public boolean checkUser(String username, String password){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USERS + " WHERE username=? AND password=?",
                new String[]{username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // ===== Kelas CRUD =====
    public long insertKelas(String name){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_KELAS_NAME, name);
        return db.insert(TABLE_KELAS, null, values);
    }

    public Cursor getAllKelas(){
        return getReadableDatabase().rawQuery("SELECT * FROM " + TABLE_KELAS, null);
    }

    public int updateKelas(int id, String name){
        ContentValues values = new ContentValues();
        values.put(COL_KELAS_NAME, name);
        return getWritableDatabase().update(TABLE_KELAS, values, COL_KELAS_ID+"=?", new String[]{String.valueOf(id)});
    }

    public int deleteKelas(int id){
        return getWritableDatabase().delete(TABLE_KELAS, COL_KELAS_ID+"=?", new String[]{String.valueOf(id)});
    }

    // ===== Materi CRUD =====
    public long insertMateri(String title){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_MATERI_TITLE, title);
        return db.insert(TABLE_MATERI, null, values);
    }

    public Cursor getAllMateri(){
        return getReadableDatabase().rawQuery("SELECT * FROM " + TABLE_MATERI, null);
    }

    public int updateMateri(int id, String title){
        ContentValues values = new ContentValues();
        values.put(COL_MATERI_TITLE, title);
        return getWritableDatabase().update(TABLE_MATERI, values, COL_MATERI_ID+"=?", new String[]{String.valueOf(id)});
    }

    public int deleteMateri(int id){
        return getWritableDatabase().delete(TABLE_MATERI, COL_MATERI_ID+"=?", new String[]{String.valueOf(id)});
    }

    // ===== Forum CRUD =====
    public long insertForum(String content){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_FORUM_CONTENT, content);
        return db.insert(TABLE_FORUM, null, values);
    }

    public Cursor getAllForum(){
        return getReadableDatabase().rawQuery("SELECT * FROM " + TABLE_FORUM, null);
    }

    public int updateForum(int id, String content){
        ContentValues values = new ContentValues();
        values.put(COL_FORUM_CONTENT, content);
        return getWritableDatabase().update(TABLE_FORUM, values, COL_FORUM_ID+"=?", new String[]{String.valueOf(id)});
    }

    public int deleteForum(int id){
        return getWritableDatabase().delete(TABLE_FORUM, COL_FORUM_ID+"=?", new String[]{String.valueOf(id)});
    }
}
