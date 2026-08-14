package com.varbto.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.varbto.internal.g */
/* JADX INFO: loaded from: classes8.dex */
public final class C23963g extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b */
    public static C23963g f75520b;

    /* JADX INFO: renamed from: c */
    public static final HashSet f75521c = new HashSet();

    /* JADX INFO: renamed from: a */
    public final ExecutorService f75522a;

    public C23963g(Context context) {
        super(context, "crash_data.db", (SQLiteDatabase.CursorFactory) null, 4);
        this.f75522a = Executors.newSingleThreadExecutor();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C23963g m83323a(Context context) {
        try {
            if (f75520b == null) {
                f75520b = new C23963g(context.getApplicationContext());
                if (AbstractC23961e.f75519a) {
                    Log.d("CrashTimestampDbHelper", "CrashTimestampDbHelper instance created");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f75520b;
    }

    /* JADX INFO: renamed from: b */
    public final void m83331b(final long j, final String str) {
        if (AbstractC23961e.f75519a) {
            Log.d("CrashTimestampDbHelper", "Inserting Crash timestamp: " + j);
        }
        this.f75522a.execute(new Runnable() { // from class: com.varbto.internal.g$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m83333c(j, str);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m83333c(long j, String str) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("timestamp", Long.valueOf(j));
        String strJoin = String.join(SymbolExpUtil.SYMBOL_COMMA, f75521c);
        contentValues.put("pending_sdks", strJoin);
        contentValues.put("category", str);
        contentValues.put("server_status", (Integer) 0);
        contentValues.put("server_id", (String) null);
        writableDatabase.insert("crash_timestamps", null, contentValues);
        if (AbstractC23961e.f75519a) {
            Log.d("CrashTimestampDbHelper", "Crash timestamp inserted, pending SDKs: " + strJoin + ", category: " + str);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE crash_timestamps (id INTEGER PRIMARY KEY AUTOINCREMENT, timestamp INTEGER NOT NULL, pending_sdks TEXT, category TEXT, server_status INTEGER, server_id TEXT)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_crash_timestamp ON crash_timestamps(timestamp)");
        sQLiteDatabase.execSQL("CREATE TABLE crash_network_attributions (network_id TEXT NOT NULL, timestamp INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_network_id ON crash_network_attributions(network_id)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_network_ts ON crash_network_attributions(timestamp)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < 2) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE crash_timestamps ADD COLUMN category TEXT");
            } catch (Throwable unused) {
            }
        }
        if (i < 3) {
            try {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS crash_network_attributions (network_id TEXT NOT NULL, timestamp INTEGER NOT NULL)");
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_network_id ON crash_network_attributions(network_id)");
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_network_ts ON crash_network_attributions(timestamp)");
            } catch (Throwable unused2) {
            }
        }
        if (i < 4) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE crash_timestamps ADD COLUMN server_status INTEGER");
                sQLiteDatabase.execSQL("ALTER TABLE crash_timestamps ADD COLUMN server_id TEXT");
            } catch (Throwable unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m83332b(final long j, final String str, final InterfaceC23962f interfaceC23962f) {
        if (AbstractC23961e.f75519a) {
            Log.d("CrashTimestampDbHelper", "Marking Crash as sent, timestamp: " + j + ", SDK: " + str);
        }
        this.f75522a.execute(new Runnable() { // from class: com.varbto.internal.g$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m83328a(j, str, interfaceC23962f);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m83330b(final int i, final String str, final long j) {
        this.f75522a.execute(new Runnable() { // from class: com.varbto.internal.g$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m83326a(i, str, j);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m83328a(long j, String str, InterfaceC23962f interfaceC23962f) {
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT pending_sdks FROM crash_timestamps WHERE timestamp=?", new String[]{String.valueOf(j)});
        String string = cursorRawQuery.moveToFirst() ? cursorRawQuery.getString(0) : null;
        cursorRawQuery.close();
        if (string == null || string.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : string.split(SymbolExpUtil.SYMBOL_COMMA)) {
            if (!str2.equals(str)) {
                arrayList.add(str2);
            }
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("pending_sdks", String.join(SymbolExpUtil.SYMBOL_COMMA, arrayList));
        writableDatabase.update("crash_timestamps", contentValues, "timestamp=?", new String[]{String.valueOf(j)});
        if (!arrayList.isEmpty() || interfaceC23962f == null) {
            return;
        }
        if (AbstractC23961e.f75519a) {
            Log.d("CrashTimestampDbHelper", "All Crash SDKs reported, triggering file delete callback");
        }
        interfaceC23962f.mo83322a(j);
    }

    /* JADX INFO: renamed from: a */
    public final HashSet m83324a(String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT timestamp,pending_sdks FROM crash_timestamps", null);
        while (cursorRawQuery.moveToNext()) {
            int i = 0;
            long j = cursorRawQuery.getLong(0);
            String string = cursorRawQuery.getString(1);
            if (string != null && !string.isEmpty()) {
                String[] strArrSplit = string.split(SymbolExpUtil.SYMBOL_COMMA);
                int length = strArrSplit.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (strArrSplit[i].equals(str)) {
                        hashSet.add(Long.valueOf(j));
                        break;
                    }
                    i++;
                }
            }
        }
        cursorRawQuery.close();
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public final HashSet m83325a(String str, String str2) {
        HashSet hashSet = new HashSet();
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT timestamp,pending_sdks,category FROM crash_timestamps", null);
        while (cursorRawQuery.moveToNext()) {
            int i = 0;
            long j = cursorRawQuery.getLong(0);
            String string = cursorRawQuery.getString(1);
            String string2 = cursorRawQuery.getString(2);
            if (string != null && !string.isEmpty() && str2.equals(string2)) {
                String[] strArrSplit = string.split(SymbolExpUtil.SYMBOL_COMMA);
                int length = strArrSplit.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (strArrSplit[i].equals(str)) {
                        hashSet.add(Long.valueOf(j));
                        break;
                    }
                    i++;
                }
            }
        }
        cursorRawQuery.close();
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public final void m83327a(final long j, final String str) {
        this.f75522a.execute(new Runnable() { // from class: com.varbto.internal.g$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m83329a(str, j);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m83329a(String str, long j) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("network_id", str);
        contentValues.put("timestamp", Long.valueOf(j));
        writableDatabase.insert("crash_network_attributions", null, contentValues);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m83326a(int i, String str, long j) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("server_status", Integer.valueOf(i));
        contentValues.put("server_id", str);
        writableDatabase.update("crash_timestamps", contentValues, "timestamp=?", new String[]{String.valueOf(j)});
    }
}
