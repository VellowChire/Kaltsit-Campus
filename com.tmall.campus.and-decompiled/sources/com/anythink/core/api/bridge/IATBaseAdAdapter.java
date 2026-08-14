package com.anythink.core.api.bridge;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATCommonImpressionListener;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p145l.p151d.C4835b;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface IATBaseAdAdapter {
    int baseOnAdapterBridgeVersion();

    String closeAd();

    void destory();

    void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener);

    Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap();

    View getMixView();

    Map<String, Object> getNetworkInfoMap();

    String getNetworkName();

    String getNetworkPlacementId();

    String getNetworkSDKVersion();

    C4835b getServerExtraInfo();

    C4672n getTrackingInfo();

    boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2);

    void internalFormatShow(Activity activity, ViewGroup viewGroup, ATCommonImpressionListener aTCommonImpressionListener);

    boolean isAdReady();

    void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2);

    void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2, ATCustomLoadListener aTCustomLoadListener);

    void parseGlobalParams(Map<String, Object> map, Map<String, Object> map2);

    void setBiddingListener(ATBiddingListener aTBiddingListener);

    void setLoadListener(ATCustomLoadListener aTCustomLoadListener);

    void setTrackingInfo(C4672n c4672n);

    boolean setUserDataConsent(Context context, boolean z, boolean z2);

    boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener);

    boolean supportImpressionCallback();
}
