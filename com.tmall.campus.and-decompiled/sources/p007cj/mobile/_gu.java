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
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.mobile.p012fw.component.widgets.PtgShakeView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _gu extends _aq {

    /* JADX INFO: renamed from: _s */
    public TextView f1270_s;

    /* JADX INFO: renamed from: _t */
    public ImageView f1271_t;

    /* JADX INFO: renamed from: cj.mobile._gu$_a */
    public class C1573_a implements _d0 {
        public C1573_a() {
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo397_a() {
            _gu.this.setVisibility(0);
            InterfaceC1695_v interfaceC1695_v = _gu.this.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo415_a();
            }
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo398_a(Exception exc) {
            _gu _guVar = _gu.this;
            InterfaceC1695_v interfaceC1695_v = _guVar.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo416_a(_guVar, PtgErrorCode.SDK_RESOURCE_ERROR, exc);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._gu$_b */
    public class C1574_b implements _d0 {
        public C1574_b() {
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo397_a() {
            _gu.this.setVisibility(0);
            InterfaceC1695_v interfaceC1695_v = _gu.this.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo415_a();
            }
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo398_a(Exception exc) {
            _gu _guVar = _gu.this;
            InterfaceC1695_v interfaceC1695_v = _guVar.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo416_a(_guVar, PtgErrorCode.SDK_RESOURCE_ERROR, exc);
            }
        }
    }

    public _gu(Context context) {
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
        View viewInflate = LayoutInflater.from(context).inflate(C1244R.layout.fw_native_view_top_image, (ViewGroup) null);
        this.f288_e = (ViewGroup) viewInflate.findViewById(C1244R.id.ptgRootView);
        this.f287_d = viewInflate.findViewById(C1244R.id.ptgImgClose);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C1244R.id.ptgShakeLayout);
        this.f294_k = linearLayout;
        this.f295_l = (PtgShakeView) linearLayout.findViewById(C1244R.id.ptgShakeIv);
        AdvertRatioLayout advertRatioLayout = (AdvertRatioLayout) viewInflate.findViewById(C1244R.id.ptgCoverLayout);
        this.f289_f = advertRatioLayout;
        advertRatioLayout.setRatio(this.f296_m);
        this.f1270_s = (TextView) viewInflate.findViewById(C1244R.id.ptgTvTitle);
        this.f1271_t = (ImageView) viewInflate.findViewById(C1244R.id.ptgImgSource);
        this.f292_i = (ImageView) viewInflate.findViewById(C1244R.id.ptgImgCover);
        PtgVideoView ptgVideoView = (PtgVideoView) viewInflate.findViewById(C1244R.id.ptgVideoView);
        this.f293_j = ptgVideoView;
        ptgVideoView.setVideoRatio(this.f296_m);
        _ox.m1075_a((ImageView) viewInflate.findViewById(C1244R.id.ptg_sdk_ad_logo_iv));
        addView(viewInflate, -1, -2);
    }

    @Override // p007cj.mobile._ap
    public void setAd(C1522_f c1522_f) {
        try {
            setVisibility(8);
            _aq.m410_a(c1522_f, this.f1270_s, false);
            ImageView imageView = this.f1271_t;
            if (c1522_f != null && imageView != null) {
                String strM645_i = c1522_f.m645_i();
                if (TextUtils.isEmpty(strM645_i)) {
                    imageView.setVisibility(8);
                } else {
                    imageView.setVisibility(0);
                    _ev.m635_a(strM645_i, imageView);
                }
            }
            if (c1522_f.m656_t()) {
                m411_a(c1522_f, this.f296_m, new C1573_a());
            } else {
                m412_a(c1522_f, 0, this.f292_i, this.f289_f, new C1574_b());
            }
        } catch (Exception e) {
            InterfaceC1695_v interfaceC1695_v = this.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo416_a(this, PtgErrorCode.SDK_RESOURCE_ERROR, e);
            }
        }
    }
}
