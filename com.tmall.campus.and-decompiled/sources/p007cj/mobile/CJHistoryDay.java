package p007cj.mobile;

import android.app.Activity;
import android.content.Intent;
import p007cj.mobile.content.ContentCommon;
import p007cj.mobile.content.history.CJHistoryDayActivity;
import p007cj.mobile.listener.CJRewardListener;

/* JADX INFO: loaded from: classes.dex */
public class CJHistoryDay {
    public String interstitialId;
    public String rewardId;
    public String userId;

    public CJHistoryDay setInterstitialId(String str) {
        this.interstitialId = str;
        return this;
    }

    public CJHistoryDay setRewardId(String str) {
        this.rewardId = str;
        return this;
    }

    public CJHistoryDay setUserId(String str) {
        this.userId = str;
        return this;
    }

    public void show(Activity activity, CJRewardListener cJRewardListener) {
        ContentCommon.rewardListener = cJRewardListener;
        Intent intent = new Intent(activity, (Class<?>) CJHistoryDayActivity.class);
        intent.putExtra("interstitialId", this.interstitialId);
        intent.putExtra("rewardId", this.rewardId);
        intent.putExtra("userId", this.userId);
        activity.startActivity(intent);
    }
}
