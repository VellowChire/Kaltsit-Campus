package com.smartdigimkt.p1331g3;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: renamed from: com.smartdigimkt.g3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C17979c extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17980d f66531a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17979c(C17980d c17980d, Context context) {
        super(context, "sdm_adx_rp.db", (SQLiteDatabase.CursorFactory) null, 2);
        this.f66531a = c17980d;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.f66531a.getClass();
        try {
            C17980d.m76956a(sQLiteDatabase, 1, 2);
        } catch (Throwable th) {
            th.printStackTrace();
            th.getMessage();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.f66531a.getClass();
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'sdkconfig'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'request_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'offer_action_record'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'offer_data_cache'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'dsp_offer_show_record'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'dsp_offer_install_record'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'inspect_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'video_res_cache_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'notice_url_fail_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'download_task'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'adx_offer_tracking'");
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            C17980d.m76956a(sQLiteDatabase, 1, 2);
        } catch (Throwable th) {
            th.printStackTrace();
            th.getMessage();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.f66531a.getClass();
        C17980d.m76956a(sQLiteDatabase, i, i2);
    }
}
