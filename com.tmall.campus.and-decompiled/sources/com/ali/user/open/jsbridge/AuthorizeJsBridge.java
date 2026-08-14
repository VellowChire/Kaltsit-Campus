package com.ali.user.open.jsbridge;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.ali.user.open.authorize.AuthorizeCallback;
import com.ali.user.open.authorize.AuthorizeService;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.callback.InitResultCallback;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.ucc.UccService;
import com.ali.user.open.ucc.data.DefaultDataProvider;
import com.amap.api.services.core.AMapException;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AuthorizeJsBridge extends WVApiPlugin {
    private final int TYPE_AUTHORIZE = 1;

    public static void register() {
        try {
            WVPluginManager.registerPlugin("aluAuthorizeBridge", AuthorizeJsBridge.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("authorize".equals(str)) {
            authorizeAction(1, str2, wVCallBackContext);
            return true;
        }
        wVCallBackContext.error();
        return false;
    }

    private void authorizeAction(final int i, final String str, final WVCallBackContext wVCallBackContext) {
        if (KernelContext.sdkInitialized.booleanValue()) {
            if (i == 1) {
                authorize(str, wVCallBackContext);
            }
        } else {
            if (TextUtils.isEmpty(AliMemberSDK.getMasterSite())) {
                AliMemberSDK.setMasterSite("taobao");
            }
            AliMemberSDK.init(this.mContext.getApplicationContext(), new InitResultCallback() { // from class: com.ali.user.open.jsbridge.AuthorizeJsBridge.1
                @Override // com.ali.user.open.core.callback.InitResultCallback
                public void onSuccess() {
                    AuthorizeJsBridge.this.setUccDataProvider();
                    if (i == 1) {
                        AuthorizeJsBridge.this.authorize(str, wVCallBackContext);
                    }
                }

                @Override // com.ali.user.open.core.callback.FailureCallback
                public void onFailure(int i2, String str2) {
                    AuthorizeJsBridge.this.onFailCallback(wVCallBackContext, i2, str2);
                }
            });
        }
    }

    public synchronized void authorize(String str, final WVCallBackContext wVCallBackContext) {
        if (wVCallBackContext == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                String str2 = (String) new JSONObject(str).get("authorizeScene");
                if (TextUtils.isEmpty(str2)) {
                    onFailCallback(wVCallBackContext, AMapException.CODE_AMAP_SERVICE_UNKNOWN_ERROR, "authorizeScene不可为空");
                    return;
                }
                ((AuthorizeService) AliMemberSDK.getService(AuthorizeService.class)).authorizeWithScene(str2, (Map) null, new AuthorizeCallback() { // from class: com.ali.user.open.jsbridge.AuthorizeJsBridge.2
                    public void onSuccess(Map map) {
                        if (wVCallBackContext != null) {
                            wVCallBackContext.success(new WVResult());
                        }
                    }

                    public void onFail(int i, String str3) {
                        AuthorizeJsBridge.this.onFailCallback(wVCallBackContext, i, str3);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                onFailCallback(wVCallBackContext, 1299, "系统异常");
            }
        } else {
            onFailCallback(wVCallBackContext, AMapException.CODE_AMAP_SERVICE_UNKNOWN_ERROR, "参数不能为空");
        }
    }

    public void setUccDataProvider() {
        ((UccService) AliMemberSDK.getService(UccService.class)).setUccDataProvider(new DefaultDataProvider());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFailCallback(WVCallBackContext wVCallBackContext, int i, String str) {
        if (wVCallBackContext != null) {
            WVResult wVResult = new WVResult();
            wVResult.setResult("HY_FAILED");
            wVResult.addData("code", String.valueOf(i));
            wVResult.addData("message", str);
            wVCallBackContext.error(wVResult);
        }
    }
}
