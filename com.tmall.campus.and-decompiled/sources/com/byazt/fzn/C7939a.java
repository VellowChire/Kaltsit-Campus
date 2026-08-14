package com.byazt.fzn;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.aze.C7132fo;
import com.byazt.chz.C7347vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.byazt.fzn.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR, 63})
public class C7939a extends AbstractC7940vf<C7347vf> {
    public C7939a() {
        super("duplicatelog");
    }

    /* JADX INFO: renamed from: vf */
    public boolean m35200vf(SQLiteDatabase sQLiteDatabase, String str) {
        int count;
        Cursor cursorQuery;
        if (sQLiteDatabase != null && !TextUtils.isEmpty(str)) {
            try {
                cursorQuery = sQLiteDatabase.query(this.f34024a, null, "path=?", new String[]{str}, null, null, null);
                count = cursorQuery.getCount();
            } catch (Exception e) {
                e = e;
                count = 0;
            }
            try {
                cursorQuery.close();
            } catch (Exception e2) {
                e = e2;
                C7132fo.m29143a(e);
            }
            if (count > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.fzn.AbstractC7940vf
    public void insert(SQLiteDatabase sQLiteDatabase, C7347vf c7347vf) {
        if (c7347vf == null || m35200vf(sQLiteDatabase, c7347vf.f31034vf)) {
            return;
        }
        super.insert(sQLiteDatabase, c7347vf);
        try {
            sQLiteDatabase.execSQL("delete from " + this.f34024a + " where _id in (select _id from " + this.f34024a + " order by insert_time desc limit 1000 offset 500)");
        } catch (Exception e) {
            C7132fo.m29143a(e);
        }
    }

    @Override // com.byazt.fzn.AbstractC7940vf
    /* JADX INFO: renamed from: vf */
    public HashMap<String, String> mo35199vf() {
        HashMap<String, String> map = new HashMap<>();
        map.put(FileProvider.ATTR_PATH, "TEXT");
        map.put("insert_time", "INTEGER");
        map.put("ext1", "TEXT");
        map.put("ext2", "TEXT");
        return map;
    }

    @Override // com.byazt.fzn.AbstractC7940vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public ContentValues mo35198vf(C7347vf c7347vf) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileProvider.ATTR_PATH, c7347vf.f31034vf);
        contentValues.put("insert_time", Long.valueOf(c7347vf.f31033a));
        return contentValues;
    }
}
