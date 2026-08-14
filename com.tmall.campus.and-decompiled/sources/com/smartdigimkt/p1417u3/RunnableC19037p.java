package com.smartdigimkt.p1417u3;

import android.content.ContentValues;
import android.database.Cursor;
import com.anythink.core.common.p119f.C4586k;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17986j;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19245i;

/* JADX INFO: renamed from: com.smartdigimkt.u3.p */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19037p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f70218a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f70219b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f70220c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f70221d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f70222e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C19040s f70223f;

    public RunnableC19037p(C19040s c19040s, int i, String str, String str2, String str3, String str4) {
        this.f70223f = c19040s;
        this.f70218a = i;
        this.f70219b = str;
        this.f70220c = str2;
        this.f70221d = str3;
        this.f70222e = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Cursor cursorQuery;
        int i = this.f70218a;
        String str = this.f70219b;
        String str2 = this.f70220c;
        String str3 = this.f70221d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(this.f70219b);
        sb.append(jCurrentTimeMillis);
        sb.append(this.f70221d);
        String strM78314b = AbstractC19245i.m78314b(sb.toString() != null ? this.f70221d : "");
        String str4 = this.f70222e;
        String str5 = this.f70223f.f70229a;
        C17986j c17986jM76975a = C17986j.m76975a(C17980d.m76955a(C19229g.m78213f().m78225d()));
        synchronized (c17986jM76975a) {
            if (c17986jM76975a.m76954b() == null) {
                return;
            }
            Cursor cursor = null;
            try {
                cursorQuery = c17986jM76975a.m76953a().query(C4586k.a.f12111a, null, null, null, null, null, null);
                try {
                    if (cursorQuery.getCount() >= 1000) {
                        c17986jM76975a.m76977c();
                    }
                } catch (Exception unused) {
                    if (cursorQuery != null) {
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("id", strM78314b);
                    contentValues.put("req_type", Integer.valueOf(i));
                    contentValues.put("req_url", str);
                    contentValues.put("req_head", str2);
                    contentValues.put("req_content", str3);
                    contentValues.put("time", Long.valueOf(jCurrentTimeMillis));
                    contentValues.put("extra", str4);
                    c17986jM76975a.m76954b().insert(C4586k.a.f12111a, null, contentValues);
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused3) {
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                cursorQuery.close();
            } catch (Exception unused4) {
            }
            try {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("id", strM78314b);
                contentValues2.put("req_type", Integer.valueOf(i));
                contentValues2.put("req_url", str);
                contentValues2.put("req_head", str2);
                contentValues2.put("req_content", str3);
                contentValues2.put("time", Long.valueOf(jCurrentTimeMillis));
                contentValues2.put("extra", str4);
                c17986jM76975a.m76954b().insert(C4586k.a.f12111a, null, contentValues2);
            } catch (Exception unused5) {
            }
        }
    }
}
