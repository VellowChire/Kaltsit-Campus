package com.byazt.gfo;

import com.byazt.p575oy.C9407ot;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.gfo.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 961, 16})
public class C7967vf {

    /* JADX INFO: renamed from: a */
    public final List<String> f34343a = new ArrayList();

    /* JADX INFO: renamed from: vf */
    public final String f34344vf;

    public C7967vf(String str) {
        this.f34344vf = str;
    }

    /* JADX INFO: renamed from: vf */
    public static void m35519vf(String str, String str2) {
        C7967vf c7967vf = (C7967vf) C9407ot.m44698vf(str, C7967vf.class);
        if (c7967vf == null) {
            C7967vf c7967vf2 = new C7967vf(str);
            c7967vf2.m35520vf(str2);
            C9407ot.m44700vf(str, c7967vf2, C7967vf.class);
            return;
        }
        c7967vf.m35520vf(str2);
    }

    /* JADX INFO: renamed from: vf */
    public void m35520vf(String str) {
        this.f34343a.add(str);
    }
}
