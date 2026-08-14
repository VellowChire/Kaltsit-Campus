package com.kwad.components.p890ad.splashscreen.presenter;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.webview.tachikoma.p1046e.C14164a;
import com.kwad.components.p890ad.splashscreen.C13492d;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.InterfaceC13500g;
import com.kwad.components.p890ad.splashscreen.widget.KsRotateView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1117g.C15043c;
import com.kwad.sdk.core.p1117g.InterfaceC15041a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.m */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13530m extends AbstractC13526i implements View.OnClickListener, InterfaceC13500g, InterfaceC15041a {

    /* JADX INFO: renamed from: IA */
    private TextView f58064IA;

    /* JADX INFO: renamed from: Ie */
    private TextView f58065Ie;

    /* JADX INFO: renamed from: Ij */
    private C13492d f58066Ij;

    /* JADX INFO: renamed from: Iy */
    private View f58067Iy;

    /* JADX INFO: renamed from: Iz */
    private KsRotateView f58068Iz;

    /* JADX INFO: renamed from: hv */
    private C15043c f58069hv;
    private long mStartTime;

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13500g
    /* JADX INFO: renamed from: aw */
    public final void mo62319aw(int i) {
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    public final void initView() {
        this.mStartTime = SystemClock.elapsedRealtime();
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_rotate_layout);
        if (viewStub != null) {
            this.f58067Iy = viewStub.inflate();
        } else {
            this.f58067Iy = findViewById(C14385R.id.ksad_rotate_root);
        }
        this.f58064IA = (TextView) findViewById(C14385R.id.ksad_rotate_text);
        this.f58065Ie = (TextView) findViewById(C14385R.id.ksad_rotate_action);
        KsRotateView ksRotateView = (KsRotateView) findViewById(C14385R.id.ksad_rotate_view);
        this.f58068Iz = ksRotateView;
        ksRotateView.setOnClickListener(this);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mJ */
    public final void mo62538mJ() {
        AdTemplate adTemplate = this.f57954HC.mAdTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.f58066Ij = C13492d.m62287a(adTemplate, adInfoM69168eO, this.f57954HC.mApkDownloadHelper, 1);
        TextView textView = this.f58064IA;
        if (textView != null) {
            textView.setText(C15133b.m69030dR(adInfoM69168eO));
        }
        TextView textView2 = this.f58065Ie;
        if (textView2 != null) {
            textView2.setText("或点击" + this.f58066Ij.m62293lW());
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mK */
    public final void mo62539mK() {
        View view = this.f58067Iy;
        if (view == null || this.f57954HC == null) {
            return;
        }
        view.setVisibility(0);
        C14552c.m67139b(this.f57954HC.mAdTemplate, 184, (JSONObject) null);
        C14164a.m65237zA().m65239cl(184);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mL */
    public final void mo62540mL() {
        AdMatrixInfo.RotateInfo rotateInfoM69017dL = C15133b.m69017dL(this.f57954HC.mAdTemplate);
        C15043c c15043c = this.f58069hv;
        if (c15043c == null) {
            C15043c c15043c2 = new C15043c(rotateInfoM69017dL);
            this.f58069hv = c15043c2;
            c15043c2.m68490a(this);
            return;
        }
        c15043c.m68492b(rotateInfoM69017dL);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mM */
    public final void mo62541mM() {
        C15043c c15043c = this.f58069hv;
        if (c15043c != null) {
            c15043c.m68493cb(m62586mS());
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: mN */
    public final void mo62542mN() {
        C15043c c15043c = this.f58069hv;
        if (c15043c != null) {
            c15043c.m68494cc(m62586mS());
        }
    }

    @Nullable
    /* JADX INFO: renamed from: mS */
    private Context m62586mS() {
        Context context;
        View view;
        try {
            context = getContext();
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            context = null;
        }
        return (context != null || (view = this.f58067Iy) == null) ? context : view.getContext();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: fY */
    public final void mo62536fY() {
        KsRotateView ksRotateView = this.f58068Iz;
        if (ksRotateView == null) {
            return;
        }
        ksRotateView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.m.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewOnClickListenerC13530m.this.f58068Iz.m62925fY();
            }
        });
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i
    /* JADX INFO: renamed from: j */
    public final void mo62537j(int i, String str) {
        TextView textView = this.f58065Ie;
        if (textView != null) {
            if (i == 2) {
                textView.setText(str);
                return;
            }
            textView.setText("或点击" + str);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i, com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        View rootView = getRootView();
        if (rootView == null) {
            return;
        }
        rootView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.m.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13501h c13501h = ViewOnClickListenerC13530m.this.f57954HC;
                if (c13501h != null) {
                    c13501h.f57907He = SystemClock.elapsedRealtime() - ViewOnClickListenerC13530m.this.mStartTime;
                }
            }
        });
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62331a(this);
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.AbstractC13526i, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C14994c.m68247d("SplashRotatePresenter", "onUnbind");
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62337b(this);
        }
    }

    @Override // com.kwad.sdk.core.p1117g.InterfaceC15041a
    /* JADX INFO: renamed from: t */
    public final void mo59572t(final String str) {
        boolean zMo65465Ae = this.f57954HC.f57892GP.mo65465Ae();
        boolean zM63143pG = AlertDialogC13602b.m63143pG();
        if (!zMo65465Ae || zM63143pG) {
            return;
        }
        this.f58068Iz.m62926oc();
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62329a(1, m62586mS(), 161, 1, new C13501h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.m.3
                @Override // com.kwad.components.p890ad.splashscreen.C13501h.a
                /* JADX INFO: renamed from: b */
                public final void mo62353b(@NonNull C14554b c14554b) {
                    c14554b.m67232ef(str);
                }
            });
        }
        m62543mP();
        mo62542mN();
    }

    @Override // com.kwad.sdk.core.p1117g.InterfaceC15041a
    /* JADX INFO: renamed from: ck */
    public final void mo59571ck() {
        C14552c.m67163cw(this.f57954HC.mAdTemplate);
    }

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13500g
    /* JADX INFO: renamed from: mc */
    public final void mo62320mc() {
        C15043c c15043c = this.f58069hv;
        if (c15043c != null) {
            c15043c.m68494cc(m62586mS());
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f57954HC.m62338c(1, m62586mS(), 162, 1);
    }
}
