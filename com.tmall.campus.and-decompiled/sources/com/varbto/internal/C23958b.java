package com.varbto.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.anythink.core.common.p117d.C4569s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.varbto.internal.b */
/* JADX INFO: loaded from: classes8.dex */
public final class C23958b extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b */
    public static C23958b f75512b;

    /* JADX INFO: renamed from: c */
    public static final Set f75513c = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: a */
    public final ExecutorService f75514a;

    public C23958b(Context context) {
        super(context, "anr_data.db", (SQLiteDatabase.CursorFactory) null, 3);
        this.f75514a = Executors.newSingleThreadExecutor();
    }

    /* JADX INFO: renamed from: a */
    public final void m83316a(final long j) {
        final String strJoin;
        if (AbstractC23961e.f75519a) {
            Log.d("AnrTimestampDbHelper", "Inserting ANR timestamp: " + j + ", current registeredSdks: " + f75513c);
        }
        Set set = f75513c;
        synchronized (set) {
            strJoin = String.join(SymbolExpUtil.SYMBOL_COMMA, set);
        }
        if (AbstractC23961e.f75519a) {
            Log.d("AnrTimestampDbHelper", "insertTimestamp: pendingSdks to save = " + strJoin);
        }
        this.f75514a.execute(new Runnable() { // from class: com.varbto.internal.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m83317a(j, strJoin);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m83320b(final long j, final String str, final InterfaceC23957a interfaceC23957a) {
        if (AbstractC23961e.f75519a) {
            Log.d("AnrTimestampDbHelper", "Marking as sent, timestamp: " + j + ", SDK: " + str);
        }
        this.f75514a.execute(new Runnable() { // from class: com.varbto.internal.b$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m83318a(j, str, interfaceC23957a);
            }
        });
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE anr_timestamps (id INTEGER PRIMARY KEY AUTOINCREMENT, timestamp INTEGER NOT NULL, pending_sdks TEXT)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_timestamp ON anr_timestamps(timestamp)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < 3) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS anr_timestamps");
            sQLiteDatabase.execSQL("CREATE TABLE anr_timestamps (id INTEGER PRIMARY KEY AUTOINCREMENT, timestamp INTEGER NOT NULL, pending_sdks TEXT)");
            sQLiteDatabase.execSQL("CREATE INDEX idx_timestamp ON anr_timestamps(timestamp)");
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m83317a(long j, String str) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("timestamp", Long.valueOf(j));
        contentValues.put("pending_sdks", str);
        writableDatabase.insert(C4569s.f11687m, null, contentValues);
        if (AbstractC23961e.f75519a) {
            Log.d("AnrTimestampDbHelper", "ANR timestamp inserted, pending SDKs: " + str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m83314a(int i) {
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT COUNT(*) FROM anr_timestamps WHERE timestamp >= ?", new String[]{String.valueOf(System.currentTimeMillis() - (((long) i) * 86400000))});
        int i2 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
        cursorRawQuery.close();
        if (AbstractC23961e.f75519a) {
            Log.d("AnrTimestampDbHelper", "ANR count within " + i + " days: " + i2);
        }
        return i2;
    }

    /* JADX INFO: renamed from: a */
    public final HashSet m83315a(final String str) {
        final HashSet hashSet = new HashSet();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f75514a.execute(new Runnable() { // from class: com.varbto.internal.b$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m83319a(str, hashSet, countDownLatch);
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
        }
        if (AbstractC23961e.f75519a) {
            Log.d("AnrTimestampDbHelper", "getTimestampsPendingFor: result size=" + hashSet.size());
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m83319a(String str, Set set, CountDownLatch countDownLatch) {
        try {
            Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT timestamp,pending_sdks FROM anr_timestamps", null);
            if (AbstractC23961e.f75519a) {
                Log.d("AnrTimestampDbHelper", "getTimestampsPendingFor: sdkName=" + str);
            }
            while (cursorRawQuery.moveToNext()) {
                int i = 0;
                long j = cursorRawQuery.getLong(0);
                String string = cursorRawQuery.getString(1);
                if (AbstractC23961e.f75519a) {
                    Log.d("AnrTimestampDbHelper", "getTimestampsPendingFor: ts=" + j + " pending=" + string);
                }
                if (string != null && !string.isEmpty()) {
                    String[] strArrSplit = string.split(SymbolExpUtil.SYMBOL_COMMA);
                    int length = strArrSplit.length;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        if (strArrSplit[i].trim().equals(str)) {
                            set.add(Long.valueOf(j));
                            if (AbstractC23961e.f75519a) {
                                Log.d("AnrTimestampDbHelper", "getTimestampsPendingFor: matched ts=" + j);
                            }
                        } else {
                            i++;
                        }
                    }
                }
            }
            cursorRawQuery.close();
            countDownLatch.countDown();
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m83318a(long j, String str, InterfaceC23957a interfaceC23957a) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            Cursor cursorRawQuery = writableDatabase.rawQuery("SELECT pending_sdks FROM anr_timestamps WHERE timestamp=?", new String[]{String.valueOf(j)});
            String string = cursorRawQuery.moveToFirst() ? cursorRawQuery.getString(0) : null;
            cursorRawQuery.close();
            if (string != null && !string.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (String str2 : string.split(SymbolExpUtil.SYMBOL_COMMA)) {
                    if (!str2.equals(str)) {
                        arrayList.add(str2);
                    }
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("pending_sdks", String.join(SymbolExpUtil.SYMBOL_COMMA, arrayList));
                writableDatabase.update(C4569s.f11687m, contentValues, "timestamp=?", new String[]{String.valueOf(j)});
                writableDatabase.setTransactionSuccessful();
                if (arrayList.isEmpty() && interfaceC23957a != null) {
                    if (AbstractC23961e.f75519a) {
                        Log.d("AnrTimestampDbHelper", "All SDKs reported, triggering file delete callback");
                    }
                    interfaceC23957a.mo83313a(j);
                }
                writableDatabase.endTransaction();
                return;
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            throw th;
        }
    }
}
