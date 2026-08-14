package com.kwad.components.p890ad.reward.p946i;

import android.content.Context;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.C14071bk;
import com.kwad.components.p890ad.reward.C13254a;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.i.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13299b extends C14071bk implements C14071bk.a {

    /* JADX INFO: renamed from: wu */
    private PlayableSource f56746wu;

    public C13299b(Context context, AdTemplate adTemplate, PlayableSource playableSource) {
        super(context, adTemplate);
        this.f56746wu = playableSource;
        m65113a(this);
    }

    @Override // com.kwad.components.core.webview.jshandler.C14071bk.a
    /* JADX INFO: renamed from: eT */
    public final boolean mo60322eT() {
        C13254a.m60886gs().m60892c(this.f56746wu, new C13298a(this.mContext));
        return false;
    }
}
