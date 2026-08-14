package com.baidu.mobads.sdk.api;

import android.content.Context;
import com.baidu.mobads.sdk.internal.C5789dh;
import com.baidu.mobads.sdk.internal.C5791dj;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class FullScreenVideoAd {
    private static final String TAG = "FullScreenVideoAd";
    private C5791dj mAdProd;
    private final Context mContext;
    private RequestParameters mRequestParameters;

    public interface FullScreenVideoAdListener extends ScreenVideoAdListener {
        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onAdClick();

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onAdClose(float f);

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onAdFailed(String str);

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onAdShow();

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onAdSkip(float f);

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onVideoDownloadFailed();

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onVideoDownloadSuccess();

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void playCompletion();
    }

    public FullScreenVideoAd(Context context, String str, FullScreenVideoAdListener fullScreenVideoAdListener) {
        this(context, str, fullScreenVideoAdListener, false);
    }

    public FullScreenVideoAd(Context context, String str, FullScreenVideoAdListener fullScreenVideoAdListener, boolean z) {
        this.mContext = context;
        C5789dh c5789dh = new C5789dh(context, str, z);
        this.mAdProd = c5789dh;
        c5789dh.mo18498a(fullScreenVideoAdListener);
    }

    public synchronized void load() {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.mo17923a();
        }
    }

    public String getBiddingToken() {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            return c5791dj.m18220l();
        }
        return null;
    }

    public void setRequestParameters(RequestParameters requestParameters) {
        C5791dj c5791dj;
        this.mRequestParameters = requestParameters;
        if (requestParameters == null || (c5791dj = this.mAdProd) == null) {
            return;
        }
        c5791dj.m18507a(requestParameters);
    }

    public void loadBiddingAd(String str) {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.m18202c(str);
        }
    }

    @Deprecated
    public void setBiddingData(String str) {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.m18199b(str);
        }
    }

    public synchronized void show() {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.m18511e();
        }
    }

    public synchronized void show(Context context) {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.m18506a(context);
        }
    }

    public boolean isReady() {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            return c5791dj.m18512f();
        }
        return false;
    }

    public void setAppSid(String str) {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.m18212h(str);
        }
    }

    public String getECPMLevel() {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            return c5791dj.m18513g();
        }
        return "";
    }

    public String getPECPM() {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            return c5791dj.m18516x();
        }
        return "";
    }

    public void setBidFloor(int i) {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.f21283r = i;
        }
    }

    public void biddingSuccess(LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.m18510a(true, linkedHashMap, biddingListener);
        }
    }

    public void biddingFail(LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.m18510a(false, linkedHashMap, biddingListener);
        }
    }
}
