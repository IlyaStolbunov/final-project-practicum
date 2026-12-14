package com.example.playlist_maker_android_stolbunovilya.data.database

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "ALTER TABLE playlists ADD COLUMN year INTEGER NOT NULL DEFAULT 0"
        )
    }
}
