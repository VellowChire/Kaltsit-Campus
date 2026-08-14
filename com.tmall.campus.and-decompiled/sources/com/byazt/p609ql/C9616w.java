package com.byazt.p609ql;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.p432ie.C8273i;
import com.byazt.p498ld.C8782a;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p533my.C9030i;
import com.byazt.p533my.C9031ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p712v.C10300vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ql.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 791, 80})
public class C9616w {

    /* JADX INFO: renamed from: vf */
    public static Handler f43204vf = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: vf */
    public static void m46077vf(final C8782a c8782a, @NonNull final InterfaceC9617y interfaceC9617y) {
        boolean zM50375a = C10300vf.m50370vf().m50375a();
        if (!zM50375a && Build.VERSION.SDK_INT >= 29) {
            C9031ju.m42401t();
        }
        boolean zM50375a2 = C10300vf.m50370vf().m50375a();
        boolean z = !zM50375a && zM50375a2;
        if (c8782a != null) {
            c8782a.m40827l(z);
        }
        interfaceC9617y.mo46046vf(z);
        if (c8782a == null) {
            return;
        }
        m46068a(c8782a, m46071fo(c8782a));
        if (zM50375a2) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C10300vf.m50370vf().m50379vf(new C10300vf.vf() { // from class: com.byazt.ql.w.1
            @Override // com.byazt.p712v.C10300vf.vf
            /* JADX INFO: renamed from: t */
            public void mo32769t() {
            }

            @Override // com.byazt.p712v.C10300vf.vf
            /* JADX INFO: renamed from: a */
            public void mo32766a() {
                C10300vf.m50370vf().m50374a(this);
                C8273i.m37763vf().m37771vf(new Runnable() { // from class: com.byazt.ql.w.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        boolean zM42402t = C9031ju.m42402t(c8782a.mo40682i());
                        long jM46073i = C9616w.m46073i(c8782a);
                        if (!zM42402t || jM46073i >= System.currentTimeMillis() - jCurrentTimeMillis) {
                            long jM46080y = C9616w.m46080y(c8782a);
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            if (jCurrentTimeMillis2 - jCurrentTimeMillis > jM46080y) {
                                C8962vf.m41961vf().m41979vf("deeplink_delay_timeout", c8782a);
                                return;
                            }
                            c8782a.m40827l(true);
                            C8962vf.m41961vf().m41979vf("deeplink_delay_invoke", c8782a);
                            interfaceC9617y.mo46046vf(true);
                            C8782a c8782a2 = c8782a;
                            C9616w.m46068a(c8782a2, C9616w.m46071fo(c8782a2));
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m46068a(@NonNull final C8782a c8782a, final int i) {
        if (i <= 0) {
            return;
        }
        C8273i.m37763vf().m37772vf(new Runnable() { // from class: com.byazt.ql.w.2
            @Override // java.lang.Runnable
            public void run() {
                int i2 = 1;
                if (C9031ju.m42402t(c8782a.mo40682i())) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (!c8782a.m40791dd()) {
                            i2 = 2;
                        }
                        jSONObject.putOpt("deeplink_source", Integer.valueOf(i2));
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                    C8962vf.m41961vf().m41983vf("deeplink_success_2", jSONObject, c8782a);
                    return;
                }
                C9616w.m46068a(c8782a, i - 1);
            }
        }, m46072g(c8782a) * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static long m46080y(C8782a c8782a) {
        return C9030i.m42383vf((InterfaceC8783vf) c8782a).m37117vf("app_link_check_timeout", 300000L);
    }

    /* JADX INFO: renamed from: g */
    private static int m46072g(C8782a c8782a) {
        return C9030i.m42383vf((InterfaceC8783vf) c8782a).m37116vf("app_link_check_delay", 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fo */
    public static int m46071fo(C8782a c8782a) {
        return C9030i.m42383vf((InterfaceC8783vf) c8782a).m37116vf("app_link_check_count", 10);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46078vf(C8782a c8782a) {
        return C9030i.m42383vf((InterfaceC8783vf) c8782a).m37110a("app_link_opt_switch") == 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m46069a(C8782a c8782a) {
        return C9030i.m42383vf((InterfaceC8783vf) c8782a).m37110a("app_link_opt_install_switch") == 1;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m46075t(C8782a c8782a) {
        return C9030i.m42383vf((InterfaceC8783vf) c8782a).m37110a("app_link_opt_invoke_switch") == 1;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m46070dt(C8782a c8782a) {
        return C9030i.m42383vf((InterfaceC8783vf) c8782a).m37110a("app_link_opt_dialog_switch") == 1;
    }

    /* JADX INFO: renamed from: i */
    public static long m46073i(C8782a c8782a) {
        return c8782a == null ? C3774b.f5560a : C9030i.m42383vf((InterfaceC8783vf) c8782a).m37116vf("app_link_opt_back_time_limit", 3) * 1000;
    }
}
