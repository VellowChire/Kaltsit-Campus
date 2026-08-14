package com.kwad.components.p890ad;

import androidx.annotation.NonNull;
import com.anythink.network.p221ks.KSATConst;
import com.kwad.components.core.internal.api.C13758c;
import com.kwad.components.core.internal.api.InterfaceC13756a;
import com.kwad.components.core.internal.api.InterfaceC13757b;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.ad.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13025b implements InterfaceC13756a {

    /* JADX INFO: renamed from: bz */
    public C13758c f54965bz = new C13758c();

    @NonNull
    protected final AdResultData mAdResultData;

    @NonNull
    protected final AdTemplate mAdTemplate;

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    public final boolean supportPushAd() {
        return true;
    }

    public C13025b(@NonNull AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.mAdTemplate = C15134c.m69145r(adResultData);
    }

    public boolean isVideo() {
        return C15132a.m68879bi(C15136e.m69168eO(this.mAdTemplate));
    }

    public int getECPM() {
        return C15132a.m68814aX(C15136e.m69168eO(this.mAdTemplate));
    }

    public void setBidEcpm(int i) {
        setBidEcpm(i, -1L);
    }

    public void setBidEcpm(long j, long j2) {
        AdTemplate adTemplate = this.mAdTemplate;
        adTemplate.mBidEcpm = j;
        C14552c.m67187m(adTemplate, j);
    }

    public Map<String, Object> getMediaExtraInfo() {
        HashMap map = new HashMap();
        if (C14969e.m68121JP()) {
            map.put(KSATConst.KS_LLS_ID, Long.valueOf(this.mAdTemplate.llsid));
        }
        return map;
    }

    public void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        C14552c.m67122a(this.mAdTemplate, i, adExposureFailedReason);
    }

    public int getMaterialType() {
        return C15132a.m68881bk(C15136e.m69168eO(this.mAdTemplate));
    }

    public int getInteractionType() {
        return C15132a.m68813aW(C15136e.m69168eO(this.mAdTemplate));
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    /* JADX INFO: renamed from: a */
    public final void mo59036a(InterfaceC13757b interfaceC13757b) {
        this.f54965bz.m63936a(interfaceC13757b);
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    /* JADX INFO: renamed from: b */
    public final void mo59037b(InterfaceC13757b interfaceC13757b) {
        this.f54965bz.m63937b(interfaceC13757b);
    }
}
