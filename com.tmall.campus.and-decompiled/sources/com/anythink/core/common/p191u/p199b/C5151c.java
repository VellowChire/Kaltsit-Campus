package com.anythink.core.common.p191u.p199b;

import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5159e;

/* JADX INFO: renamed from: com.anythink.core.common.u.b.c */
/* JADX INFO: loaded from: classes2.dex */
class C5151c implements InterfaceC5149a {

    /* JADX INFO: renamed from: a */
    private static final String f17355a = "c";

    @Override // com.anythink.core.common.p191u.p199b.InterfaceC5149a
    /* JADX INFO: renamed from: a */
    public final void mo14004a(String str) {
    }

    @Override // com.anythink.core.common.p191u.p199b.InterfaceC5149a
    /* JADX INFO: renamed from: b */
    public final void mo14005b(C5153e c5153e) {
    }

    @Override // com.anythink.core.common.p191u.p199b.InterfaceC5149a
    /* JADX INFO: renamed from: a */
    public final void mo14003a(C5153e c5153e) {
        c5153e.f17362d = System.currentTimeMillis();
    }

    @Override // com.anythink.core.common.p191u.p199b.InterfaceC5149a
    /* JADX INFO: renamed from: c */
    public final void mo14006c(C5153e c5153e) {
        c5153e.f17365g = true;
    }

    @Override // com.anythink.core.common.p191u.p199b.InterfaceC5149a
    /* JADX INFO: renamed from: d */
    public final void mo14007d(C5153e c5153e) {
        c5153e.f17366h = true;
    }

    @Override // com.anythink.core.common.p191u.p199b.InterfaceC5149a
    /* JADX INFO: renamed from: e */
    public final boolean mo14008e(C5153e c5153e) {
        if (!c5153e.f17366h || c5153e.f17365g) {
            return false;
        }
        C4672n c4672n = c5153e.f17360b;
        try {
            if (!c5153e.f17367i) {
                c4672n.m10214ai();
                C5159e.m14054a(C4569s.m8182b().m8317g());
                C5159e.m14055a(6, c4672n);
                c5153e.f17367i = true;
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    private static void m14014f(C5153e c5153e) {
        C4672n c4672n = c5153e.f17360b;
        try {
            if (c5153e.f17367i) {
                return;
            }
            c4672n.m10214ai();
            C5159e.m14054a(C4569s.m8182b().m8317g());
            C5159e.m14055a(6, c4672n);
            c5153e.f17367i = true;
        } catch (Throwable unused) {
        }
    }
}
