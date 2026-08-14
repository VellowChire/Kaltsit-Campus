package com.ubix.ssp.p1504ad.p1509e.p1510n.p1512h;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23189b;
import java.io.File;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.h.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23191a {

    /* JADX INFO: renamed from: a */
    private Context f72247a;

    /* JADX INFO: renamed from: b */
    private SQLiteDatabase f72248b;

    public C23191a(Context context) {
        this.f72247a = context;
        this.f72248b = new C23192b(context).getWritableDatabase();
    }

    /* JADX INFO: renamed from: c */
    private boolean m79329c(String str) {
        Cursor cursorQuery = this.f72248b.query("t_ubixad_download_info", null, " id = ? ", new String[]{str}, null, null, null);
        boolean zMoveToNext = cursorQuery.moveToNext();
        cursorQuery.close();
        return zMoveToNext;
    }

    /* JADX INFO: renamed from: a */
    public void m79330a(C23189b c23189b) {
        if (c23189b == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", c23189b.m79319f());
        contentValues.put("downloadUrl", c23189b.m79314c());
        contentValues.put("filePath", c23189b.m79318e());
        contentValues.put("size", Long.valueOf(c23189b.m79320g()));
        contentValues.put("downloadLocation", Long.valueOf(c23189b.m79307a()));
        contentValues.put(UpdateKey.MARKET_DLD_STATUS, Integer.valueOf(c23189b.m79310b()));
        if (m79329c(c23189b.m79319f())) {
            this.f72248b.update("t_ubixad_download_info", contentValues, "id = ?", new String[]{c23189b.m79319f()});
        } else {
            this.f72248b.insert("t_ubixad_download_info", null, contentValues);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79331a(String str) {
        if (m79329c(str)) {
            this.f72248b.delete("t_ubixad_download_info", "id = ?", new String[]{str});
        }
    }

    /* JADX INFO: renamed from: b */
    public C23189b m79332b(String str) {
        Cursor cursorQuery = this.f72248b.query("t_ubixad_download_info", null, " id = ? ", new String[]{str}, null, null, null);
        C23189b c23189b = null;
        while (cursorQuery.moveToNext()) {
            c23189b = new C23189b();
            c23189b.m79317d(cursorQuery.getString(cursorQuery.getColumnIndex("id")));
            c23189b.m79309a(cursorQuery.getString(cursorQuery.getColumnIndex("downloadUrl")));
            c23189b.m79315c(cursorQuery.getString(cursorQuery.getColumnIndex("filePath")));
            c23189b.m79312b(cursorQuery.getLong(cursorQuery.getColumnIndex("size")));
            c23189b.m79308a(cursorQuery.getLong(cursorQuery.getColumnIndex("downloadLocation")));
            c23189b.m79311b(cursorQuery.getInt(cursorQuery.getColumnIndex(UpdateKey.MARKET_DLD_STATUS)));
            if (!new File(c23189b.m79318e()).exists()) {
                m79331a(str);
                return null;
            }
        }
        cursorQuery.close();
        return c23189b;
    }
}
