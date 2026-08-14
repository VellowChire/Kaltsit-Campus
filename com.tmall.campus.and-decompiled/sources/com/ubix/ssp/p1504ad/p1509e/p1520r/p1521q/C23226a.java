package com.ubix.ssp.p1504ad.p1509e.p1520r.p1521q;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.q.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23226a {

    /* JADX INFO: renamed from: a */
    private C23227b f72509a;

    private C23226a(Context context) {
        this.f72509a = new C23227b(context);
    }

    /* JADX INFO: renamed from: a */
    public static C23226a m79583a(Context context) {
        return new C23226a(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007b A[Catch: all -> 0x0075, Exception -> 0x0078, TryCatch #6 {Exception -> 0x0078, all -> 0x0075, blocks: (B:9:0x0043, B:11:0x0049, B:17:0x0081, B:16:0x007b), top: B:54:0x0043 }] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m79584a(String str, String str2) {
        SQLiteDatabase writableDatabase;
        ContentValues contentValues;
        Cursor cursorRawQuery;
        synchronized (this) {
            ?? r0 = 0;
            StringBuilder sb = null;
            r0 = 0;
            r0 = 0;
            r0 = 0;
            try {
                try {
                    try {
                        writableDatabase = this.f72509a.getWritableDatabase();
                        try {
                            contentValues = new ContentValues();
                            contentValues.put("init_data", str2);
                            contentValues.put("ad_appid", str);
                            contentValues.put("createTime", Long.valueOf(System.currentTimeMillis()));
                            writableDatabase.beginTransaction();
                            cursorRawQuery = writableDatabase.rawQuery("SELECT * FROM t_ubixinit_admeta_cache WHERE ad_appid = '" + str + DXBindingXConstant.SINGLE_QUOTE, null);
                        } catch (Exception e) {
                            e = e;
                        }
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    writableDatabase = null;
                } catch (Throwable th2) {
                    th = th2;
                    writableDatabase = null;
                }
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("UPDATE t_ubixinit_admeta_cache SET init_data = '");
                            sb2.append(str2);
                            sb2.append("' WHERE ");
                            sb2.append("ad_appid");
                            sb2.append(" = '");
                            sb2.append(str);
                            sb2.append(DXBindingXConstant.SINGLE_QUOTE);
                            writableDatabase.execSQL(sb2.toString());
                            sb = sb2;
                        } else {
                            writableDatabase.insert("t_ubixinit_admeta_cache", null, contentValues);
                        }
                        writableDatabase.setTransactionSuccessful();
                        r0 = sb;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                            r0 = sb;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        r0 = cursorRawQuery;
                        e.printStackTrace();
                        if (r0 != 0) {
                            r0.close();
                        }
                        if (writableDatabase != null) {
                            r0 = r0;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r0 = cursorRawQuery;
                        if (r0 != 0) {
                            r0.close();
                        }
                        if (writableDatabase != null) {
                            writableDatabase.endTransaction();
                            writableDatabase.close();
                        }
                        throw th;
                    }
                    writableDatabase.endTransaction();
                    writableDatabase.close();
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m79585a() {
        boolean z;
        synchronized (this) {
            z = this.f72509a.getWritableDatabase().delete("t_ubixad_admeta_cache", String.format("%s<=? or %s=?", "expirationTimestamp", "status"), new String[]{String.valueOf(System.currentTimeMillis() / 1000), String.valueOf(2)}) != 0;
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m79586a(ContentValues contentValues, String str, String[] strArr) {
        boolean z;
        synchronized (this) {
            SQLiteDatabase writableDatabase = this.f72509a.getWritableDatabase();
            int iUpdate = writableDatabase.update("t_ubixad_admeta_cache", contentValues, str, strArr);
            writableDatabase.close();
            this.f72509a.close();
            z = iUpdate > 0;
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m79587a(String str) {
        boolean z;
        synchronized (this) {
            try {
                try {
                    SQLiteDatabase writableDatabase = this.f72509a.getWritableDatabase();
                    int iDelete = writableDatabase.delete("t_ubixad_admeta_cache", String.format("%s=?", MediationConstant.EXTRA_ADID), new String[]{String.valueOf(str)});
                    writableDatabase.close();
                    this.f72509a.close();
                    z = iDelete != 0;
                } catch (Exception unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX INFO: renamed from: b */
    public String m79588b(String str) throws Throwable {
        SQLiteDatabase writableDatabase;
        Throwable th;
        Cursor cursorRawQuery;
        String string = null;
        try {
            try {
                writableDatabase = this.f72509a.getWritableDatabase();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e) {
            e = e;
            cursorRawQuery = null;
            writableDatabase = null;
        } catch (Throwable th3) {
            writableDatabase = null;
            th = th3;
            str = 0;
        }
        try {
            cursorRawQuery = writableDatabase.rawQuery("SELECT init_data FROM t_ubixinit_admeta_cache WHERE ad_appid = '" + ((String) str) + DXBindingXConstant.SINGLE_QUOTE, null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        cursorRawQuery.moveToFirst();
                        string = cursorRawQuery.getString(0);
                    }
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    if (writableDatabase != null) {
                    }
                    return string;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Exception e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th4) {
            th = th4;
            str = 0;
            if (str != 0) {
                str.close();
            }
            if (writableDatabase != null) {
                writableDatabase.close();
            }
            throw th;
        }
        writableDatabase.close();
        return string;
    }
}
