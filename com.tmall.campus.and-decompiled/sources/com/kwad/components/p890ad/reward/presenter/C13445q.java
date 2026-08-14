package com.kwad.components.p890ad.reward.presenter;

import android.view.View;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.p890ad.reward.C13254a;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.widget.KsToastView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C13445q extends C13385b {

    /* JADX INFO: renamed from: wW */
    private float f57557wW;

    /* JADX INFO: renamed from: wY */
    private C13446r f57558wY;

    /* JADX INFO: renamed from: xf */
    private KsToastView f57560xf;

    /* JADX INFO: renamed from: xi */
    private Runnable f57563xi;

    /* JADX INFO: renamed from: xg */
    private boolean f57561xg = false;

    /* JADX INFO: renamed from: xh */
    private boolean f57562xh = false;

    /* JADX INFO: renamed from: xj */
    private boolean f57564xj = false;

    /* JADX INFO: renamed from: wZ */
    private boolean f57559wZ = false;
    private InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.reward.presenter.q.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            C13445q.this.f57560xf.setVisibility(8);
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m62074a(C13445q c13445q, boolean z) {
        c13445q.f57564xj = true;
        return true;
    }

    public C13445q(C13446r c13446r) {
        this.f57558wY = c13446r;
    }

    /* JADX INFO: renamed from: iX */
    public final void m62079iX() {
        if (this.f57562xh) {
            return;
        }
        m62076iU();
        this.f57562xh = true;
        this.f57560xf.setVisibility(0);
        this.f57560xf.m62185au(3);
        m62077iZ();
        C15599by.m71276a(this.f57563xi, null, C3774b.f5560a);
    }

    /* JADX INFO: renamed from: iY */
    public final void m62080iY() {
        this.f57562xh = false;
        this.f57560xf.setVisibility(8);
    }

    /* JADX INFO: renamed from: iU */
    private synchronized void m62076iU() {
        if (this.f57559wZ) {
            return;
        }
        C14552c.m67171d(this.f57143uj.mAdTemplate, (JSONObject) null, new C14554b().m67229ee(192).m67222aC(this.f57143uj.f56633sz.getPlayDuration()));
        this.f57559wZ = true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57557wW = C13256b.m60901hR();
        this.f57561xg = C13256b.m60902hS() && C13256b.m60903hT();
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        if (this.f57560xf == null) {
            KsToastView ksToastView = (KsToastView) findViewById(C14385R.id.ksad_toast_view);
            this.f57560xf = ksToastView;
            ksToastView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.presenter.q.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C13445q.m62074a(C13445q.this, true);
                    C13445q.this.f57560xf.setVisibility(8);
                    C13254a.m60886gs().m60889a(PlayableSource.PENDANT_CLICK_AUTO);
                }
            });
        }
        this.f57143uj.m61068b(this.mPlayEndPageListener);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        m62078ja();
        this.f57143uj.m61077c(this.mPlayEndPageListener);
    }

    /* JADX INFO: renamed from: iZ */
    private void m62077iZ() {
        this.f57563xi = new Runnable() { // from class: com.kwad.components.ad.reward.presenter.q.3
            @Override // java.lang.Runnable
            public final void run() {
                if (C13445q.this.f57564xj) {
                    return;
                }
                if (C13445q.this.f57560xf != null) {
                    C13445q.this.f57560xf.setVisibility(8);
                }
                C13254a.m60886gs().m60889a(PlayableSource.PENDANT_AUTO);
            }
        };
    }

    /* JADX INFO: renamed from: ja */
    private void m62078ja() {
        C15599by.m71278b(this.f57563xi);
        this.f57563xi = null;
    }
}
