package p007cj.mobile;

import android.view.View;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;

/* JADX INFO: loaded from: classes.dex */
public final class _dl implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _dm f723_a;

    public _dl(_dm _dmVar) {
        this.f723_a = _dmVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f723_a.f724_a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdDismiss();
        }
        this.f723_a.m568_a();
    }
}
