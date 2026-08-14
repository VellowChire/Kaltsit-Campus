package com.baidu.mobads.sdk.api;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.AbstractC5731bj;
import com.baidu.mobads.sdk.internal.C5719az;
import com.baidu.mobads.sdk.internal.C5823z;
import com.baidu.mobads.sdk.internal.p232b.C5721a;
import com.baidu.oauth.sdkbqt.auth.AuthInfo;
import com.baidu.oauth.sdkbqt.auth.BdOauthSdk;
import com.baidu.oauth.sdkbqt.auth.BdSsoHandler;
import com.baidu.oauth.sdkbqt.callback.BdOauthCallback;
import com.baidu.oauth.sdkbqt.dto.BdOauthDTO;
import com.baidu.oauth.sdkbqt.result.BdOauthResult;
import com.p1574uc.webview.base.cyclone.ZipError;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ProxyOauthHandler {
    private BdSsoHandler bdSsoHandler;

    public void login(Activity activity, String str, String str2, boolean z, boolean z2, final OauthCodeCallback oauthCodeCallback) {
        if (activity == null) {
            callbackFail(oauthCodeCallback, 303, "Init failed.", null);
            return;
        }
        AuthInfo authInfo = new AuthInfo(activity.getApplicationContext(), str, C5823z.f21885d, "basic", z, str2);
        authInfo.isDebug(true);
        authInfo.setFindViewDelegate(new AuthInfo.FindViewDelegate() { // from class: com.baidu.mobads.sdk.api.ProxyOauthHandler.1
            @Override // com.baidu.oauth.sdkbqt.auth.AuthInfo.FindViewDelegate
            public int oauthResID(String str3) {
                Integer numM18153a = C5721a.m18153a(str3);
                if (numM18153a != null) {
                    return numM18153a.intValue();
                }
                return 0;
            }
        });
        BdOauthSdk.init(authInfo);
        this.bdSsoHandler = new BdSsoHandler(activity);
        BdOauthDTO bdOauthDTO = new BdOauthDTO();
        bdOauthDTO.oauthType = (char) 3;
        bdOauthDTO.state = UUID.randomUUID().toString();
        ArrayList arrayList = new ArrayList();
        arrayList.add("Y29tLmJhaWR1LnNlYXJjaGJveA==");
        bdOauthDTO.authorizedPkgs = arrayList;
        bdOauthDTO.isSilent = true ^ z2;
        this.bdSsoHandler.authorize(bdOauthDTO, new BdOauthCallback() { // from class: com.baidu.mobads.sdk.api.ProxyOauthHandler.2
            @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
            public void onSuccess(BdOauthResult bdOauthResult) {
                ProxyOauthHandler.this.bdSsoHandler = null;
                final String code = bdOauthResult.getCode();
                final JSONObject jSONObjectResultToJson = ProxyOauthHandler.this.resultToJson(bdOauthResult);
                if (TextUtils.isEmpty(code)) {
                    ProxyOauthHandler.this.callbackFail(oauthCodeCallback, ZipError.MZ_ZIP_UNDEFINED_ERROR, "Empty code.", jSONObjectResultToJson);
                } else {
                    AbstractC5731bj.m18183a(new Runnable() { // from class: com.baidu.mobads.sdk.api.ProxyOauthHandler.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            OauthCodeCallback oauthCodeCallback2 = oauthCodeCallback;
                            if (oauthCodeCallback2 != null) {
                                oauthCodeCallback2.onSuccess(code, jSONObjectResultToJson);
                            }
                        }
                    });
                }
            }

            @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
            public void onFailure(BdOauthResult bdOauthResult) {
                ProxyOauthHandler.this.bdSsoHandler = null;
                ProxyOauthHandler.this.callbackFail(oauthCodeCallback, bdOauthResult.getResultCode(), bdOauthResult.getResultMsg(), ProxyOauthHandler.this.resultToJson(bdOauthResult));
            }
        });
    }

    public void authorizeCallBack(int i, int i2, Intent intent) {
        try {
            BdSsoHandler bdSsoHandler = this.bdSsoHandler;
            if (bdSsoHandler != null) {
                bdSsoHandler.authorizeCallBack(i, i2, intent);
            }
        } catch (Exception e) {
            C5719az.m18103e(e);
        }
    }

    public void release() {
        this.bdSsoHandler = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject resultToJson(BdOauthResult bdOauthResult) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sub_code", bdOauthResult.resultSubCode);
            jSONObject.put("sub_msg", bdOauthResult.resultSubMsg);
            jSONObject.put("is_visible_auth", bdOauthResult.isVisibleAuth);
            jSONObject.put("is_degrade", bdOauthResult.isDegrade);
            jSONObject.put("is_install_bd_app", bdOauthResult.isInstallBdApp);
            jSONObject.put("is_pass_new_version", bdOauthResult.isPassNewVersion);
            jSONObject.put("app_version", bdOauthResult.appVersion);
            jSONObject.put("pass_sdk_version", bdOauthResult.passSdkVersion);
            jSONObject.put("allow_launch_auth_app", bdOauthResult.allowLaunchAuthApp);
            jSONObject.put("login_state_before_auth", bdOauthResult.loginStateBeforeAuth);
            jSONObject.put("login_state_after_auth", bdOauthResult.loginStateAfterAuth);
        } catch (Throwable th) {
            C5719az.m18103e(th);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackFail(final OauthCodeCallback oauthCodeCallback, final int i, final String str, final JSONObject jSONObject) {
        AbstractC5731bj.m18183a(new Runnable() { // from class: com.baidu.mobads.sdk.api.ProxyOauthHandler.3
            @Override // java.lang.Runnable
            public void run() {
                OauthCodeCallback oauthCodeCallback2 = oauthCodeCallback;
                if (oauthCodeCallback2 != null) {
                    oauthCodeCallback2.onFailure(i, str, jSONObject);
                }
            }
        });
    }
}
