package com.kwad.components.p890ad.interstitial.p929h;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.interstitial.p922b.C13182b;
import com.kwad.components.p890ad.p907e.C13101b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.h.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13207d extends KSFrameLayout implements InterfaceC15645d {

    /* JADX INFO: renamed from: fT */
    private KSFrameLayout f56126fT;

    /* JADX INFO: renamed from: gQ */
    private ImageView f56127gQ;

    /* JADX INFO: renamed from: ia */
    private TextView f56128ia;

    /* JADX INFO: renamed from: ik */
    private ImageView f56129ik;
    private AdTemplate mAdTemplate;
    private KsLogoView mLogoView;

    /* JADX INFO: renamed from: ns */
    private KSFrameLayout f56130ns;

    /* JADX INFO: renamed from: oE */
    private String f56131oE;

    /* JADX INFO: renamed from: oF */
    @Nullable
    private View f56132oF;

    /* JADX INFO: renamed from: oG */
    private ImageView f56133oG;

    /* JADX INFO: renamed from: oH */
    private TextProgressBar f56134oH;

    /* JADX INFO: renamed from: oI */
    private ViewGroup f56135oI;

    /* JADX INFO: renamed from: oJ */
    private ViewGroup f56136oJ;

    /* JADX INFO: renamed from: oK */
    private ImageView f56137oK;

    /* JADX INFO: renamed from: oL */
    private View f56138oL;

    /* JADX INFO: renamed from: oM */
    private View f56139oM;

    /* JADX INFO: renamed from: oN */
    private TextView f56140oN;

    /* JADX INFO: renamed from: oO */
    private ImageView f56141oO;

    /* JADX INFO: renamed from: oP */
    private TextView f56142oP;

    /* JADX INFO: renamed from: oQ */
    private TextView f56143oQ;

    /* JADX INFO: renamed from: oR */
    private TextView f56144oR;

    /* JADX INFO: renamed from: oS */
    private TextProgressBar f56145oS;

    /* JADX INFO: renamed from: oT */
    private TextView f56146oT;

    /* JADX INFO: renamed from: oU */
    private InterfaceC13208e f56147oU;

    /* JADX INFO: renamed from: oV */
    private final a f56148oV;

    /* JADX INFO: renamed from: oW */
    private boolean f56149oW;

    public C13207d(@NonNull Context context, a aVar) {
        int i;
        super(context);
        this.f56131oE = "%s秒后进入试玩页";
        this.f56149oW = false;
        this.f56148oV = aVar;
        if (aVar.m60487fs()) {
            i = C14385R.layout.ksad_interstitial_native_above;
        } else {
            i = C14385R.layout.ksad_interstitial_native;
        }
        C15668m.inflate(context, i, this);
        m60466t(aVar.f56151oY);
    }

    /* JADX INFO: renamed from: t */
    private void m60466t(boolean z) {
        setClickable(true);
        this.f56130ns = (KSFrameLayout) findViewById(C14385R.id.ksad_interstitial_native_container);
        this.f56126fT = (KSFrameLayout) findViewById(C14385R.id.ksad_interstitial_native_video_container);
        this.f56132oF = findViewById(C14385R.id.ksad_interstitial_full_bg);
        this.f56133oG = (ImageView) findViewById(C14385R.id.ksad_interstitial_tail_frame);
        this.f56129ik = (ImageView) findViewById(C14385R.id.ksad_video_first_frame_container);
        this.mLogoView = (KsLogoView) findViewById(C14385R.id.ksad_ad_interstitial_logo);
        this.f56135oI = (ViewGroup) findViewById(C14385R.id.ksad_interstitial_playing);
        this.f56136oJ = (ViewGroup) findViewById(C14385R.id.ksad_interstitial_play_end);
        this.f56134oH = (TextProgressBar) findViewById(C14385R.id.ksad_interstitial_download_btn);
        this.f56138oL = findViewById(C14385R.id.ksad_interstitial_close_outer);
        TextProgressBar textProgressBar = this.f56134oH;
        if (textProgressBar != null) {
            textProgressBar.setTextDimen(C14445a.m66635a(getContext(), 10.0f));
            this.f56134oH.setTextColor(-1);
        }
        this.f56137oK = (ImageView) findViewById(C14385R.id.ksad_interstitial_mute);
        this.f56140oN = (TextView) findViewById(C14385R.id.ksad_interstitial_count_down);
        this.f56141oO = (ImageView) findViewById(C14385R.id.ksad_interstitial_logo);
        this.f56143oQ = (TextView) findViewById(C14385R.id.ksad_interstitial_name);
        this.f56144oR = (TextView) findViewById(C14385R.id.ksad_interstitial_desc);
        this.f56145oS = (TextProgressBar) findViewById(C14385R.id.ksad_app_download_btn);
        this.f56139oM = findViewById(C14385R.id.ksad_ad_download_container);
        this.f56127gQ = (ImageView) findViewById(C14385R.id.ksad_app_icon);
        this.f56142oP = (TextView) findViewById(C14385R.id.ksad_app_title);
        this.f56128ia = (TextView) findViewById(C14385R.id.ksad_app_desc);
        new GestureDetectorOnGestureListenerC15649h(this, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56129ik, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56134oH, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56145oS, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56138oL, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56136oJ, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56140oN, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56139oM, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56127gQ, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56142oP, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56128ia, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56141oO, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56143oQ, this);
        new GestureDetectorOnGestureListenerC15649h(this.f56144oR, this);
        this.f56137oK.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.interstitial.h.d.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C13207d.this.f56137oK.setSelected(!C13207d.this.f56137oK.isSelected());
                if (C13207d.this.f56147oU != null) {
                    C13207d.this.f56147oU.mo60402p(C13207d.this.f56137oK.isSelected());
                }
            }
        });
        this.f56146oT = (TextView) findViewById(C14385R.id.ksad_interstitial_playable_timer);
        m60461a(this.f56126fT, z);
        if (C15564as.isOrientationPortrait()) {
            return;
        }
        m60465fl();
    }

    /* JADX INFO: renamed from: a */
    private void m60461a(KSFrameLayout kSFrameLayout, boolean z) {
        kSFrameLayout.setClickable(true);
        new GestureDetectorOnGestureListenerC15649h(kSFrameLayout, this);
        this.f56126fT.setWidthBasedRatio(!z);
    }

    public final void setViewListener(InterfaceC13208e interfaceC13208e) {
        this.f56147oU = interfaceC13208e;
    }

    /* JADX INFO: renamed from: c */
    public final void m60472c(String str, AdTemplate adTemplate) {
        if (C15592br.isNullString(str)) {
            return;
        }
        this.f56129ik.setImageDrawable(null);
        KSImageLoader.loadImage(this.f56129ik, str, adTemplate);
    }

    /* JADX INFO: renamed from: L */
    public final void m60468L(AdTemplate adTemplate) {
        this.mLogoView.m65454bl(adTemplate);
    }

    /* JADX INFO: renamed from: d */
    public final void m60473d(boolean z, boolean z2) {
        ImageView imageView = this.f56129ik;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
            this.f56129ik.setClickable(z2);
        }
    }

    public final void setAdTemplate(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    /* JADX INFO: renamed from: fl */
    private void m60465fl() {
        m60460a(this.f56141oO, 40, 40);
        m60460a(this.f56145oS, 130, 30);
        this.f56143oQ.setTextSize(14.0f);
        m60464e(this.f56145oS, 11);
        m60464e(this.f56143oQ, 7);
        m60464e(this.f56144oR, 7);
    }

    /* JADX INFO: renamed from: a */
    private void m60460a(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = C14445a.m66635a(getContext(), i);
        layoutParams.height = C14445a.m66635a(getContext(), i2);
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: e */
    private void m60464e(View view, int i) {
        C14445a.m66650c(view, 0, C14445a.m66635a(getContext(), i), 0, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m60470a(AdTemplate adTemplate, AdInfo adInfo) {
        this.f56141oO.setImageResource(C14385R.drawable.ksad_default_app_icon);
        if (C15132a.m68942cp(adInfo) == 2) {
            KSImageLoader.loadCircleIcon(this.f56141oO, C15132a.m68922cV(adInfo), getContext().getResources().getDrawable(C14385R.drawable.ksad_default_app_icon));
            this.f56143oQ.setText(C15132a.m68947cu(adInfo));
            this.f56144oR.setText(C15132a.m68791aA(adInfo));
            if (C15132a.m68918cR(adInfo)) {
                this.f56145oS.m64365e(C13101b.m59526aH(), 0);
                return;
            } else {
                this.f56145oS.m64365e(C13101b.m59529aK(), 0);
                return;
            }
        }
        if (C13182b.m60214dU() && C15132a.m68942cp(adInfo) == 3) {
            AdProductInfo adProductInfoM68963dc = C15132a.m68963dc(adInfo);
            KSImageLoader.loadWithRadius(this.f56141oO, adProductInfoM68963dc.icon, adTemplate, 4);
            this.f56143oQ.setText(adProductInfoM68963dc.name);
            this.f56144oR.setVisibility(8);
            this.f56145oS.m64365e(C13101b.m59527aI(), 0);
            return;
        }
        if (C15132a.m68802aL(adInfo)) {
            KSImageLoader.loadWithRadius(this.f56141oO, C15132a.m68948cv(adInfo), adTemplate, 4);
            this.f56143oQ.setText(C15132a.m68792aB(adInfo));
            this.f56144oR.setText(C15132a.m68791aA(adInfo));
            this.f56145oS.m64365e(C15132a.m68801aK(adInfo), 0);
            return;
        }
        KSImageLoader.loadWithRadius(this.f56141oO, C15136e.m69173eT(adTemplate), adTemplate, 4);
        this.f56143oQ.setText(C15132a.m68945cs(adInfo));
        this.f56144oR.setText(C15132a.m68791aA(adInfo));
        this.f56145oS.m64365e(C15132a.m68801aK(adInfo), 0);
    }

    /* JADX INFO: renamed from: u */
    public final void m60481u(boolean z) {
        ViewGroup viewGroup = this.f56135oI;
        if (viewGroup != null) {
            viewGroup.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m60482v(boolean z) {
        ImageView imageView = this.f56137oK;
        if (imageView != null) {
            imageView.setSelected(z);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m60467C(String str) {
        TextView textView = this.f56140oN;
        if (textView == null) {
            return;
        }
        if (str != null) {
            textView.setText(str);
        }
        if (!this.f56148oV.f56152oZ || this.f56149oW || this.f56140oN.getVisibility() == 0) {
            return;
        }
        this.f56140oN.setVisibility(0);
    }

    /* JADX INFO: renamed from: fm */
    public final void m60476fm() {
        TextView textView = this.f56140oN;
        if (textView != null) {
            textView.setVisibility(8);
            this.f56149oW = true;
        }
    }

    /* JADX INFO: renamed from: fn */
    public final void m60477fn() {
        View view = this.f56138oL;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m60475f(String str, int i) {
        TextProgressBar textProgressBar = this.f56134oH;
        if (textProgressBar != null) {
            textProgressBar.m64365e(str, 0);
        }
        TextProgressBar textProgressBar2 = this.f56145oS;
        if (textProgressBar2 != null) {
            textProgressBar2.m64365e(str, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m60471b(boolean z, int i) {
        TextView textView = this.f56146oT;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        if (i >= 0) {
            this.f56146oT.setText(String.format(this.f56131oE, String.valueOf(i)));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m60469a(float f, TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a) {
        this.f56126fT.setRatio(f);
        this.f56126fT.addView(textureViewSurfaceTextureListenerC15175a);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textureViewSurfaceTextureListenerC15175a.getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.gravity = 17;
        textureViewSurfaceTextureListenerC15175a.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: fo */
    public final void m60478fo() {
        m60481u(false);
        this.f56136oJ.setVisibility(0);
        this.f56133oG.setVisibility(0);
    }

    /* JADX INFO: renamed from: fp */
    public final void m60479fp() {
        this.f56136oJ.setVisibility(8);
        this.f56133oG.setVisibility(8);
        m60481u(true);
    }

    /* JADX INFO: renamed from: fq */
    public final boolean m60480fq() {
        ViewGroup viewGroup = this.f56136oJ;
        return viewGroup != null && viewGroup.getVisibility() == 0;
    }

    @Nullable
    public final View getBlurBgView() {
        return this.f56132oF;
    }

    public final ImageView getTailFrameView() {
        return this.f56133oG;
    }

    /* JADX INFO: renamed from: f */
    public final void m60474f(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.width = i;
        marginLayoutParams.height = i2;
        setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: renamed from: d */
    private void m60463d(View view, boolean z) {
        InterfaceC13208e interfaceC13208e;
        InterfaceC13208e interfaceC13208e2;
        InterfaceC13208e interfaceC13208e3 = this.f56147oU;
        if (interfaceC13208e3 != null) {
            interfaceC13208e3.mo60403q(z);
            this.f56147oU.mo60387a(this.f56130ns);
        }
        if (view.equals(this)) {
            InterfaceC13208e interfaceC13208e4 = this.f56147oU;
            if (interfaceC13208e4 != null) {
                interfaceC13208e4.mo60391ep();
                return;
            }
            return;
        }
        if (view.equals(this.f56138oL)) {
            if (1 != this.f56148oV.m60486fr() || (interfaceC13208e2 = this.f56147oU) == null) {
                return;
            }
            interfaceC13208e2.mo60390eo();
            return;
        }
        if (view.equals(this.f56145oS)) {
            InterfaceC13208e interfaceC13208e5 = this.f56147oU;
            if (interfaceC13208e5 != null) {
                interfaceC13208e5.mo60392eq();
                return;
            }
            return;
        }
        if (view.equals(this.f56136oJ)) {
            InterfaceC13208e interfaceC13208e6 = this.f56147oU;
            if (interfaceC13208e6 != null) {
                interfaceC13208e6.mo60389eB();
                return;
            }
            return;
        }
        if (view.equals(this.f56134oH)) {
            InterfaceC13208e interfaceC13208e7 = this.f56147oU;
            if (interfaceC13208e7 != null) {
                interfaceC13208e7.mo60393er();
                return;
            }
            return;
        }
        if (view.equals(this.f56139oM)) {
            InterfaceC13208e interfaceC13208e8 = this.f56147oU;
            if (interfaceC13208e8 != null) {
                interfaceC13208e8.mo60396eu();
                return;
            }
            return;
        }
        if (view.equals(this.f56126fT)) {
            InterfaceC13208e interfaceC13208e9 = this.f56147oU;
            if (interfaceC13208e9 != null) {
                interfaceC13208e9.mo60394es();
                return;
            }
            return;
        }
        if (view.equals(this.f56129ik)) {
            InterfaceC13208e interfaceC13208e10 = this.f56147oU;
            if (interfaceC13208e10 != null) {
                interfaceC13208e10.mo60395et();
                return;
            }
            return;
        }
        if (view.equals(this.f56127gQ)) {
            InterfaceC13208e interfaceC13208e11 = this.f56147oU;
            if (interfaceC13208e11 != null) {
                interfaceC13208e11.mo60397ev();
                return;
            }
            return;
        }
        if (view.equals(this.f56142oP)) {
            InterfaceC13208e interfaceC13208e12 = this.f56147oU;
            if (interfaceC13208e12 != null) {
                interfaceC13208e12.mo60398ew();
                return;
            }
            return;
        }
        if (view.equals(this.f56128ia)) {
            InterfaceC13208e interfaceC13208e13 = this.f56147oU;
            if (interfaceC13208e13 != null) {
                interfaceC13208e13.mo60399ex();
                return;
            }
            return;
        }
        if (view.equals(this.f56141oO)) {
            InterfaceC13208e interfaceC13208e14 = this.f56147oU;
            if (interfaceC13208e14 != null) {
                interfaceC13208e14.mo60400ey();
                return;
            }
            return;
        }
        if (view.equals(this.f56143oQ)) {
            InterfaceC13208e interfaceC13208e15 = this.f56147oU;
            if (interfaceC13208e15 != null) {
                interfaceC13208e15.mo60401ez();
                return;
            }
            return;
        }
        if (!view.equals(this.f56144oR) || (interfaceC13208e = this.f56147oU) == null) {
            return;
        }
        interfaceC13208e.mo60388eA();
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        m60463d(view, true);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.mAdTemplate, f, f2, f3, f4)) {
            m60463d(view, false);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.h.d$a */
    public static class a {

        /* JADX INFO: renamed from: oY */
        private boolean f56151oY = false;

        /* JADX INFO: renamed from: oZ */
        private boolean f56152oZ = false;

        /* JADX INFO: renamed from: pa */
        private int f56153pa = 0;

        /* JADX INFO: renamed from: pb */
        private boolean f56154pb = true;

        /* JADX INFO: renamed from: w */
        public final void m60488w(boolean z) {
            this.f56151oY = z;
        }

        /* JADX INFO: renamed from: x */
        public final void m60489x(boolean z) {
            this.f56152oZ = z;
        }

        /* JADX INFO: renamed from: fr */
        public final int m60486fr() {
            return this.f56153pa;
        }

        /* JADX INFO: renamed from: ac */
        public final void m60485ac(int i) {
            this.f56153pa = i;
        }

        /* JADX INFO: renamed from: fs */
        public final boolean m60487fs() {
            return this.f56154pb;
        }

        /* JADX INFO: renamed from: y */
        public final void m60490y(boolean z) {
            this.f56154pb = z;
        }
    }
}
