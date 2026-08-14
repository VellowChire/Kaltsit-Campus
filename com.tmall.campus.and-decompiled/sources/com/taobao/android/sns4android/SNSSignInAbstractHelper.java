package com.taobao.android.sns4android;

import android.app.Activity;
import android.content.Intent;
import com.ali.user.mobile.log.UserTrackAdapter;
import java.util.Map;
import java.util.Properties;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SNSSignInAbstractHelper {
    public SNSSignInListener snsSignInListener;

    public void auth(Activity activity, SNSSignInListener sNSSignInListener) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public abstract void signIn(Activity activity);

    public void signOut(Activity activity) {
    }

    public SNSSignInAbstractHelper setSNSSignInListener(SNSSignInListener sNSSignInListener) {
        this.snsSignInListener = sNSSignInListener;
        return this;
    }

    public void signIn(Activity activity, Map<String, String> map) {
        signIn(activity);
    }

    public void auth(Activity activity, SNSSignInListener sNSSignInListener, JSONObject jSONObject) {
        auth(activity, sNSSignInListener);
    }

    public void resultUT(String str, String str2) {
        Properties properties = new Properties();
        properties.setProperty("result", str2);
        UserTrackAdapter.sendUT(str, "GetAuthKey_Result", properties);
    }
}
