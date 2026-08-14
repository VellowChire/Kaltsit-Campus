package com.kwad.components.p890ad.interstitial.p926f;

import android.text.TextUtils;
import android.view.OrientationEventListener;
import android.view.View;
import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.components.core.widget.KsAutoCloseView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15564as;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13193a extends C13196b {

    /* JADX INFO: renamed from: mI */
    private ComplianceTextView f55957mI;

    /* JADX INFO: renamed from: mJ */
    private OrientationEventListener f55958mJ;

    /* JADX INFO: renamed from: mK */
    private KsAutoCloseView f55959mK;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55957mI = (ComplianceTextView) findViewById(C14385R.id.ksad_compliance_view);
        this.f55959mK = (KsAutoCloseView) findViewById(C14385R.id.ksad_interstitial_auto_close);
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.C13196b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13197c c13197c = (C13197c) m70400SB();
        m60240b(c13197c);
        m60239a(c13197c);
    }

    /* JADX INFO: renamed from: a */
    private void m60239a(final C13197c c13197c) {
        OrientationEventListener orientationEventListener = new OrientationEventListener(c13197c.f56005lx.getContext()) { // from class: com.kwad.components.ad.interstitial.f.a.1
            @Override // android.view.OrientationEventListener
            public final void onOrientationChanged(int i) {
                C13193a.this.m60240b(c13197c);
            }
        };
        this.f55958mJ = orientationEventListener;
        if (orientationEventListener.canDetectOrientation()) {
            this.f55958mJ.enable();
        } else {
            this.f55958mJ.disable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m60240b(C13197c c13197c) {
        m60242h(this.f55957mI);
        if (!C15564as.isOrientationPortrait()) {
            C14445a.m66650c(this.f55959mK, 0, 0, 0, 0);
        } else {
            C14445a.m66650c(this.f55959mK, 0, C14445a.m66635a(getContext(), 25.0f), 0, 0);
        }
        if (m60241c(c13197c)) {
            this.f55957mI.setVisibility(0);
            this.f55957mI.setAdTemplate(c13197c.mAdTemplate);
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m60241c(C13197c c13197c) {
        try {
            return !TextUtils.isEmpty(C15136e.m69168eO(c13197c.mAdTemplate).downloadSafeInfo.appName);
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m60242h(View view) {
        int iM66635a = C14445a.m66635a(getContext(), 4.0f);
        int iM66635a2 = C14445a.m66635a(getContext(), 4.0f);
        C14445a.m66650c(view, iM66635a2, iM66635a, iM66635a2, 0);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        OrientationEventListener orientationEventListener = this.f55958mJ;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }
}
