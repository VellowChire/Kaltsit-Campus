package com.kwad.components.p890ad.draw;

import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.utils.C15609cb;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13068b extends C14205c {
    private View mRootView;

    public C13068b(@NonNull View view) {
        super(view, m59265aL());
        this.mRootView = view;
    }

    @Override // com.kwad.components.core.widget.p1048a.C14205c, com.kwad.components.core.widget.p1048a.AbstractC14203a
    /* JADX INFO: renamed from: ah */
    public final boolean mo59205ah() {
        return C15609cb.m71318a(this.mRootView, m59265aL(), true);
    }

    /* JADX INFO: renamed from: aL */
    private static int m59265aL() {
        int iM68179Ke;
        try {
            iM68179Ke = ((int) C14969e.m68179Ke()) * 100;
        } catch (Throwable unused) {
        }
        if (iM68179Ke < 0 || iM68179Ke > 100) {
            return 70;
        }
        return iM68179Ke;
    }
}
