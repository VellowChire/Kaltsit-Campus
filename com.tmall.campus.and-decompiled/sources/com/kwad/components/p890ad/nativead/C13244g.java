package com.kwad.components.p890ad.nativead;

import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.utils.C15609cb;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13244g extends C14205c {
    private final View mRootView;

    public C13244g(@NonNull View view) {
        this(view, m60865fD());
    }

    private C13244g(@NonNull View view, int i) {
        super(view, i);
        this.mRootView = view;
    }

    /* JADX INFO: renamed from: fD */
    private static int m60865fD() {
        int iM68178Kd;
        try {
            iM68178Kd = ((int) C14969e.m68178Kd()) * 100;
        } catch (Throwable unused) {
        }
        if (iM68178Kd < 0 || iM68178Kd > 100) {
            return 30;
        }
        return iM68178Kd;
    }

    @Override // com.kwad.components.core.widget.p1048a.C14205c, com.kwad.components.core.widget.p1048a.AbstractC14203a
    /* JADX INFO: renamed from: ah */
    public final boolean mo59205ah() {
        return C15609cb.m71318a(this.mRootView, m60865fD(), true);
    }
}
