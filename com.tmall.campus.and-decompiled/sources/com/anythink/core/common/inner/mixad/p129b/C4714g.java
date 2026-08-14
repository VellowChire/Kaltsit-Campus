package com.anythink.core.common.inner.mixad.p129b;

import com.anythink.core.common.p145l.p147b.p148a.InterfaceC4825a;
import com.anythink.core.common.p145l.p147b.p148a.InterfaceC4827c;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4833f;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4837a;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4839c;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.b.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4714g extends AbstractC4708a implements InterfaceC4833f {

    /* JADX INFO: renamed from: b */
    private InterfaceC4825a f13958b;

    @Override // com.anythink.core.common.p145l.p149c.p150a.InterfaceC4833f
    /* JADX INFO: renamed from: a */
    public final InterfaceC4839c mo10943a() {
        try {
            InterfaceC4837a interfaceC4837a = this.f13953a;
            if (interfaceC4837a != null) {
                return interfaceC4837a.mo10993a();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.anythink.core.common.p145l.p149c.p150a.InterfaceC4833f
    /* JADX INFO: renamed from: b */
    public final InterfaceC4827c mo10945b() {
        InterfaceC4825a interfaceC4825a = this.f13958b;
        if (interfaceC4825a != null) {
            return interfaceC4825a.mo10928a();
        }
        return null;
    }

    @Override // com.anythink.core.common.p145l.p149c.p150a.InterfaceC4833f
    /* JADX INFO: renamed from: a */
    public final void mo10944a(InterfaceC4825a interfaceC4825a) {
        this.f13958b = interfaceC4825a;
    }
}
