package com.kwad.components.core.p976e.p979c;

import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.mvp.AbstractC15470a;

/* JADX INFO: renamed from: com.kwad.components.core.e.c.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13604d extends AbstractC15470a {

    /* JADX INFO: renamed from: Qv */
    @Nullable
    public AlertDialogC13602b f58652Qv;

    /* JADX INFO: renamed from: Qw */
    public AlertDialogC13602b.b f58653Qw;
    public AdTemplate mAdTemplate;

    @Nullable
    public C13609d mApkDownloadHelper;
    public AdBaseFrameLayout mRootContainer;

    @Override // com.kwad.sdk.mvp.AbstractC15470a
    public final void release() {
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.clear();
        }
    }
}
