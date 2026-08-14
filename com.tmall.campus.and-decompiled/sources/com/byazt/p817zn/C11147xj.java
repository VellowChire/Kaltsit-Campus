package com.byazt.p817zn;

import com.byazt.p271az.C7088k;
import com.byazt.p485km.C8660vf;
import com.byazt.p505ln.AbstractC8833ww;
import com.byazt.p505ln.C8825pw;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.byazt.zn.xj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 1282})
public class C11147xj {

    /* JADX INFO: renamed from: vf */
    public static final Set<Integer> f51140vf = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: a */
    public static final AbstractC8833ww f51139a = new AbstractC8833ww() { // from class: com.byazt.zn.xj.1
        @Override // com.byazt.p505ln.AbstractC8833ww
        /* JADX INFO: renamed from: vf */
        public boolean mo41177vf(int i) {
            if (C9390c.m44357a().m52318ll()) {
                return C11147xj.f51140vf.contains(Integer.valueOf(i));
            }
            return true;
        }
    };

    /* JADX INFO: renamed from: vf */
    public static C8660vf m54690vf(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        C8660vf c8660vf = new C8660vf();
        c8660vf.m40078vf(c7088k.m28315n());
        c8660vf.m40079vf(c7088k.mo28488w_());
        c8660vf.m40076a(c7088k.mo28171dt());
        return c8660vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54691vf() {
        if (C9390c.m44357a().m52318ll()) {
            C8825pw.m41087vf(f51139a);
        } else {
            f51140vf.clear();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54692vf(int i) {
        if (C9390c.m44357a().m52318ll()) {
            f51140vf.add(Integer.valueOf(i));
        }
        f51139a.m41174t(i);
    }

    /* JADX INFO: renamed from: a */
    public static void m54689a(int i) {
        f51140vf.remove(Integer.valueOf(i));
        f51139a.m41173a(i);
    }
}
