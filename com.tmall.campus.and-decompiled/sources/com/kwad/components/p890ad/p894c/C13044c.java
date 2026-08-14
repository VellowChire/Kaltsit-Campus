package com.kwad.components.p890ad.p894c;

import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.mvp.AbstractC15470a;

/* JADX INFO: renamed from: com.kwad.components.ad.c.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13044c extends AbstractC15470a {

    @NonNull
    public SceneImpl mAdScene;
    public C13609d mApkDownloadHelper;

    @Override // com.kwad.sdk.mvp.AbstractC15470a
    public final void release() {
    }

    public final void setAdTemplate(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }
}
