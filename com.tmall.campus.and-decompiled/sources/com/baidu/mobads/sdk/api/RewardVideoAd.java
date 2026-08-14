package com.baidu.mobads.sdk.api;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.C5719az;
import com.baidu.mobads.sdk.internal.C5743bv;
import com.baidu.mobads.sdk.internal.C5791dj;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class RewardVideoAd {
    public static final int DOWNLOAD_APP_CONFIRM_NEVER = 3;
    public static final int DOWNLOAD_APP_CONFIRM_ONLY_MOBILE = 1;
    private static final String TAG = "RewardVideoAd";
    private C5791dj mAdProd;
    private final Context mContext;
    private RequestParameters mRequestParameters;

    public interface RewardVideoAdListener extends ScreenVideoAdListener {
        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onAdClick();

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onAdClose(float f);

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onAdFailed(String str);

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onAdLoaded();

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onAdShow();

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onAdSkip(float f);

        void onRewardVerify(boolean z, Map<String, Object> map);

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onVideoDownloadFailed();

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void onVideoDownloadSuccess();

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        void playCompletion();
    }

    public RewardVideoAd(Context context, String str, RewardVideoAdListener rewardVideoAdListener) {
        this(context, str, rewardVideoAdListener, false);
    }

    public RewardVideoAd(Context context, String str, RewardVideoAdListener rewardVideoAdListener, boolean z) {
        this.mContext = context;
        C5791dj c5791dj = new C5791dj(context, str, z);
        this.mAdProd = c5791dj;
        c5791dj.mo18498a(rewardVideoAdListener);
        if (TextUtils.isEmpty(str)) {
            C5719az.m18091c().mo18142e("RewardVideoAd初始化异常：广告位为空");
        }
    }

    @Deprecated
    public void setDownloadAppConfirmPolicy(int i) {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.m18505a(i);
        }
    }

    public void setUserId(String str) {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.m18509a(str);
        }
    }

    public void setExtraInfo(String str) {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.m18514j(str);
        }
    }

    public void setRequestParameters(RequestParameters requestParameters) {
        C5791dj c5791dj;
        this.mRequestParameters = requestParameters;
        if (requestParameters == null || (c5791dj = this.mAdProd) == null) {
            return;
        }
        c5791dj.m18507a(requestParameters);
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

    public void setRewardInfo(RewardVideoRewardInfo rewardVideoRewardInfo) {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            c5791dj.m18508a(rewardVideoRewardInfo);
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

    public void setShowDialogOnSkip(boolean z) {
        if (this.mAdProd != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("showDialogOnSkip", z);
                this.mAdProd.m18191a(jSONObject);
            } catch (Throwable th) {
                C5743bv.m18291a().m18307c(th);
            }
        }
    }

    public Object getAdDataForKey(String str) {
        C5791dj c5791dj = this.mAdProd;
        if (c5791dj != null) {
            return c5791dj.m18515k(str);
        }
        return null;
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
