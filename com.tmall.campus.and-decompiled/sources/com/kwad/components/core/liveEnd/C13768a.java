package com.kwad.components.core.liveEnd;

import android.text.TextUtils;
import com.kwad.components.offline.api.core.adlive.IAdLiveEndRequest;
import com.kwad.sdk.core.network.AbstractC15076b;
import com.kwad.sdk.utils.C15576bb;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.core.liveEnd.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13768a extends AbstractC15076b {

    /* JADX INFO: renamed from: js */
    private IAdLiveEndRequest f59331js;

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public final void buildBaseBody() {
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public final void buildBaseHeader() {
    }

    public C13768a(IAdLiveEndRequest iAdLiveEndRequest) {
        this.f59331js = iAdLiveEndRequest;
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15576bb.appendUrl(this.f59331js.getUrl(), this.f59331js.getUrlParam());
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final Map<String, String> getHeader() {
        IAdLiveEndRequest iAdLiveEndRequest = this.f59331js;
        if (iAdLiveEndRequest == null || iAdLiveEndRequest.getHeader() == null || this.f59331js.getHeader().size() <= 0) {
            return super.getHeader();
        }
        for (String str : this.f59331js.getHeader().keySet()) {
            if (!TextUtils.isEmpty(this.f59331js.getHeader().get(str))) {
                addHeader(str, this.f59331js.getHeader().get(str));
            }
        }
        return super.getHeader();
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final Map<String, String> getBodyMap() {
        return this.f59331js.getBodyMap();
    }
}
