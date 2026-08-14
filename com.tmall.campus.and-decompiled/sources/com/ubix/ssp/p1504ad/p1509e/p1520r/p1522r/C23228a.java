package com.ubix.ssp.p1504ad.p1509e.p1520r.p1522r;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubix.ssp.p1504ad.p1508d.C23162f;
import com.ubix.ssp.p1504ad.p1509e.p1520r.p1521q.C23227b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.r.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23228a {

    /* JADX INFO: renamed from: a */
    private C23227b f72510a;

    private C23228a(Context context) {
        this.f72510a = new C23227b(context);
    }

    /* JADX INFO: renamed from: a */
    public static C23228a m79589a(Context context) {
        return new C23228a(context);
    }

    /* JADX INFO: renamed from: a */
    public long m79590a(ContentValues contentValues) {
        long jReplace;
        synchronized (this) {
            try {
                try {
                    SQLiteDatabase writableDatabase = this.f72510a.getWritableDatabase();
                    jReplace = writableDatabase.replace("t_ubixad_dp_admeta_predict", null, contentValues);
                    if (writableDatabase.isOpen()) {
                        writableDatabase.close();
                    }
                    this.f72510a.close();
                } catch (Exception e) {
                    C23329t.m80221d(AtomString.ATOM_add, "Exception: " + e.getMessage());
                    return 0L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jReplace;
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C23162f> m79591a(String[] strArr) {
        synchronized (this) {
            try {
                ArrayList<C23162f> arrayList = new ArrayList<>();
                try {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder();
                    if (strArr == null || strArr.length <= 0) {
                        return arrayList;
                    }
                    for (int i = 0; i < strArr.length; i++) {
                        String str = strArr[i];
                        if (!TextUtils.isEmpty(str)) {
                            sb.append("?");
                            sb2.append(str);
                            if (i != strArr.length - 1) {
                                sb.append(SymbolExpUtil.SYMBOL_COMMA);
                                sb2.append(SymbolExpUtil.SYMBOL_COMMA);
                            }
                        }
                    }
                    SQLiteDatabase readableDatabase = this.f72510a.getReadableDatabase();
                    Cursor cursorQuery = readableDatabase.query("t_ubixad_dp_admeta_predict", null, String.format("%s IN (%s)", "tag_id", sb), sb2.toString().split(SymbolExpUtil.SYMBOL_COMMA), null, null, null);
                    while (cursorQuery.moveToNext()) {
                        C23162f c23162f = new C23162f();
                        c23162f.f71831a = cursorQuery.getString(cursorQuery.getColumnIndex("tag_id"));
                        c23162f.f71832b = cursorQuery.getInt(cursorQuery.getColumnIndex("is_popup"));
                        c23162f.f71833c = cursorQuery.getInt(cursorQuery.getColumnIndex("is_allowed"));
                        c23162f.f71834d = cursorQuery.getString(cursorQuery.getColumnIndex("predict_value"));
                        c23162f.f71835e = cursorQuery.getString(cursorQuery.getColumnIndex("extra"));
                        c23162f.f71836f = cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                        arrayList.add(c23162f);
                    }
                    cursorQuery.close();
                    readableDatabase.close();
                    this.f72510a.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m79592a(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag_id", str);
        contentValues.put("is_launched", Boolean.TRUE);
        contentValues.put("is_returned", (Integer) 0);
        contentValues.put("is_allowed", (Integer) 0);
        contentValues.put("duration", (Integer) 0);
        contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
        return m79596b(contentValues);
    }

    /* JADX INFO: renamed from: a */
    public boolean m79593a(String str, int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag_id", str);
        contentValues.put("is_allowed", Integer.valueOf(i));
        contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
        return m79596b(contentValues);
    }

    /* JADX INFO: renamed from: a */
    public boolean m79594a(String str, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag_id", str);
        contentValues.put("is_returned", Boolean.TRUE);
        if (j > 0) {
            contentValues.put("duration", Long.valueOf(j));
        }
        contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
        return m79596b(contentValues);
    }

    /* JADX INFO: renamed from: a */
    public boolean m79595a(String str, boolean z) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag_id", str);
        contentValues.put("is_popup", Boolean.valueOf(z));
        contentValues.put("is_launched", (Integer) 0);
        contentValues.put("is_returned", (Integer) 0);
        contentValues.put("is_allowed", (Integer) 0);
        contentValues.put("duration", (Integer) 0);
        contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
        return m79596b(contentValues);
    }

    /* JADX INFO: renamed from: b */
    public boolean m79596b(ContentValues contentValues) {
        boolean z;
        synchronized (this) {
            try {
                SQLiteDatabase writableDatabase = this.f72510a.getWritableDatabase();
                z = true;
                long jUpdate = writableDatabase.update("t_ubixad_dp_admeta_predict", contentValues, String.format("%s=?", "tag_id"), new String[]{contentValues.getAsString("tag_id")});
                if (jUpdate == 0) {
                    jUpdate = m79590a(contentValues);
                }
                if (writableDatabase.isOpen()) {
                    writableDatabase.close();
                }
                this.f72510a.close();
                if (jUpdate <= 0) {
                    z = false;
                }
            } finally {
            }
        }
        return z;
    }
}
