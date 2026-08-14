package com.kwad.components.core.p1034s.p1036b;

import android.view.View;
import android.widget.FrameLayout;
import com.kwad.components.core.p1005n.p1006a.InterfaceC13772a;
import com.kwad.components.core.p1034s.p1035a.C13955b;
import com.kwad.components.core.proxy.AbstractC13916f;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.components.InterfaceC14524o;
import com.kwad.sdk.mvp.Presenter;

/* JADX INFO: renamed from: com.kwad.components.core.s.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13957b extends Presenter {
    private FrameLayout akX;
    private C13955b ala;
    private InterfaceC14524o ald;

    @Override // com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.ala = (C13955b) m70400SB();
        this.akX = (FrameLayout) findViewById(C14385R.id.ksad_js_container);
        this.ald = this.ala.akR.mo65384a(null);
        this.ala.abk.add(new InterfaceC13772a() { // from class: com.kwad.components.core.s.b.b.1
            @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
            /* JADX INFO: renamed from: c */
            public final void mo61099c(AbstractC13916f abstractC13916f) {
            }

            @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
            /* JADX INFO: renamed from: d */
            public final void mo61100d(AbstractC13916f abstractC13916f) {
            }

            @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
            /* JADX INFO: renamed from: hk */
            public final void mo61101hk() {
            }

            @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
            /* JADX INFO: renamed from: hl */
            public final void mo61102hl() {
                if (C13957b.this.ala.akQ != null) {
                    C13957b.this.ala.akQ.callbackDismiss();
                }
            }
        });
        if (this.ald == null) {
            if (getActivity() != null) {
                getActivity().finish();
            }
        } else {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            View view = this.ald.getView();
            view.setLayoutParams(layoutParams);
            this.akX.addView(view);
            this.ald.bindActivity(getActivity());
            this.ald.render();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }

    public final boolean onBackPressed() {
        InterfaceC14524o interfaceC14524o = this.ald;
        return interfaceC14524o != null && interfaceC14524o.onBackPressed();
    }
}
