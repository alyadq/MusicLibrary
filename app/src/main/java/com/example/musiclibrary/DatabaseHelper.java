package com.example.musiclibrary;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "music_player.db";
    private static final int DATABASE_VERSION = 1;

    // Таблица плейлистов
    private static final String TABLE_PLAYLISTS = "playlists";
    private static final String COLUMN_PLAYLIST_ID = "id";
    private static final String COLUMN_PLAYLIST_NAME = "name";
    private static final String COLUMN_PLAYLIST_COVER = "cover_art";

    // Таблица треков
    private static final String COLUMN_TRACK_ID = "id";
    private static final String COLUMN_TRACK_TITLE = "title";
    private static final String COLUMN_TRACK_ARTIST = "artist";
    private static final String COLUMN_TRACK_PATH = "file_path";
    private static final String COLUMN_TRACK_PLAYLIST_ID = "playlist_id";
    private static final String COLUMN_TRACK_ORDER = "track_order";

    // Таблица исполнителей
    private static final String TABLE_ARTISTS = "artists";
    private static final String COLUMN_ARTIST_ID = "id";
    private static final String COLUMN_ARTIST_NAME = "name";
    private static final String COLUMN_ARTIST_PHOTO = "photo";
    private static final String TABLE_TRACKS = ;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Создание таблицы плейлистов
        String createPlaylistsTable = "CREATE TABLE " + TABLE_PLAYLISTS + "("
                + COLUMN_PLAYLIST_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_PLAYLIST_NAME + " TEXT,"
                + COLUMN_PLAYLIST_COVER + " TEXT" + ")";
        db.execSQL(createPlaylistsTable);

        // Создание таблицы треков
        String createTracksTable = "CREATE TABLE " + TABLE_TRACKS + "("
                + COLUMN_TRACK_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_TRACK_TITLE + " TEXT,"
                + COLUMN_TRACK_ARTIST + " TEXT,"
                + COLUMN_TRACK_PATH + " TEXT,"
                + COLUMN_TRACK_PLAYLIST_ID + " INTEGER,"
                + COLUMN_TRACK_ORDER + " INTEGER" + ")";
        db.execSQL(createTracksTable);

        // Создание таблицы исполнителей
        String createArtistsTable = "CREATE TABLE " + TABLE_ARTISTS + "("
                + COLUMN_ARTIST_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_ARTIST_NAME + " TEXT,"
                + COLUMN_ARTIST_PHOTO + " TEXT" + ")";
        db.execSQL(createArtistsTable);

        // Добавление начальных данных
        insertInitialData(db);
    }

    private void insertInitialData(SQLiteDatabase db) {
        // Добавление тестовых плейлистов
        ContentValues playlistValues = new ContentValues();
        playlistValues.put(COLUMN_PLAYLIST_NAME, "My playlist");
        playlistValues.put(COLUMN_PLAYLIST_COVER, "playlist_cover");
        db.insert(TABLE_PLAYLISTS, null, playlistValues);

        playlistValues.put(COLUMN_PLAYLIST_NAME, "Collections");
        playlistValues.put(COLUMN_PLAYLIST_COVER, "collections_cover");
        db.insert(TABLE_PLAYLISTS, null, playlistValues);

        // Добавление тестовых треков
        ContentValues trackValues = new ContentValues();
        trackValues.put(COLUMN_TRACK_TITLE, "N95");
        trackValues.put(COLUMN_TRACK_ARTIST, "KENDRICK LAMAR");