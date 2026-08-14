package p007cj.mobile;

import android.app.Activity;
import android.content.Intent;
import p007cj.mobile.content.ContentCommon;
import p007cj.mobile.content.ContentWebViewActivity;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.utils.HttpCommon;

/* JADX INFO: loaded from: classes.dex */
public class CJIdiomGame {
    public String interstitialId;
    public String rewardId;

    public CJIdiomGame setInterstitialId(String str) {
        this.interstitialId = str;
        return this;
    }

    public CJIdiomGame setRewardId(String str) {
        this.rewardId = str;
        return this;
    }

    public void showGame(Activity activity, CJRewardListener cJRewardListener) {
        ContentCommon.rewardListener = cJRewardListener;
        Intent intent = new Intent(activity, (Class<?>) ContentWebViewActivity.class);
        intent.putExtra("rewardId", this.rewardId);
        intent.putExtra("interstitialId", this.interstitialId);
        intent.putExtra("url", HttpCommon.WebGameIdiom);
        activity.startActivity(intent);
    }
}
