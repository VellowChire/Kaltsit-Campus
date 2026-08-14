package p007cj.mobile;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p007cj.mobile.adsdk.lib.interf.PtgAd;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.C1948_b;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _i3 implements PtgAdNative {

    /* JADX INFO: renamed from: _a */
    public final PtgAdNative f1368_a;

    /* JADX INFO: renamed from: _b */
    public final String f1369_b;

    /* JADX INFO: renamed from: cj.mobile._i3$_a */
    public class C1588_a implements PtgAdNative.NativeExpressAdListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ PtgAdNative.NativeExpressAdListener f1370_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ AdSlot f1371_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ Context f1372_c;

        public C1588_a(PtgAdNative.NativeExpressAdListener nativeExpressAdListener, AdSlot adSlot, Context context) {
            this.f1370_a = nativeExpressAdListener;
            this.f1371_b = adSlot;
            this.f1372_c = context;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.Error
        public final void onError(AdError adError) {
            this.f1370_a.onError(adError);
        }

        @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
        public final void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
            Collection<PtgAd> collectionM446_c;
            if (ptgNativeExpressAd == null) {
                _c4.m488_a(10001, "no ad", null, this.f1370_a);
                return;
            }
            this.f1370_a.onNativeExpressAdLoad(ptgNativeExpressAd);
            ArrayList<PtgAd> arrayList = new ArrayList();
            if ((ptgNativeExpressAd instanceof _b2) && (collectionM446_c = ((_b2) ptgNativeExpressAd).m446_c()) != null) {
                for (PtgAd ptgAd : collectionM446_c) {
                    if (ptgAd instanceof PtgNativeExpressAd) {
                        arrayList.add((PtgNativeExpressAd) ptgAd);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            String str = this.f1371_b.mo1127_i().f529_c;
            _ia _iaVar = _ia.f1381_c;
            Context context = this.f1372_c;
            AdSlot adSlot = this.f1371_b;
            synchronized (_iaVar.f1383_b) {
                try {
                    List<_i4> listM778_a = _iaVar.m778_a(context, str, adSlot);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    for (PtgAd ptgAd2 : arrayList) {
                        listM778_a.add(new _i4(ptgAd2, adSlot, ptgAd2 instanceof _b2 ? (_b2) ptgAd2 : null, adSlot.mo1127_i().f541_o + jCurrentTimeMillis));
                    }
                } finally {
                }
            }
        }
    }

    public _i3(String str, C1948_b c1948_b) {
        this.f1369_b = str;
        this.f1368_a = c1948_b;
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final String getBiddingToken(AdSlot adSlot, int i) {
        return "";
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final String getName() {
        return this.f1368_a.getName();
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void init(Context context) {
        this.f1368_a.init(context);
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadBannerExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        this.f1368_a.loadBannerExpressAd(context, adSlot, nativeExpressAdListener);
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadDrawExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        this.f1368_a.loadDrawExpressAd(context, adSlot, nativeExpressAdListener);
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadInteractionExpressAd(Context context, AdSlot adSlot, PtgAdNative.InteractionExpressAdListener interactionExpressAdListener) {
        this.f1368_a.loadInteractionExpressAd(context, adSlot, interactionExpressAdListener);
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadNativeExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        _i4 _i4VarRemove;
        _ia _iaVar = _ia.f1381_c;
        String str = this.f1369_b;
        synchronized (_iaVar.f1383_b) {
            try {
                List<_i4> listM778_a = _iaVar.m778_a(context, str, adSlot);
                _i4VarRemove = !listM778_a.isEmpty() ? listM778_a.remove(0) : null;
            } finally {
            }
        }
        if (_i4VarRemove != null) {
            PtgAd ptgAd = _i4VarRemove.f1373_a;
            if (ptgAd instanceof PtgNativeExpressAd) {
                PtgNativeExpressAd ptgNativeExpressAd = (PtgNativeExpressAd) ptgAd;
                boolean z = ptgNativeExpressAd instanceof _b2;
                if (z) {
                    ((_b2) ptgNativeExpressAd).m444_a();
                }
                nativeExpressAdListener.onNativeExpressAdLoad((PtgNativeExpressAd) _i4VarRemove.f1373_a);
                if (z) {
                    ((_b2) ptgNativeExpressAd).m445_b();
                }
                Logger.m1209i("loadNativeExpressAd from cache");
                return;
            }
        }
        Logger.m1209i("loadNativeExpressAd from network");
        int i = adSlot.mo1127_i().f540_n;
        if (i > 1) {
            adSlot.setAdCount(i);
        }
        this.f1368_a.loadNativeExpressAd(context, adSlot, new C1588_a(nativeExpressAdListener, adSlot, context));
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadRewardVideoAd(Context context, AdSlot adSlot, PtgAdNative.RewardVideoAdListener rewardVideoAdListener) {
        this.f1368_a.loadRewardVideoAd(context, adSlot, rewardVideoAdListener);
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadSplashAd(Context context, AdSlot adSlot, PtgAdNative.SplashAdListener splashAdListener) {
        this.f1368_a.loadSplashAd(context, adSlot, splashAdListener);
    }
}
