package p007cj.mobile;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.p012fw.component.base.AdvertRatioLayout;
import p007cj.mobile.p012fw.component.widgets.PtgShakeView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _af extends _aq {

    /* JADX INFO: renamed from: _s */
    public ImageView f255_s;

    public _af(Context context) {
        super(context);
    }

    @Override // p007cj.mobile._ap
    /* JADX INFO: renamed from: _a */
    public final void mo396_a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C1244R.layout.fw_banner_view_image, (ViewGroup) null);
        this.f288_e = (ViewGroup) viewInflate.findViewById(C1244R.id.ptgRootView);
        this.f287_d = viewInflate.findViewById(C1244R.id.ptgImgClose);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C1244R.id.ptgShakeLayout);
        this.f294_k = linearLayout;
        this.f295_l = (PtgShakeView) linearLayout.findViewById(C1244R.id.ptgShakeIv);
        AdvertRatioLayout advertRatioLayout = (AdvertRatioLayout) viewInflate.findViewById(C1244R.id.ptgCoverLayout);
        this.f289_f = advertRatioLayout;
        advertRatioLayout.setRatio(this.f296_m);
        this.f255_s = (ImageView) viewInflate.findViewById(C1244R.id.ptgImgCover);
        _ox.m1075_a((ImageView) viewInflate.findViewById(C1244R.id.ptg_sdk_ad_logo_iv));
        addView(viewInflate, -1, -2);
    }

    @Override // p007cj.mobile._ap
    public void setAd(C1522_f c1522_f) {
        try {
            setVisibility(8);
            AdSlot adSlot = this.f285_b;
            if (adSlot != null) {
                setAdvertColor(adSlot.getExpressViewColor());
            }
            m412_a(c1522_f, 0, this.f255_s, this.f289_f, new C1454_a());
        } catch (Exception e) {
            InterfaceC1695_v interfaceC1695_v = this.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo416_a(this, PtgErrorCode.SDK_RESOURCE_ERROR, e);
            }
        }
    }

    public void setAdvertColor(String str) {
        int color;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            color = Color.parseColor(str);
        } catch (Exception unused) {
            color = Color.parseColor("#FFFFFF");
        }
        this.f288_e.setBackgroundColor(color);
    }

    /* JADX INFO: renamed from: cj.mobile._af$_a */
    public class C1454_a implements _d0 {
        public C1454_a() {
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo398_a(Exception exc) {
            _af _afVar = _af.this;
            InterfaceC1695_v interfaceC1695_v = _afVar.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo416_a(_afVar, PtgErrorCode.SDK_RESOURCE_ERROR, exc);
            }
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo397_a() {
            _af.this.setVisibility(0);
            InterfaceC1695_v interfaceC1695_v = _af.this.f284_a;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo415_a();
            }
        }
    }
}
