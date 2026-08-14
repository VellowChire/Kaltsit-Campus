package com.ali.user.open.oauth.dingtalk;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.ali.user.open.core.Site;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.oauth.OauthCallback;
import java.util.HashMap;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: loaded from: classes2.dex */
public class DingtalkAuthRespHandler {
    private static String ERR_AUTH_DENIED = "-4";
    private static String ERR_OK = "0";
    private static String ERR_USER_CANCEL = " -2";
    private static final String TAG = "Login.DingtalkAuthRespHandler";
    private static volatile DingtalkAuthRespHandler sInstance;
    private OauthCallback mCallback;

    public static DingtalkAuthRespHandler getInstance() {
        if (sInstance == null) {
            synchronized (DingtalkAuthRespHandler.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new DingtalkAuthRespHandler();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private DingtalkAuthRespHandler() {
    }

    public void setCallback(OauthCallback oauthCallback) {
        this.mCallback = oauthCallback;
    }

    public void handleDingtalkAuthResp(Activity activity) {
        if (activity != null) {
            try {
            } catch (Exception e) {
                SDKLogger.m1851d(TAG, "handleDingtalkAuthResp error:" + e.getMessage());
            }
            if (!activity.isFinishing()) {
                if (this.mCallback == null) {
                    SDKLogger.m1851d(TAG, "handleDingtalkAuthResp callback is null");
                    return;
                }
                Intent intent = activity.getIntent();
                if (intent == null) {
                    SDKLogger.m1851d(TAG, "handleDingtalkAuthResp intent is null");
                    return;
                }
                String stringExtra = intent.getStringExtra(SignConstants.MIDDLE_PARAM_AUTHCODE);
                String stringExtra2 = intent.getStringExtra("error");
                if (TextUtils.isEmpty(stringExtra)) {
                    if (TextUtils.equals(ERR_USER_CANCEL, stringExtra2)) {
                        this.mCallback.onFail(Site.DING, 904, stringExtra2);
                    } else {
                        this.mCallback.onFail(Site.DING, 903, stringExtra2);
                    }
                } else {
                    HashMap map = new HashMap();
                    map.put(SignConstants.MIDDLE_PARAM_AUTHCODE, stringExtra);
                    this.mCallback.onSuccess(Site.DING, map);
                }
                activity.finish();
                this.mCallback = null;
                return;
            }
        }
        SDKLogger.m1851d(TAG, "handleDingtalkAuthResp return");
    }
}
