package com.anythink.core.common.inner.mixad.p129b;

import com.anythink.core.api.bridge.IATBaseAdAdapter;
import com.anythink.core.common.inner.mixad.p128a.C4707a;
import com.anythink.core.common.inner.mixad.p130c.C4717b;
import com.anythink.core.common.inner.mixad.p133d.C4722a;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4828a;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4830c;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4832e;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4833f;
import com.anythink.core.common.p145l.p151d.C4834a;
import com.anythink.core.common.p145l.p151d.C4835b;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.b.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4709b {
    /* JADX INFO: renamed from: a */
    private static InterfaceC4828a m10931a(IATBaseAdAdapter iATBaseAdAdapter) {
        return m10932a(iATBaseAdAdapter, null);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC4828a m10932a(IATBaseAdAdapter iATBaseAdAdapter, C4834a c4834a) {
        InterfaceC4828a c4712e = null;
        if (iATBaseAdAdapter == null) {
            return null;
        }
        C4835b serverExtraInfo = iATBaseAdAdapter.getServerExtraInfo();
        if (serverExtraInfo != null && serverExtraInfo.m11504k()) {
            if (c4834a != null) {
                c4834a.m11466a(serverExtraInfo);
            }
            if (serverExtraInfo.m11499f()) {
                c4712e = new C4710c();
            } else if (serverExtraInfo.m11500g()) {
                c4712e = new C4714g();
            } else if (serverExtraInfo.m11501h()) {
                c4712e = new C4711d();
            } else if (serverExtraInfo.m11502i()) {
                c4712e = new C4713f();
            } else if (serverExtraInfo.m11503j()) {
                c4712e = new C4712e();
            }
            if (c4712e != null) {
                if (serverExtraInfo.m11505l()) {
                    c4712e.mo10930a(new C4717b(c4834a));
                } else if (serverExtraInfo.m11506m()) {
                    if (c4712e instanceof InterfaceC4832e) {
                        ((InterfaceC4832e) c4712e).mo10942a(new C4722a());
                    } else if (c4712e instanceof InterfaceC4830c) {
                        ((InterfaceC4830c) c4712e).mo10937a(new C4722a());
                    }
                } else if (serverExtraInfo.m11507n() && (c4712e instanceof InterfaceC4833f)) {
                    ((InterfaceC4833f) c4712e).mo10944a(new C4707a(c4834a));
                }
            }
        }
        return c4712e;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC4828a m10933b(IATBaseAdAdapter iATBaseAdAdapter, C4834a c4834a) {
        if (iATBaseAdAdapter == null) {
            return null;
        }
        C4835b serverExtraInfo = iATBaseAdAdapter.getServerExtraInfo();
        if (serverExtraInfo != null) {
            if (c4834a != null) {
                c4834a.m11466a(serverExtraInfo);
            }
            c4712e = serverExtraInfo.m11503j() ? new C4712e() : null;
            if (c4712e != null) {
                c4712e.mo10930a(new C4717b(c4834a));
            }
        }
        return c4712e;
    }
}
