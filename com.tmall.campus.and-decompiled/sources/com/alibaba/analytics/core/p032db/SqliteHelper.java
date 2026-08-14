package com.alibaba.analytics.core.p032db;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.anythink.core.common.p115b.C4541e;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class SqliteHelper extends SQLiteOpenHelper {
    public static boolean bDbError = false;
    public static DatabaseErrorHandler dbErrorHandle = new DatabaseErrorHandler() { // from class: com.alibaba.analytics.core.db.SqliteHelper.1
        @Override // android.database.DatabaseErrorHandler
        public void onCorruption(SQLiteDatabase sQLiteDatabase) {
            Logger.m1873w("SqliteHelper", "DatabaseErrorHandler onCorruption");
            boolean unused = SqliteHelper.bDbError = true;
        }
    };
    public DelayCloseDbTask mCloseDbTask;
    public AtomicInteger mWritableCounter;
    public SQLiteDatabase mWritableDatabase;
    public Future<?> mcloseFuture;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public SqliteHelper(Context context, String str) {
        super(context, str, null, 2, dbErrorHandle);
        this.mWritableCounter = new AtomicInteger();
        this.mCloseDbTask = new DelayCloseDbTask();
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
            if (this.mWritableDatabase == null) {
                if (bDbError) {
                    return null;
                }
                this.mWritableDatabase = super.getWritableDatabase();
            }
            this.mWritableCounter.incrementAndGet();
        } catch (Throwable th) {
            Logger.m1873w("TAG", C4541e.f11120a, th);
        }
        return this.mWritableDatabase;
    }

    public synchronized void closeWritableDatabase(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            if (this.mWritableCounter.decrementAndGet() == 0) {
                Future<?> future = this.mcloseFuture;
                if (future != null) {
                    future.cancel(false);
                }
                this.mcloseFuture = TaskExecutor.getInstance().schedule(null, this.mCloseDbTask, 30000L);
            }
        } catch (Throwable unused) {
        }
    }

    public void closeCursor(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable unused) {
            }
        }
    }

    public class DelayCloseDbTask implements Runnable {
        public DelayCloseDbTask() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (SqliteHelper.this) {
                try {
                    if (SqliteHelper.this.mWritableCounter.get() == 0 && SqliteHelper.this.mWritableDatabase != null) {
                        SqliteHelper.this.mWritableDatabase.close();
                        SqliteHelper.this.mWritableDatabase = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
