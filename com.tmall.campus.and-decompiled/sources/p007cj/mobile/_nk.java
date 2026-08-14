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
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.mobile.p012fw.component.widgets.PtgShakeView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _nk extends _an {

    /* JADX INFO: renamed from: _f */
    public PtgVideoView f2121_f;

    /* JADX INFO: renamed from: _g */
    public LinearLayout f2122_g;

    /* JADX INFO: renamed from: _h */
    public PtgShakeView f2123_h;

    /* JADX INFO: renamed from: _i */
    public TextView f2124_i;

    /* JADX INFO: renamed from: cj.mobile._nk$_a */
    public class C1677_a implements _d0 {

        /* JADX INFO: renamed from: _a */
        public boolean f2125_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ C1522_f f2126_b;

        public C1677_a(C1522_f c1522_f) {
            this.f2126_b = c1522_f;
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo397_a() {
            InterfaceC1695_v interfaceC1695_v = _nk.this.f279_c;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo415_a();
            }
            Context context = _nk.this.getContext();
            _nk _nkVar = _nk.this;
            _b3.m447_a(context, _nkVar, this.f2126_b, _nkVar.f2121_f, _nkVar.f2124_i, _nkVar.f2122_g, _nkVar.f278_b);
        }

        @Override // p007cj.mobile._d0
        /* JADX INFO: renamed from: _a */
        public final void mo398_a(Exception exc) {
            _nk _nkVar = _nk.this;
            InterfaceC1695_v interfaceC1695_v = _nkVar.f279_c;
            if (interfaceC1695_v == null || this.f2125_a) {
                return;
            }
            this.f2125_a = true;
            interfaceC1695_v.mo416_a(_nkVar, PtgErrorCode.SDK_RESOURCE_ERROR, exc);
        }
    }

    public _nk(Context context) {
        super(context);
    }

    @Override // p007cj.mobile._an
    /* JADX INFO: renamed from: _a */
    public final void mo407_a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C1244R.layout.fw_splash_video_view, (ViewGroup) null);
        this.f277_a = viewInflate;
        PtgVideoView ptgVideoView = (PtgVideoView) viewInflate.findViewById(C1244R.id.ptgVideoView);
        this.f2121_f = ptgVideoView;
        ptgVideoView.setShowPlayButton(false);
        this.f2121_f.setSoundMarginTop(ScreenUtils.dp2px(30.0f));
        this.f2124_i = (TextView) this.f277_a.findViewById(C1244R.id.ptgSplashHotArea);
        this.f2122_g = (LinearLayout) this.f277_a.findViewById(C1244R.id.ptgSplashShakeLayout);
        this.f2123_h = (PtgShakeView) this.f277_a.findViewById(C1244R.id.ptgSplashShakeIv);
        _db.m558_a(this.f2124_i);
        addView(this.f277_a, -1, -1);
    }

    @Override // p007cj.mobile._an
    /* JADX INFO: renamed from: _c */
    public final void mo408_c() {
        super.mo408_c();
        PtgShakeView ptgShakeView = this.f2123_h;
        if (ptgShakeView != null) {
            ImageView imageView = ptgShakeView.f2889_a;
            if (imageView != null) {
                imageView.clearAnimation();
            }
            _mr _mrVar = ptgShakeView.f2892_d;
            if (_mrVar != null) {
                _mrVar.cancel();
                ptgShakeView.f2892_d = null;
            }
        }
        PtgVideoView ptgVideoView = this.f2121_f;
        if (ptgVideoView != null) {
            ptgVideoView.m1252_b();
            this.f2121_f = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PtgVideoView ptgVideoView = this.f2121_f;
        if (ptgVideoView != null) {
            ptgVideoView.m1252_b();
            this.f2121_f = null;
        }
    }

    @Override // p007cj.mobile._an
    public void setAd(C1522_f c1522_f) {
        Exception exc;
        C1677_a c1677_a = new C1677_a(c1522_f);
        if (c1522_f == null || this.f2121_f == null) {
            exc = new Exception("广告数据异常");
        } else {
            if (c1522_f.m656_t()) {
                this.f2121_f.m1250_a(c1522_f, 0.0f, new _nl());
                this.f2121_f.setOnErrorListener(new _nm());
                this.f2121_f.setOnCompletionListener(new _nn());
                this.f2121_f.setVideoStateListener(new _no());
                this.f2121_f.m1249_a(c1677_a);
                return;
            }
            exc = new Exception("广告类型异常");
        }
        c1677_a.mo398_a(exc);
    }
}
