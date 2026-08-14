package com.baidu.mobads.sdk.api;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.baidu.mobads.sdk.internal.C5688a;
import com.baidu.mobads.sdk.internal.C5719az;
import com.baidu.mobads.sdk.internal.C5774ct;
import com.baidu.mobads.sdk.internal.C5787df;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ExpressInterstitialAd {
    private InterstitialAdDislikeListener mAdDislikeListener;
    private String mAdPlaceId;
    private String mAppsid;
    private int mBidFloor;
    private Context mContext;
    private ExpressInterstitialListener mExpressInterstitialListener;
    private int mHeight;
    private InterAdDownloadWindowListener mInterAdDownloadWindowListener;
    private long mLoadTime;
    private C5787df mNativeInterstitialAdProd;
    private RequestParameters mRequestParameters;
    private boolean mUseDialogContainer;
    private boolean mUseDialogFrame;
    private int mWidth;
    private boolean onlyFetchAd;

    public interface InterAdDownloadWindowListener {
        void adDownloadWindowClose();

        void adDownloadWindowShow();

        void onADPermissionClose();

        void onADPermissionShow();

        void onADPrivacyClick();

        void onADPrivacyClose();
    }

    public interface InterstitialAdDislikeListener {
        void interstitialAdDislikeClick();
    }

    public ExpressInterstitialAd(Context context, String str) {
        this(context, str, 500, 600);
    }

    public ExpressInterstitialAd(Context context, String str, int i, int i2) {
        this.mUseDialogFrame = false;
        this.mBidFloor = -1;
        this.mUseDialogContainer = false;
        this.mContext = context;
        this.mAdPlaceId = str;
        this.mWidth = i;
        this.mHeight = i2;
    }

    public void setDialogFrame(boolean z) {
        this.mUseDialogFrame = z;
    }

    public void setDownloadListener(InterAdDownloadWindowListener interAdDownloadWindowListener) {
        this.mInterAdDownloadWindowListener = interAdDownloadWindowListener;
    }

    public void setLoadListener(ExpressInterstitialListener expressInterstitialListener) {
        this.mExpressInterstitialListener = expressInterstitialListener;
        C5787df c5787df = this.mNativeInterstitialAdProd;
        if (c5787df != null) {
            c5787df.m18470a(expressInterstitialListener);
        }
    }

    public void setRequestParameters(RequestParameters requestParameters) {
        this.mRequestParameters = requestParameters;
    }

    public void setAdDislikeListener(InterstitialAdDislikeListener interstitialAdDislikeListener) {
        this.mAdDislikeListener = interstitialAdDislikeListener;
    }

    public void setAppSid(String str) {
        this.mAppsid = str;
    }

    public void load() {
        this.mLoadTime = System.currentTimeMillis();
        if (this.mContext == null) {
            C5719az.m18091c().mo18145e("ExpressInterstitialAd", "请传一个非空的context再进行load");
        } else {
            this.onlyFetchAd = true;
            reallyLoad();
        }
    }

    public void show() {
        C5787df c5787df = this.mNativeInterstitialAdProd;
        if (c5787df == null) {
            return;
        }
        if (c5787df.m18476f()) {
            this.mNativeInterstitialAdProd.m18477g();
        } else {
            this.mNativeInterstitialAdProd.mo18206f((IOAdEvent) null);
        }
    }

    public void show(Activity activity) {
        C5787df c5787df = this.mNativeInterstitialAdProd;
        if (c5787df == null) {
            return;
        }
        c5787df.m18184a(activity);
        show();
    }

    public void destroy() {
        C5787df c5787df = this.mNativeInterstitialAdProd;
        if (c5787df == null) {
            return;
        }
        c5787df.m18225p();
    }

    private void reallyLoad() {
        initNativeInterstitialAdProd();
        this.mNativeInterstitialAdProd.mo17923a();
    }

    private void initNativeInterstitialAdProd() {
        System.currentTimeMillis();
        C5774ct c5774ct = new C5774ct(this.mContext);
        c5774ct.m18439a(new C5774ct.a() { // from class: com.baidu.mobads.sdk.api.ExpressInterstitialAd.1
            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public void onAttachedToWindow() {
            }

            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public boolean onKeyDown(int i, KeyEvent keyEvent) {
                return i == 4;
            }

            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public void onLayoutComplete(int i, int i2) {
            }

            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public void onWindowFocusChanged(boolean z) {
            }

            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public void onWindowVisibilityChanged(int i) {
            }

            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public void dispatchTouchEvent(MotionEvent motionEvent) {
                ExpressInterstitialAd.this.mNativeInterstitialAdProd.m18467a(motionEvent);
            }

            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            @SuppressLint({"MissingSuperCall"})
            public void onDetachedFromWindow() {
                if (ExpressInterstitialAd.this.mNativeInterstitialAdProd != null) {
                    ExpressInterstitialAd.this.mNativeInterstitialAdProd.m18224o();
                }
            }
        });
        this.mNativeInterstitialAdProd = new C5787df(this.mContext, c5774ct, this.mAdPlaceId);
        if (!TextUtils.isEmpty(this.mAppsid)) {
            this.mNativeInterstitialAdProd.f21282q = this.mAppsid;
        }
        C5787df c5787df = this.mNativeInterstitialAdProd;
        c5787df.f21283r = this.mBidFloor;
        c5787df.f21562t = this.onlyFetchAd;
        c5787df.m18470a(this.mExpressInterstitialListener);
        this.mNativeInterstitialAdProd.m18468a(this.mInterAdDownloadWindowListener);
        this.mNativeInterstitialAdProd.m18469a(this.mAdDislikeListener);
        this.mNativeInterstitialAdProd.m18473b(this.mUseDialogFrame);
        this.mNativeInterstitialAdProd.m18474c(this.mUseDialogContainer);
        RequestParameters requestParameters = this.mRequestParameters;
        if (requestParameters != null) {
            this.mNativeInterstitialAdProd.m18471a(requestParameters);
        }
    }

    public String getECPMLevel() {
        C5688a c5688aM18478x;
        C5787df c5787df = this.mNativeInterstitialAdProd;
        if (c5787df != null && (c5688aM18478x = c5787df.m18478x()) != null) {
            return c5688aM18478x.m17815A();
        }
        return "";
    }

    public String getPECPM() {
        C5688a c5688aM18478x;
        C5787df c5787df = this.mNativeInterstitialAdProd;
        if (c5787df != null && (c5688aM18478x = c5787df.m18478x()) != null) {
            return c5688aM18478x.m17816B();
        }
        return "";
    }

    public void setBidFloor(int i) {
        this.mBidFloor = i;
    }

    public boolean isReady() {
        IAdInterListener iAdInterListener;
        C5787df c5787df = this.mNativeInterstitialAdProd;
        if (c5787df == null || (iAdInterListener = c5787df.f21278m) == null) {
            return false;
        }
        return iAdInterListener.isAdReady();
    }

    public void biddingSuccess(LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        C5787df c5787df = this.mNativeInterstitialAdProd;
        if (c5787df != null) {
            c5787df.m18472a(true, linkedHashMap, biddingListener);
        }
    }

    public void biddingFail(LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        C5787df c5787df = this.mNativeInterstitialAdProd;
        if (c5787df != null) {
            c5787df.m18472a(false, linkedHashMap, biddingListener);
        }
    }

    public String getBiddingToken() {
        this.onlyFetchAd = true;
        initNativeInterstitialAdProd();
        return this.mNativeInterstitialAdProd.m18220l();
    }

    public void loadBiddingAd(String str) {
        C5787df c5787df = this.mNativeInterstitialAdProd;
        if (c5787df != null) {
            c5787df.m18202c(str);
        }
    }

    @Deprecated
    public void setBiddingData(String str) {
        C5787df c5787df = this.mNativeInterstitialAdProd;
        if (c5787df != null) {
            c5787df.m18199b(str);
        }
    }

    public void useUseDialogContainer(boolean z) {
        this.mUseDialogContainer = z;
    }

    public Object getAdDataForKey(String str) {
        C5787df c5787df = this.mNativeInterstitialAdProd;
        if (c5787df != null) {
            return c5787df.m18465a(str);
        }
        return null;
    }
}
