package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.app.Application;
import android.content.Context;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23275g;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.m */
/* JADX INFO: loaded from: classes7.dex */
public final class C23288m {

    /* JADX INFO: renamed from: a */
    private static InterfaceC23272d f72717a;

    private C23288m() {
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC23272d m79877a(Context context) {
        if (context != null && !(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        InterfaceC23272d interfaceC23272d = f72717a;
        if (interfaceC23272d != null) {
            return interfaceC23272d;
        }
        InterfaceC23272d interfaceC23272dM79878b = m79878b(context);
        f72717a = interfaceC23272dM79878b;
        if (interfaceC23272dM79878b == null || !interfaceC23272dM79878b.mo79849a()) {
            InterfaceC23272d interfaceC23272dM79879c = m79879c(context);
            f72717a = interfaceC23272dM79879c;
            return interfaceC23272dM79879c;
        }
        C23274f.m79850a("Manufacturer interface has been found: " + f72717a.getClass().getName());
        return f72717a;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC23272d m79878b(Context context) {
        if (C23275g.m79860h() || C23275g.m79863k()) {
            return new C23284i(context);
        }
        if (C23275g.m79861i()) {
            return new C23285j(context);
        }
        if (C23275g.m79864l()) {
            return new C23287l(context);
        }
        if (C23275g.m79869q() || C23275g.m79862j() || C23275g.m79854b()) {
            return new C23293r(context);
        }
        if (C23275g.m79867o()) {
            return new C23291p(context);
        }
        if (C23275g.m79868p()) {
            return new C23292q(context);
        }
        if (C23275g.m79852a()) {
            return new C23276a(context);
        }
        if (C23275g.m79858f()) {
            C23282g c23282g = new C23282g(context);
            return c23282g.mo79849a() ? c23282g : new C23283h(context);
        }
        if (C23275g.m79859g() || C23275g.m79856d()) {
            return new C23283h(context);
        }
        if (C23275g.m79866n() || C23275g.m79865m()) {
            return new C23290o(context);
        }
        if (C23275g.m79853a(context)) {
            return new C23277b(context);
        }
        if (C23275g.m79855c()) {
            return new C23278c(context);
        }
        if (C23275g.m79857e()) {
            return new C23280e(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC23272d m79879c(Context context) {
        StringBuilder sb;
        Class cls;
        InterfaceC23272d c23286k = new C23286k(context);
        if (c23286k.mo79849a()) {
            sb = new StringBuilder();
            sb.append("Mobile Security Alliance has been found: ");
            cls = C23286k.class;
        } else {
            c23286k = new C23281f(context);
            if (!c23286k.mo79849a()) {
                C23279d c23279d = new C23279d();
                C23274f.m79850a("OAID/AAID was not supported: " + C23279d.class.getName());
                return c23279d;
            }
            sb = new StringBuilder();
            sb.append("Google Play Service has been found: ");
            cls = C23281f.class;
        }
        sb.append(cls.getName());
        C23274f.m79850a(sb.toString());
        return c23286k;
    }
}
