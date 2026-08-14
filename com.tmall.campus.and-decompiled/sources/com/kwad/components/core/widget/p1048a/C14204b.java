package com.kwad.components.core.widget.p1048a;

import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.sdk.api.core.fragment.KsFragment;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.core.widget.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14204b extends AbstractC14203a {
    private final AtomicBoolean awA;
    private KsFragment awF;
    private String awG;

    public C14204b(@NonNull KsFragment ksFragment, @NonNull View view, int i) {
        super(view, 70);
        this.awA = new AtomicBoolean(false);
        this.awF = ksFragment;
    }

    @Override // com.kwad.components.core.widget.p1048a.AbstractC14203a
    /* JADX INFO: renamed from: ah */
    public final boolean mo59205ah() {
        KsFragment ksFragment = this.awF;
        if (ksFragment == null) {
            return false;
        }
        if (m65469a(ksFragment)) {
            this.awG = "message fragment";
            return false;
        }
        this.awG = "message view";
        return m65464Ac();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m65469a(@NonNull KsFragment ksFragment) {
        return (ksFragment.isResumed() && !ksFragment.isAllFragmentIsHidden() && ksFragment.isVisible()) ? false : true;
    }

    @Override // com.kwad.components.core.widget.p1048a.AbstractC14203a, com.kwad.sdk.core.p1120j.InterfaceC15065a
    public final void release() {
        super.release();
        this.awF = null;
    }
}
