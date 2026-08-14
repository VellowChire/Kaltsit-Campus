package com.kwad.components.p890ad.interstitial.p926f;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.core.widget.C14209e;
import com.kwad.components.p890ad.interstitial.p922b.C13182b;
import com.kwad.components.p890ad.p907e.C13101b;
import com.kwad.components.p890ad.widget.KsPriceView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13201g extends C13196b {

    /* JADX INFO: renamed from: nT */
    private static int f56093nT = 4;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: mN */
    private C13197c f56094mN;

    /* JADX INFO: renamed from: nR */
    private a f56095nR = new a();

    /* JADX INFO: renamed from: nS */
    private b f56096nS = new b();

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.C13196b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13197c c13197c = (C13197c) m70400SB();
        this.f56094mN = c13197c;
        AdTemplate adTemplate = c13197c.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        this.f56095nR.f56097nU = (ImageView) this.f56094mN.f56006mO.findViewById(C14385R.id.ksad_app_icon);
        this.f56095nR.f56098nV = (TextView) this.f56094mN.f56006mO.findViewById(C14385R.id.ksad_app_title);
        this.f56095nR.f56099nW = (TextView) this.f56094mN.f56006mO.findViewById(C14385R.id.ksad_app_desc);
        this.f56095nR.f56100nX = (KsPriceView) this.f56094mN.f56006mO.findViewById(C14385R.id.ksad_product_price);
        m60424d(this.mAdInfo);
        m60423a(this.f56095nR, this.f56096nS, this.mAdInfo, this.mAdTemplate);
    }

    /* JADX INFO: renamed from: a */
    private void m60423a(a aVar, b bVar, AdInfo adInfo, AdTemplate adTemplate) {
        ImageView imageView = aVar.f56097nU;
        if (!TextUtils.isEmpty(bVar.getAppIconUrl())) {
            imageView.setVisibility(0);
            if (C15132a.m68941co(adInfo) == 2) {
                KSImageLoader.loadCircleIcon(imageView, bVar.getAppIconUrl(), getContext().getResources().getDrawable(C14385R.drawable.ksad_default_app_icon));
            } else {
                imageView.setImageResource(C14385R.drawable.ksad_default_app_icon);
                KSImageLoader.loadWithRadius(imageView, bVar.getAppIconUrl(), adTemplate, f56093nT);
            }
        } else {
            imageView.setVisibility(8);
        }
        aVar.f56098nV.setText(bVar.m60437eG());
        if (!C13182b.m60214dU() || C15132a.m68941co(adInfo) != 3) {
            aVar.f56099nW.setText(bVar.m60438eH());
        } else {
            aVar.f56100nX.m62940d(bVar.getPrice(), bVar.m60439eI(), true);
            aVar.f56100nX.setVisibility(0);
            aVar.f56099nW.setVisibility(8);
            m60425eF();
        }
        this.f56094mN.f56006mO.m60475f(bVar.m60440eJ(), 0);
    }

    /* JADX INFO: renamed from: d */
    private void m60424d(AdInfo adInfo) {
        if (C15132a.m68941co(adInfo) == 2) {
            this.f56096nS.m60441y(C15132a.m68922cV(adInfo));
            this.f56096nS.m60442z(C15132a.m68947cu(adInfo));
            CharSequence charSequenceM68843b = C15132a.m68843b(adInfo, C14209e.aww);
            if (TextUtils.isEmpty(charSequenceM68843b)) {
                charSequenceM68843b = C15132a.m68921cU(adInfo);
            }
            this.f56096nS.m60436a(charSequenceM68843b);
            if (C15132a.m68918cR(adInfo)) {
                this.f56096nS.m60435B(C13101b.m59526aH());
                return;
            } else {
                this.f56096nS.m60435B(C13101b.m59529aK());
                return;
            }
        }
        if (C13182b.m60214dU() && C15132a.m68941co(adInfo) == 3) {
            AdProductInfo adProductInfoM68963dc = C15132a.m68963dc(adInfo);
            this.f56096nS.m60441y(adProductInfoM68963dc.icon);
            this.f56096nS.m60442z(adProductInfoM68963dc.name);
            this.f56096nS.m60434A(adProductInfoM68963dc.originPrice);
            this.f56096nS.setPrice(adProductInfoM68963dc.price);
            this.f56096nS.m60435B(C13101b.m59527aI());
            return;
        }
        if (C15132a.m68802aL(adInfo)) {
            this.f56096nS.m60441y(C15132a.m68948cv(adInfo));
            if (!TextUtils.isEmpty(C15132a.m68792aB(adInfo))) {
                this.f56096nS.m60442z(C15132a.m68792aB(adInfo));
            } else if (!TextUtils.isEmpty(adInfo.advertiserInfo.adAuthorText)) {
                this.f56096nS.m60442z(adInfo.advertiserInfo.adAuthorText);
            } else {
                this.f56096nS.m60442z(getContext().getString(C14385R.string.ksad_ad_default_username_normal));
            }
            this.f56096nS.m60436a(C15132a.m68791aA(adInfo));
            this.f56096nS.m60435B(C15132a.m68801aK(adInfo));
            return;
        }
        this.f56096nS.m60441y(C15132a.m68948cv(adInfo));
        if (!TextUtils.isEmpty(C15132a.m68794aD(adInfo))) {
            this.f56096nS.m60442z(C15132a.m68794aD(adInfo));
        } else if (!TextUtils.isEmpty(adInfo.advertiserInfo.adAuthorText)) {
            this.f56096nS.m60442z(adInfo.advertiserInfo.adAuthorText);
        } else {
            this.f56096nS.m60442z(getContext().getString(C14385R.string.ksad_ad_default_username_normal));
        }
        this.f56096nS.m60436a(C15132a.m68791aA(adInfo));
        this.f56096nS.m60435B(C15132a.m68801aK(adInfo));
    }

    /* JADX INFO: renamed from: eF */
    private void m60425eF() {
        View viewFindViewById = this.f56094mN.f56006mO.findViewById(C14385R.id.ksad_ad_desc_layout);
        View viewFindViewById2 = this.f56094mN.f56006mO.findViewById(C14385R.id.ksad_space);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.weight = 2.68f;
        viewFindViewById.setLayoutParams(layoutParams);
        viewFindViewById2.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.g$a */
    public static class a {

        /* JADX INFO: renamed from: nU */
        private ImageView f56097nU;

        /* JADX INFO: renamed from: nV */
        private TextView f56098nV;

        /* JADX INFO: renamed from: nW */
        private TextView f56099nW;

        /* JADX INFO: renamed from: nX */
        private KsPriceView f56100nX;
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.g$b */
    public static class b {
        private String appIconUrl;

        /* JADX INFO: renamed from: nY */
        private String f56101nY;

        /* JADX INFO: renamed from: nZ */
        private CharSequence f56102nZ;

        /* JADX INFO: renamed from: oa */
        private String f56103oa;

        /* JADX INFO: renamed from: ob */
        private String f56104ob;
        private String price;

        public final String getAppIconUrl() {
            return this.appIconUrl;
        }

        /* JADX INFO: renamed from: y */
        public final void m60441y(String str) {
            this.appIconUrl = str;
        }

        /* JADX INFO: renamed from: eG */
        public final String m60437eG() {
            return this.f56101nY;
        }

        /* JADX INFO: renamed from: z */
        public final void m60442z(String str) {
            this.f56101nY = str;
        }

        /* JADX INFO: renamed from: eH */
        public final CharSequence m60438eH() {
            return this.f56102nZ;
        }

        /* JADX INFO: renamed from: a */
        public final void m60436a(CharSequence charSequence) {
            this.f56102nZ = charSequence;
        }

        /* JADX INFO: renamed from: eI */
        public final String m60439eI() {
            return this.f56103oa;
        }

        /* JADX INFO: renamed from: A */
        public final void m60434A(String str) {
            this.f56103oa = str;
        }

        public final String getPrice() {
            return this.price;
        }

        public final void setPrice(String str) {
            this.price = str;
        }

        /* JADX INFO: renamed from: eJ */
        public final String m60440eJ() {
            return this.f56104ob;
        }

        /* JADX INFO: renamed from: B */
        public final void m60435B(String str) {
            this.f56104ob = str;
        }
    }
}
