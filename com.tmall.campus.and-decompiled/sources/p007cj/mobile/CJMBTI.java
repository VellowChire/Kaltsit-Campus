package p007cj.mobile;

import android.app.Activity;
import android.content.Intent;
import p007cj.mobile.content.ContentCommon;
import p007cj.mobile.content.mbti.CJMBTIActivity;
import p007cj.mobile.listener.CJRewardListener;

/* JADX INFO: loaded from: classes.dex */
public class CJMBTI {
    public String interstitialId;
    public String nativeExpressId;
    public String rewardId;
    public int rewardInterval = 3;
    public String userId;

    public CJMBTI setInterstitialId(String str) {
        this.interstitialId = str;
        return this;
    }

    public CJMBTI setNativeExpressId(String str) {
        this.nativeExpressId = str;
        return this;
    }

    public CJMBTI setRewardId(String str) {
        this.rewardId = str;
        return this;
    }

    public CJMBTI setRewardInterval(int i) {
        this.rewardInterval = i;
        return this;
    }

    public CJMBTI setUserId(String str) {
        this.userId = str;
        return this;
    }

    public void show(Activity activity, CJRewardListener cJRewardListener) {
        ContentCommon.rewardListener = cJRewardListener;
        Intent intent = new Intent(activity, (Class<?>) CJMBTIActivity.class);
        intent.putExtra("userId", this.userId);
        intent.putExtra("rewardId", this.rewardId);
        intent.putExtra("interstitialId", this.interstitialId);
        intent.putExtra("nativeExpressId", this.nativeExpressId);
        intent.putExtra("rewardInterval", this.rewardInterval);
        activity.startActivity(intent);
    }
}
