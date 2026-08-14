package com.kwad.components.p890ad.splashscreen.presenter.endcard;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.p890ad.splashscreen.monitor.C13504a;
import com.kwad.components.p890ad.splashscreen.presenter.C13514e;
import com.kwad.components.p890ad.splashscreen.widget.CloseCountDownView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.endcard.c */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13517c extends C13514e implements View.OnClickListener, InterfaceC15645d {

    /* JADX INFO: renamed from: JL */
    private CloseCountDownView f57972JL;

    /* JADX INFO: renamed from: JM */
    private ViewGroup f57973JM;

    /* JADX INFO: renamed from: JN */
    private ViewGroup f57974JN;

    /* JADX INFO: renamed from: JO */
    private ImageView f57975JO;

    /* JADX INFO: renamed from: JP */
    private TextView f57976JP;

    /* JADX INFO: renamed from: JQ */
    private TextView f57977JQ;

    /* JADX INFO: renamed from: JR */
    private SplashEndLandView f57978JR;

    /* JADX INFO: renamed from: JS */
    private CloseCountDownView.InterfaceC13549a f57979JS = new CloseCountDownView.InterfaceC13549a() { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.c.1
        @Override // com.kwad.components.p890ad.splashscreen.widget.CloseCountDownView.InterfaceC13549a
        /* JADX INFO: renamed from: eo */
        public final void mo62480eo() {
            C14543a.a aVar = new C14543a.a();
            C13504a.m62360mt().m62365ao(ViewOnClickListenerC13517c.this.f57954HC.mAdTemplate);
            if (ViewOnClickListenerC13517c.this.f57954HC.mTimerHelper != null) {
                aVar.duration = ViewOnClickListenerC13517c.this.f57954HC.mTimerHelper.getTime();
            }
            C14552c.m67143b(ViewOnClickListenerC13517c.this.f57954HC.mAdTemplate, new C14554b().m67227ed(1).m67223b(aVar).m67238el(6), (JSONObject) null);
            ViewOnClickListenerC13517c.this.f57954HC.m62351mo();
        }

        @Override // com.kwad.components.p890ad.splashscreen.widget.CloseCountDownView.InterfaceC13549a
        /* JADX INFO: renamed from: mB */
        public final void mo62481mB() {
            C14543a.a aVar = new C14543a.a();
            if (ViewOnClickListenerC13517c.this.f57954HC.mTimerHelper != null) {
                aVar.duration = ViewOnClickListenerC13517c.this.f57954HC.mTimerHelper.getTime();
            }
            C14552c.m67143b(ViewOnClickListenerC13517c.this.f57954HC.mAdTemplate, new C14554b().m67227ed(14).m67223b(aVar).m67238el(6), (JSONObject) null);
            ViewOnClickListenerC13517c.this.f57954HC.m62352ms();
        }
    };

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        if (this.f57978JR == null) {
            SplashEndLandView splashEndLandView = (SplashEndLandView) findViewById(C14385R.id.ksad_splash_end_card_native_dialog_root);
            this.f57978JR = splashEndLandView;
            this.f57972JL = splashEndLandView.getCloseView();
            this.f57973JM = this.f57978JR.getGiftBoxView();
            this.f57974JN = this.f57978JR.getActionBarView();
            this.f57975JO = this.f57978JR.getAppIcon();
            this.f57976JP = this.f57978JR.getAppName();
            this.f57977JQ = this.f57978JR.getAppDesc();
        }
        this.f57972JL.setOnViewClickListener(this.f57979JS);
        this.f57974JN.setOnClickListener(this);
        new GestureDetectorOnGestureListenerC15649h(this.f57974JN.getContext(), this.f57974JN, this);
        if (C15133b.m69020dM(C15136e.m69168eO(this.f57954HC.mAdTemplate))) {
            this.f57973JM.setOnClickListener(this);
            this.f57975JO.setOnClickListener(this);
            this.f57976JP.setOnClickListener(this);
            this.f57977JQ.setOnClickListener(this);
            new GestureDetectorOnGestureListenerC15649h(this.f57974JN.getContext(), this.f57973JM, this);
            new GestureDetectorOnGestureListenerC15649h(this.f57974JN.getContext(), this.f57975JO, this);
            new GestureDetectorOnGestureListenerC15649h(this.f57974JN.getContext(), this.f57976JP, this);
            new GestureDetectorOnGestureListenerC15649h(this.f57974JN.getContext(), this.f57977JQ, this);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        m62479v(view);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        m62479v(view);
    }

    /* JADX INFO: renamed from: v */
    private void m62479v(View view) {
        if (view == this.f57973JM) {
            this.f57954HC.m62338c(2, view.getContext(), 104, 3);
            return;
        }
        if (view == this.f57974JN) {
            this.f57954HC.m62338c(2, view.getContext(), 26, 1);
            return;
        }
        if (view == this.f57975JO) {
            this.f57954HC.m62338c(2, view.getContext(), 15, 3);
        } else if (view == this.f57976JP) {
            this.f57954HC.m62338c(2, view.getContext(), 16, 3);
        } else if (view == this.f57977JQ) {
            this.f57954HC.m62338c(2, view.getContext(), 17, 3);
        }
    }
}
