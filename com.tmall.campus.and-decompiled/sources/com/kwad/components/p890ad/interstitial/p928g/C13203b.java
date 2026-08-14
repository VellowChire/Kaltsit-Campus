package com.kwad.components.p890ad.interstitial.p928g;

import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.components.core.widget.p1048a.AbstractC14203a;
import com.kwad.sdk.utils.C15609cb;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.g.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13203b extends AbstractC14203a {
    private View mRootView;

    public C13203b(@NonNull View view, int i) {
        super(view, i);
        this.mRootView = view;
    }

    @Override // com.kwad.components.core.widget.p1048a.AbstractC14203a
    /* JADX INFO: renamed from: ah */
    public final boolean mo59205ah() {
        return C15609cb.m71322r(this.mRootView, 100);
    }
}
