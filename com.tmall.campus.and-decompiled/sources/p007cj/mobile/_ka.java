package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile._do;
import p007cj.mobile.adsdk.lib.constants.AdConstant;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.NativeAdvertData;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _ka implements PtgNativeExpressAd {

    /* JADX INFO: renamed from: _a */
    public AdSlot f1597_a;

    /* JADX INFO: renamed from: _b */
    public C1522_f f1598_b;

    /* JADX INFO: renamed from: _c */
    public PtgNativeExpressAd.AdInteractionListener f1599_c;

    /* JADX INFO: renamed from: _d */
    public _dm f1600_d;

    /* JADX INFO: renamed from: _e */
    public _do f1601_e;

    public _ka(Context context, C1522_f c1522_f, AdSlot adSlot) {
        m836_a(context, c1522_f, adSlot);
    }

    /* JADX INFO: renamed from: _a */
    public final void m836_a(Context context, C1522_f c1522_f, AdSlot adSlot) {
        this.f1597_a = adSlot;
        this.f1598_b = c1522_f;
        if (adSlot.isSelfRender()) {
            this.f1600_d = new _dm(context, c1522_f, adSlot);
            return;
        }
        _do _doVar = new _do(context);
        this.f1601_e = _doVar;
        _doVar.setAdvertSlot(adSlot);
        this.f1601_e.setAdvertInfo(c1522_f);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd, p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void destroy() {
        _do _doVar = this.f1601_e;
        if (_doVar != null) {
            _doVar.m572_e();
        }
        _dm _dmVar = this.f1600_d;
        if (_dmVar != null) {
            _dmVar.m568_a();
            this.f1600_d = null;
        }
        if (this.f1599_c != null) {
            this.f1599_c = null;
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final InterfaceC1646_m getAdFilterAdapter() {
        return null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final String getAdId() {
        return null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final NativeAdvertData getAdvertData() {
        return null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final String getConsumer() {
        return PtgApiProvider.providerName;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final PtgNativeExpressAd.CustomizeVideo getCustomizeVideo() {
        _dm _dmVar;
        _en _enVar;
        if (!this.f1597_a.isSelfRender() || (_dmVar = this.f1600_d) == null || (_enVar = _dmVar.f731_h) == null) {
            return null;
        }
        return _enVar.getCustomizeVideo();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final long getEcpm() {
        if (this.f1598_b != null) {
            return r0.f904_m;
        }
        return 0L;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final View getExpressAdView() {
        if (this.f1597_a.isSelfRender()) {
            _dm _dmVar = this.f1600_d;
            if (_dmVar != null) {
                return _dmVar.f727_d;
            }
            return null;
        }
        _do _doVar = this.f1601_e;
        if (_doVar != null) {
            return _doVar;
        }
        return null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final List<Object> getFilterWords() {
        return null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final int getImageMode() {
        C1522_f c1522_f = this.f1598_b;
        if (c1522_f == null) {
            return -1;
        }
        try {
            return Integer.parseInt(c1522_f.m647_k());
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final int getInteractionType() {
        C1522_f c1522_f = this.f1598_b;
        if (c1522_f == null) {
            return -1;
        }
        int i = c1522_f.f892_a;
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? -1 : 3;
        }
        return 1;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final Map<String, Object> getMediaExtraInfo() {
        return null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final View getMediaView() {
        _dm _dmVar;
        _en _enVar;
        if (!this.f1597_a.isSelfRender() || (_dmVar = this.f1600_d) == null || (_enVar = _dmVar.f731_h) == null) {
            return null;
        }
        return _enVar.mo623_c();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final boolean isReady() {
        C1522_f c1522_f = this.f1598_b;
        return c1522_f != null && c1522_f.m655_s();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final boolean isResourceLoaded() {
        C1522_f c1522_f = this.f1598_b;
        return c1522_f != null && c1522_f.f878_J;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final boolean isSelfRender() {
        return this.f1597_a.isSelfRender();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final boolean isVideo() {
        _dm _dmVar;
        C1522_f c1522_f;
        return this.f1597_a.isSelfRender() && (_dmVar = this.f1600_d) != null && (c1522_f = _dmVar.f726_c) != null && c1522_f.m656_t();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void notifyBidLoss(AdBidLossReason adBidLossReason) {
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void notifyBidWin(double d, double d2) {
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void pauseVideo() {
        _dm _dmVar;
        _en _enVar;
        if (!this.f1597_a.isSelfRender() || (_dmVar = this.f1600_d) == null || (_enVar = _dmVar.f731_h) == null) {
            return;
        }
        _enVar.pauseVideo();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void registerAdvertViews(ViewGroup viewGroup, List<View> list, List<View> list2, View view) {
        AdSlot adSlot = this.f1597_a;
        if (adSlot != null && !adSlot.isSelfRender()) {
            PtgNativeExpressAd.AdInteractionListener adInteractionListener = this.f1599_c;
            if (adInteractionListener != null) {
                AdErrorImpl adErrorImpl = new AdErrorImpl();
                adErrorImpl.f2472_c = PtgApiProvider.providerName;
                adErrorImpl.f2473_d = 10016;
                adErrorImpl.f2474_e = "请使用模板渲染！或配置为自渲染";
                adErrorImpl.f2470_a = 10016;
                adErrorImpl.f2471_b = "请使用模板渲染！或配置为自渲染";
                adInteractionListener.onRenderFail(adErrorImpl);
                return;
            }
            return;
        }
        _dm _dmVar = this.f1600_d;
        if (_dmVar != null) {
            if (viewGroup == null) {
                throw new IllegalArgumentException("container不能为null");
            }
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("clickView不能为null");
            }
            AdSlot adSlot2 = _dmVar.f725_b;
            if (adSlot2 != null && !adSlot2.isSelfRender()) {
                PtgNativeExpressAd.AdInteractionListener adInteractionListener2 = _dmVar.f724_a;
                if (adInteractionListener2 != null) {
                    AdErrorImpl adErrorImpl2 = new AdErrorImpl();
                    adErrorImpl2.f2472_c = PtgApiProvider.providerName;
                    adErrorImpl2.f2473_d = 10016;
                    adErrorImpl2.f2474_e = "请使用模板渲染！或配置为自渲染";
                    adErrorImpl2.f2470_a = 10016;
                    adErrorImpl2.f2471_b = "请使用模板渲染！或配置为自渲染";
                    adInteractionListener2.onRenderFail(adErrorImpl2);
                    return;
                }
                return;
            }
            _dmVar.f727_d = viewGroup;
            _dmVar.f728_e = list;
            _dmVar.f729_f = list2;
            _dmVar.f730_g = view;
            _gq _gqVar = _dmVar.f732_i;
            if (_gqVar != null) {
                _gqVar.f1216_g = viewGroup;
                _gqVar.f1217_h = list;
                _gqVar.m723_b();
            }
            View view2 = _dmVar.f730_g;
            if (view2 != null) {
                view2.setOnClickListener(new _dl(_dmVar));
            }
            _en _enVar = _dmVar.f731_h;
            if (_enVar != null) {
                _enVar.mo619_a(_dmVar.f727_d);
                _dmVar.f731_h.mo620_a(new _dj(_dmVar));
                _dmVar.f731_h.mo622_b();
            }
            _fv.f1043_a.post(new _dk(_dmVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e4  */
    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void render() {
        AdErrorImpl adErrorImpl;
        PtgNativeExpressAd.AdInteractionListener adInteractionListener;
        _aq _ahVar;
        C1522_f c1522_f = this.f1598_b;
        if (c1522_f == null) {
            return;
        }
        if (!c1522_f.m655_s()) {
            PtgNativeExpressAd.AdInteractionListener adInteractionListener2 = this.f1599_c;
            if (adInteractionListener2 != null) {
                AdErrorImpl adErrorImpl2 = new AdErrorImpl();
                adErrorImpl2.f2472_c = PtgApiProvider.providerName;
                adErrorImpl2.f2473_d = 10016;
                adErrorImpl2.f2474_e = PtgErrorCode.SDK_RENDER_ERROR_5;
                adErrorImpl2.f2470_a = 10016;
                adErrorImpl2.f2471_b = PtgErrorCode.SDK_RENDER_ERROR_5;
                adInteractionListener2.onRenderFail(adErrorImpl2);
                return;
            }
            return;
        }
        if (this.f1597_a.isSelfRender()) {
            _dm _dmVar = this.f1600_d;
            if (_dmVar != null) {
                PtgNativeExpressAd.AdInteractionListener adInteractionListener3 = this.f1599_c;
                _dmVar.f724_a = adInteractionListener3;
                _en _enVar = _dmVar.f731_h;
                if (_enVar != null) {
                    _enVar.mo621_a(adInteractionListener3);
                }
                _gq _gqVar = _dmVar.f732_i;
                if (_gqVar != null) {
                    _gqVar.f1214_e = adInteractionListener3;
                }
                this.f1600_d.getClass();
                return;
            }
            return;
        }
        _do _doVar = this.f1601_e;
        if (_doVar != null) {
            _doVar.setExpressInteractionListener(this.f1599_c);
            _do _doVar2 = this.f1601_e;
            C1522_f c1522_f2 = _doVar2.f1105_c;
            if (c1522_f2 == null) {
                _do.C1500_a c1500_a = _doVar2.f743_R;
                if (c1500_a == null) {
                    return;
                }
                adErrorImpl = new AdErrorImpl(10016, PtgErrorCode.SDK_RENDER_ERROR_6, (Object) null);
                adErrorImpl.f2472_c = PtgApiProvider.providerName;
                adErrorImpl.f2473_d = 10016;
                adErrorImpl.f2474_e = PtgErrorCode.SDK_RENDER_ERROR_6;
                adInteractionListener = _do.this.f1103_a;
                if (adInteractionListener == null) {
                    return;
                }
            } else {
                int i = c1522_f2.f870_B;
                ConcurrentHashMap<String, Long> concurrentHashMap = _il.f1406_a;
                float f = 0.66f;
                if (i == 8) {
                    String strM647_k = c1522_f2.m647_k();
                    if (TextUtils.isEmpty(strM647_k)) {
                        _ahVar = null;
                        _doVar2.f735_J = _ahVar;
                        if (_ahVar != null) {
                        }
                    } else {
                        if (AdConstant.NATIVE_TYPE.TOP_TEXT.equals(strM647_k)) {
                            _ahVar = new _gv(_doVar2.getContext());
                        } else if (AdConstant.NATIVE_TYPE.TOP_IMAGE.equals(strM647_k)) {
                            _ahVar = new _gu(_doVar2.getContext());
                        } else if (AdConstant.NATIVE_TYPE.TEXT_FLOAT.equals(strM647_k)) {
                            _ahVar = new _gs(_doVar2.getContext());
                        } else {
                            if (AdConstant.NATIVE_TYPE.LEFT_IMAGE.equals(strM647_k)) {
                                _ahVar = new _go(_doVar2.getContext());
                            } else if (AdConstant.NATIVE_TYPE.LEFT_TEXT.equals(strM647_k)) {
                                _ahVar = new _gp(_doVar2.getContext());
                            } else {
                                if (AdConstant.NATIVE_TYPE.THREE_IMAGES.equals(strM647_k)) {
                                    _ahVar = new _gt(_doVar2.getContext());
                                }
                                _ahVar = null;
                                _doVar2.f735_J = _ahVar;
                                if (_ahVar != null) {
                                    _doVar2.f736_K = true;
                                    _doVar2.f735_J.setVideoProgressListener(_doVar2.f1101_H);
                                    _doVar2.f735_J.setVideoStateListener(_doVar2.f1102_I);
                                    _doVar2.f735_J.setOnErrorListener(_doVar2.f1100_G);
                                    _doVar2.f735_J.setOnCompletionListener(_doVar2.f1099_F);
                                    _doVar2.f735_J.setExpressAdInteractionListener(_doVar2.f743_R);
                                    _doVar2.f735_J.setAdvertSlot(_doVar2.f1106_d);
                                    _doVar2.f735_J.setAd(_doVar2.f1105_c);
                                    ViewGroup.LayoutParams layoutParams = _doVar2.f735_J.getLayoutParams();
                                    if (layoutParams == null) {
                                        layoutParams = new FrameLayout.LayoutParams(-1, -2);
                                    }
                                    _doVar2.f735_J.setLayoutParams(layoutParams);
                                    _fv.f1043_a.post(new _dq(_doVar2));
                                    _mt.m975_a(_doVar2, _doVar2.f735_J.getAdRootView(), (View) null);
                                    _doVar2.addView(_doVar2.f735_J);
                                    return;
                                }
                                _do.C1500_a c1500_a2 = _doVar2.f743_R;
                                if (c1500_a2 == null) {
                                    return;
                                }
                                adErrorImpl = new AdErrorImpl(10016, PtgErrorCode.SDK_RENDER_ERROR_8, (Object) null);
                                adErrorImpl.f2472_c = PtgApiProvider.providerName;
                                adErrorImpl.f2473_d = 10016;
                                adErrorImpl.f2474_e = PtgErrorCode.SDK_RENDER_ERROR_8;
                                adInteractionListener = _do.this.f1103_a;
                                if (adInteractionListener == null) {
                                    return;
                                }
                            }
                            _ahVar.setNativeRatio(0.66f);
                            _doVar2.f735_J = _ahVar;
                            if (_ahVar != null) {
                            }
                        }
                        _ahVar.setNativeRatio(0.55f);
                        _doVar2.f735_J = _ahVar;
                        if (_ahVar != null) {
                        }
                    }
                } else if (i == 5) {
                    AdSlot adSlot = _doVar2.f1106_d;
                    String strM647_k2 = c1522_f2.m647_k();
                    if (!TextUtils.isEmpty(strM647_k2)) {
                        float expressViewAcceptedWidth = adSlot.getExpressViewAcceptedWidth();
                        float expressViewAcceptedHeight = adSlot.getExpressViewAcceptedHeight();
                        if (expressViewAcceptedWidth <= 0.0f || expressViewAcceptedHeight <= 0.0f) {
                            if ("501".equals(strM647_k2)) {
                                _ahVar = new _aj(_doVar2.getContext());
                                f = 0.5f;
                            } else if ("502".equals(strM647_k2)) {
                                _ahVar = new _aj(_doVar2.getContext());
                            } else if ("503".equals(strM647_k2)) {
                                _ahVar = new _aj(_doVar2.getContext());
                                f = 0.83f;
                            } else if ("504".equals(strM647_k2)) {
                                _ahVar = new _ai(_doVar2.getContext());
                            } else if ("505".equals(strM647_k2)) {
                                _ahVar = new _ag(_doVar2.getContext());
                            } else if ("506".equals(strM647_k2)) {
                                _ahVar = new _ag(_doVar2.getContext());
                                f = 0.57f;
                            } else if ("507".equals(strM647_k2)) {
                                _ahVar = new _ah(_doVar2.getContext());
                                _ahVar.setNativeRatio(0.56f);
                            }
                            _ahVar.setNativeRatio(f);
                        } else {
                            _ahVar = new _af(_doVar2.getContext());
                            _ahVar.setAdLayoutParams(adSlot);
                        }
                        _doVar2.f735_J = _ahVar;
                        if (_ahVar != null) {
                        }
                    }
                } else {
                    _do.C1500_a c1500_a3 = _doVar2.f743_R;
                    if (c1500_a3 == null) {
                        return;
                    }
                    adErrorImpl = new AdErrorImpl(10016, PtgErrorCode.SDK_RENDER_ERROR_7, (Object) null);
                    adErrorImpl.f2472_c = PtgApiProvider.providerName;
                    adErrorImpl.f2473_d = 10016;
                    adErrorImpl.f2474_e = PtgErrorCode.SDK_RENDER_ERROR_7;
                    adInteractionListener = _do.this.f1103_a;
                    if (adInteractionListener == null) {
                        return;
                    }
                }
            }
            adInteractionListener.onRenderFail(adErrorImpl);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void setAdFilterAdapter(InterfaceC1646_m interfaceC1646_m) {
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void setCanInterruptVideoPlay(boolean z) {
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    @Deprecated
    public final void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener) {
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void setExpressInteractionListener(PtgNativeExpressAd.AdInteractionListener adInteractionListener) {
        this.f1599_c = adInteractionListener;
        if (!this.f1597_a.isSelfRender()) {
            _do _doVar = this.f1601_e;
            if (_doVar != null) {
                _doVar.setExpressInteractionListener(adInteractionListener);
                return;
            }
            return;
        }
        _dm _dmVar = this.f1600_d;
        if (_dmVar != null) {
            _dmVar.f724_a = adInteractionListener;
            _en _enVar = _dmVar.f731_h;
            if (_enVar != null) {
                _enVar.mo621_a(adInteractionListener);
            }
            _gq _gqVar = _dmVar.f732_i;
            if (_gqVar != null) {
                _gqVar.f1214_e = adInteractionListener;
            }
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void setExpressViewColor(String str) {
        AdSlot adSlot = this.f1597_a;
        if (adSlot != null) {
            adSlot.setExpressViewColor(str);
        }
        _do _doVar = this.f1601_e;
        if (_doVar != null) {
            _doVar.setExpressViewColor(str);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void setSlideIntervalTime(int i) {
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void setVideoAdListener(PtgVideoAdListener ptgVideoAdListener) {
        _en _enVar;
        if (!this.f1597_a.isSelfRender()) {
            _do _doVar = this.f1601_e;
            if (_doVar != null) {
                _doVar.setVideoAdListener(ptgVideoAdListener);
                return;
            }
            return;
        }
        _dm _dmVar = this.f1600_d;
        if (_dmVar == null || (_enVar = _dmVar.f731_h) == null) {
            return;
        }
        _enVar.setVideoAdListener(ptgVideoAdListener);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void showInteractionExpressAd(Activity activity) {
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd
    public final void startVideo() {
        _dm _dmVar;
        _en _enVar;
        if (!this.f1597_a.isSelfRender() || (_dmVar = this.f1600_d) == null || (_enVar = _dmVar.f731_h) == null) {
            return;
        }
        _enVar.startVideo();
    }
}
