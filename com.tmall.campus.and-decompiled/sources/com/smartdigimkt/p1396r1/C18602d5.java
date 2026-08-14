package com.smartdigimkt.p1396r1;

import com.smartdigimkt.p1316e1.InterfaceC17783a;
import com.smartdigimkt.sdk.basead.p1406ui.ShakeNativeBorderThumbView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.d5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18602d5 implements InterfaceC17783a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC18736v1 f68556a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ShakeNativeBorderThumbView f68557b;

    public C18602d5(ShakeNativeBorderThumbView shakeNativeBorderThumbView, InterfaceC18736v1 interfaceC18736v1) {
        this.f68557b = shakeNativeBorderThumbView;
        this.f68556a = interfaceC18736v1;
    }

    @Override // com.smartdigimkt.p1316e1.InterfaceC17783a
    /* JADX INFO: renamed from: a */
    public final boolean mo76610a() {
        String str = this.f68557b.f69398n;
        InterfaceC18736v1 interfaceC18736v1 = this.f68556a;
        if (interfaceC18736v1 != null) {
            return interfaceC18736v1.mo76944a();
        }
        return false;
    }
}
