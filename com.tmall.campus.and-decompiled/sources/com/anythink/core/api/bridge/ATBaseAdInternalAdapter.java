package com.anythink.core.api.bridge;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCommonImpressionListener;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.common.p117d.C4552b;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p145l.p146a.C4823b;
import com.anythink.core.common.p145l.p151d.C4835b;
import com.anythink.core.common.p202v.C5201o;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ATBaseAdInternalAdapter extends AnyThinkBaseAdapter implements IATBaseAdAdapter, C4552b.a {
    protected static final int BANNER_FORMAT = 2;
    protected static final int INTERSTITIAL_FORMAT = 3;
    protected static final int NATIVE_FORMAT = 0;
    protected static final int REWARDVIDEO_FORMAT = 1;
    protected static final int SPLASH_FORMAT = 4;
    private static final String TAG = "ATBaseAdInternalAdapter";
    private static final String VERSION_INCOMPATIBLE_ERROR_MSG = "Adapter version and sdk version are incompatible";
    public ATBiddingListener mBiddingListener;
    protected ATEventInterface mDownloadListener;
    protected ATCustomLoadListener mLoadListener;
    private C4672n mTrackingInfo;
    protected C4835b serverExtraInfo;
    private final IATBaseAdAdapter mBaseAdAdapterProxy = new C4823b(this);
    protected String mUserId = "";
    protected String mUserData = "";
    protected String mScenario = "";
    protected int mDismissType = 0;
    protected int mFetchAdTimeout = 10000;
    protected int mRequestNum = 1;
    protected int carouselShowType = 0;

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        return null;
    }

    public JSONObject getInnerBidToken(Context context, Map<String, Object> map, Map<String, String> map2) {
        return null;
    }

    public View getMixView() {
        return null;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2, ATCustomLoadListener aTCustomLoadListener) {
    }

    public void notifyWLInfo(int i, Map<String, Object> map) {
    }

    public final void internalLoad(Context context, Map<String, Object> map, Map<String, Object> map2, ATCustomLoadListener aTCustomLoadListener) {
        this.mBaseAdAdapterProxy.loadCustomNetworkAd(context, map, map2, aTCustomLoadListener);
    }

    public final boolean internalStartBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        boolean zStartBiddingRequest = this.mBaseAdAdapterProxy.startBiddingRequest(context, map, map2, aTBiddingListener);
        if (!zStartBiddingRequest) {
            this.mBiddingListener = null;
        }
        return zStartBiddingRequest;
    }

    public final void internalGetBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        this.mBaseAdAdapterProxy.getBidRequestInfo(context, map, map2, aTBidRequestInfoListener);
    }

    public final boolean internalInitNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        return this.mBaseAdAdapterProxy.initNetworkObjectByPlacementId(context, map, map2);
    }

    public final void internalShow(Activity activity, ViewGroup viewGroup, ATCommonImpressionListener aTCommonImpressionListener) {
        this.mBaseAdAdapterProxy.internalFormatShow(activity, viewGroup, aTCommonImpressionListener);
    }

    public final void internalDestroy() {
        try {
            this.mBaseAdAdapterProxy.destory();
        } catch (Throwable unused) {
        }
    }

    public final boolean internalIsAdReady() {
        return this.mBaseAdAdapterProxy.isAdReady();
    }

    public final boolean internalSetUserDataConsent(Context context, boolean z, boolean z2) {
        return this.mBaseAdAdapterProxy.setUserDataConsent(context, z, z2);
    }

    public final void setScenario(String str) {
        this.mScenario = str;
    }

    public final void setCarouselShowType(int i) {
        this.carouselShowType = i;
    }

    public final String getInternalNetworkPlacementId() {
        return this.mBaseAdAdapterProxy.getNetworkPlacementId();
    }

    public final String getInternalNetworkSDKVersion() {
        return this.mBaseAdAdapterProxy.getNetworkSDKVersion();
    }

    public final String getInternalNetworkName() {
        return this.mBaseAdAdapterProxy.getNetworkName();
    }

    public final Map<String, Object> getInternalNetworkInfoMap() {
        return this.mBaseAdAdapterProxy.getNetworkInfoMap();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public final void setTrackingInfo(C4672n c4672n) {
        this.mTrackingInfo = c4672n;
        this.mBaseAdAdapterProxy.setTrackingInfo(c4672n);
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public final C4672n getTrackingInfo() {
        return this.mTrackingInfo;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void setLoadListener(ATCustomLoadListener aTCustomLoadListener) {
        this.mLoadListener = aTCustomLoadListener;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void setBiddingListener(ATBiddingListener aTBiddingListener) {
        this.mBiddingListener = aTBiddingListener;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public final C4835b getServerExtraInfo() {
        return this.serverExtraInfo;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void parseGlobalParams(Map<String, Object> map, Map<String, Object> map2) {
        try {
            fillParams(map);
            if (map2 != null) {
                this.mUserId = map2.get("user_id") != null ? map2.get("user_id").toString() : "";
                this.mUserData = map2.get(ATAdConst.KEY.USER_CUSTOM_DATA) != null ? map2.get(ATAdConst.KEY.USER_CUSTOM_DATA).toString() : "";
            }
            if (map != null) {
                this.serverExtraInfo = new C4835b(map);
            }
        } catch (Throwable unused) {
        }
    }

    public void setAdDownloadListener(ATEventInterface aTEventInterface) {
        this.mDownloadListener = aTEventInterface;
    }

    private void fillParams(Map<String, Object> map) {
        if (getTrackingInfo() != null) {
            C5201o.m14616a(map, getTrackingInfo().m10210ag());
        }
    }

    public final boolean isMixFormatAd() {
        C4835b c4835b = this.serverExtraInfo;
        return c4835b != null && c4835b.m11504k();
    }

    public final boolean isMixInterstitial() {
        C4835b c4835b = this.serverExtraInfo;
        return c4835b != null && c4835b.m11508o();
    }

    public final boolean isMixSplash() {
        C4835b c4835b = this.serverExtraInfo;
        return c4835b != null && c4835b.m11506m();
    }

    public final boolean isMixNative() {
        C4835b c4835b = this.serverExtraInfo;
        return c4835b != null && c4835b.m11505l();
    }

    public final boolean isMixBanner() {
        C4835b c4835b = this.serverExtraInfo;
        return c4835b != null && c4835b.m11507n();
    }

    public final boolean isNativeMixToBanner() {
        C4835b c4835b;
        return isMixNative() && (c4835b = this.serverExtraInfo) != null && c4835b.m11499f();
    }

    @Deprecated
    public final void thirdPartyLoad(ATBaseAdAdapter aTBaseAdAdapter, Context context, Map<String, Object> map, Map<String, Object> map2) {
        ATCustomLoadListener aTCustomLoadListener = this.mLoadListener;
        if (aTCustomLoadListener != null) {
            aTCustomLoadListener.onAdLoadError("", VERSION_INCOMPATIBLE_ERROR_MSG);
        }
    }

    @Deprecated
    public final boolean thirdPartyStartBiddingRequest(ATBaseAdAdapter aTBaseAdAdapter, Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        if (aTBiddingListener == null) {
            return false;
        }
        aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.fail(VERSION_INCOMPATIBLE_ERROR_MSG), null);
        return false;
    }

    @Deprecated
    public final int getMixedFormatAdType() {
        C4835b c4835b = this.serverExtraInfo;
        if (c4835b != null) {
            return c4835b.m11495b();
        }
        return -1;
    }

    public String internalCloseAd() {
        return this.mBaseAdAdapterProxy.closeAd();
    }

    public int internalBaseOnAdapterBridgeVersion() {
        return this.mBaseAdAdapterProxy.baseOnAdapterBridgeVersion();
    }
}
