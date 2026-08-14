package com.baidu.mobads.sdk.api;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.internal.C5697ad;
import com.baidu.mobads.sdk.internal.C5704ak;
import com.baidu.mobads.sdk.internal.C5788dg;
import com.baidu.mobads.sdk.internal.C5796g;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduNativeManager {
    private static final int FEED_TIMEOUT = 8000;
    private static final String TAG = "BaiduNativeManager";
    private boolean isCacheVideo;
    private boolean isCacheVideoOnlyWifi;
    private final String mAdPlacementId;
    private boolean mAdReward;
    private String mAppSid;
    private int mBidFloor;
    private final Context mContext;
    private RequestParameters mRequestParameters;
    private boolean mRewardOnDownloaded;
    private int mTimeoutMillis;

    public interface EntryAdListener {
        void onLpClosed();

        void onNativeFail(int i, String str);

        void onNativeLoad(List<EntryResponse> list);

        void onNoAd(int i, String str);
    }

    public interface ExpressAdListener {
        void onLpClosed();

        void onNativeFail(int i, String str, ExpressResponse expressResponse);

        void onNativeLoad(List<ExpressResponse> list);

        void onNoAd(int i, String str, ExpressResponse expressResponse);

        void onVideoDownloadFailed();

        void onVideoDownloadSuccess();
    }

    public interface FeedAdListener {
        void onLpClosed();

        void onNativeFail(int i, String str, NativeResponse nativeResponse);

        void onNativeLoad(List<NativeResponse> list);

        void onNoAd(int i, String str, NativeResponse nativeResponse);

        void onVideoDownloadFailed();

        void onVideoDownloadSuccess();
    }

    @Deprecated
    public interface PortraitVideoAdListener extends FeedAdListener {
        void onAdClick();
    }

    public BaiduNativeManager(Context context, String str) {
        this(context, str, 8000);
    }

    public BaiduNativeManager(Context context, String str, int i) {
        this(context, str, true, i);
    }

    public BaiduNativeManager(Context context, String str, boolean z) {
        this(context, str, z, 8000);
    }

    public BaiduNativeManager(Context context, String str, boolean z, int i) {
        this.isCacheVideoOnlyWifi = false;
        this.mBidFloor = -1;
        this.mAdReward = false;
        this.mRewardOnDownloaded = false;
        this.mContext = context;
        this.mAdPlacementId = str;
        this.isCacheVideo = z;
        this.mTimeoutMillis = i;
    }

    public void setCacheVideoOnlyWifi(boolean z) {
        this.isCacheVideoOnlyWifi = z;
    }

    public void loadFeedAd(RequestParameters requestParameters, FeedAdListener feedAdListener) {
        C5796g c5796g = new C5796g(this.mContext, getAdPlacemenId(requestParameters), new C5697ad(feedAdListener), this.isCacheVideo, this.mTimeoutMillis);
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5796g.m18555b(this.mAppSid);
        }
        c5796g.m18549a(getBidFloor(requestParameters));
        c5796g.m18552a(this.mAdReward);
        c5796g.m18557c(this.isCacheVideoOnlyWifi);
        c5796g.m18550a(new C5704ak());
        c5796g.m18556b(this.mRewardOnDownloaded);
        c5796g.m18554b(requestParameters);
    }

    public void loadContentAd(RequestParameters requestParameters, FeedAdListener feedAdListener) {
        C5796g c5796g = new C5796g(this.mContext, new C5697ad(feedAdListener), new C5788dg(this.mContext, getAdPlacemenId(requestParameters), "content", this.isCacheVideo, this.mTimeoutMillis));
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5796g.m18555b(this.mAppSid);
        }
        c5796g.m18549a(getBidFloor(requestParameters));
        c5796g.m18552a(this.mAdReward);
        c5796g.m18557c(this.isCacheVideoOnlyWifi);
        c5796g.m18550a(new C5704ak());
        c5796g.m18556b(this.mRewardOnDownloaded);
        c5796g.m18554b(requestParameters);
    }

    public void loadPortraitVideoAd(RequestParameters requestParameters, PortraitVideoAdListener portraitVideoAdListener) {
        loadPortraitVideoAd(requestParameters, (FeedAdListener) portraitVideoAdListener);
    }

    public void loadPortraitVideoAd(RequestParameters requestParameters, FeedAdListener feedAdListener) {
        C5796g c5796g = new C5796g(this.mContext, new C5697ad(feedAdListener), new C5788dg(this.mContext, getAdPlacemenId(requestParameters), IAdInterListener.AdProdType.PRODUCT_PORTRAITVIDEO, this.isCacheVideo, this.mTimeoutMillis));
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5796g.m18555b(this.mAppSid);
        }
        c5796g.m18549a(getBidFloor(requestParameters));
        c5796g.m18552a(this.mAdReward);
        c5796g.m18557c(this.isCacheVideoOnlyWifi);
        c5796g.m18550a(new C5704ak());
        c5796g.m18556b(this.mRewardOnDownloaded);
        c5796g.m18554b(requestParameters);
    }

    public void loadFeedEntryAd(RequestParameters requestParameters, EntryAdListener entryAdListener) {
        C5796g c5796g = new C5796g(this.mContext, getAdPlacemenId(requestParameters), entryAdListener, this.isCacheVideo, this.mTimeoutMillis);
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5796g.m18555b(this.mAppSid);
        }
        c5796g.m18554b(requestParameters);
    }

    public void loadInsiteAd(RequestParameters requestParameters, FeedAdListener feedAdListener) {
        C5796g c5796g = new C5796g(this.mContext, new C5697ad(feedAdListener), new C5788dg(this.mContext, getAdPlacemenId(requestParameters), IAdInterListener.AdProdType.PRODUCT_INSITE, this.isCacheVideo, this.mTimeoutMillis));
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5796g.m18555b(this.mAppSid);
        }
        c5796g.m18549a(getBidFloor(requestParameters));
        c5796g.m18552a(this.mAdReward);
        c5796g.m18557c(this.isCacheVideoOnlyWifi);
        c5796g.m18550a(new C5704ak());
        c5796g.m18556b(this.mRewardOnDownloaded);
        c5796g.m18554b(requestParameters);
    }

    public void loadPrerollVideo(RequestParameters requestParameters, FeedAdListener feedAdListener) {
        C5796g c5796g = new C5796g(this.mContext, getAdPlacemenId(requestParameters), new C5697ad(feedAdListener), this.isCacheVideo, 8000, IAdInterListener.AdProdType.PRODUCT_PREROLL);
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5796g.m18555b(this.mAppSid);
        }
        c5796g.m18549a(getBidFloor(requestParameters));
        c5796g.m18552a(this.mAdReward);
        c5796g.m18556b(this.mRewardOnDownloaded);
        c5796g.m18554b(requestParameters);
    }

    public void loadExpressAd(RequestParameters requestParameters, ExpressAdListener expressAdListener) {
        C5796g c5796g = new C5796g(this.mContext, getAdPlacemenId(requestParameters), expressAdListener, this.isCacheVideo, this.mTimeoutMillis);
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5796g.m18555b(this.mAppSid);
        }
        c5796g.m18549a(getBidFloor(requestParameters));
        c5796g.m18557c(this.isCacheVideoOnlyWifi);
        c5796g.m18550a(new C5704ak());
        c5796g.m18554b(requestParameters);
    }

    public String getFeedBiddingToken(RequestParameters requestParameters) {
        C5788dg c5788dg = new C5788dg(this.mContext, getAdPlacemenId(requestParameters), "feed", this.isCacheVideo, this.mTimeoutMillis);
        RequestParameters requestParametersBuild = requestParameters == null ? new RequestParameters.Builder().build() : requestParameters;
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5788dg.m18212h(this.mAppSid);
        }
        c5788dg.f21283r = getBidFloor(requestParameters);
        c5788dg.m18493c(this.mAdReward);
        c5788dg.m18494d(this.mRewardOnDownloaded);
        c5788dg.m18485a(requestParametersBuild);
        this.mRequestParameters = requestParametersBuild;
        return c5788dg.m18220l();
    }

    public String getExpressFeedBiddingToken(RequestParameters requestParameters) {
        C5788dg c5788dg = new C5788dg(this.mContext, getAdPlacemenId(requestParameters), "feed", this.isCacheVideo, this.mTimeoutMillis);
        c5788dg.m18480a(1);
        RequestParameters requestParametersBuild = requestParameters == null ? new RequestParameters.Builder().build() : requestParameters;
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5788dg.m18212h(this.mAppSid);
        }
        c5788dg.f21283r = getBidFloor(requestParameters);
        c5788dg.m18494d(this.mRewardOnDownloaded);
        c5788dg.m18493c(this.mAdReward);
        c5788dg.m18485a(requestParametersBuild);
        this.mRequestParameters = requestParametersBuild;
        return c5788dg.m18220l();
    }

    public void loadBidAdForFeed(String str, FeedAdListener feedAdListener) {
        loadBiddingAd(this.mRequestParameters, "feed", str, feedAdListener, null);
    }

    public void loadBidAdForExpress(String str, ExpressAdListener expressAdListener) {
        loadBiddingAd(this.mRequestParameters, "feed", str, null, expressAdListener);
    }

    @Deprecated
    public void setFeedBiddingData(RequestParameters requestParameters, String str, FeedAdListener feedAdListener) {
        C5796g c5796g = new C5796g(this.mContext, getAdPlacemenId(requestParameters), new C5697ad(feedAdListener), this.isCacheVideo, this.mTimeoutMillis);
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5796g.m18555b(this.mAppSid);
        }
        c5796g.m18549a(getBidFloor(requestParameters));
        c5796g.m18552a(this.mAdReward);
        c5796g.m18557c(this.isCacheVideoOnlyWifi);
        c5796g.m18550a(new C5704ak());
        c5796g.m18556b(this.mRewardOnDownloaded);
        c5796g.m18547a(requestParameters);
        c5796g.m18551a(str);
    }

    @Deprecated
    public void setExpressFeedBiddingData(RequestParameters requestParameters, String str, ExpressAdListener expressAdListener) {
        C5796g c5796g = new C5796g(this.mContext, getAdPlacemenId(requestParameters), expressAdListener, this.isCacheVideo, this.mTimeoutMillis);
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5796g.m18555b(this.mAppSid);
        }
        c5796g.m18549a(getBidFloor(requestParameters));
        c5796g.m18552a(this.mAdReward);
        c5796g.m18557c(this.isCacheVideoOnlyWifi);
        c5796g.m18550a(new C5704ak());
        c5796g.m18556b(this.mRewardOnDownloaded);
        c5796g.m18547a(requestParameters);
        c5796g.m18551a(str);
    }

    public String getPortraitVideoBiddingToken(RequestParameters requestParameters) {
        C5788dg c5788dg = new C5788dg(this.mContext, getAdPlacemenId(requestParameters), IAdInterListener.AdProdType.PRODUCT_PORTRAITVIDEO, this.isCacheVideo, this.mTimeoutMillis);
        RequestParameters requestParametersBuild = requestParameters == null ? new RequestParameters.Builder().build() : requestParameters;
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5788dg.m18212h(this.mAppSid);
        }
        c5788dg.f21283r = getBidFloor(requestParameters);
        c5788dg.m18494d(this.mRewardOnDownloaded);
        c5788dg.m18493c(this.mAdReward);
        c5788dg.m18485a(requestParametersBuild);
        this.mRequestParameters = requestParametersBuild;
        return c5788dg.m18220l();
    }

    @Deprecated
    public void loadBidAdForPortraitVideo(String str, PortraitVideoAdListener portraitVideoAdListener) {
        loadBiddingAd(this.mRequestParameters, IAdInterListener.AdProdType.PRODUCT_PORTRAITVIDEO, str, portraitVideoAdListener, null);
    }

    public void loadBidAdForPortraitVideo(String str, FeedAdListener feedAdListener) {
        loadBiddingAd(this.mRequestParameters, IAdInterListener.AdProdType.PRODUCT_PORTRAITVIDEO, str, feedAdListener, null);
    }

    @Deprecated
    public void setPortraitVideoBiddingData(RequestParameters requestParameters, String str, PortraitVideoAdListener portraitVideoAdListener) {
        C5796g c5796g = new C5796g(this.mContext, new C5697ad(portraitVideoAdListener), new C5788dg(this.mContext, getAdPlacemenId(requestParameters), IAdInterListener.AdProdType.PRODUCT_PORTRAITVIDEO, this.isCacheVideo, this.mTimeoutMillis));
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5796g.m18555b(this.mAppSid);
        }
        c5796g.m18549a(getBidFloor(requestParameters));
        c5796g.m18552a(this.mAdReward);
        c5796g.m18557c(this.isCacheVideoOnlyWifi);
        c5796g.m18550a(new C5704ak());
        c5796g.m18556b(this.mRewardOnDownloaded);
        c5796g.m18547a(requestParameters);
        c5796g.m18551a(str);
    }

    private void loadBiddingAd(RequestParameters requestParameters, String str, String str2, FeedAdListener feedAdListener, ExpressAdListener expressAdListener) {
        C5788dg c5788dg = new C5788dg(this.mContext, getAdPlacemenId(requestParameters), str, this.isCacheVideo, this.mTimeoutMillis);
        if (!TextUtils.isEmpty(this.mAppSid)) {
            c5788dg.m18212h(this.mAppSid);
        }
        c5788dg.f21283r = getBidFloor(requestParameters);
        c5788dg.m18493c(this.mAdReward);
        c5788dg.m18494d(this.mRewardOnDownloaded);
        c5788dg.m18491b(this.isCacheVideoOnlyWifi);
        if (feedAdListener != null) {
            c5788dg.m18486a(new C5697ad(feedAdListener));
        } else if (expressAdListener != null) {
            c5788dg.m18484a(expressAdListener);
            c5788dg.m18480a(1);
        }
        c5788dg.m18487a(new C5704ak());
        if (requestParameters == null) {
            requestParameters = new RequestParameters.Builder().build();
        }
        c5788dg.m18485a(requestParameters);
        c5788dg.m18220l();
        c5788dg.m18202c(str2);
    }

    private String getAdPlacemenId(RequestParameters requestParameters) {
        if (requestParameters != null) {
            String adPlacementId = requestParameters.getAdPlacementId();
            if (!TextUtils.isEmpty(adPlacementId)) {
                return adPlacementId;
            }
        }
        return this.mAdPlacementId;
    }

    private int getBidFloor(RequestParameters requestParameters) {
        int bidFloor;
        return (requestParameters == null || (bidFloor = requestParameters.getBidFloor()) <= 0) ? this.mBidFloor : bidFloor;
    }

    public void setAppSid(String str) {
        this.mAppSid = str;
    }

    public void setBidFloor(int i) {
        this.mBidFloor = i;
    }

    public void setAdReward(boolean z) {
        this.mAdReward = z;
    }

    public void setRewardOnDownloaded(boolean z) {
        this.mRewardOnDownloaded = z;
    }
}
