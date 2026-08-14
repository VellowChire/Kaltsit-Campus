package p007cj.mobile;

import android.app.Activity;
import android.content.Intent;
import p007cj.mobile.content.game.CJGameActivity;
import p007cj.mobile.utils.HttpCommon;

/* JADX INFO: loaded from: classes.dex */
public class CJGame {
    public void start(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, (Class<?>) CJGameActivity.class);
        intent.putExtra("url", HttpCommon.Games);
        intent.putExtra("type", str);
        intent.putExtra("rewardId", str2);
        activity.startActivity(intent);
    }
}
