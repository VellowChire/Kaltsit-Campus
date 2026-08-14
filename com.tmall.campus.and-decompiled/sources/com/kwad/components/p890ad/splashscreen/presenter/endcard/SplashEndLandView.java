package com.kwad.components.p890ad.splashscreen.presenter.endcard;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.splashscreen.C13492d;
import com.kwad.components.p890ad.splashscreen.widget.CloseCountDownView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15558am;

/* JADX INFO: loaded from: classes5.dex */
public class SplashEndLandView extends FrameLayout {

    /* JADX INFO: renamed from: JL */
    private CloseCountDownView f57955JL;

    /* JADX INFO: renamed from: JM */
    private ViewGroup f57956JM;

    /* JADX INFO: renamed from: JN */
    private ViewGroup f57957JN;

    /* JADX INFO: renamed from: JO */
    private ImageView f57958JO;

    /* JADX INFO: renamed from: JP */
    private TextView f57959JP;

    /* JADX INFO: renamed from: JQ */
    private TextView f57960JQ;

    /* JADX INFO: renamed from: Kb */
    private ImageView f57961Kb;

    /* JADX INFO: renamed from: Kc */
    private TextView f57962Kc;

    /* JADX INFO: renamed from: Kd */
    private TextView f57963Kd;

    /* JADX INFO: renamed from: Ke */
    private TextView f57964Ke;

    /* JADX INFO: renamed from: Kf */
    private int f57965Kf;

    /* JADX INFO: renamed from: cI */
    private KsLogoView f57966cI;

    public SplashEndLandView(@NonNull Context context) {
        super(context);
        this.f57965Kf = 24;
    }

    public SplashEndLandView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57965Kf = 24;
    }

    public SplashEndLandView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f57965Kf = 24;
    }

    @RequiresApi(api = 21)
    public SplashEndLandView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f57965Kf = 24;
    }

    /* JADX INFO: renamed from: t */
    public final void m62467t(boolean z) {
        int i;
        if (z) {
            i = C14385R.layout.ksad_splash_end_card_area_land;
        } else {
            i = C14385R.layout.ksad_splash_end_card_area;
        }
        View.inflate(getContext(), i, this);
        this.f57961Kb = (ImageView) findViewById(C14385R.id.ksad_ad_endcard_title_view);
        this.f57956JM = (ViewGroup) findViewById(C14385R.id.ksad_splash_end_card_giftbox_view);
        this.f57958JO = (ImageView) findViewById(C14385R.id.ksad_ad_endcard_icon);
        this.f57959JP = (TextView) findViewById(C14385R.id.ksad_ad_endcard_appname);
        this.f57962Kc = (TextView) findViewById(C14385R.id.ksad_ad_endcard_appversion);
        this.f57960JQ = (TextView) findViewById(C14385R.id.ksad_ad_endcard_appdesc);
        this.f57966cI = (KsLogoView) findViewById(C14385R.id.ksad_ad_endcard_logo);
        this.f57963Kd = (TextView) findViewById(C14385R.id.ksad_ad_btn_title);
        this.f57964Ke = (TextView) findViewById(C14385R.id.ksad_ad_btn_sub_title);
        this.f57955JL = (CloseCountDownView) findViewById(C14385R.id.ksad_ad_endcard_close_root);
        this.f57957JN = (ViewGroup) findViewById(C14385R.id.ksad_splash_endcard_actionbar);
    }

    /* JADX INFO: renamed from: a */
    public final void m62462a(AdTemplate adTemplate, C13609d c13609d, float f) {
        m62460a(new C13521g(getContext(), f));
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.f57958JO.setImageResource(C14385R.drawable.ksad_default_app_icon);
        C14994c.m68247d("SplashEndLandView", "bindView, appIconRadius: " + this.f57965Kf);
        KSImageLoader.loadAppIcon(this.f57958JO, C15132a.m68948cv(adInfoM69168eO), adTemplate, this.f57965Kf);
        this.f57959JP.setText(C15132a.m68945cs(adInfoM69168eO));
        this.f57960JQ.setText(C15132a.m68791aA(adInfoM69168eO));
        this.f57966cI.m65454bl(adTemplate);
        if (!C15132a.m68802aL(adInfoM69168eO)) {
            this.f57963Kd.setText("点击查看");
            this.f57964Ke.setVisibility(0);
            this.f57964Ke.setText("跳转详情页/第三方应用");
        } else {
            m62461b(adTemplate, adInfoM69168eO, c13609d);
        }
        this.f57955JL.m62861a(adInfoM69168eO, f);
    }

    /* JADX INFO: renamed from: bz */
    public final void m62465bz() {
        CloseCountDownView closeCountDownView = this.f57955JL;
        if (closeCountDownView != null) {
            closeCountDownView.m62863bz();
        }
    }

    /* JADX INFO: renamed from: bA */
    public final void m62464bA() {
        CloseCountDownView closeCountDownView = this.f57955JL;
        if (closeCountDownView != null) {
            closeCountDownView.m62862bA();
        }
    }

    /* JADX INFO: renamed from: no */
    public final void m62466no() {
        CloseCountDownView closeCountDownView = this.f57955JL;
        if (closeCountDownView != null) {
            closeCountDownView.m62864cw();
        }
    }

    /* JADX INFO: renamed from: af */
    public final void m62463af(String str) {
        TextView textView = this.f57963Kd;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    public CloseCountDownView getCloseView() {
        return this.f57955JL;
    }

    public ViewGroup getGiftBoxView() {
        return this.f57956JM;
    }

    public ViewGroup getActionBarView() {
        return this.f57957JN;
    }

    public ImageView getAppIcon() {
        return this.f57958JO;
    }

    public TextView getAppName() {
        return this.f57959JP;
    }

    public TextView getAppDesc() {
        return this.f57960JQ;
    }

    /* JADX INFO: renamed from: b */
    private void m62461b(AdTemplate adTemplate, AdInfo adInfo, C13609d c13609d) {
        if (c13609d == null) {
            return;
        }
        String strM62289a = C13492d.m62289a(adTemplate, adInfo, c13609d.m63313qn(), 0);
        if (!TextUtils.isEmpty(strM62289a)) {
            this.f57963Kd.setText(strM62289a);
        } else {
            this.f57963Kd.setText(C15132a.m68801aK(adInfo));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m62460a(C13521g c13521g) {
        C15558am.m70977a(this.f57961Kb, c13521g.m62497np());
        C15558am.m70977a(this.f57956JM, c13521g.m62498nq());
        C15558am.m70977a(this.f57958JO, c13521g.m62499nr());
        C15558am.m70977a(this.f57957JN, c13521g.m62501nt());
        C15558am.m70977a(this.f57959JP, c13521g.m62502nu());
        C15558am.m70977a(this.f57962Kc, c13521g.m62503nv());
        C15558am.m70977a(this.f57960JQ, c13521g.m62504nw());
        C15558am.m70977a(this.f57955JL, c13521g.m62505nx());
        TextView textView = this.f57959JP;
        if (textView != null) {
            textView.setTextSize(0, c13521g.m62506ny());
        }
        TextView textView2 = this.f57962Kc;
        if (textView2 != null) {
            textView2.setTextSize(0, c13521g.m62507nz());
        }
        TextView textView3 = this.f57960JQ;
        if (textView3 != null) {
            textView3.setTextSize(0, c13521g.m62494nA());
        }
        TextView textView4 = this.f57963Kd;
        if (textView4 != null) {
            textView4.setTextSize(0, c13521g.m62495nB());
        }
        TextView textView5 = this.f57964Ke;
        if (textView5 != null) {
            textView5.setTextSize(0, c13521g.m62496nC());
        }
        this.f57965Kf = c13521g.m62500ns();
    }
}
