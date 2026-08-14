package com.byazt.hsd;

import android.content.Context;
import android.view.View;
import com.byazt.lra.C8857vf;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7088k;
import com.byazt.p278bf.C7178y;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9407ot;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p759wz.AbstractC10633vf;
import com.byazt.p817zn.C11136po;
import com.byazt.sto.C10012vf;

/* JADX INFO: renamed from: com.byazt.hsd.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 867, 16})
public class C8158vf {
    /* JADX INFO: renamed from: vf */
    public static void m36939vf(View view, C7088k c7088k, Context context) {
        if (c7088k == null) {
            return;
        }
        if (context == null) {
            context = C9390c.getContext();
        }
        String strM54473a = C11136po.m54473a(c7088k);
        C10012vf c10012vf = new C10012vf(context, c7088k, strM54473a, C11136po.m54487dt(strM54473a));
        InterfaceC8941t interfaceC8941tM36938vf = m36938vf(c7088k, context, strM54473a);
        if (interfaceC8941tM36938vf != null) {
            ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48087vf(interfaceC8941tM36938vf);
        }
        ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48088vf((C9957vf.vf) C9407ot.m44697t(c7088k.m28480vp(), C9957vf.vf.class));
        c10012vf.mo30494vf(view, new C7076fo());
    }

    /* JADX INFO: renamed from: vf */
    private static InterfaceC8941t m36938vf(C7088k c7088k, Context context, String str) {
        if (c7088k == null) {
            return null;
        }
        InterfaceC8941t interfaceC8941t = (InterfaceC8941t) C9407ot.m44697t(c7088k.m28480vp(), InterfaceC8941t.class);
        if (interfaceC8941t != null) {
            c7088k.m28480vp();
        }
        if (interfaceC8941t != null) {
            return interfaceC8941t;
        }
        InterfaceC8941t interfaceC8941tM36937a = m36937a(c7088k, context, str);
        C9407ot.m44696a(c7088k.m28480vp(), interfaceC8941tM36937a, InterfaceC8941t.class);
        c7088k.m28480vp();
        return interfaceC8941tM36937a;
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC8941t m36937a(C7088k c7088k, Context context, String str) {
        if (c7088k.mo28209g() != 4) {
            return null;
        }
        AbstractC10633vf abstractC10633vfM29416vf = C7178y.m29416vf(context, c7088k, str);
        final String strMo28171dt = c7088k.mo28171dt();
        abstractC10633vfM29416vf.mo41819vf(new InterfaceC8942vf() { // from class: com.byazt.hsd.vf.1
            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29633vf() {
                C8857vf.m41245vf(strMo28171dt);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29634vf(long j, long j2, String str2, String str3) {
                C8857vf.m41246vf(strMo28171dt, j, j2);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: a */
            public void mo29631a(long j, long j2, String str2, String str3) {
                C8857vf.m41242a(strMo28171dt, j, j2);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: t */
            public void mo29632t(long j, long j2, String str2, String str3) {
                C8857vf.m41244t(strMo28171dt, j, j2);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29635vf(long j, String str2, String str3) {
                C8857vf.m41241a(strMo28171dt);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29636vf(String str2, String str3) {
                C8857vf.m41243t(strMo28171dt);
            }
        });
        abstractC10633vfM29416vf.mo41813vf();
        return abstractC10633vfM29416vf;
    }
}
