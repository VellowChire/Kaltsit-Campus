package p007cj.mobile;

import android.content.Context;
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
public final class _gt extends _aq {

    /* JADX INFO: renamed from: _s */
    public TextView f1265_s;

    /* JADX INFO: renamed from: _t */
    public ImageView f1266_t;

    /* JADX INFO: renamed from: _u */
    public ImageView f1267_u;

    /* JADX INFO: renamed from: _v */
    public ImageView f1268_v;

    /* JADX INFO: renamed from: cj.mobile._gt$_a */
    public class C1572_a implements _d0 {
        public C1572_a() {
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo397_a() {
            _gt.this.setVisibility(0);
            InterfaceC1695_v interfaceC1695_v = _gt.this.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo415_a();
            }
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo398_a(Exception exc) {
            _gt _gtVar = _gt.this;
            InterfaceC1695_v interfaceC1695_v = _gtVar.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo416_a(_gtVar, PtgErrorCode.SDK_RESOURCE_ERROR, exc);
            }
        }
    }

    public _gt(Context context) {
        super(context);
    }

    @Override // p007cj.mobile._aq
    /* JADX INFO: renamed from: _a */
    public final void mo399_a(int i) {
        if (this.f289_f == null || this.f290_g == null || this.f291_h == null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((i - ScreenUtils.dp2px(30.0f)) / 3, -2);
        this.f289_f.setLayoutParams(layoutParams);
        this.f290_g.setLayoutParams(layoutParams);
        this.f291_h.setLayoutParams(layoutParams);
    }

    @Override // p007cj.mobile._ap
    /* JADX INFO: renamed from: _a */
    public final void mo396_a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C1244R.layout.fw_native_view_three_image, (ViewGroup) null);
        this.f288_e = (ViewGroup) viewInflate.findViewById(C1244R.id.ptgRootView);
        this.f287_d = viewInflate.findViewById(C1244R.id.ptgImgClose);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C1244R.id.ptgShakeLayout);
        this.f294_k = linearLayout;
        this.f295_l = (PtgShakeView) linearLayout.findViewById(C1244R.id.ptgShakeIv);
        AdvertRatioLayout advertRatioLayout = (AdvertRatioLayout) viewInflate.findViewById(C1244R.id.ptgCoverLayout1);
        this.f289_f = advertRatioLayout;
        advertRatioLayout.setRatio(this.f296_m);
        AdvertRatioLayout advertRatioLayout2 = (AdvertRatioLayout) viewInflate.findViewById(C1244R.id.ptgCoverLayout2);
        this.f290_g = advertRatioLayout2;
        advertRatioLayout2.setRatio(this.f296_m);
        AdvertRatioLayout advertRatioLayout3 = (AdvertRatioLayout) viewInflate.findViewById(C1244R.id.ptgCoverLayout3);
        this.f291_h = advertRatioLayout3;
        advertRatioLayout3.setRatio(this.f296_m);
        this.f1265_s = (TextView) viewInflate.findViewById(C1244R.id.ptgTvTitle);
        this.f1266_t = (ImageView) viewInflate.findViewById(C1244R.id.ptgImgCover1);
        this.f1267_u = (ImageView) viewInflate.findViewById(C1244R.id.ptgImgCover2);
        this.f1268_v = (ImageView) viewInflate.findViewById(C1244R.id.ptgImgCover3);
        _ox.m1075_a((ImageView) viewInflate.findViewById(C1244R.id.ptg_sdk_ad_logo_iv));
        addView(viewInflate, -1, -2);
    }

    @Override // p007cj.mobile._ap
    public void setAd(C1522_f c1522_f) {
        try {
            setVisibility(8);
            _aq.m410_a(c1522_f, this.f1265_s, true);
            m412_a(c1522_f, 0, this.f1266_t, this.f289_f, new C1572_a());
            m412_a(c1522_f, 1, this.f1267_u, this.f290_g, null);
            m412_a(c1522_f, 2, this.f1268_v, this.f291_h, null);
        } catch (Exception e) {
            InterfaceC1695_v interfaceC1695_v = this.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo416_a(this, PtgErrorCode.SDK_RESOURCE_ERROR, e);
            }
        }
    }
}
