package com.kwad.components.core.innerEc.live.p995e;

import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ILiveLongConnection;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.LiveLongConnectionServerException;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.LongConnectStatusListener;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.e.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13700b {

    /* JADX INFO: renamed from: UH */
    @NonNull
    private final ILiveLongConnection f59139UH;

    /* JADX INFO: renamed from: Xp */
    @NonNull
    private final InterfaceC13701c f59140Xp;

    /* JADX INFO: renamed from: Xq */
    private boolean f59141Xq = true;

    /* JADX INFO: renamed from: Xr */
    private final LongConnectStatusListener f59142Xr;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m63741a(C13700b c13700b, boolean z) {
        c13700b.f59141Xq = false;
        return false;
    }

    public C13700b(@NonNull ILiveLongConnection iLiveLongConnection, @NonNull InterfaceC13701c interfaceC13701c) {
        C13702d c13702d = new C13702d() { // from class: com.kwad.components.core.innerEc.live.e.b.1
            @Override // com.kwad.components.core.innerEc.live.p995e.C13702d, com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.LongConnectStatusListener
            public final void onServerException(LiveLongConnectionServerException liveLongConnectionServerException) {
                C14994c.m68249e("LiveLongConnectHelper", "onServerException errorCode: " + liveLongConnectionServerException.errorCode + " ,subCode:" + liveLongConnectionServerException.subCode + " ,errorMessage:" + liveLongConnectionServerException.errorMessage);
                if (C13700b.this.f59140Xp.mo63511rP()) {
                    if (C13699a.m63738ba(liveLongConnectionServerException.errorCode) || C13699a.m63739bb(liveLongConnectionServerException.errorCode)) {
                        C13700b.m63741a(C13700b.this, false);
                    } else {
                        C14994c.m68250e("LiveLongConnectHelper", "onServerException", liveLongConnectionServerException);
                    }
                    C13700b.this.f59140Xp.mo63510a(liveLongConnectionServerException);
                }
            }
        };
        this.f59142Xr = c13702d;
        this.f59139UH = iLiveLongConnection;
        this.f59140Xp = interfaceC13701c;
        iLiveLongConnection.registerLongConnectStatusListener(c13702d);
    }

    public final void destroy() {
        this.f59139UH.unregisterLongConnectStatusListener(this.f59142Xr);
        this.f59141Xq = true;
    }
}
