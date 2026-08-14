package com.byazt.p820zq;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9158vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.zq.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1247, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C11177y extends SQLiteOpenHelper {
    public C11177y(Context context, String str, int i) {
        super(new C9158vf(context), str, (SQLiteDatabase.CursorFactory) null, i);
        C8651a.m40009vf("DBHelper", "DatabaseHelper ........");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            m54851vf(sQLiteDatabase);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m54851vf(SQLiteDatabase sQLiteDatabase) {
        C8651a.m40009vf("DBHelper", "initDB........");
        try {
            sQLiteDatabase.execSQL(m54850vf());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        try {
            sQLiteDatabase.execSQL(m54847a());
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            C8651a.m40009vf("DBHelper", "onUpgrade....数据库版本升级.....");
            if (i == 1 || i == 2) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'show_freqctl';");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'show_pacing';");
            } else if (i != 3) {
                return;
            }
            sQLiteDatabase.execSQL(m54847a());
            m54852vf(sQLiteDatabase, i, i2);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m54852vf(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            sQLiteDatabase.execSQL(m54849t());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        try {
            sQLiteDatabase.execSQL(m54848dt());
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m54850vf() {
        return "CREATE TABLE IF NOT EXISTS adevent (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0, encrypt INTEGER default 0)";
    }

    /* JADX INFO: renamed from: a */
    private static String m54847a() {
        return "CREATE TABLE IF NOT EXISTS adevent_applog (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0, encrypt INTEGER default 0)";
    }

    /* JADX INFO: renamed from: t */
    private static String m54849t() {
        return "ALTER TABLE adevent ADD COLUMN encrypt INTEGER default 0";
    }

    /* JADX INFO: renamed from: dt */
    private static String m54848dt() {
        return "ALTER TABLE adevent_applog ADD COLUMN encrypt INTEGER default 0";
    }
}
