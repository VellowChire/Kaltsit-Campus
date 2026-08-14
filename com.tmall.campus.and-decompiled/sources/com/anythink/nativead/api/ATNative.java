package com.anythink.nativead.api;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdMultipleLoadedListener;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdSourceStatusListener;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATRequestingInfo;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.basead.adx.api.ATAdxBidFloorInfo;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p117d.C4553c;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.InterfaceC4551a;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5189c;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.nativead.p220a.C5298a;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ATNative {
    private final String TAG = ATNative.class.getSimpleName();
    InterfaceC4551a adLoadListener = new InterfaceC4551a() { // from class: com.anythink.nativead.api.ATNative.1
        @Override // com.anythink.core.common.p117d.InterfaceC4551a
        public void onAdLoaded() {
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.nativead.api.ATNative.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C4569s.m8182b();
                        C5189c.m14421a();
                        C5189c.m14423a(ATNative.this.getNativeCache());
                    } catch (Throwable unused) {
                    }
                    ATNativeNetworkListener aTNativeNetworkListener = ATNative.this.mListener;
                    if (aTNativeNetworkListener != null) {
                        aTNativeNetworkListener.onNativeAdLoaded();
                    }
                }
            });
        }

        @Override // com.anythink.core.common.p117d.InterfaceC4551a
        public void onAdLoadFail(final AdError adError) {
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.nativead.api.ATNative.1.2
                @Override // java.lang.Runnable
                public final void run() {
                    ATNativeNetworkListener aTNativeNetworkListener = ATNative.this.mListener;
                    if (aTNativeNetworkListener != null) {
                        aTNativeNetworkListener.onNativeAdLoadFail(adError);
                    }
                }
            });
        }
    };
    public ATAdMultipleLoadedListener adMultipleLoadedListener = new ATAdMultipleLoadedListener() { // from class: com.anythink.nativead.api.ATNative.2
        @Override // com.anythink.core.api.ATAdMultipleLoadedListener
        public void onAdMultipleLoaded(final ATRequestingInfo aTRequestingInfo) {
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.nativead.api.ATNative.2.1
                @Override // java.lang.Runnable
                public final void run() {
                    ATAdMultipleLoadedListener aTAdMultipleLoadedListener = ATNative.this.mMultipleLoadedListener;
                    if (aTAdMultipleLoadedListener != null) {
                        aTAdMultipleLoadedListener.onAdMultipleLoaded(aTRequestingInfo);
                    }
                }
            });
        }
    };
    WeakReference<Activity> mActivityRef;
    C5298a mAdLoadManager;
    C4553c mAdSourceEventListener;
    Context mContext;
    ATAdSourceStatusListener mDeveloperStatusListener;
    ATNativeNetworkListener mListener;
    ATAdMultipleLoadedListener mMultipleLoadedListener;
    String mPlacementId;
    Map<String, Object> mTKExtraMap;

    public ATNative(Context context, String str, ATNativeNetworkListener aTNativeNetworkListener) {
        this.mContext = context.getApplicationContext();
        if (context instanceof Activity) {
            this.mActivityRef = new WeakReference<>((Activity) context);
        }
        this.mPlacementId = str;
        this.mListener = aTNativeNetworkListener;
        this.mAdLoadManager = C5298a.m15901a(context, str);
    }

    public void setAdListener(ATNativeNetworkListener aTNativeNetworkListener) {
        this.mListener = aTNativeNetworkListener;
    }

    public void setAdMultipleLoadedListener(ATAdMultipleLoadedListener aTAdMultipleLoadedListener) {
        this.mMultipleLoadedListener = aTAdMultipleLoadedListener;
    }

    public static void entryAdScenario(String str, String str2) {
        C4569s.m8182b().m8268a(str, str2, "0", (Map<String, Object>) null);
    }

    public static void entryAdScenario(String str, String str2, Map<String, Object> map) {
        C4569s.m8182b().m8268a(str, str2, "0", map);
    }

    public void makeAdRequest() {
        makeAdRequest((ATAdRequest) null);
    }

    @Deprecated
    public void makeAdRequest(ATAdxBidFloorInfo aTAdxBidFloorInfo) {
        makeAdRequest(aTAdxBidFloorInfo != null ? new ATAdRequest.Builder().setATAdxBidFloorInfo(aTAdxBidFloorInfo).build() : null);
    }

    public void makeAdRequest(ATAdRequest aTAdRequest) {
        C5170aa.m14282a(this.mPlacementId, C4559i.s.f11502s, C4559i.s.f11508y, C4559i.s.f11498o, "", true);
        C5298a c5298a = this.mAdLoadManager;
        if (c5298a != null) {
            c5298a.m15907a(getContext(), this.adLoadListener, this.mAdSourceEventListener, this.adMultipleLoadedListener, this.mTKExtraMap, aTAdRequest);
            return;
        }
        ATNativeNetworkListener aTNativeNetworkListener = this.mListener;
        if (aTNativeNetworkListener != null) {
            aTNativeNetworkListener.onNativeAdLoadFail(ErrorCode.getErrorCode("9999", "", "placementId maybe is null"));
        }
    }

    public void setLocalExtra(Map<String, Object> map) {
        if (TextUtils.isEmpty(this.mPlacementId)) {
            Log.e(this.TAG, "You must set unit Id first.");
        } else {
            C5125t.m13864a().m13875a(this.mPlacementId, map);
        }
    }

    public void setTKExtra(Map<String, Object> map) {
        if (this.mTKExtraMap == null) {
            this.mTKExtraMap = new ConcurrentHashMap();
        }
        this.mTKExtraMap.clear();
        this.mTKExtraMap.putAll(map);
    }

    public NativeAd getNativeAd() {
        return getNativeAd((ATShowConfig) null);
    }

    @Deprecated
    public NativeAd getNativeAd(String str) {
        return getNativeAd(C5201o.m14638e(str));
    }

    public NativeAd getNativeAd(ATShowConfig aTShowConfig) {
        C4655c c4655cM15904a;
        C5298a c5298a = this.mAdLoadManager;
        if (c5298a == null || (c4655cM15904a = c5298a.m15904a(aTShowConfig, this.mTKExtraMap)) == null) {
            return null;
        }
        return new NativeAd(getContext(), this.mPlacementId, c4655cM15904a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C4655c getNativeCache() {
        C5298a c5298a = this.mAdLoadManager;
        if (c5298a != null) {
            return c5298a.m15905a(this.mTKExtraMap);
        }
        return null;
    }

    public ATAdStatusInfo checkAdStatus() {
        if (C4569s.m8182b().m8317g() == null || TextUtils.isEmpty(C4569s.m8182b().m8334p()) || TextUtils.isEmpty(C4569s.m8182b().m8337q())) {
            Log.e(this.TAG, "SDK init error!");
            return new ATAdStatusInfo(false, false, null);
        }
        C5298a c5298a = this.mAdLoadManager;
        if (c5298a == null) {
            Log.e(this.TAG, "PlacementId is empty!");
            return new ATAdStatusInfo(false, false, null);
        }
        ATAdStatusInfo aTAdStatusInfoM15903a = c5298a.m15903a(getContext(), this.mTKExtraMap);
        C5170aa.m14285b(this.mPlacementId, C4559i.s.f11502s, C4559i.s.f11480C, aTAdStatusInfoM15903a.toString(), "");
        return aTAdStatusInfoM15903a;
    }

    public List<ATAdInfo> checkValidAdCaches() {
        C5298a c5298a = this.mAdLoadManager;
        if (c5298a != null) {
            return c5298a.m15906a(getContext());
        }
        return null;
    }

    private Context getContext() {
        Activity activity;
        WeakReference<Activity> weakReference = this.mActivityRef;
        return (weakReference == null || (activity = weakReference.get()) == null) ? this.mContext : activity;
    }

    public void setAdSourceStatusListener(ATAdSourceStatusListener aTAdSourceStatusListener) {
        if (this.mAdSourceEventListener == null) {
            this.mAdSourceEventListener = new C4553c();
        }
        this.mDeveloperStatusListener = aTAdSourceStatusListener;
        this.mAdSourceEventListener.setAdSourceStatusListener(aTAdSourceStatusListener);
    }
}
