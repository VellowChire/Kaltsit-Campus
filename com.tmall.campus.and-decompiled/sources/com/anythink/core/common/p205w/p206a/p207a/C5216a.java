package com.anythink.core.common.p205w.p206a.p207a;

import com.anythink.core.common.p121h.C4610ai;
import com.anythink.core.common.p121h.C4611aj;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p205w.p206a.C5215a;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5223c;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.w.a.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5216a implements InterfaceC5223c {

    /* JADX INFO: renamed from: a */
    private static final String f17887a = "a";

    /* JADX INFO: renamed from: b */
    private C4610ai f17888b;

    @Override // com.anythink.core.common.p205w.p206a.p208b.InterfaceC5223c
    /* JADX INFO: renamed from: a */
    public final void mo14782a(C4610ai c4610ai) {
        this.f17888b = c4610ai;
    }

    @Override // com.anythink.core.common.p205w.p206a.p208b.InterfaceC5223c
    /* JADX INFO: renamed from: a */
    public final C4610ai mo14780a() {
        return this.f17888b;
    }

    @Override // com.anythink.core.common.p205w.p206a.p208b.InterfaceC5223c
    /* JADX INFO: renamed from: a */
    public final C4611aj mo14781a(C4652bx c4652bx) {
        C4610ai c4610ai = this.f17888b;
        if (c4610ai == null || c4652bx == null) {
            return null;
        }
        List<C4611aj> listM8984d = c4610ai.m8984d();
        List<C4611aj> listM8986f = this.f17888b.m8986f();
        C4611aj c4611ajM14779a = m14779a(c4652bx.m9576G(), listM8984d);
        return (c4611ajM14779a == null && this.f17888b.m8982b()) ? m14779a(c4652bx.m9576G(), listM8986f) : c4611ajM14779a;
    }

    @Override // com.anythink.core.common.p205w.p206a.p208b.InterfaceC5222b
    /* JADX INFO: renamed from: b */
    public final void mo14783b() {
        this.f17888b = null;
    }

    /* JADX INFO: renamed from: a */
    private static C4611aj m14779a(String str, List<C4611aj> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<C4611aj> it = list.iterator();
            while (it.hasNext()) {
                C4611aj next = it.next();
                if (str.equals(next.m8992c())) {
                    if (next.m8993d() != C5215a.a.f17883b || System.currentTimeMillis() <= next.m8989a()) {
                        return next;
                    }
                    return null;
                }
            }
        }
        return null;
    }
}
