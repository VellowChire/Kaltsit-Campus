package p007cj.mobile.p010ad.supply.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.io.IOException;
import java.util.HashMap;
import mtopsdk.security.util.SignConstants;
import org.json.JSONObject;
import p007cj.mobile.p010ad.supply.Bean;
import p007cj.mobile.p010ad.supply.SupplyCommon;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.videocache.VideoUtils;

/* JADX INFO: loaded from: classes.dex */
public class Reward {
    public Bean adData;
    public String cjPosId;
    public int full_padding;
    public RewardListener listener;
    public String requestId;
    public String url3 = "https://v1-lm.adukwai.com/upic/2023/02/18/14/BMjAyMzAyMTgxNDE5NDZfNzA5ODY1ODE0Xzk2NDc4NDE4ODQ0XzJfMw==_b_B37be32fab59e9b1fb0523acae5fa2a45.mp4";
    public boolean isVideoSound = false;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.supply.reward.Reward.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            Reward.this.listener.onLoad();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void toJson(Context context, String str, RewardListener rewardListener) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.optInt("code") != 1) {
            noAd(context, rewardListener);
            return;
        }
        this.adData = new Bean();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        this.adData.setAp(jSONObjectOptJSONObject.optString("ap"));
        this.adData.setD_url(jSONObjectOptJSONObject.optString("d_url"));
        this.adData.setDesc(jSONObjectOptJSONObject.optString("desc"));
        this.adData.setTitle(jSONObjectOptJSONObject.optString("title"));
        this.adData.setTp(jSONObjectOptJSONObject.optInt("tp"));
        this.adData.setUid(jSONObjectOptJSONObject.optString("uid"));
        this.adData.setUrl(jSONObjectOptJSONObject.optString("url"));
        this.adData.setTs(jSONObjectOptJSONObject.optInt(TimeDisplaySetting.TIME_DISPLAY_SETTING));
        this.adData.setT_url(jSONObjectOptJSONObject.optString("t_url"));
        loadVideo(context, this.adData.getUrl(), rewardListener);
    }

    public void loadReward(final Context context, String str, String str2, final RewardListener rewardListener) {
        SupplyCommon.rewardListenerMap.put(str2, rewardListener);
        this.requestId = str2;
        this.cjPosId = str;
        this.listener = rewardListener;
        HashMap map = new HashMap();
        map.put("rid", str2);
        map.put("adType", Integer.valueOf(AdType.Reward));
        map.put("appKey", Common.appKey);
        map.put("adKey", str);
        map.put("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
        HttpUtils.httpPost(context, HttpCommon.supMat, map, new HttpCallback() { // from class: cj.mobile.ad.supply.reward.Reward.1
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                Reward.this.noAd(context, rewardListener);
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str3) {
                LogUtils.logV("sup", str3);
                try {
                    Reward.this.toJson(context, str3, rewardListener);
                } catch (Exception e) {
                    e.printStackTrace();
                    Reward.this.noAd(context, rewardListener);
                }
            }
        });
    }

    public void loadVideo(Context context, String str, RewardListener rewardListener) {
        VideoUtils.getProxy(context.getApplicationContext()).getProxyUrl(str);
        this.handler.sendEmptyMessage(1);
    }

    public void noAd(Context context, RewardListener rewardListener) {
        Bean bean = new Bean();
        this.adData = bean;
        bean.setAp("");
        this.adData.setDesc("测试");
        this.adData.setTitle("测试");
        this.adData.setTp(0);
        this.adData.setUid("00000");
        this.adData.setUrl(this.url3);
        this.adData.setTs(5);
        this.adData.setT_url("https://dftb.pyje07.cn/qw/mark?c=mijie_1026_wnn&spm=page_name.h5.pty-entrance~channel-mijie_1026_wnn~std-87927");
        loadVideo(context, this.url3, rewardListener);
    }

    public void setFullPadding(int i) {
        this.full_padding = i;
    }

    public void setIsVideoSound(boolean z) {
        this.isVideoSound = z;
    }

    public void showReward(Activity activity) {
        if (this.adData != null) {
            Intent intent = new Intent();
            intent.setClass(activity, SupplyVideoActivity.class);
            intent.putExtra("bean", this.adData);
            intent.putExtra("cjPosId", this.cjPosId);
            intent.putExtra(SignConstants.MIDDLE_PARAM_REQUEST_ID, this.requestId);
            intent.putExtra("isVideoSound", this.isVideoSound);
            activity.startActivity(intent);
        }
    }
}
