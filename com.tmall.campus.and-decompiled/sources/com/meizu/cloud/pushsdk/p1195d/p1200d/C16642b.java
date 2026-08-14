package com.meizu.cloud.pushsdk.p1195d.p1200d;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16651c;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.d.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16642b extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    public static final String f61962a = "com.meizu.cloud.pushsdk.d.d.b";

    /* JADX INFO: renamed from: b */
    public static C16642b f61963b;

    public C16642b(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    /* JADX INFO: renamed from: a */
    public static C16642b m72881a(Context context, String str) {
        if (f61963b == null) {
            f61963b = new C16642b(context.getApplicationContext(), str);
        }
        return f61963b;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS 'events' (id INTEGER PRIMARY KEY, eventData BLOB, dateCreated TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        C16651c.m72925b(f61962a, "Upgrading database from version " + i + " to " + i2 + ". Destroying old data now..", new Object[0]);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'events'");
        onCreate(sQLiteDatabase);
    }
}
