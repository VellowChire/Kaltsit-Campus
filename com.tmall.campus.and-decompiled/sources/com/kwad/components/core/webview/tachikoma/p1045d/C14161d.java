package com.kwad.components.core.webview.tachikoma.p1045d;

import android.view.View;
import android.widget.FrameLayout;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14172e;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.components.InterfaceC14524o;
import com.kwad.sdk.mvp.Presenter;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.d.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14161d extends Presenter {
    private FrameLayout akX;
    private InterfaceC14524o ald;
    private DialogFragmentC14162e asx;
    protected C14159b auC;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.akX = (FrameLayout) findViewById(C14385R.id.ksad_tk_dialog_container);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C14159b c14159b = (C14159b) m70400SB();
        this.auC = c14159b;
        DialogFragmentC14162e dialogFragmentC14162e = c14159b.asx;
        this.asx = dialogFragmentC14162e;
        if (dialogFragmentC14162e != null) {
            dialogFragmentC14162e.m65213a(new InterfaceC14172e() { // from class: com.kwad.components.core.webview.tachikoma.d.d.1
                @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14172e
                /* JADX INFO: renamed from: hm */
                public final void mo65205hm() {
                }

                @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14172e
                /* JADX INFO: renamed from: hu */
                public final void mo65206hu() {
                }
            });
        }
        InterfaceC14524o interfaceC14524oMo65384a = this.auC.auF.mo65384a(null);
        this.ald = interfaceC14524oMo65384a;
        if (interfaceC14524oMo65384a == null) {
            this.auC.auE.callbackPageStatus(false, null);
            this.asx.getDialog().dismiss();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View view = this.ald.getView();
        view.setLayoutParams(layoutParams);
        this.akX.addView(view);
        this.ald.render();
        this.auC.auE.callbackPageStatus(true, null);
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
