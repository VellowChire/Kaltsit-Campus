package p007cj.mobile;

import android.content.Context;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._an;
import p007cj.mobile._do;
import p007cj.mobile._kw;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.doodle.Doodle;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;
import p007cj.mobile.p012fw.component.base.AdvertRatioLayout;
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;
import p007cj.mobile.p012fw.component.widgets.PtgShakeView;

/* JADX INFO: loaded from: classes.dex */
public abstract class _aq extends _ap {

    /* JADX INFO: renamed from: _c */
    public _jt f286_c;

    /* JADX INFO: renamed from: _d */
    public View f287_d;

    /* JADX INFO: renamed from: _e */
    public ViewGroup f288_e;

    /* JADX INFO: renamed from: _f */
    public AdvertRatioLayout f289_f;

    /* JADX INFO: renamed from: _g */
    public AdvertRatioLayout f290_g;

    /* JADX INFO: renamed from: _h */
    public AdvertRatioLayout f291_h;

    /* JADX INFO: renamed from: _i */
    public ImageView f292_i;

    /* JADX INFO: renamed from: _j */
    public PtgVideoView f293_j;

    /* JADX INFO: renamed from: _k */
    public LinearLayout f294_k;

    /* JADX INFO: renamed from: _l */
    public PtgShakeView f295_l;

    /* JADX INFO: renamed from: _m */
    public float f296_m;

    /* JADX INFO: renamed from: _n */
    public _i6 f297_n;

    /* JADX INFO: renamed from: _o */
    public _kw.InterfaceC1633_b f298_o;

    /* JADX INFO: renamed from: _p */
    public _kz f299_p;

    /* JADX INFO: renamed from: _q */
    public MediaPlayer.OnCompletionListener f300_q;

    /* JADX INFO: renamed from: _r */
    public NiceVideoPlayer.InterfaceC2080_h f301_r;

    /* JADX INFO: renamed from: cj.mobile._aq$_a */
    public class ViewOnClickListenerC1460_a implements View.OnClickListener {
        public ViewOnClickListenerC1460_a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            _jt _jtVar = _aq.this.f286_c;
            if (_jtVar != null) {
                _do.C1500_a c1500_a = (_do.C1500_a) _jtVar;
                C1522_f c1522_f = _do.this.f1105_c;
                if (c1522_f != null && c1522_f.f869_A) {
                    int iM1073_a = _ox.m1073_a(view);
                    if (iM1073_a == 6 || iM1073_a == 4) {
                        _do.this.mo570_b(view, _ox.m1073_a(view), null);
                    } else {
                        _do.this.mo569_a(view, 0, null);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._aq$_c */
    public class ViewOnClickListenerC1462_c implements View.OnClickListener {
        public ViewOnClickListenerC1462_c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PtgNativeExpressAd.AdInteractionListener adInteractionListener;
            _aq _aqVar = _aq.this;
            PtgVideoView ptgVideoView = _aqVar.f293_j;
            if (ptgVideoView != null) {
                ptgVideoView.m1252_b();
                _aqVar.f293_j.setOnErrorListener(null);
                _aqVar.f293_j = null;
            }
            _jt _jtVar = _aq.this.f286_c;
            if (_jtVar == null || (adInteractionListener = _do.this.f1103_a) == null) {
                return;
            }
            adInteractionListener.onAdDismiss();
        }
    }

    /* JADX INFO: renamed from: cj.mobile._aq$_d */
    public class C1463_d implements AdvertRatioLayout.InterfaceC2071_a {
        public C1463_d() {
        }

        @Override // p007cj.mobile.p012fw.component.base.AdvertRatioLayout.InterfaceC2071_a
        /* JADX INFO: renamed from: _a */
        public final void mo417_a(int i, int i2) {
            ImageView imageView;
            PtgShakeView ptgShakeView = _aq.this.f295_l;
            if (ptgShakeView == null || (imageView = ptgShakeView.f2889_a) == null) {
                return;
            }
            imageView.post(new _kl(ptgShakeView, i, i2));
        }
    }

    public _aq(Context context) {
        super(context);
        new AtomicBoolean(false);
        this.f296_m = 0.55f;
        m413_c();
        m414_d();
    }

    /* JADX INFO: renamed from: _a */
    public static void m410_a(C1522_f c1522_f, TextView textView, boolean z) {
        int i;
        if (c1522_f == null || textView == null) {
            return;
        }
        if (TextUtils.isEmpty(c1522_f.m648_l())) {
            i = z ? 8 : 4;
        } else {
            textView.setText(c1522_f.m648_l());
            i = 0;
        }
        textView.setVisibility(i);
    }

    /* JADX INFO: renamed from: _a */
    public void mo399_a(int i) {
    }

    /* JADX INFO: renamed from: _a */
    public final void m411_a(C1522_f c1522_f, float f, _d0 _d0Var) {
        PtgVideoView ptgVideoView;
        if (c1522_f == null || (ptgVideoView = this.f293_j) == null) {
            _d0Var.mo398_a(new Exception("广告信息为空"));
            return;
        }
        ptgVideoView.setSizeCallback(new C1463_d());
        this.f293_j.m1250_a(c1522_f, f, this.f298_o);
        this.f293_j.setShowPlayButton(true);
        this.f293_j.setVideoStateListener(this.f299_p);
        this.f293_j.setOnCompletionListener(this.f300_q);
        this.f293_j.setOnErrorListener(this.f301_r);
        this.f293_j.m1249_a(_d0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a A[PHI: r2
  0x003a: PHI (r2v3 int) = (r2v2 int), (r2v1 int) binds: [B:26:0x0048, B:20:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m412_a(C1522_f c1522_f, int i, ImageView imageView, AdvertRatioLayout advertRatioLayout, _d0 _d0Var) {
        _jw _jwVar;
        String str;
        int iDp2px;
        int iDp2px2;
        if (c1522_f == null || advertRatioLayout == null || imageView == null) {
            return;
        }
        if (c1522_f.m656_t()) {
            str = c1522_f.m649_m() != null ? c1522_f.m649_m().f1716_a : "";
        } else {
            List<_jw> listM644_h = c1522_f.m644_h();
            if (listM644_h != null && !listM644_h.isEmpty()) {
                int i2 = 1;
                if (i == 1) {
                    _jwVar = listM644_h.size() > 1 ? listM644_h.get(i2) : listM644_h.get(0);
                } else {
                    i2 = 2;
                    if (i != 2 || listM644_h.size() <= 2) {
                    }
                }
                str = _jwVar.f1547_a;
            }
        }
        String str2 = str;
        AdSlot adSlot = this.f285_b;
        if (adSlot != null) {
            iDp2px = ScreenUtils.dp2px(adSlot.getExpressViewAcceptedWidth());
            iDp2px2 = ScreenUtils.dp2px(this.f285_b.getExpressViewAcceptedHeight());
        } else {
            iDp2px = 0;
            iDp2px2 = 0;
        }
        advertRatioLayout.setSizeCallback(new _ar(this, c1522_f, imageView, str2, iDp2px, iDp2px2, advertRatioLayout, _d0Var));
        _as _asVar = new _as(this, advertRatioLayout, imageView, _d0Var);
        AtomicBoolean atomicBoolean = _ev.f853_a;
        _lv _lvVarLoad = Doodle.load(str2);
        _lvVarLoad.f1820_d = iDp2px;
        _lvVarLoad.f1821_e = iDp2px2;
        _lvVarLoad.f1824_h = false;
        _lvVarLoad.f1830_n = new _eu(_asVar);
        _lvVarLoad.m913_a(iDp2px, iDp2px2);
    }

    /* JADX INFO: renamed from: _c */
    public final void m413_c() {
        View view = this.f287_d;
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC1462_c());
        }
    }

    /* JADX INFO: renamed from: _d */
    public final void m414_d() {
        ViewGroup viewGroup = this.f288_e;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new ViewOnClickListenerC1460_a());
            setAdRenderListener(new C1461_b());
        }
    }

    public ViewGroup getAdRootView() {
        return this.f288_e;
    }

    public View getShakeLayout() {
        return this.f294_k;
    }

    @Override // p007cj.mobile._ap, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f287_d == null) {
            throw new IllegalStateException("确实 dislike 组件");
        }
        if (this.f288_e == null) {
            throw new IllegalStateException("缺失指定 click 组件");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAdLayoutParams(AdSlot adSlot) {
        int iDp2px;
        int iDp2px2;
        int iDp2px3;
        ViewGroup viewGroup;
        int iDp2px4;
        int iDp2px5;
        float f = 0.0f;
        int iDp2px6 = 0;
        try {
            iDp2px4 = ScreenUtils.dp2px(adSlot.getExpressViewAcceptedWidth());
            iDp2px5 = ScreenUtils.dp2px(adSlot.getExpressViewAcceptedHeight());
            iDp2px = ScreenUtils.dp2px(adSlot.getExpressViewPaddingLeft());
        } catch (Exception unused) {
            iDp2px = 0;
            iDp2px2 = 0;
        }
        try {
            iDp2px2 = ScreenUtils.dp2px(adSlot.getExpressViewPaddingTop());
            try {
                iDp2px3 = ScreenUtils.dp2px(adSlot.getExpressViewPaddingRight());
            } catch (Exception unused2) {
                iDp2px3 = 0;
            }
            try {
                iDp2px6 = ScreenUtils.dp2px(adSlot.getExpressViewPaddingBottom());
                int i = (iDp2px4 - iDp2px) - iDp2px3;
                int i2 = (iDp2px5 - iDp2px2) - iDp2px6;
                if (i > 0 && i2 > 0) {
                    f = i2 / i;
                }
            } catch (Exception unused3) {
                Logger.m1205e("realWidth or realHeight is 0");
            }
        } catch (Exception unused4) {
            iDp2px2 = 0;
            iDp2px3 = iDp2px2;
            Logger.m1205e("realWidth or realHeight is 0");
            setNativeRatio(f);
            viewGroup = this.f288_e;
            if (viewGroup != null) {
            }
        }
        setNativeRatio(f);
        viewGroup = this.f288_e;
        if (viewGroup != null) {
            return;
        }
        viewGroup.setPadding(iDp2px, iDp2px2, iDp2px3, iDp2px6);
    }

    public void setExpressAdInteractionListener(_jt _jtVar) {
        this.f286_c = _jtVar;
    }

    public void setNativeRatio(float f) {
        this.f296_m = f;
        AdvertRatioLayout advertRatioLayout = this.f289_f;
        if (advertRatioLayout != null) {
            advertRatioLayout.setRatio(f);
        }
        AdvertRatioLayout advertRatioLayout2 = this.f290_g;
        if (advertRatioLayout2 != null) {
            advertRatioLayout2.setRatio(f);
        }
        AdvertRatioLayout advertRatioLayout3 = this.f291_h;
        if (advertRatioLayout3 != null) {
            advertRatioLayout3.setRatio(f);
        }
        PtgVideoView ptgVideoView = this.f293_j;
        if (ptgVideoView != null) {
            ptgVideoView.setVideoRatio(f);
        }
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        this.f300_q = onCompletionListener;
    }

    public void setOnErrorListener(NiceVideoPlayer.InterfaceC2080_h interfaceC2080_h) {
        this.f301_r = interfaceC2080_h;
    }

    public void setVideoProgressListener(_kw.InterfaceC1633_b interfaceC1633_b) {
        this.f298_o = interfaceC1633_b;
    }

    public void setVideoStateListener(_kz _kzVar) {
        this.f299_p = _kzVar;
    }

    @Override // p007cj.mobile._ap
    public void setVisibilityChanged(_an.InterfaceC1459_a interfaceC1459_a) {
    }

    /* JADX INFO: renamed from: cj.mobile._aq$_b */
    public class C1461_b implements InterfaceC1695_v {
        public C1461_b() {
        }

        @Override // p007cj.mobile.InterfaceC1695_v
        /* JADX INFO: renamed from: _a */
        public final void mo416_a(View view, int i, Exception exc) {
            _jt _jtVar = _aq.this.f286_c;
            if (_jtVar != null) {
                AdErrorImpl adErrorImpl = new AdErrorImpl(PtgErrorCode.SDK_RESOURCE_ERROR, exc.getMessage(), (Object) null);
                PtgNativeExpressAd.AdInteractionListener adInteractionListener = _do.this.f1103_a;
                if (adInteractionListener != null) {
                    adInteractionListener.onRenderFail(adErrorImpl);
                }
            }
        }

        @Override // p007cj.mobile.InterfaceC1695_v
        /* JADX INFO: renamed from: _a */
        public final void mo415_a() {
            _jt _jtVar = _aq.this.f286_c;
            if (_jtVar != null) {
                _do.C1500_a c1500_a = (_do.C1500_a) _jtVar;
                _do _doVar = _do.this;
                if (_doVar.f1103_a != null) {
                    if (!_doVar.f738_M) {
                        _do.this.f738_M = true;
                        _do _doVar2 = _do.this;
                        _doVar2.f1103_a.onRenderSuccess(_doVar2);
                    }
                    _do.this.m573_f();
                }
            }
        }
    }
}
