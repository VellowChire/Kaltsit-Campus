package com.alibaba.analytics.core.p032db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.alibaba.analytics.utils.Logger;
import com.anythink.core.common.p115b.C4541e;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes2.dex */
public class SQLiteCheckHelper extends SQLiteOpenHelper {
    public SQLiteDatabase mWritableDatabase;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public SQLiteCheckHelper(Context context, String str) {
        super(context, str, null, 2, null);
    }

    public void checkIntegrity() {
        getWritableDatabase();
        closeWritableDatabase();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA journal_mode=DELETE", null);
        } catch (Throwable unused) {
        }
        closeCursor(cursorRawQuery);
        super.onOpen(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized SQLiteDatabase getWritableDatabase() {
        try {
        } catch (Throwable th) {
            Logger.m1873w("TAG", C4541e.f11120a, th);
        }
        if (this.mWritableDatabase == null) {
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            this.mWritableDatabase = writableDatabase;
            boolean zIsDatabaseIntegrityOk = writableDatabase.isDatabaseIntegrityOk();
            Logger.m1865d("SQLiteCheckHelper", "isDatabaseIntegrityOk", Boolean.valueOf(zIsDatabaseIntegrityOk));
            if (!zIsDatabaseIntegrityOk) {
                Logger.m1868e("SQLiteCheckHelper", "delete Database", Boolean.valueOf(deleteDatabase(new File(this.mWritableDatabase.getPath()))));
            }
            Logger.m1865d("SQLiteCheckHelper", "WritableDatabase", this.mWritableDatabase);
        }
        return this.mWritableDatabase;
    }

    public final synchronized void closeWritableDatabase() {
        SQLiteDatabase sQLiteDatabase = this.mWritableDatabase;
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            sQLiteDatabase.close();
        } catch (Throwable unused) {
        }
        this.mWritableDatabase = null;
    }

    public final void closeCursor(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean deleteDatabase(File file) {
        if (file == null) {
            return false;
        }
        boolean zDelete = file.delete() | new File(file.getPath() + "-journal").delete() | new File(file.getPath() + "-shm").delete() | new File(file.getPath() + "-wal").delete();
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            final String str = file.getName() + "-mj";
            File[] fileArrListFiles = parentFile.listFiles(new FileFilter() { // from class: com.alibaba.analytics.core.db.SQLiteCheckHelper.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    return file2.getName().startsWith(str);
                }
            });
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    zDelete |= file2.delete();
                }
            }
        }
        return zDelete;
    }
}
