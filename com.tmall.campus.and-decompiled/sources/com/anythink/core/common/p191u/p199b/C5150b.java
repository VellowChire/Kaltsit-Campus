package com.anythink.core.common.p191u.p199b;

import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5159e;

/* JADX INFO: renamed from: com.anythink.core.common.u.b.b */
/* JADX INFO: loaded from: classes2.dex */
class C5150b implements InterfaceC5149a {

    /* JADX INFO: renamed from: a */
    private static final String f17350a = "b";

    /* JADX INFO: renamed from: b */
    private static final long f17351b = 3000;

    /* JADX INFO: renamed from: c */
    private final C5154f f17352c;

    public C5150b(C5154f c5154f) {
        this.f17352c = c5154f;
    }

    @Override // com.anythink.core.common.p191u.p199b.InterfaceC5149a
    /* JADX INFO: renamed from: a */
    public final void mo14003a(C5153e c5153e) {
        c5153e.f17362d = System.currentTimeMillis();
    }

    @Override // com.anythink.core.common.p191u.p199b.InterfaceC5149a
    /* JADX INFO: renamed from: b */
    public final void mo14005b(C5153e c5153e) {
        c5153e.f17363e = true;
        c5153e.f17364f = System.currentTimeMillis();
        if (m14011c(c5153e.f17361c)) {
            String str = c5153e.f17359a;
            if (this.f17352c.m14021b(str)) {
                return;
            }
            this.f17352c.m14020a(str, new AnonymousClass1(c5153e));
        }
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
        mo14004a(c5153e.f17359a);
        return false;
    }

    @Override // com.anythink.core.common.p191u.p199b.InterfaceC5149a
    /* JADX INFO: renamed from: a */
    public final void mo14004a(String str) {
        this.f17352c.m14019a(str);
    }

    /* JADX INFO: renamed from: f */
    private void m14012f(C5153e c5153e) {
        String str = c5153e.f17359a;
        if (this.f17352c.m14021b(str)) {
            return;
        }
        this.f17352c.m14020a(str, new AnonymousClass1(c5153e));
    }

    /* JADX INFO: renamed from: com.anythink.core.common.u.b.b$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5153e f17353a;

        public AnonymousClass1(C5153e c5153e) {
            this.f17353a = c5153e;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                C5153e c5153e = this.f17353a;
                if (!c5153e.f17365g && c5153e.f17363e && C5150b.m14011c(c5153e.f17361c)) {
                    C5150b.m14009a(C5150b.this, this.f17353a);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m14013g(C5153e c5153e) {
        String str = c5153e.f17359a;
        C4672n c4672n = c5153e.f17360b;
        try {
            if (!c5153e.f17367i) {
                c4672n.m10214ai();
                C5159e.m14054a(C4569s.m8182b().m8317g());
                C5159e.m14055a(6, c4672n);
                c5153e.f17367i = true;
                mo14004a(str);
                return;
            }
            mo14004a(str);
        } catch (Throwable unused) {
            mo14004a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static boolean m14011c(String str) {
        return "2".equals(str) || "0".equals(str);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m14009a(C5150b c5150b, C5153e c5153e) {
        String str = c5153e.f17359a;
        C4672n c4672n = c5153e.f17360b;
        try {
            if (!c5153e.f17367i) {
                c4672n.m10214ai();
                C5159e.m14054a(C4569s.m8182b().m8317g());
                C5159e.m14055a(6, c4672n);
                c5153e.f17367i = true;
                c5150b.mo14004a(str);
                return;
            }
            c5150b.mo14004a(str);
        } catch (Throwable unused) {
            c5150b.mo14004a(str);
        }
    }
}
