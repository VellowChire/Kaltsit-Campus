package com.anythink.core.common.p186s.p189b;

import com.anythink.core.common.p186s.C5124c;
import com.anythink.core.common.p186s.InterfaceC5100a;
import com.anythink.core.common.p186s.p187a.C5111h;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5104c;
import com.anythink.core.common.p202v.p204b.C5185d;

/* JADX INFO: renamed from: com.anythink.core.common.s.b.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5121d {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f17179a = false;

    /* JADX INFO: renamed from: com.anythink.core.common.s.b.d$a */
    public static class a implements InterfaceC5104c {
        @Override // com.anythink.core.common.p186s.p187a.p188a.InterfaceC5104c
        /* JADX INFO: renamed from: a */
        public final void mo13697a(String str, Exception exc) {
        }

        @Override // com.anythink.core.common.p186s.p187a.p188a.InterfaceC5104c
        /* JADX INFO: renamed from: a */
        public final void mo13698a(String str, String str2) {
        }

        @Override // com.anythink.core.common.p186s.p187a.p188a.InterfaceC5104c
        /* JADX INFO: renamed from: b */
        public final void mo13699b(String str, Exception exc) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m13839a() {
        if (f17179a) {
            return;
        }
        f17179a = true;
        C5111h.m13766a(C5185d.m14395a().m14408b());
        C5111h.m13765a(new a());
    }

    /* JADX INFO: renamed from: b */
    public static C5123f m13840b(C5124c c5124c) {
        if (c5124c != null) {
            return new C5123f(c5124c);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC5100a m13841c(C5124c c5124c) {
        if (c5124c != null) {
            return new C5122e(c5124c);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C5120c m13838a(C5124c c5124c) {
        if (c5124c == null) {
            return null;
        }
        if (!f17179a) {
            f17179a = true;
            C5111h.m13766a(C5185d.m14395a().m14408b());
            C5111h.m13765a(new a());
        }
        return new C5120c(c5124c);
    }
}
