package com.kwad.components.core.offline.p1016b.p1017a;

import android.content.Context;
import com.kwad.components.offline.api.core.api.INet;
import com.kwad.sdk.core.network.idc.C15090a;
import com.kwad.sdk.core.network.idc.DomainException;
import com.kwad.sdk.utils.C15562aq;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.j */
/* JADX INFO: loaded from: classes5.dex */
final class C13797j implements INet {
    @Override // com.kwad.components.offline.api.core.api.INet
    public final boolean isNetworkConnected(Context context) {
        return C15562aq.isNetworkConnected(context);
    }

    @Override // com.kwad.components.offline.api.core.api.INet
    public final boolean isWifiConnected(Context context) {
        return C15562aq.isWifiConnected(context);
    }

    @Override // com.kwad.components.offline.api.core.api.INet
    public final boolean isMobileConnected(Context context) {
        return C15562aq.isMobileConnected(context);
    }

    @Override // com.kwad.components.offline.api.core.api.INet
    public final int getActiveNetworkType(Context context) {
        return C15562aq.getActiveNetworkType(context);
    }

    @Override // com.kwad.components.offline.api.core.api.INet
    public final String getCurrHost(@INet.HostType String str, String str2) {
        return C15090a.m68628Mo().m68645Z(str, str2);
    }

    @Override // com.kwad.components.offline.api.core.api.INet
    public final void handleSwitchHost(String str, @INet.HostType String str2, int i, Throwable th) {
        C15090a.m68628Mo().m68648a(str, str2, new DomainException(i, th));
    }
}
