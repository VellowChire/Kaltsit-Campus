package com.kwad.components.core.offline.p1008a.p1011c;

import android.content.Context;
import com.kwad.components.offline.api.core.adlive.IAdLiveEndRequest;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.sdk.components.InterfaceC14511b;

/* JADX INFO: renamed from: com.kwad.components.core.offline.a.c.a */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC13780a extends InterfaceC14511b {
    IAdLiveEndRequest getAdLiveEndRequest(String str);

    IAdLivePlayModule getAdLivePlayModule(IAdLiveOfflineView iAdLiveOfflineView, String str, String str2, String str3, long j, int i);

    IAdLiveOfflineView getView(Context context, int i);

    /* JADX INFO: renamed from: tu */
    boolean mo63972tu();
}
