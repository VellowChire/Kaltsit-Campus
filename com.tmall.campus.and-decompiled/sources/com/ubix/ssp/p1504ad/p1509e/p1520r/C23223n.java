package com.ubix.ssp.p1504ad.p1509e.p1520r;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.n */
/* JADX INFO: loaded from: classes7.dex */
public class C23223n extends AbstractC23211b {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.n$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f72500a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ JSONObject f72501b;

        public a(String str, JSONObject jSONObject) {
            this.f72500a = str;
            this.f72501b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C23223n.this.m79468a(EnumC23213d.TRACK, this.f72500a, this.f72501b);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.n$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23223n.this.f72411f.m79484a();
            } catch (Exception e) {
                C23217h.m79522a(e);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.n$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23223n.this.f72411f.m79487b();
            } catch (Exception e) {
                C23217h.m79522a(e);
            }
        }
    }

    public C23223n() {
    }

    public C23223n(Context context, C23218i c23218i) {
        super(context, c23218i);
    }

    /* JADX INFO: renamed from: a */
    public static C23223n m79567a(Context context) {
        if (!AbstractC23211b.m79466c() && context != null) {
            Map<Context, C23223n> map = AbstractC23211b.f72406a;
            synchronized (map) {
                try {
                    C23223n c23223n = map.get(context.getApplicationContext());
                    if (c23223n != null) {
                        return c23223n;
                    }
                    C23217h.m79527b("-----.AbsUbixDataAPI", "The static method sharedInstance(context, serverURL, debugMode) should be called before calling sharedInstance()");
                    return new C23224o();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return new C23224o();
    }

    /* JADX INFO: renamed from: a */
    private static C23223n m79568a(Context context, C23218i c23218i) {
        C23223n c23223n;
        if (context == null) {
            return new C23224o();
        }
        Map<Context, C23223n> map = AbstractC23211b.f72406a;
        synchronized (map) {
            try {
                Context applicationContext = context.getApplicationContext();
                c23223n = map.get(applicationContext);
                if (c23223n == null) {
                    c23223n = new C23223n(applicationContext, c23218i);
                    map.put(applicationContext, c23223n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c23223n;
    }

    /* JADX INFO: renamed from: b */
    public static void m79569b(Context context, C23218i c23218i) {
        if (context == null || c23218i == null) {
            throw new NullPointerException("Context、UbixConfigOptions 不可以为 null");
        }
        C23223n c23223nM79568a = m79568a(context, c23218i);
        if (c23223nM79568a.f72413h) {
            return;
        }
        c23223nM79568a.m79467a();
    }

    /* JADX INFO: renamed from: j */
    private static C23223n m79570j() {
        Map<Context, C23223n> map = AbstractC23211b.f72406a;
        synchronized (map) {
            try {
                if (map.size() > 0) {
                    Iterator<C23223n> it = map.values().iterator();
                    if (it.hasNext()) {
                        return it.next();
                    }
                }
                return new C23224o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static C23223n m79571l() {
        return AbstractC23211b.m79466c() ? new C23224o() : m79570j();
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23216g
    /* JADX INFO: renamed from: a */
    public void mo79519a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.f72412g = str;
            } else {
                this.f72412g = str;
                C23217h.m79527b("-----.AbsUbixDataAPI", "Server url is null or empty.");
            }
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo79572a(String str, JSONObject jSONObject) {
        try {
            this.f72419n.m79563a(new a(str, jSONObject));
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23216g
    /* JADX INFO: renamed from: a */
    public void mo79520a(boolean z) {
        C23217h.m79529b(z);
    }

    /* JADX INFO: renamed from: b */
    public void mo79573b(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("md_event", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        mo79572a("SDKEvent", jSONObject);
    }

    /* JADX INFO: renamed from: e */
    public void mo79574e() {
        this.f72419n.m79563a(new b());
    }

    /* JADX INFO: renamed from: f */
    public void m79575f() {
        this.f72419n.m79563a(new c());
    }

    /* JADX INFO: renamed from: g */
    public int mo79576g() {
        return AbstractC23211b.f72408c.f72400d;
    }

    /* JADX INFO: renamed from: h */
    public int mo79577h() {
        return AbstractC23211b.f72408c.f72399c;
    }

    /* JADX INFO: renamed from: i */
    public long mo79578i() {
        return AbstractC23211b.f72408c.f72401e;
    }

    /* JADX INFO: renamed from: k */
    public String mo79579k() {
        return this.f72412g;
    }
}
