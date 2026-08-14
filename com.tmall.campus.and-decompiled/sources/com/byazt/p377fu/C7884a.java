package com.byazt.p377fu;

import android.content.Context;
import com.byazt.kur.C8707vf;
import com.byazt.kur.InterfaceC8705dt;
import com.byazt.kur.InterfaceC8706t;
import com.byazt.p468js.C8567dt;
import com.byazt.p568on.C9321a;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.fu.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 493, 63})
public class C7884a {

    /* JADX INFO: renamed from: a */
    public static InterfaceC8705dt f33765a;

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8706t f33766vf;

    /* JADX INFO: renamed from: vf */
    public static void m34859vf() {
        if (f33765a == null) {
            f33765a = new InterfaceC8705dt() { // from class: com.byazt.fu.a.1
                @Override // com.byazt.kur.InterfaceC8705dt
                /* JADX INFO: renamed from: vf */
                public int mo34860vf(Context context, float f) {
                    return C11112ab.m54256t(context, f);
                }
            };
        }
        if (f33766vf == null) {
            f33766vf = new InterfaceC8706t() { // from class: com.byazt.fu.a.2
                @Override // com.byazt.kur.InterfaceC8706t
                /* JADX INFO: renamed from: vf */
                public void mo34862vf(C9321a c9321a, C9907w c9907w) {
                    C8567dt.m39504vf(c9321a, c9907w);
                }

                @Override // com.byazt.kur.InterfaceC8706t
                /* JADX INFO: renamed from: vf */
                public void mo34861vf(Context context, C9321a c9321a, String str) {
                    C8567dt.m39509vf(c9321a.m44039dt(), c9321a.m44041i(), c9321a.m44048y(), str);
                }
            };
        }
        C8707vf.m40354vf(f33766vf, f33765a);
    }
}
