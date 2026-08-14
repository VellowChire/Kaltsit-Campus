package com.smartdigimkt.p1297b3;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4577b;
import com.smartdigimkt.p1331g3.C17977a;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.Calendar;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.b3.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C17549p {

    /* JADX INFO: renamed from: f */
    public static volatile C17549p f65134f;

    /* JADX INFO: renamed from: b */
    public final C17977a f65136b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f65137c;

    /* JADX INFO: renamed from: d */
    public long f65138d;

    /* JADX INFO: renamed from: a */
    public final String f65135a = C17549p.class.getName();

    /* JADX INFO: renamed from: e */
    public final Object f65139e = new Object();

    public C17549p() {
        this.f65138d = 0L;
        if (C19229g.m78213f().m78225d() != null) {
            C17980d c17980dM76955a = C17980d.m76955a(C19229g.m78213f().m78225d());
            if (C17977a.f66529b == null) {
                synchronized (C17977a.class) {
                    try {
                        if (C17977a.f66529b == null) {
                            C17977a.f66529b = new C17977a(c17980dM76955a);
                        }
                    } finally {
                    }
                }
            }
            this.f65136b = C17977a.f66529b;
            this.f65137c = new ConcurrentHashMap();
            this.f65138d = m76514c();
            C19202e.m78157a().m78165c(new RunnableC17546m(this));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76512a(C17549p c17549p, int i, String str, AbstractC18074c abstractC18074c) {
        c17549p.getClass();
        if (TextUtils.isEmpty(str) || !(abstractC18074c instanceof C18073b)) {
            return;
        }
        String str2 = ((C18073b) abstractC18074c).f67010o0;
        String str3 = abstractC18074c.f66765a;
        C17977a c17977a = c17549p.f65136b;
        synchronized (c17977a) {
            try {
                if (c17977a.m76954b() != null) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        if (TextUtils.isEmpty(str)) {
                            str = "";
                        }
                        contentValues.put("placement_id", str);
                        contentValues.put("dsp_id", TextUtils.isEmpty(str2) ? "" : str2);
                        contentValues.put("offer_id", TextUtils.isEmpty(str3) ? "" : str3);
                        contentValues.put(C4577b.a.f12016e, Integer.valueOf(i));
                        TextUtils.isEmpty("");
                        contentValues.put(C4577b.a.f12017f, "");
                        contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
                        TextUtils.isEmpty(str2);
                        TextUtils.isEmpty(str3);
                        c17977a.m76954b().insert(C4577b.a.f12012a, null, contentValues);
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static C17549p m76513b() {
        if (f65134f == null) {
            synchronized (C17549p.class) {
                try {
                    if (f65134f == null) {
                        f65134f = new C17549p();
                    }
                } finally {
                }
            }
        }
        return f65134f;
    }

    /* JADX INFO: renamed from: c */
    public static long m76514c() {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            return calendar.getTimeInMillis();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76515a() {
        SQLiteDatabase sQLiteDatabaseM76958b;
        C17977a c17977a = this.f65136b;
        c17977a.getClass();
        try {
            String str = "create_time < " + C17977a.m76950c();
            synchronized (c17977a) {
                sQLiteDatabaseM76958b = c17977a.f66530a.m76958b();
            }
            if (sQLiteDatabaseM76958b == null) {
                return;
            }
            c17977a.m76954b().delete(C4577b.a.f12012a, str, null);
        } catch (Exception unused) {
        }
    }
}
