package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.List;
import p007cj.mobile._ie;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.NativeAdvertData;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _kq implements PtgSplashAd {

    /* JADX INFO: renamed from: _a */
    public _np f1662_a;

    /* JADX INFO: renamed from: _b */
    public C1522_f f1663_b;

    /* JADX INFO: renamed from: _c */
    public AdSlot f1664_c;

    public _kq(Context context, PtgAdNative.SplashAdListener splashAdListener) {
        m852_a(context, splashAdListener);
    }

    /* JADX INFO: renamed from: _a */
    public final void m852_a(Context context, PtgAdNative.SplashAdListener splashAdListener) {
        _np _npVar = new _np(context);
        this.f1662_a = _npVar;
        _npVar.setAdListener(splashAdListener);
    }

    /* JADX INFO: renamed from: _a */
    public final void m853_a(List<C1522_f> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.f1663_b = list.get(0);
        ViewGroup viewGroupMo1104_a = this.f1664_c.mo1104_a();
        if (viewGroupMo1104_a == null) {
            viewGroupMo1104_a = this.f1664_c.mo1136_s();
        }
        this.f1662_a.m1005_a(this.f1663_b, viewGroupMo1104_a, null);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void destroy() {
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final InterfaceC1646_m getAdFilterAdapter() {
        return null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final String getAdId() {
        return null;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final NativeAdvertData getAdvertData() {
        return _i8.m777_a(6, false, this.f1663_b);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final String getConsumer() {
        return PtgApiProvider.providerName;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final long getEcpm() {
        if (this.f1663_b != null) {
            return r0.f904_m;
        }
        return 0L;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final int getInteractionType() {
        int i = this.f1663_b.f892_a;
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? -1 : 3;
        }
        return 1;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final boolean isReady() {
        C1522_f c1522_f = this.f1663_b;
        return c1522_f != null && c1522_f.m655_s();
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final boolean isResourceLoaded() {
        C1522_f c1522_f = this.f1663_b;
        return c1522_f != null && c1522_f.f878_J;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final void load() {
        _np _npVar = this.f1662_a;
        if (_npVar != null) {
            _npVar.setAdSlot(this.f1664_c);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void notifyBidLoss(AdBidLossReason adBidLossReason) {
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void notifyBidWin(double d, double d2) {
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final void preload() {
        _ig _igVar;
        _np _npVar = this.f1662_a;
        if (_npVar != null) {
            _ie _ieVar = _ie.C1591_b.f1392_a;
            C1522_f c1522_f = _npVar.f2140_m;
            _ns _nsVar = new _ns(_npVar);
            _ieVar.getClass();
            if (c1522_f != null) {
                try {
                    _igVar = c1522_f.f871_C;
                } catch (Exception e) {
                    e.getMessage();
                    return;
                }
            } else {
                _igVar = null;
            }
            if (_igVar != null) {
                if (_igVar.m783_a()) {
                    _kv _kvVar = _igVar.f1401_f;
                    String str = _kvVar.f1717_b;
                    if (TextUtils.isEmpty(str)) {
                        _ieVar.m780_a(_kvVar.f1716_a, _nsVar);
                        return;
                    } else {
                        _ieVar.m780_a(str, _nsVar);
                        return;
                    }
                }
                List<_jw> list = _igVar.f1400_e;
                if (list == null || list.isEmpty()) {
                    return;
                }
                int size = list.size();
                int i = 0;
                while (i < size) {
                    _ieVar.m780_a(list.get(i).f1547_a, i == 0 ? _nsVar : null);
                    i++;
                }
            }
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgAd
    public final void setAdFilterAdapter(InterfaceC1646_m interfaceC1646_m) {
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final void setDownloadListener(PtgAppDownloadListener ptgAppDownloadListener) {
        _np _npVar = this.f1662_a;
        if (_npVar != null) {
            _npVar.setDownloadListener(ptgAppDownloadListener);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final void setSplashInteractionListener(PtgSplashAd.AdInteractionListener adInteractionListener) {
        _np _npVar = this.f1662_a;
        if (_npVar != null) {
            _npVar.setAdInteractionListener(adInteractionListener);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final void showAd(ViewGroup viewGroup) {
        showAd(viewGroup, viewGroup.getContext() instanceof Activity ? (Activity) viewGroup.getContext() : null);
    }

    @Override // p007cj.mobile.adsdk.lib.interf.PtgSplashAd
    public final void showAd(ViewGroup viewGroup, Activity activity) {
        C1522_f c1522_f = this.f1663_b;
        if (c1522_f == null) {
            PtgSplashAd.AdInteractionListener adInteractionListener = this.f1662_a.getAdInteractionListener();
            if (adInteractionListener != null) {
                AdErrorImpl adErrorImpl = new AdErrorImpl();
                adErrorImpl.f2472_c = PtgApiProvider.providerName;
                adErrorImpl.f2473_d = 10016;
                adErrorImpl.f2474_e = "because ad is null.";
                adErrorImpl.f2470_a = 10016;
                adErrorImpl.f2471_b = "because ad is null.";
                adInteractionListener.onRenderError(adErrorImpl);
                return;
            }
            return;
        }
        if (!c1522_f.m655_s()) {
            PtgSplashAd.AdInteractionListener adInteractionListener2 = this.f1662_a.getAdInteractionListener();
            if (adInteractionListener2 != null) {
                AdErrorImpl adErrorImpl2 = new AdErrorImpl();
                adErrorImpl2.f2472_c = PtgApiProvider.providerName;
                adErrorImpl2.f2473_d = 10016;
                adErrorImpl2.f2474_e = PtgErrorCode.SDK_RENDER_ERROR_5;
                adErrorImpl2.f2470_a = 10016;
                adErrorImpl2.f2471_b = PtgErrorCode.SDK_RENDER_ERROR_5;
                adInteractionListener2.onRenderError(adErrorImpl2);
                return;
            }
            return;
        }
        if (this.f1664_c == null) {
            PtgSplashAd.AdInteractionListener adInteractionListener3 = this.f1662_a.getAdInteractionListener();
            if (adInteractionListener3 != null) {
                AdErrorImpl adErrorImpl3 = new AdErrorImpl();
                adErrorImpl3.f2472_c = PtgApiProvider.providerName;
                adErrorImpl3.f2473_d = 10016;
                adErrorImpl3.f2474_e = "because adSlot is null.";
                adErrorImpl3.f2470_a = 10016;
                adErrorImpl3.f2471_b = "because adSlot is null.";
                adInteractionListener3.onRenderError(adErrorImpl3);
                return;
            }
            return;
        }
        _np _npVar = this.f1662_a;
        if (_npVar != null) {
            if (_npVar.getParent() == null) {
                this.f1662_a.m1005_a(this.f1663_b, viewGroup, activity);
                viewGroup.addView(this.f1662_a);
                return;
            }
            PtgSplashAd.AdInteractionListener adInteractionListener4 = this.f1662_a.getAdInteractionListener();
            if (adInteractionListener4 != null) {
                AdErrorImpl adErrorImpl4 = new AdErrorImpl();
                adErrorImpl4.f2472_c = PtgApiProvider.providerName;
                adErrorImpl4.f2473_d = 10016;
                adErrorImpl4.f2474_e = "The ad has already been rendered. Please destroy it and try again.";
                adErrorImpl4.f2470_a = 10016;
                adErrorImpl4.f2471_b = "The ad has already been rendered. Please destroy it and try again.";
                adInteractionListener4.onRenderError(adErrorImpl4);
            }
        }
    }
}
