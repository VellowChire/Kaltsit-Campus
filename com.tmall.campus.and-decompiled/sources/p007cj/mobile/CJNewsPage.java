package p007cj.mobile;

import android.app.Activity;
import android.content.Intent;
import p007cj.mobile.content.ContentCommon;
import p007cj.mobile.content.news.CJNewsActivity;
import p007cj.mobile.listener.CJRewardListener;

/* JADX INFO: loaded from: classes.dex */
public class CJNewsPage {
    public String interstitialId;
    public String nativeExpressId;
    public String title = "新闻资讯";
    public int downTime = 60;
    public int readCount = 3;

    public CJNewsPage setDownTime(int i) {
        this.downTime = i;
        return this;
    }

    public CJNewsPage setInterstitialId(String str) {
        this.interstitialId = str;
        return this;
    }

    public CJNewsPage setNativeExpressId(String str) {
        this.nativeExpressId = str;
        return this;
    }

    public CJNewsPage setReadCount(int i) {
        this.readCount = i;
        return this;
    }

    public CJNewsPage setTitle(String str) {
        this.title = str;
        return this;
    }

    public void showPage(Activity activity, CJRewardListener cJRewardListener) {
        ContentCommon.rewardListener = cJRewardListener;
        Intent intent = new Intent(activity, (Class<?>) CJNewsActivity.class);
        intent.putExtra("title", this.title);
        intent.putExtra("interstitialId", this.interstitialId);
        intent.putExtra("nativeExpressId", this.nativeExpressId);
        intent.putExtra("readCount", this.readCount);
        intent.putExtra("downTime", this.downTime);
        activity.startActivity(intent);
    }
}
