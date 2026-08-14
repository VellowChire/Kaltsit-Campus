package com.anythink.core.common.inner.mixad.p129b;

import android.app.Activity;
import com.anythink.core.basead.p105b.C4472c;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4832e;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4837a;
import com.anythink.core.common.p145l.p154f.p155a.InterfaceC4844a;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.b.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4713f extends AbstractC4708a implements InterfaceC4832e {

    /* JADX INFO: renamed from: b */
    private InterfaceC4844a f13957b;

    @Override // com.anythink.core.common.p145l.p149c.p150a.InterfaceC4832e
    /* JADX INFO: renamed from: a */
    public final void mo10941a(Activity activity, C4472c c4472c, InterfaceC4844a.a aVar) {
        InterfaceC4844a interfaceC4844a = this.f13957b;
        if (interfaceC4844a != null) {
            interfaceC4844a.mo11004a(activity, c4472c, aVar);
        }
    }

    @Override // com.anythink.core.common.p145l.p149c.p150a.InterfaceC4832e
    /* JADX INFO: renamed from: a */
    public final void mo10940a(Activity activity, C4472c c4472c, InterfaceC4837a.a aVar) {
        InterfaceC4837a interfaceC4837a = this.f13953a;
        if (interfaceC4837a != null) {
            interfaceC4837a.mo10994a(activity, c4472c, aVar);
        }
    }

    @Override // com.anythink.core.common.p145l.p149c.p150a.InterfaceC4832e
    /* JADX INFO: renamed from: a */
    public final void mo10942a(InterfaceC4844a interfaceC4844a) {
        this.f13957b = interfaceC4844a;
    }
}
