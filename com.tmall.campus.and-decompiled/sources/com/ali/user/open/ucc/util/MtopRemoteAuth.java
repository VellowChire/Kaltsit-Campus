package com.ali.user.open.ucc.util;

import com.ali.user.open.callback.LoginCallback;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.service.UserTrackerService;
import com.ali.user.open.oauth.OauthCallback;
import com.ali.user.open.oauth.OauthService;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MtopRemoteAuth {
    public static void login(final LoginCallback loginCallback) {
        sendUT("OAUTH_LOGIN_ENTER");
        HashMap map = new HashMap();
        map.put("needSession", "1");
        ((OauthService) AliMemberSDK.getService(OauthService.class)).oauth(null, "taobao", map, new OauthCallback() { // from class: com.ali.user.open.ucc.util.MtopRemoteAuth.1
            @Override // com.ali.user.open.oauth.OauthCallback
            public void onSuccess(String str, Map map2) {
                MtopRemoteAuth.sendUT("OAUTH_LOGIN_SUCCESS");
                LoginCallback loginCallback2 = loginCallback;
                if (loginCallback2 != null) {
                    loginCallback2.onSuccess(null);
                }
            }

            @Override // com.ali.user.open.oauth.OauthCallback
            public void onFail(String str, int i, String str2) {
                MtopRemoteAuth.sendUT("OAUTH_LOGIN_FAIL");
                LoginCallback loginCallback2 = loginCallback;
                if (loginCallback2 != null) {
                    loginCallback2.onFailure(i, str2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendUT(String str) {
        try {
            ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_UccMtopAuthLogin", str, null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
