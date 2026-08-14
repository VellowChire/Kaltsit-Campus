package com.kwad.components.core.offline.p1016b.p1018b;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a;
import com.kwad.components.offline.api.core.adlive.IAdLiveEndRequest;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.components.offline.api.core.adlive.ILive;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13811a implements ILive {
    @Override // com.kwad.components.offline.api.core.adlive.ILive
    public final IAdLiveOfflineView getIAdLiveOfflineView(Context context, int i) {
        InterfaceC13780a interfaceC13780a = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class);
        if (interfaceC13780a != null && interfaceC13780a.mo63972tu()) {
            try {
                return interfaceC13780a.getView(context, i);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
        return null;
    }

    @Override // com.kwad.components.offline.api.core.adlive.ILive
    public final IAdLivePlayModule getAdLivePlayModule(IAdLiveOfflineView iAdLiveOfflineView, String str, String str2, String str3, long j) {
        InterfaceC13780a interfaceC13780a = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class);
        if (interfaceC13780a == null || !interfaceC13780a.mo63972tu()) {
            return null;
        }
        return interfaceC13780a.getAdLivePlayModule(iAdLiveOfflineView, str, str2, str3, j, 0);
    }

    @Override // com.kwad.components.offline.api.core.adlive.ILive
    public final IAdLiveEndRequest mIAdLiveEndRequest(String str) {
        InterfaceC13780a interfaceC13780a;
        if (TextUtils.isEmpty(str) || (interfaceC13780a = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class)) == null || !interfaceC13780a.mo63972tu()) {
            return null;
        }
        return interfaceC13780a.getAdLiveEndRequest(str);
    }
}
