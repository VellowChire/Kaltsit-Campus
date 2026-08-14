package com.kwad.components.offline.p1052b;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a;
import com.kwad.components.offline.api.adLive.IAdLiveOfflineCompo;
import com.kwad.components.offline.api.core.adlive.IAdLiveEndRequest;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;

/* JADX INFO: renamed from: com.kwad.components.offline.b.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14224a implements InterfaceC13780a {
    private final IAdLiveOfflineCompo axn;

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    public C14224a(@NonNull IAdLiveOfflineCompo iAdLiveOfflineCompo) {
        this.axn = iAdLiveOfflineCompo;
    }

    @Override // com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a
    /* JADX INFO: renamed from: tu */
    public final boolean mo63972tu() {
        return this.axn.getState() == IAdLiveOfflineCompo.AdLiveState.READY;
    }

    @Override // com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a
    public final IAdLiveOfflineView getView(Context context, int i) {
        return this.axn.getView(context, i);
    }

    @Override // com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a
    public final IAdLiveEndRequest getAdLiveEndRequest(String str) {
        return this.axn.getAdLiveEndRequest(str);
    }

    @Override // com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a
    public final IAdLivePlayModule getAdLivePlayModule(IAdLiveOfflineView iAdLiveOfflineView, String str, String str2, String str3, long j, int i) {
        return this.axn.getAdLivePlayModule(iAdLiveOfflineView, str, str2, str3, j, i);
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class<C14224a> getComponentsType() {
        return C14224a.class;
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final int priority() {
        return this.axn.priority();
    }
}
