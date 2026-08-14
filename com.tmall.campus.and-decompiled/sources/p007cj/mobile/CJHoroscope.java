package p007cj.mobile;

import android.app.Activity;
import android.content.Intent;
import p007cj.mobile.content.ContentCommon;
import p007cj.mobile.content.horoscope.CJHoroscopeActivity;
import p007cj.mobile.listener.CJRewardListener;

/* JADX INFO: loaded from: classes.dex */
public class CJHoroscope {
    public String bannerId;
    public String interstitialId;
    public String userId;

    public CJHoroscope setBannerId(String str) {
        this.bannerId = str;
        return this;
    }

    public CJHoroscope setInterstitialId(String str) {
        this.interstitialId = str;
        return this;
    }

    public CJHoroscope setUserId(String str) {
        this.userId = str;
        return this;
    }

    public void show(Activity activity, String str, CJRewardListener cJRewardListener) {
        ContentCommon.rewardListener = cJRewardListener;
        Intent intent = new Intent(activity, (Class<?>) CJHoroscopeActivity.class);
        intent.putExtra("interstitialId", this.interstitialId);
        intent.putExtra("rewardId", str);
        intent.putExtra("bannerId", this.bannerId);
        intent.putExtra("userId", this.userId);
        activity.startActivity(intent);
    }
}
