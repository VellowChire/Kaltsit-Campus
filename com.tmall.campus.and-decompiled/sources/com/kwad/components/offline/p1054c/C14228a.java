package com.kwad.components.offline.p1054c;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1008a.p1010b.InterfaceC13779a;
import com.kwad.components.offline.api.adWaynePlayer.IAdWaynePlayerOfflineCompo;
import com.kwad.components.offline.api.core.adWaynePlayer.IAdWaynePlayerPlayModule;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.offline.c.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14228a implements InterfaceC13779a {
    private final IAdWaynePlayerOfflineCompo axv;

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    public C14228a(@NonNull IAdWaynePlayerOfflineCompo iAdWaynePlayerOfflineCompo) {
        this.axv = iAdWaynePlayerOfflineCompo;
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class<C14228a> getComponentsType() {
        return C14228a.class;
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final int priority() {
        return this.axv.priority();
    }

    @Override // com.kwad.components.core.offline.p1008a.p1010b.InterfaceC13779a
    /* JADX INFO: renamed from: tt */
    public final boolean mo63971tt() {
        return this.axv.getState() == IAdWaynePlayerOfflineCompo.AdWaynePlayerState.READY;
    }

    @Override // com.kwad.components.core.offline.p1008a.p1010b.InterfaceC13779a
    public final IAdWaynePlayerPlayModule getAdWaynePlayerPlayModule(String str, boolean z) {
        if (!mo63971tt()) {
            return null;
        }
        try {
            return this.axv.getAdWaynePlayerPlayModule(str, z);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            return null;
        }
    }
}
