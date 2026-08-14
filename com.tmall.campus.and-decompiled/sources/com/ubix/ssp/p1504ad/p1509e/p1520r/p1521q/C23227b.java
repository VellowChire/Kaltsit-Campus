package com.ubix.ssp.p1504ad.p1509e.p1520r.p1521q;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.q.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23227b extends SQLiteOpenHelper {
    public C23227b(Context context) {
        super(context, "UbixSdk.db", (SQLiteDatabase.CursorFactory) null, 10001);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE t_ubixad_admeta_cache(id INTEGER PRIMARY KEY ,ad_id VARCHAR(255), request_id VARCHAR(255), ad_type INTEGER, ad_appid VARCHAR(48), ad_slotid VARCHAR(48), ad_data TEXT, expirationTimestamp LONG, status INTEGER, createTime LONG)");
        sQLiteDatabase.execSQL("CREATE TABLE t_ubixinit_admeta_cache(id INTEGER PRIMARY KEY ,ad_appid VARCHAR(48), init_data TEXT, createTime LONG)");
        sQLiteDatabase.execSQL("CREATE TABLE t_ubixad_dp_admeta_predict(tag_id INTEGER PRIMARY KEY ,is_popup INTEGER, is_allowed INTEGER, is_launched INTEGER, is_returned INTEGER, predict_value TEXT, extra TEXT, duration LONG, update_time LONG)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS t_ubixad_admeta_cache");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS t_ubixinit_admeta_cache");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS t_ubixad_dp_admeta_predict");
            onCreate(sQLiteDatabase);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i == i2) {
            C23329t.m80217b("onUpgrade", " not " + i);
            return;
        }
        C23329t.m80217b("onUpgrade", TextNode.PADDING_TEXT + i);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS t_ubixad_admeta_cache");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS t_ubixinit_admeta_cache");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS t_ubixad_dp_admeta_predict");
        onCreate(sQLiteDatabase);
    }
}
