package com.kwad.components.p890ad.reward.p954n;

import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C13370r {

    @Nullable
    private AdTemplate mAdTemplate;

    @Nullable
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: ah */
    public static C13370r m61501ah(AdTemplate adTemplate) {
        C13370r c13370r = new C13370r();
        c13370r.setAdTemplate(adTemplate);
        return c13370r;
    }

    /* JADX INFO: renamed from: a */
    public static C13370r m61500a(AdTemplate adTemplate, C13609d c13609d) {
        C13370r c13370r = new C13370r();
        c13370r.setAdTemplate(adTemplate);
        c13370r.setApkDownloadHelper(c13609d);
        return c13370r;
    }

    private C13370r() {
    }

    @Nullable
    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    private void setAdTemplate(@Nullable AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    @Nullable
    /* JADX INFO: renamed from: iv */
    public final C13609d m61502iv() {
        return this.mApkDownloadHelper;
    }

    private void setApkDownloadHelper(@Nullable C13609d c13609d) {
        this.mApkDownloadHelper = c13609d;
    }
}
