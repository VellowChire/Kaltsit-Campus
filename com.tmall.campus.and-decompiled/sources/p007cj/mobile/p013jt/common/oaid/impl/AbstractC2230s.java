package p007cj.mobile.p013jt.common.oaid.impl;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import p007cj.mobile.p013jt.common.oaid.AbstractC2189d;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2187b;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2230s {

    /* JADX INFO: renamed from: a */
    public static InterfaceC2187b f3145a;

    /* JADX INFO: renamed from: a */
    public static InterfaceC2187b m1397a(Context context) {
        InterfaceC2187b c2225n;
        if (context != null && !(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        InterfaceC2187b interfaceC2187b = f3145a;
        if (interfaceC2187b != null) {
            return interfaceC2187b;
        }
        if (AbstractC2189d.m1374d() || AbstractC2189d.m1376f()) {
            c2225n = new C2225n(context);
        } else if (AbstractC2189d.m1375e()) {
            c2225n = new C2226o(context);
        } else if (AbstractC2189d.m1377g()) {
            c2225n = new C2229r(context);
        } else if (AbstractC2189d.m1382l() || (!TextUtils.isEmpty(AbstractC2189d.m1370a("ro.miui.ui.version.name", ""))) || AbstractC2189d.m1372b()) {
            c2225n = new C2212a0(context);
        } else if (AbstractC2189d.m1380j()) {
            c2225n = new C2236y(context);
        } else if (AbstractC2189d.m1381k()) {
            c2225n = new C2237z(context);
        } else if (AbstractC2189d.m1371a()) {
            c2225n = new C2213b(context);
        } else if (AbstractC2189d.m1373c() || (!TextUtils.isEmpty(AbstractC2189d.m1370a(C3657a.f4932a, "")))) {
            c2225n = new C2223l(context);
        } else if (AbstractC2189d.m1379i() || AbstractC2189d.m1378h()) {
            c2225n = new C2234w(context);
        } else {
            try {
                context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0);
                c2225n = new C2215d(context);
            } catch (Exception unused) {
                c2225n = AbstractC2189d.m1370a("ro.odm.manufacturer", "").equalsIgnoreCase("PRIZE") ? new C2216e(context) : TextUtils.isEmpty(AbstractC2189d.m1370a("ro.build.freeme.label", "")) ^ true ? new C2219h(context) : null;
            }
        }
        f3145a = c2225n;
        if (c2225n != null && c2225n.mo1369a()) {
            f3145a.getClass();
            return f3145a;
        }
        InterfaceC2187b c2228q = new C2228q(context);
        if (!c2228q.mo1369a()) {
            c2228q = new C2221j(context);
            if (!c2228q.mo1369a()) {
                c2228q = new C2217f();
            }
        }
        f3145a = c2228q;
        return c2228q;
    }
}
