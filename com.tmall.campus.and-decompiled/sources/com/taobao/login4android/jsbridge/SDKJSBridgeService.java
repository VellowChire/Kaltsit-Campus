package com.taobao.login4android.jsbridge;

import android.os.AsyncTask;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.app.init.Debuggable;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.base.helper.LoginDataHelper;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.login.service.impl.UserLoginServiceImpl;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.p025ui.WebConstant;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.service.UIService;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.broadcast.LoginAction;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class SDKJSBridgeService extends WVApiPlugin {
    private String Tag = "SDKJSBridgeService";

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("help".equals(str)) {
            setHelp(wVCallBackContext, str2);
            return true;
        }
        if (WebConstant.SHOW_SKIP_MENU.equals(str)) {
            showSkipMenu(wVCallBackContext, str2);
            return true;
        }
        if (!"testAccountSsoLogin".equals(str)) {
            return false;
        }
        testSsoLogin(wVCallBackContext, str2);
        return true;
    }

    private void paramErrorCallback(WVCallBackContext wVCallBackContext) {
        if (wVCallBackContext != null) {
            paramError(wVCallBackContext);
        }
    }

    public synchronized void testSsoLogin(final WVCallBackContext wVCallBackContext, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String str2 = (String) jSONObject.get("action");
                final String str3 = (String) jSONObject.get("token");
                if (!TextUtils.isEmpty(str3) && "testAccountSso".equals(str2)) {
                    BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_LOGOUT, false, 0, str, "before recover account");
                    new CoordinatorWrapper().execute(new AsyncTask<Object, Void, RpcResponse<LoginReturnData>>() { // from class: com.taobao.login4android.jsbridge.SDKJSBridgeService.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // android.os.AsyncTask
                        public RpcResponse<LoginReturnData> doInBackground(Object[] objArr) {
                            LoginParam loginParam = new LoginParam();
                            loginParam.token = str3;
                            loginParam.site = DataProviderFactory.getDataProvider().getSite();
                            try {
                                return UserLoginServiceImpl.getInstance().unifySsoTokenLogin(loginParam);
                            } catch (Exception unused) {
                                return null;
                            }
                        }

                        @Override // android.os.AsyncTask
                        public void onPostExecute(RpcResponse<LoginReturnData> rpcResponse) {
                            int i;
                            String str4;
                            LoginReturnData loginReturnData;
                            if (rpcResponse != null && (loginReturnData = rpcResponse.returnValue) != null && rpcResponse.code == 3000) {
                                LoginDataHelper.processLoginReturnData(true, loginReturnData, "");
                                WVResult wVResult = new WVResult();
                                wVResult.setResult("HY_SUCCESS");
                                WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                                if (wVCallBackContext2 != null) {
                                    wVCallBackContext2.success(wVResult);
                                    return;
                                }
                                return;
                            }
                            if (rpcResponse == null) {
                                i = -1;
                                str4 = AtomString.ATOM_Error;
                            } else {
                                i = rpcResponse.code;
                                str4 = rpcResponse.message;
                            }
                            WVCallBackContext wVCallBackContext3 = wVCallBackContext;
                            if (wVCallBackContext3 != null) {
                                SDKJSBridgeService.this.failCallback(wVCallBackContext3, str4, String.valueOf(i));
                            }
                        }
                    }, new Object[0]);
                }
                return;
            } catch (JSONException unused) {
                paramErrorCallback(wVCallBackContext);
                return;
            }
        }
        paramErrorCallback(wVCallBackContext);
    }

    private void paramError(WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        wVResult.setResult("HY_PARAM_ERR");
        wVCallBackContext.error(wVResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void failCallback(WVCallBackContext wVCallBackContext, String str, String str2) {
        WVResult wVResult = new WVResult();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("message", str);
            jSONObject.put("code", str2);
        } catch (Exception unused) {
        }
        wVResult.setData(jSONObject);
        wVResult.setResult("HY_FAILED");
        wVCallBackContext.error(wVResult);
    }

    public synchronized void setHelp(WVCallBackContext wVCallBackContext, String str) {
        LoginApprearanceExtensions loginApprearanceExtensions = AliUserLogin.mAppreanceExtentions;
        if (loginApprearanceExtensions != null && loginApprearanceExtensions.needHelp()) {
            requestHelp(wVCallBackContext, str);
        }
    }

    public void requestHelp(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (Debuggable.isDebug()) {
                TLogAdapter.m1843d(this.Tag, "jsobj = " + jSONObject.toString());
            }
            ((UIService) ServiceFactory.getService(UIService.class)).switchWebViewTitleBarRightButton(this.mContext, true, (String) jSONObject.get("key1"));
            WVResult wVResult = new WVResult();
            wVResult.setResult("success");
            wVCallBackContext.success(wVResult);
        } catch (JSONException unused) {
            paramError(wVCallBackContext);
        }
    }

    public void showSkipMenu(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (Debuggable.isDebug()) {
                TLogAdapter.m1843d(this.Tag, "jsobj = " + jSONObject.toString());
            }
            ((UIService) ServiceFactory.getService(UIService.class)).switchWebViewTitleBarRightButton(this.mContext, true, "skip");
            WVResult wVResult = new WVResult();
            wVResult.setResult("success");
            wVCallBackContext.success(wVResult);
        } catch (JSONException unused) {
            paramError(wVCallBackContext);
        }
    }
}
