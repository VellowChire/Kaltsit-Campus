package com.byazt.p609ql;

import android.os.Build;
import androidx.annotation.NonNull;
import com.byazt.p495l.C8763vf;
import com.byazt.p498ld.C8782a;
import com.byazt.p526mq.C8962vf;
import com.byazt.p533my.C9031ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p707uv.InterfaceC10272vf;
import com.byazt.p712v.C10300vf;

/* JADX INFO: renamed from: com.byazt.ql.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 791, 15})
public class C9614t {
    /* JADX INFO: renamed from: vf */
    public static void m46055vf(final C8782a c8782a, @NonNull final InterfaceC10272vf interfaceC10272vf) {
        boolean zM50375a = C10300vf.m50370vf().m50375a();
        if (!zM50375a && Build.VERSION.SDK_INT >= 29) {
            C9031ju.m42401t();
        }
        boolean zM50375a2 = C10300vf.m50370vf().m50375a();
        if (!zM50375a && zM50375a2 && c8782a != null) {
            c8782a.m40827l(true);
        }
        interfaceC10272vf.mo50271vf();
        C8763vf.m40734a("AppInstallOptimiseHelper", "AppInstallOptimiseHelper-->isAppForegroundSecond:::".concat(String.valueOf(zM50375a2)));
        if (zM50375a2) {
            return;
        }
        C10300vf.m50370vf().m50379vf(new C10300vf.vf() { // from class: com.byazt.ql.t.1
            @Override // com.byazt.p712v.C10300vf.vf
            /* JADX INFO: renamed from: t */
            public void mo32769t() {
            }

            @Override // com.byazt.p712v.C10300vf.vf
            /* JADX INFO: renamed from: a */
            public void mo32766a() {
                C8763vf.m40734a("AppInstallOptimiseHelper", "AppInstallOptimiseHelper-->onAppForeground");
                C10300vf.m50370vf().m50374a(this);
                if (C9031ju.m42393a(c8782a)) {
                    return;
                }
                c8782a.m40821ju(true);
                C8962vf.m41961vf().m41979vf("install_delay_invoke", c8782a);
                interfaceC10272vf.mo50271vf();
            }
        });
    }
}
