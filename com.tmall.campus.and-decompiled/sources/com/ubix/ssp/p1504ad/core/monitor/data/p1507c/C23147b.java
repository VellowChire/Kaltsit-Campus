package com.ubix.ssp.p1504ad.core.monitor.data.p1507c;

import android.content.Context;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23217h;
import com.ubixnow.ooooo.ooOOO0Oo;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.core.monitor.data.c.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23147b {

    /* JADX INFO: renamed from: a */
    private static C23147b f71714a;

    /* JADX INFO: renamed from: b */
    private final C23148c f71715b;

    /* JADX INFO: renamed from: c */
    private AbstractC23146a f71716c;

    private C23147b(Context context, String str) {
        this.f71715b = C23148c.m78897a(str);
        this.f71716c = new C23149d(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: a */
    public static C23147b m78890a(Context context, String str) {
        if (f71714a == null) {
            f71714a = new C23147b(context, str);
        }
        return f71714a;
    }

    /* JADX INFO: renamed from: b */
    public static C23147b m78891b() {
        C23147b c23147b = f71714a;
        if (c23147b != null) {
            return c23147b;
        }
        throw new IllegalStateException("The static method getInstance(Context context, String packageName) should be called before calling getInstance()");
    }

    /* JADX INFO: renamed from: a */
    public int m78892a(String str) {
        this.f71716c.mo78887a(this.f71715b.m78898a(), str);
        return this.f71716c.m78889b(this.f71715b.m78898a());
    }

    /* JADX INFO: renamed from: a */
    public int m78893a(JSONObject jSONObject) {
        int iMo78884a = this.f71716c.mo78884a(this.f71715b.m78898a(), jSONObject);
        return iMo78884a == 0 ? this.f71716c.m78889b(this.f71715b.m78898a()) : iMo78884a;
    }

    /* JADX INFO: renamed from: a */
    public void m78894a() {
        this.f71716c.mo78887a(this.f71715b.m78898a(), ooOOO0Oo.OooOoO);
    }

    /* JADX INFO: renamed from: a */
    public String[] m78895a(String str, int i) {
        try {
            return this.f71716c.mo78888a(this.f71715b.m78898a(), i);
        } catch (Exception e) {
            C23217h.m79522a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public int m78896c() {
        return this.f71716c.m78889b(this.f71715b.m78898a());
    }
}
