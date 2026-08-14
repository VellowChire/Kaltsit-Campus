package p007cj.mobile;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;
import p007cj.mobile.p012fw.component.base.AdvertRatioLayout;
import p007cj.mobile.p012fw.component.widgets.PtgShakeView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _aj extends _aq {

    /* JADX INFO: renamed from: _s */
    public TextView f268_s;

    /* JADX INFO: renamed from: _t */
    public TextView f269_t;

    /* JADX INFO: renamed from: _u */
    public ImageView f270_u;

    public _aj(Context context) {
        super(context);
    }

    @Override // p007cj.mobile._aq
    /* JADX INFO: renamed from: _a */
    public final void mo399_a(int i) {
        AdvertRatioLayout advertRatioLayout = this.f289_f;
        if (advertRatioLayout != null) {
            advertRatioLayout.setLayoutParams(new LinearLayout.LayoutParams(i - ScreenUtils.dp2px(20.0f), -2));
        }
    }

    @Override // p007cj.mobile._ap
    /* JADX INFO: renamed from: _a */
    public final void mo396_a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C1244R.layout.fw_banner_view_top_image, (ViewGroup) null);
        this.f288_e = (ViewGroup) viewInflate.findViewById(C1244R.id.ptgRootView);
        this.f287_d = viewInflate.findViewById(C1244R.id.ptgImgClose);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C1244R.id.ptgShakeLayout);
        this.f294_k = linearLayout;
        this.f295_l = (PtgShakeView) linearLayout.findViewById(C1244R.id.ptgShakeIv);
        AdvertRatioLayout advertRatioLayout = (AdvertRatioLayout) viewInflate.findViewById(C1244R.id.ptgCoverLayout);
        this.f289_f = advertRatioLayout;
        advertRatioLayout.setRatio(this.f296_m);
        this.f268_s = (TextView) viewInflate.findViewById(C1244R.id.ptgTvTitle);
        this.f269_t = (TextView) viewInflate.findViewById(C1244R.id.ptgTvSource);
        this.f270_u = (ImageView) viewInflate.findViewById(C1244R.id.ptgImgCover);
        _ox.m1075_a((ImageView) viewInflate.findViewById(C1244R.id.ptg_sdk_ad_logo_iv));
        addView(viewInflate, -1, -2);
    }

    @Override // p007cj.mobile._ap
    public void setAd(C1522_f c1522_f) {
        try {
            setVisibility(8);
            _aq.m410_a(c1522_f, this.f268_s, true);
            TextView textView = this.f269_t;
            if (c1522_f != null && textView != null) {
                if (TextUtils.isEmpty(c1522_f.m646_j())) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(c1522_f.m646_j());
                    textView.setVisibility(0);
                }
            }
            m412_a(c1522_f, 0, this.f270_u, this.f289_f, new C1458_a());
        } catch (Exception e) {
            InterfaceC1695_v interfaceC1695_v = this.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo416_a(this, PtgErrorCode.SDK_RESOURCE_ERROR, e);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._aj$_a */
    public class C1458_a implements _d0 {
        public C1458_a() {
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo398_a(Exception exc) {
            _aj _ajVar = _aj.this;
            InterfaceC1695_v interfaceC1695_v = _ajVar.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo416_a(_ajVar, PtgErrorCode.SDK_RESOURCE_ERROR, exc);
            }
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo397_a() {
            _aj.this.setVisibility(0);
            InterfaceC1695_v interfaceC1695_v = _aj.this.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo415_a();
            }
        }
    }
}
