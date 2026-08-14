package com.taobao.login4android.membercenter.security;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.login.action.LoginResActions;
import com.taobao.login4android.Login;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class AccountSecurityJSbridge extends WVApiPlugin {
    public static final String MENU_H5 = "h5";
    public static final String MENU_MENU = "menu";
    public static final String MENU_NATIVE = "native";
    public static String TAG = "login.AccountSecurityJS";
    private BroadcastReceiver receiver;

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"accountSecurityAction".equals(str)) {
            return false;
        }
        accountSecurityAction(wVCallBackContext, str2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doWhenReceiveSuccess(WVCallBackContext wVCallBackContext) {
        if (wVCallBackContext != null) {
            wVCallBackContext.success();
        }
        if (this.receiver != null) {
            LocalBroadcastManager.getInstance(DataProviderFactory.getApplicationContext()).unregisterReceiver(this.receiver);
            this.receiver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doWhenReceivedCancel(WVCallBackContext wVCallBackContext) {
        if (wVCallBackContext != null) {
            wVCallBackContext.error();
        }
        if (this.receiver != null) {
            LocalBroadcastManager.getInstance(DataProviderFactory.getApplicationContext()).unregisterReceiver(this.receiver);
            this.receiver = null;
        }
    }

    private void registerBroadcast(final WVCallBackContext wVCallBackContext) {
        this.receiver = new BroadcastReceiver() { // from class: com.taobao.login4android.membercenter.security.AccountSecurityJSbridge.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent == null) {
                    return;
                }
                if (!LoginResActions.WEB_ACTIVITY_RESULT.equals(intent.getAction()) || !"true".equals(intent.getStringExtra("isSuc"))) {
                    AccountSecurityJSbridge.this.doWhenReceivedCancel(wVCallBackContext);
                } else {
                    AccountSecurityJSbridge.this.doWhenReceiveSuccess(wVCallBackContext);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(LoginResActions.WEB_ACTIVITY_CANCEL);
        intentFilter.addAction(LoginResActions.WEB_ACTIVITY_RESULT);
        LocalBroadcastManager.getInstance(DataProviderFactory.getApplicationContext()).registerReceiver(this.receiver, intentFilter);
    }

    private void accountSecurityAction(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(TAG, "Callback is null");
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String str2 = (String) jSONObject.opt("menuStyle");
                String str3 = (String) jSONObject.opt("hrefUrl");
                String str4 = (String) jSONObject.opt("scene");
                if ("h5".equals(str2) || MENU_MENU.equals(str2)) {
                    if (TextUtils.isEmpty(str3)) {
                        setErrorCallback(wVCallBackContext);
                    } else {
                        NavUtil.navTo(this.mContext, str3);
                    }
                } else if ("native".equals(str2)) {
                    if (TextUtils.isEmpty(str4)) {
                        setErrorCallback(wVCallBackContext);
                    } else {
                        registerBroadcast(wVCallBackContext);
                        Login.navByScene(this.mContext, str4);
                    }
                }
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                setErrorCallback(wVCallBackContext);
                return;
            }
        }
        setErrorCallback(wVCallBackContext);
    }

    private void setErrorCallback(WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        wVResult.setResult("HY_PARAM_ERR");
        wVCallBackContext.error(wVResult);
    }
}
