package com.byazt.p278bf;

import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rzt.C9871vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.bf.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 583, 80})
public class C7177w implements InterfaceC7171dt {

    /* JADX INFO: renamed from: a */
    public C7175t f29974a;

    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7171dt> f29975vf = new ArrayList();

    public C7177w() {
        C7175t c7175t = new C7175t(C9390c.m44357a().m52261fk());
        this.f29974a = c7175t;
        this.f29975vf.add(new C7173i(c7175t));
        this.f29975vf.add(new C7174mj(this.f29974a));
    }

    @Override // com.byazt.p278bf.InterfaceC7171dt
    /* JADX INFO: renamed from: vf */
    public boolean mo29365vf(C9871vf c9871vf) {
        Iterator<InterfaceC7171dt> it = this.f29975vf.iterator();
        while (it.hasNext()) {
            if (it.next().mo29365vf(c9871vf)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.p278bf.InterfaceC7171dt
    /* JADX INFO: renamed from: a */
    public boolean mo29364a(C9871vf c9871vf) {
        Iterator<InterfaceC7171dt> it = this.f29975vf.iterator();
        while (it.hasNext()) {
            if (it.next().mo29364a(c9871vf)) {
                return true;
            }
        }
        return false;
    }
}
