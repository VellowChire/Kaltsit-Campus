package com.kwad.components.core.page.widget.p1030b;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.C13870f;
import com.kwad.components.core.proxy.AbstractDialogFragmentC13920j;
import com.kwad.components.offline.api.core.adInnerEc.ExternalExitListener;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.core.page.widget.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class DialogFragmentC13896a extends AbstractDialogFragmentC13920j {
    private ExternalExitListener adD;
    private View aid;
    private String aie;
    private KSFrameLayout aif;

    /* JADX INFO: renamed from: be */
    public static DialogFragmentC13896a m64467be(String str) {
        DialogFragmentC13896a dialogFragmentC13896a = new DialogFragmentC13896a();
        dialogFragmentC13896a.aie = str;
        Bundle bundle = new Bundle();
        bundle.putString("h5_url", str);
        dialogFragmentC13896a.setArguments(bundle);
        return dialogFragmentC13896a;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onDestroyView() {
        try {
            super.onDestroyView();
        } catch (Throwable th) {
            C14994c.m68249e("KwaiYodaWebViewFragment", "destroy view failed:" + th);
        }
        KSFrameLayout kSFrameLayout = this.aif;
        if (kSFrameLayout != null && (kSFrameLayout.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.aif.getParent()).removeView(this.aif);
            this.aif = null;
        }
        this.adD = null;
    }

    @Override // com.kwad.components.core.proxy.AbstractDialogFragmentC13920j
    /* JADX INFO: renamed from: a */
    public final View mo60450a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        if (this.aif == null) {
            this.aif = (KSFrameLayout) layoutInflater.inflate(C14385R.layout.ksad_yoda_web_container, viewGroup, false);
        }
        this.aie = getArguments().getString("h5_url");
        if (getContext() != null) {
            AdWebViewActivityProxy.C13832a c13832aM64184ua = new AdWebViewActivityProxy.C13832a.a().m64179aY("").m64180aZ(this.aie).m64184ua();
            C13870f c13870f = new C13870f(getContext());
            c13870f.m64314c(getContext(), c13832aM64184ua);
            c13870f.setExternalExitListener(this.adD);
            c13870f.m64313b(getActivity());
            this.aid = c13870f;
            this.aif.addView(c13870f);
        }
        return this.aif;
    }

    public final void setExternalExitListener(ExternalExitListener externalExitListener) {
        this.adD = externalExitListener;
    }
}
