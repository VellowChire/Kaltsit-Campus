package com.ali.user.mobile.base.helper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.LoginFrom;
import com.ali.user.mobile.login.action.LoginResActions;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.utils.BackgroundExecutor;
import com.ali.user.mobile.utils.Constants;
import com.p1580ut.mini.UTAnalytics;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.constants.LoginConstants;
import com.taobao.login4android.constants.LoginSceneConstants;
import com.taobao.login4android.constants.LoginStatus;
import com.taobao.login4android.session.SessionManager;
import com.taobao.login4android.session.constants.SessionConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AliuserActionReceiver extends BroadcastReceiver {
    public static final String TAG = "login.AliuserActionReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        cleanGlobalResource();
        String action = intent.getAction();
        final SessionManager sessionManager = SessionManager.getInstance(DataProviderFactory.getApplicationContext());
        if (action.equals(LoginResActions.LOGIN_SUCCESS_ACTION)) {
            boolean booleanExtra = intent.getBooleanExtra(Constants.FROM_REGIST_KEY, false);
            String stringExtra = intent.getStringExtra("message");
            if (booleanExtra) {
                UTAnalytics.getInstance().userRegister(sessionManager.getNick());
            }
            HashMap map = new HashMap();
            if (intent.hasExtra(SessionConstants.NICK)) {
                map.put(SessionConstants.NICK, intent.getStringExtra(SessionConstants.NICK));
                map.put("uid", intent.getStringExtra("uid"));
            }
            if (intent.hasExtra(LoginConstants.LOGIN_TYPE)) {
                map.put(LoginConstants.LOGIN_TYPE, intent.getStringExtra(LoginConstants.LOGIN_TYPE));
            }
            if (intent.hasExtra(LoginConstants.LOGIN_FROM)) {
                map.put(LoginConstants.LOGIN_FROM, intent.getStringExtra(LoginConstants.LOGIN_FROM));
            }
            if (intent.hasExtra(LoginConstants.LOGIN_ACCOUNT)) {
                map.put(LoginConstants.LOGIN_ACCOUNT, intent.getStringExtra(LoginConstants.LOGIN_ACCOUNT));
            }
            LoginStatus.resetLoginFlag();
            if (!TextUtils.equals(LoginType.ServerLoginType.AutoLogin.getType(), intent.getStringExtra(LoginConstants.LOGIN_TYPE))) {
                map.put(LoginConstants.LOGIN_EXT_DATA, "true");
            }
            BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_LOGIN_SUCCESS, false, 0, stringExtra, (Map<String, String>) map, "");
            UserTrackAdapter.sendUT("SEND_SUCCESS_BROADCAST");
            LoginStatus.browserRefUrl = "";
            return;
        }
        if (action.equals(LoginResActions.LOGIN_FAIL_ACTION)) {
            LoginStatus.browserRefUrl = "";
            LoginStatus.resetLoginFlag();
            int intExtra = intent.getIntExtra("errorCode", 0);
            String stringExtra2 = intent.getStringExtra("message");
            if (AliUserLogin.getLoginFilter(SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getLoginSite()) != null) {
                AliUserLogin.getLoginFilter(SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getLoginSite()).onLoginFail(intExtra, stringExtra2);
            }
            BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_LOGIN_FAILED, false, intExtra, stringExtra2, "");
            return;
        }
        if (action.equals(LoginResActions.LOGIN_CANCEL_ACTION)) {
            LoginStatus.resetLoginFlag();
            if (AliUserLogin.getLoginFilter(SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getLoginSite()) != null) {
                AliUserLogin.getLoginFilter(SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getLoginSite()).onLoginFail(0, EventBusEnum.ResultType.RESULT_CANCEL);
            }
            sendBroadcast(LoginAction.NOTIFY_LOGIN_CANCEL);
            LoginStatus.browserRefUrl = "";
            if (LoginStatus.isFromChangeAccount()) {
                sessionManager.recoverCookie();
                return;
            }
            return;
        }
        if (action.equals(LoginResActions.LOGIN_OPEN_ACTION)) {
            TLogAdapter.m1844e(TAG, "clear sessionInfo in AliUserActionReceiver");
            BackgroundExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.base.helper.AliuserActionReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    if (LoginStatus.isFromChangeAccount()) {
                        sessionManager.clearCookieManager();
                    } else {
                        sessionManager.clearSessionInfo();
                    }
                }
            });
            sendBroadcast(LoginAction.NOTIFY_USER_LOGIN);
            return;
        }
        if (action.equals(Constants.RESET_LOGIN_STATUS)) {
            LoginStatus.resetLoginFlag();
            sendBroadcast(LoginAction.NOTIFY_RESET_STATUS);
            return;
        }
        if (action.equals(LoginResActions.LOGIN_NETWORK_ERROR)) {
            LoginStatus.resetLoginFlag();
            sendBroadcast(LoginAction.NOTIFY_LOGIN_FAILED);
            LoginStatus.browserRefUrl = "";
            return;
        }
        if (action.equals(LoginResActions.WEB_ACTIVITY_CANCEL)) {
            if (intent.getBooleanExtra(LoginConstants.H5_SEND_CANCEL_BROADCAST, false) && !LoginStatus.isFromChangeAccount()) {
                sendBroadcast(LoginAction.NOTIFY_LOGIN_CANCEL);
                return;
            } else {
                sendBroadcast(LoginAction.WEB_ACTIVITY_CANCEL);
                return;
            }
        }
        if (action.equals(LoginResActions.WEB_ACTIVITY_RESULT)) {
            if ("true".equals(intent.getStringExtra("isSuc"))) {
                String stringExtra3 = intent.getStringExtra("bizType");
                if ("changePhoneNum".equals(stringExtra3)) {
                    sendBroadcast(LoginAction.NOTIFY_CHANGE_MOBILE_SUCCESS);
                    return;
                }
                if ("bindPhoneNum".equals(stringExtra3)) {
                    sendBroadcast(LoginAction.NOTIFY_BIND_MOBILE_SUCCESS);
                    return;
                }
                if (LoginSceneConstants.SCENE_CHANGEPASSWORD.equals(stringExtra3)) {
                    sendBroadcast(LoginAction.NOTIFY_CHANGE_PASSWORD_SUCCESS);
                    return;
                }
                if (LoginSceneConstants.SCENE_CANCEL_SITE_ACCOUNT.equals(stringExtra3)) {
                    sendBroadcast(LoginAction.NOTIFY_H5_CANCEL_SITE_ACCOUNT_SUCCESS);
                    return;
                } else if (LoginSceneConstants.SCENE_CANCEL_ACCOUNT.equals(stringExtra3)) {
                    sendBroadcast(LoginAction.NOTIFY_H5_CANCEL_ACCOUNT_SUCCESS);
                    return;
                } else {
                    if (TextUtils.isEmpty(stringExtra3)) {
                        return;
                    }
                    sendBroadcast(stringExtra3);
                    return;
                }
            }
            return;
        }
        if (action.equals(LoginResActions.REG_CANCEL)) {
            sendBroadcast(LoginAction.NOTIFY_REGISTER_CANCEL);
        } else if (action.equals(LoginResActions.LOGIN_CLOSE_ACTION)) {
            LoginStatus.resetLoginFlag();
            sendBroadcast(LoginAction.NOTIFY_LOGIN_FAILED);
        }
    }

    public void sendBroadcast(LoginAction loginAction) {
        BroadCastHelper.sendBroadcast(loginAction, false, "");
    }

    public void sendBroadcast(String str) {
        BroadCastHelper.sendBroadcast(str, false, 0, "", (Map<String, String>) null, "");
    }

    private void cleanGlobalResource() {
        LoginFrom.setCurrentLoginFrom("");
    }
}
