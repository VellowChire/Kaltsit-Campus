package p007cj.mobile;

import android.app.Activity;
import android.content.Intent;
import p007cj.mobile.content.ContentCommon;
import p007cj.mobile.content.videoContent.CJVideoContentActivity;
import p007cj.mobile.listener.CJRewardListener;

/* JADX INFO: loaded from: classes.dex */
public class CJVideoEnhance {
    public int rewardCount;
    public int rewardCountNow;
    public String rewardId;
    public int rewardTime;
    public String videoContentId;

    public CJVideoEnhance setRewardCount(int i) {
        this.rewardCount = i;
        return this;
    }

    public CJVideoEnhance setRewardCountNow(int i) {
        this.rewardCountNow = i;
        return this;
    }

    public CJVideoEnhance setRewardId(String str) {
        this.rewardId = str;
        return this;
    }

    public CJVideoEnhance setRewardTime(int i) {
        this.rewardTime = i;
        return this;
    }

    public CJVideoEnhance setVideoContentId(String str) {
        this.videoContentId = str;
        return this;
    }

    public void showPage(Activity activity, CJRewardListener cJRewardListener) {
        ContentCommon.rewardListener = cJRewardListener;
        Intent intent = new Intent(activity, (Class<?>) CJVideoContentActivity.class);
        intent.putExtra("videoContentId", this.videoContentId);
        intent.putExtra("rewardId", this.rewardId);
        intent.putExtra("rewardCount", this.rewardCount);
        intent.putExtra("rewardTime", this.rewardTime);
        intent.putExtra("rewardCountNow", this.rewardCountNow);
        activity.startActivity(intent);
    }
}
