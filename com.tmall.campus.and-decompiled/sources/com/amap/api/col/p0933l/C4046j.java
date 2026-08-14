package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.autonavi.aps.amapapi.security.C5617a;
import com.autonavi.aps.amapapi.storage.C5619b;
import com.autonavi.aps.amapapi.storage.C5620c;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5635i;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.j */
/* JADX INFO: compiled from: LastLocationManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4046j {

    /* JADX INFO: renamed from: b */
    public static C5619b f7481b;

    /* JADX INFO: renamed from: e */
    public static C3997he f7482e;

    /* JADX INFO: renamed from: g */
    public static long f7483g;

    /* JADX INFO: renamed from: a */
    public String f7484a = null;

    /* JADX INFO: renamed from: c */
    public C5619b f7485c = null;

    /* JADX INFO: renamed from: d */
    public C5619b f7486d = null;

    /* JADX INFO: renamed from: f */
    public long f7487f = 0;

    /* JADX INFO: renamed from: h */
    public boolean f7488h = false;

    /* JADX INFO: renamed from: i */
    public Context f7489i;

    public C4046j(Context context) {
        this.f7489i = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final void m5142a() {
        if (this.f7488h) {
            return;
        }
        try {
            if (this.f7484a == null) {
                this.f7484a = C5617a.m17506a("MD5", C3948fj.m4409g());
            }
            if (f7482e == null) {
                f7482e = new C3997he(this.f7489i, C3997he.m4864a((Class<? extends InterfaceC3996hd>) C5620c.class));
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "LastLocationManager", "<init>:DBOperation");
        }
        this.f7488h = true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5143a(AMapLocation aMapLocation, String str) {
        if (this.f7489i != null && aMapLocation != null && C5635i.m17751a(aMapLocation) && aMapLocation.getLocationType() != 2 && !aMapLocation.isMock() && !aMapLocation.isFixLastLocation()) {
            C5619b c5619b = new C5619b();
            c5619b.m17543a(aMapLocation);
            if (aMapLocation.getLocationType() == 1) {
                c5619b.m17544a((String) null);
            } else {
                c5619b.m17544a(str);
            }
            try {
                f7481b = c5619b;
                f7483g = C5635i.m17762b();
                this.f7485c = c5619b;
                C5619b c5619b2 = this.f7486d;
                if (c5619b2 != null && C5635i.m17737a(c5619b2.m17541a(), c5619b.m17541a()) <= 500.0f) {
                    return false;
                }
                if (C5635i.m17762b() - this.f7487f > 30000) {
                    return true;
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "LastLocationManager", "setLastFix");
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final AMapLocation m5144b() {
        m5147e();
        C5619b c5619b = f7481b;
        if (c5619b != null && C5635i.m17751a(c5619b.m17541a())) {
            return f7481b.m17541a();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final AMapLocation m5141a(AMapLocation aMapLocation, String str, long j) {
        C5619b c5619b;
        boolean zM17754a;
        if (aMapLocation == null || aMapLocation.getErrorCode() == 0 || aMapLocation.getLocationType() == 1 || aMapLocation.getErrorCode() == 7) {
            return aMapLocation;
        }
        try {
            m5147e();
            c5619b = f7481b;
        } catch (Throwable th) {
            th = th;
        }
        if (c5619b != null && c5619b.m17541a() != null) {
            if (TextUtils.isEmpty(str)) {
                long jM17762b = C5635i.m17762b() - f7481b.m17548d();
                zM17754a = jM17762b >= 0 && jM17762b <= j;
                aMapLocation.setTrustedLevel(3);
            } else {
                zM17754a = C5635i.m17754a(f7481b.m17545b(), str);
                aMapLocation.setTrustedLevel(2);
            }
            if (!zM17754a) {
                return aMapLocation;
            }
            AMapLocation aMapLocationM17541a = f7481b.m17541a();
            try {
                aMapLocationM17541a.setLocationType(9);
                aMapLocationM17541a.setFixLastLocation(true);
                aMapLocationM17541a.setLocationDetail(aMapLocation.getLocationDetail());
                return aMapLocationM17541a;
            } catch (Throwable th2) {
                th = th2;
                aMapLocation = aMapLocationM17541a;
            }
            C5628b.m17647a(th, "LastLocationManager", "fixLastLocation");
            return aMapLocation;
        }
        return aMapLocation;
    }

    /* JADX INFO: renamed from: c */
    public final void m5145c() {
        try {
            m5146d();
            this.f7487f = 0L;
            this.f7488h = false;
            this.f7485c = null;
            this.f7486d = null;
        } catch (Throwable th) {
            C5628b.m17647a(th, "LastLocationManager", "destroy");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5146d() {
        C5619b c5619b;
        String strM4446b;
        try {
            m5142a();
            C5619b c5619b2 = this.f7485c;
            if (c5619b2 != null && C5635i.m17751a(c5619b2.m17541a()) && f7482e != null && (c5619b = this.f7485c) != this.f7486d && c5619b.m17548d() == 0) {
                String str = this.f7485c.m17541a().toStr();
                String strM17545b = this.f7485c.m17545b();
                this.f7486d = this.f7485c;
                if (TextUtils.isEmpty(str)) {
                    strM4446b = null;
                } else {
                    String strM4446b2 = C3949fk.m4446b(C5617a.m17509a(str.getBytes("UTF-8"), this.f7484a));
                    strM4446b = TextUtils.isEmpty(strM17545b) ? null : C3949fk.m4446b(C5617a.m17509a(strM17545b.getBytes("UTF-8"), this.f7484a));
                    str = strM4446b2;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                C5619b c5619b3 = new C5619b();
                c5619b3.m17546b(str);
                c5619b3.m17542a(C5635i.m17762b());
                c5619b3.m17544a(strM4446b);
                f7482e.m4873a(c5619b3, "_id=1");
                this.f7487f = C5635i.m17762b();
                C5619b c5619b4 = f7481b;
                if (c5619b4 != null) {
                    c5619b4.m17542a(C5635i.m17762b());
                }
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "LastLocationManager", "saveLastFix");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5147e() {
        if (f7481b == null || C5635i.m17762b() - f7483g > 180000) {
            C5619b c5619bM5148f = m5148f();
            f7483g = C5635i.m17762b();
            if (c5619bM5148f == null || !C5635i.m17751a(c5619bM5148f.m17541a())) {
                return;
            }
            f7481b = c5619bM5148f;
        }
    }

    /* JADX INFO: renamed from: f */
    public final C5619b m5148f() {
        Throwable th;
        C5619b c5619b;
        C3997he c3997he;
        byte[] bArrM17512b;
        byte[] bArrM17512b2;
        String str = null;
        if (this.f7489i == null) {
            return null;
        }
        m5142a();
        try {
            c3997he = f7482e;
        } catch (Throwable th2) {
            th = th2;
            c5619b = null;
        }
        if (c3997he == null) {
            return null;
        }
        List listM4878b = c3997he.m4878b("_id=1", C5619b.class);
        if (listM4878b == null || listM4878b.size() <= 0) {
            c5619b = null;
        } else {
            c5619b = (C5619b) listM4878b.get(0);
            try {
                byte[] bArrM4447b = C3949fk.m4447b(c5619b.m17547c());
                String str2 = (bArrM4447b == null || bArrM4447b.length <= 0 || (bArrM17512b2 = C5617a.m17512b(bArrM4447b, this.f7484a)) == null || bArrM17512b2.length <= 0) ? null : new String(bArrM17512b2, "UTF-8");
                byte[] bArrM4447b2 = C3949fk.m4447b(c5619b.m17545b());
                if (bArrM4447b2 != null && bArrM4447b2.length > 0 && (bArrM17512b = C5617a.m17512b(bArrM4447b2, this.f7484a)) != null && bArrM17512b.length > 0) {
                    str = new String(bArrM17512b, "UTF-8");
                }
                c5619b.m17544a(str);
                str = str2;
            } catch (Throwable th3) {
                th = th3;
                C5628b.m17647a(th, "LastLocationManager", "readLastFix");
            }
        }
        if (!TextUtils.isEmpty(str)) {
            AMapLocation aMapLocation = new AMapLocation("");
            C5628b.m17645a(aMapLocation, new JSONObject(str));
            if (C5635i.m17767b(aMapLocation)) {
                c5619b.m17543a(aMapLocation);
            }
        }
        return c5619b;
        C5628b.m17647a(th, "LastLocationManager", "readLastFix");
        return c5619b;
    }
}
