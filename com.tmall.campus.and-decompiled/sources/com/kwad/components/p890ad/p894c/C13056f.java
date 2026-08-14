package com.kwad.components.p890ad.p894c;

import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.sdk.core.p1106c.C14962b;

/* JADX INFO: renamed from: com.kwad.components.ad.c.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13056f extends C14205c {
    public C13056f(@NonNull View view, int i) {
        super(view, i);
    }

    @Override // com.kwad.components.core.widget.p1048a.C14205c, com.kwad.components.core.widget.p1048a.AbstractC14203a
    /* JADX INFO: renamed from: ah */
    public final boolean mo59205ah() {
        C14962b.m68046LW();
        if (C14962b.isEnable()) {
            C14962b.m68046LW();
            return C14962b.isAppOnForeground() && super.mo59205ah();
        }
        return super.mo59205ah();
    }
}
