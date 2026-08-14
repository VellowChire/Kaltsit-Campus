package com.kwad.components.p890ad.splashscreen.presenter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.SystemClock;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.webview.tachikoma.p1046e.C14164a;
import com.kwad.components.p890ad.splashscreen.C13492d;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.InterfaceC13500g;
import com.kwad.components.p890ad.splashscreen.widget.KsShakeView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1117g.C15044d;
import com.kwad.sdk.core.p1117g.InterfaceC15042b;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.o */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13532o extends AbstractC13526i implements View.OnClickListener, InterfaceC13500g, InterfaceC15042b, InterfaceC15645d {

    /* JADX INFO: renamed from: Hs */
    private boolean f58110Hs;

    /* JADX INFO: renamed from: ID */
    private TextView f58111ID;

    /* JADX INFO: renamed from: IG */
    private KsShakeView f58112IG;

    /* JADX INFO: renamed from: IM */
    private ViewGroup f58113IM;

    /* JADX INFO: renamed from: Ij */
    private C13492d f58114Ij;

    /* JADX INFO: renamed from: hu */
    private C15044d f58115hu;

    /* JADX INFO: renamed from: hw */
    private Vibrator f58116hw;
    private long mStartTime;

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13500g
    /* JADX INFO: renamed from: aw */
    public final void mo62319aw(int i) {
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    public final void initView() {
        this.mStartTime = SystemClock.elapsedRealtime();
        getRootView().post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.o.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewOnClickListenerC13532o.this.f57954HC.f57907He = SystemClock.elapsedRealtime() - ViewOnClickListenerC13532o.this.mStartTime;
            }
        });
        Context context = getContext();
        if (context != null) {
            this.f58116hw = (Vibrator) context.getSystemService("vibrator");
        }
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_shake_layout);
        if (viewStub != null) {
            this.f58113IM = (ViewGroup) viewStub.inflate();
        } else {
            this.f58113IM = (ViewGroup) findViewById(C14385R.id.ksad_shake_root);
        }
        this.f58111ID = (TextView) this.f58113IM.findViewById(C14385R.id.ksad_shake_action);
        KsShakeView ksShakeView = (KsShakeView) this.f58113IM.findViewById(C14385R.id.ksad_shake_view);
        this.f58112IG = ksShakeView;
        ksShakeView.setOnClickListener(this);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mJ */
    public final void mo62538mJ() {
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57954HC.mAdTemplate);
        C13501h c13501h = this.f57954HC;
        this.f58114Ij = C13492d.m62287a(c13501h.mAdTemplate, adInfoM69168eO, c13501h.mApkDownloadHelper, 2);
        this.f58110Hs = C15135d.m69152eD(this.f57954HC.mAdTemplate);
        new GestureDetectorOnGestureListenerC15649h(this.f58112IG.getContext(), this.f58112IG, this);
        this.f57954HC.m62331a(this);
        TextView textView = this.f58111ID;
        if (textView != null) {
            textView.setText(this.f58114Ij.m62293lW());
        }
        KsShakeView ksShakeView = this.f58112IG;
        if (ksShakeView != null) {
            ksShakeView.m62876aC(this.f58114Ij.m62294lX());
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mK */
    public final void mo62539mK() {
        ViewGroup viewGroup = this.f58113IM;
        if (viewGroup == null || this.f57954HC == null) {
            return;
        }
        viewGroup.setVisibility(0);
        C14552c.m67139b(this.f57954HC.mAdTemplate, 185, (JSONObject) null);
        C14164a.m65237zA().m65239cl(185);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mL */
    public final void mo62540mL() {
        float fM69015dK = C15133b.m69015dK(this.f57954HC.mAdTemplate);
        boolean zM69046dZ = C15133b.m69046dZ(C15136e.m69168eO(this.f57954HC.mAdTemplate));
        boolean zM69086ea = C15133b.m69086ea(C15136e.m69168eO(this.f57954HC.mAdTemplate));
        C15044d c15044d = this.f58115hu;
        if (c15044d == null) {
            C15044d c15044d2 = new C15044d(zM69046dZ, fM69015dK);
            this.f58115hu = c15044d2;
            c15044d2.m68504bG(zM69086ea);
            this.f58115hu.m68503a(this);
            return;
        }
        c15044d.m68507m(fM69015dK);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mM */
    public final void mo62541mM() {
        C15044d c15044d = this.f58115hu;
        if (c15044d != null) {
            c15044d.m68505cb(getContext());
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mN */
    public final void mo62542mN() {
        C15044d c15044d = this.f58115hu;
        if (c15044d != null) {
            c15044d.m68506cc(getContext());
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: fY */
    public final void mo62536fY() {
        this.f58112IG.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.o.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewOnClickListenerC13532o.this.f58112IG.m62878od();
            }
        });
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: j */
    public final void mo62537j(int i, String str) {
        TextView textView = this.f58111ID;
        if (textView != null) {
            if (i == 2) {
                textView.setText(str);
                return;
            }
            textView.setText("或点击" + str);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C14994c.m68247d("SplashShakePresenter", "onUnbind");
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62337b(this);
        }
        KsShakeView ksShakeView = this.f58112IG;
        if (ksShakeView != null) {
            ksShakeView.m62879oe();
        }
    }

    @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
    /* JADX INFO: renamed from: a */
    public final void mo59569a(final double d) {
        boolean zM63143pG = AlertDialogC13602b.m63143pG();
        if (!this.f57954HC.f57892GP.mo65465Ae() || zM63143pG) {
            return;
        }
        this.f58112IG.m62877b(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.splashscreen.presenter.o.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ViewOnClickListenerC13532o viewOnClickListenerC13532o = ViewOnClickListenerC13532o.this;
                C13501h c13501h = viewOnClickListenerC13532o.f57954HC;
                if (c13501h != null) {
                    c13501h.m62329a(1, viewOnClickListenerC13532o.getContext(), 157, 1, new C13501h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.o.3.1
                        @Override // com.kwad.components.p890ad.splashscreen.C13501h.a
                        /* JADX INFO: renamed from: b */
                        public final void mo62353b(@NonNull C14554b c14554b) {
                            c14554b.m67246j(d);
                        }
                    });
                }
                ViewOnClickListenerC13532o.this.f58112IG.m62878od();
            }
        });
        C15599by.m71275a(getContext(), this.f58116hw);
        mo62542mN();
    }

    @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
    /* JADX INFO: renamed from: cj */
    public final void mo59570cj() {
        C14552c.m67163cw(this.f57954HC.mAdTemplate);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C13501h c13501h;
        AdTemplate adTemplate;
        C14994c.m68247d("SplashShakePresenter", "onClick: " + view);
        if (!view.equals(this.f58112IG) || (c13501h = this.f57954HC) == null || (adTemplate = c13501h.mAdTemplate) == null || !C15133b.m69123es(C15136e.m69168eO(adTemplate))) {
            return;
        }
        this.f57954HC.m62338c(1, getContext(), 158, 1);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        C13501h c13501h;
        C14994c.m68247d("SplashShakePresenter", "onSingleTap: " + view);
        if (C15133b.m69123es(C15136e.m69168eO(this.f57954HC.mAdTemplate)) && (c13501h = this.f57954HC) != null) {
            c13501h.m62338c(1, getContext(), 158, 1);
        }
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        C13501h c13501h;
        C14994c.m68247d("SplashShakePresenter", "onSlide: enableSlickClick: " + this.f58110Hs);
        if (SlideConvertHelper.m68772a(this.f57954HC.mAdTemplate, f, f2, f3, f4) && (c13501h = this.f57954HC) != null) {
            c13501h.m62338c(1, view.getContext(), 153, 1);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13500g
    /* JADX INFO: renamed from: mc */
    public final void mo62320mc() {
        C15044d c15044d = this.f58115hu;
        if (c15044d != null) {
            c15044d.m68506cc(getContext());
        }
    }
}
