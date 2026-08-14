package com.ubix.ssp.p1504ad.p1509e.p1520r;

import android.content.Context;
import com.anythink.china.p097a.C4422c;
import com.ubix.ssp.p1504ad.core.monitor.data.p1507c.C23147b;
import com.ubix.ssp.p1504ad.p1509e.p1520r.p1524t.C23232b;
import com.ubix.ssp.p1504ad.p1509e.p1520r.p1524t.C23233c;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.b */
/* JADX INFO: loaded from: classes7.dex */
abstract class AbstractC23211b implements InterfaceC23216g {

    /* JADX INFO: renamed from: c */
    protected static C23218i f72408c;

    /* JADX INFO: renamed from: e */
    protected Context f72410e;

    /* JADX INFO: renamed from: f */
    protected C23212c f72411f;

    /* JADX INFO: renamed from: g */
    protected String f72412g;

    /* JADX INFO: renamed from: h */
    protected boolean f72413h;

    /* JADX INFO: renamed from: i */
    protected C23233c f72414i;

    /* JADX INFO: renamed from: j */
    protected boolean f72415j;

    /* JADX INFO: renamed from: k */
    protected boolean f72416k;

    /* JADX INFO: renamed from: l */
    protected boolean f72417l;

    /* JADX INFO: renamed from: m */
    protected boolean f72418m;

    /* JADX INFO: renamed from: n */
    protected C23221l f72419n;

    /* JADX INFO: renamed from: o */
    protected RunnableC23222m f72420o;

    /* JADX INFO: renamed from: a */
    protected static final Map<Context, C23223n> f72406a = new HashMap();

    /* JADX INFO: renamed from: b */
    static boolean f72407b = false;

    /* JADX INFO: renamed from: d */
    protected static boolean f72409d = false;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.b$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C23232b.m79611a(AbstractC23211b.this.f72410e);
        }
    }

    public AbstractC23211b() {
        this.f72415j = true;
        this.f72416k = false;
        this.f72417l = false;
        this.f72418m = false;
        this.f72410e = null;
        this.f72411f = null;
    }

    public AbstractC23211b(Context context, C23218i c23218i) {
        this.f72415j = true;
        this.f72416k = false;
        this.f72417l = false;
        this.f72418m = false;
        this.f72410e = context;
        try {
            String packageName = context.getPackageName();
            f72408c = c23218i.clone();
            this.f72419n = C23221l.m79562a();
            this.f72420o = new RunnableC23222m();
            new Thread(this.f72420o, "Ubix.TaskQueueThread").start();
            C23225p.m79581b();
            m79469a(f72408c.f72397a, packageName);
            this.f72414i = new C23233c(this.f72410e, this.f72418m);
            this.f72411f = C23212c.m79472a(this.f72410e, (C23223n) this);
            m79470d();
            C23217h.m79526a();
        } catch (Throwable th) {
            C23217h.m79523a("-----.AbsUbixDataAPI", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m79464b(EnumC23213d enumC23213d, String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(str, jSONObject);
        this.f72411f.m79486a(enumC23213d.m79490a(), jSONObject2);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m79465b() {
        C23218i c23218i = f72408c;
        if (c23218i != null) {
            return c23218i.f72405i;
        }
        C23217h.m79527b("-----.AbsUbixDataAPI", "SAConfigOptions is null");
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m79466c() {
        return m79465b();
    }

    /* JADX INFO: renamed from: a */
    public void m79467a() {
        if (f72408c.f72398b) {
            C23225p.m79580a();
        }
        C23218i c23218i = f72408c;
        if (c23218i.f72455j) {
            mo79520a(c23218i.f72403g);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79468a(EnumC23213d enumC23213d, String str, JSONObject jSONObject) {
        try {
            m79464b(enumC23213d, str, jSONObject);
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79469a(String str, String str2) {
        if (f72408c == null) {
            this.f72413h = false;
            f72408c = new C23218i(str);
        } else {
            this.f72413h = true;
        }
        C23147b.m78890a(this.f72410e, str2);
        this.f72419n.m79564a(f72408c.f72402f);
        C23218i c23218i = f72408c;
        if (c23218i.f72455j) {
            mo79520a(c23218i.f72403g);
        }
        C23217h.m79525a(f72408c.f72405i);
        mo79519a(str);
        if (f72408c.f72398b) {
            C23225p.m79580a();
        }
        C23218i c23218i2 = f72408c;
        if (c23218i2.f72401e == 0) {
            c23218i2.m79532a(C4422c.f10210z);
        }
        if (f72408c.f72405i) {
            this.f72415j = false;
            f72409d = true;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m79470d() {
        this.f72419n.m79563a(new a());
    }
}
