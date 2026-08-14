package com.ali.user.open.tbauth.handler;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.webkit.WebView;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.open.callback.LoginCallback;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.Site;
import com.ali.user.open.core.message.Message;
import com.ali.user.open.core.message.MessageUtils;
import com.ali.user.open.core.model.ResultCode;
import com.ali.user.open.core.model.SystemMessageConstants;
import com.ali.user.open.core.service.MemberExecutorService;
import com.ali.user.open.core.service.UserTrackerService;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.service.SessionService;
import com.ali.user.open.session.Session;
import com.ali.user.open.tbauth.RequestCode;
import com.ali.user.open.tbauth.UTConstants;
import com.ali.user.open.tbauth.context.TbAuthContext;
import com.ali.user.open.tbauth.p028ui.TbAuthActivity;
import com.ali.user.open.tbauth.p028ui.context.CallbackContext;
import com.ali.user.open.tbauth.p028ui.support.BaseActivityResultHandler;
import com.ali.user.open.tbauth.task.RpcPresenter;
import com.p1580ut.mini.UTHitBuilders;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TbAuthActivityResultHandler extends BaseActivityResultHandler {
    private static final String TAG = "login";

    @Override // com.ali.user.open.tbauth.p028ui.support.BaseActivityResultHandler
    public void onCallbackContext(int i, int i2, Intent intent, Activity activity, Map<Class<?>, Object> map, WebView webView) {
        StringBuilder sb = new StringBuilder();
        sb.append("onCallbackContext requestCode=");
        sb.append(i);
        sb.append(" resultCode = ");
        sb.append(i2);
        sb.append(" authCode = ");
        sb.append(intent == null ? "" : intent.getStringExtra("result"));
        SDKLogger.m1851d(TAG, sb.toString());
        LoginCallback loginCallback = (LoginCallback) CallbackContext.loginCallback;
        if (i == RequestCode.OPEN_H5_LOGIN && loginCallback != null) {
            if (i2 == ResultCode.SUCCESS.code) {
                HashMap map2 = new HashMap();
                map2.put("authcode", intent.getStringExtra("result"));
                map2.put(UTConstant.Args.UT_PROPERTY_SUCCESS, "T");
                map2.put("type", "H5");
                map2.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
                ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_authcode", map2);
                if (TbAuthContext.onlyAuthCode) {
                    onLoginSuccess(activity, intent.getStringExtra("result"), loginCallback);
                    return;
                } else if (TbAuthContext.needSession) {
                    RpcPresenter.refreshPageAfterOpenTb(CallbackContext.activity.get(), intent.getStringExtra("result"), loginCallback);
                    return;
                } else {
                    RpcPresenter.getAccessTokenWithAuthCode(CallbackContext.activity.get(), intent.getStringExtra("result"), "taobao", loginCallback);
                    return;
                }
            }
            if (i2 == ResultCode.IGNORE.code) {
                return;
            }
            if (i2 == ResultCode.CHECK.code) {
                handleCheck(0, intent, loginCallback);
                return;
            } else {
                onLoginFailure(activity, "E_H5_CANCEL_FAILURE", loginCallback, 10003);
                return;
            }
        }
        if (i == RequestCode.OPEN_TAOBAO && loginCallback != null) {
            ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("AUTH_TAOBAO", null);
            if (i2 != -1 || intent == null) {
                if (i2 == 0) {
                    onLoginFailure(activity, "E_TB_LOGIN_CANCEL", loginCallback, 10004);
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("result from taobao : ");
                sb2.append(intent == null ? "" : intent.getStringExtra("result"));
                SDKLogger.m1851d(TAG, sb2.toString());
                onLoginFailure(activity, "E_TB_LOGIN_FAILURE", loginCallback, 10005);
                return;
            }
            String stringExtra = intent.getStringExtra("result");
            if (TextUtils.isEmpty(stringExtra)) {
                onLoginFailure(activity, "E_TB_LOGIN_CANCEL", loginCallback, 10004);
                return;
            }
            if (TextUtils.equals(stringExtra, "00000000")) {
                onLoginFailure(activity, "E_TB_LOGIN_SKIPL", loginCallback, 1011);
                return;
            }
            HashMap map3 = new HashMap();
            map3.put("authcode", stringExtra);
            map3.put(UTConstant.Args.UT_PROPERTY_SUCCESS, "T");
            map3.put("type", "Native");
            map3.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
            ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_authcode", map3);
            if (TbAuthContext.onlyAuthCode) {
                onLoginSuccess(activity, stringExtra, loginCallback);
                return;
            } else if (TbAuthContext.needSession) {
                RpcPresenter.refreshPageAfterOpenTb(CallbackContext.activity.get(), stringExtra, loginCallback);
                return;
            } else {
                RpcPresenter.getAccessTokenWithAuthCode(CallbackContext.activity.get(), stringExtra, "taobao", loginCallback);
                return;
            }
        }
        if (i == RequestCode.OPEN_QR_LOGIN && loginCallback != null) {
            if (i2 == ResultCode.SUCCESS.code) {
                onLoginSuccess(activity, "E_QR_LOGIN_SUCCESS", loginCallback);
                return;
            } else {
                onLoginFailure(activity, "E_QR_CANCEL_FAILURE", loginCallback, 10003);
                return;
            }
        }
        if (i == RequestCode.OPEN_QR_LOGIN_CONFIRM && loginCallback != null) {
            if (i2 == ResultCode.SUCCESS.code) {
                onLoginSuccess(activity, "E_QR_LOGIN_CONFIRM_SUCCESS", loginCallback);
                return;
            } else {
                onLoginFailure(activity, "E_QR_LOGIN_CONFIRM_CANCEL", loginCallback, 10003);
                return;
            }
        }
        if (i == RequestCode.OPEN_DOUBLE_CHECK) {
            handleCheck(0, intent, loginCallback);
            return;
        }
        if (i == RequestCode.OPEN_H5_UNBIND) {
            if (i2 == ResultCode.SUCCESS.code) {
                onLoginSuccess(activity, "E_H5_UNBIND_SUCCESS", loginCallback);
            } else {
                onLoginFailure(activity, "E_H5_UNBIND_FAILURE", loginCallback, 10003);
            }
            CallbackContext.loginCallback = null;
            return;
        }
        if (i != RequestCode.OPEN_ICBU_H5_LOGIN || loginCallback == null) {
            return;
        }
        if (i2 == ResultCode.SUCCESS.code) {
            if (TbAuthContext.onlyAuthCode) {
                onLoginSuccess(activity, intent.getStringExtra("result"), loginCallback);
                return;
            } else {
                RpcPresenter.getAccessTokenWithAuthCode(CallbackContext.activity.get(), intent.getStringExtra("result"), Site.ICBU, loginCallback);
                return;
            }
        }
        if (i2 == ResultCode.IGNORE.code) {
            return;
        }
        if (i2 == ResultCode.CHECK.code) {
            handleCheck(4, intent, loginCallback);
        } else {
            onLoginFailure(activity, "E_H5_CANCEL_FAILURE", loginCallback, 10003);
        }
    }

    private void handleCheck(int i, Intent intent, final LoginCallback loginCallback) {
        SDKLogger.m1851d(TAG, "handleCheck");
        final WeakReference<Activity> weakReference = CallbackContext.activity;
        if (weakReference != null && weakReference.get() != null && intent != null) {
            if (!TextUtils.isEmpty(intent.getStringExtra("token"))) {
                RpcPresenter.loginByIVToken(weakReference.get(), i, intent.getStringExtra("token"), intent.getStringExtra("scene"), intent.getStringExtra(ApiConstants.ApiField.H5_QUERY_STRING), new LoginCallback() { // from class: com.ali.user.open.tbauth.handler.TbAuthActivityResultHandler.2
                    @Override // com.ali.user.open.core.callback.FailureCallback
                    public void onFailure(int i2, String str) {
                        ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.handler.TbAuthActivityResultHandler.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                CallbackContext.activity = weakReference;
                                C30602 c30602 = C30602.this;
                                TbAuthActivityResultHandler.this.onLoginFailure((Activity) weakReference.get(), UTConstants.E_IV_LOGIN_FAILURE, loginCallback, SystemMessageConstants.H5_LOGIN_FAILURE);
                                CallbackContext.activity = null;
                            }
                        });
                    }

                    @Override // com.ali.user.open.callback.LoginCallback
                    public void onSuccess(Session session) {
                        ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.handler.TbAuthActivityResultHandler.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                CallbackContext.activity = weakReference;
                                C30602 c30602 = C30602.this;
                                TbAuthActivityResultHandler.this.onLoginSuccess((Activity) weakReference.get(), UTConstants.E_H5_LOGIN_SUCCESS, loginCallback);
                                CallbackContext.activity = null;
                            }
                        });
                    }
                });
                return;
            } else {
                ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.handler.TbAuthActivityResultHandler.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CallbackContext.activity = weakReference;
                        TbAuthActivityResultHandler.this.onLoginFailure((Activity) weakReference.get(), UTConstants.E_IV_LOGIN_FAILURE, loginCallback, SystemMessageConstants.H5_LOGIN_FAILURE);
                        CallbackContext.activity = null;
                    }
                });
                return;
            }
        }
        ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.handler.TbAuthActivityResultHandler.3
            @Override // java.lang.Runnable
            public void run() {
                CallbackContext.activity = weakReference;
                TbAuthActivityResultHandler.this.onLoginFailure((Activity) weakReference.get(), UTConstants.E_H5_OPERATION_BIND_FAILURE, loginCallback, 10003);
                CallbackContext.activity = null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoginSuccess(Activity activity, String str, LoginCallback loginCallback) {
        SDKLogger.m1851d(TAG, "onLoginSuccess ");
        if (loginCallback != null) {
            Session session = new Session();
            session.topAuthCode = str;
            loginCallback.onSuccess(session);
        }
        LoginCallback loginCallback2 = CallbackContext.mGlobalLoginCallback;
        if (loginCallback2 != null) {
            loginCallback2.onSuccess(((SessionService) AliMemberSDK.getService(SessionService.class)).getSession());
        }
        if (activity == null || !(activity instanceof TbAuthActivity)) {
            return;
        }
        CallbackContext.activity = null;
        activity.finish();
        CallbackContext.loginCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoginFailure(Activity activity, String str, LoginCallback loginCallback, int i) {
        SDKLogger.m1851d(TAG, "onLoginFailure ");
        if (loginCallback != null) {
            Message messageCreateMessage = MessageUtils.createMessage(i, new Object[0]);
            loginCallback.onFailure(messageCreateMessage.code, messageCreateMessage.message);
            HashMap map = new HashMap();
            map.put("code", i + "");
            map.put(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
            if (i == 10005 || i == 10004) {
                map.put("type", "Native");
            } else {
                map.put("type", "H5");
            }
            map.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
            ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_authcode", map);
        }
        if (CallbackContext.mGlobalLoginCallback != null) {
            Message messageCreateMessage2 = MessageUtils.createMessage(i, new Object[0]);
            CallbackContext.mGlobalLoginCallback.onFailure(messageCreateMessage2.code, messageCreateMessage2.message);
        }
        if (activity == null || !(activity instanceof TbAuthActivity)) {
            return;
        }
        CallbackContext.activity = null;
        activity.finish();
        CallbackContext.loginCallback = null;
    }
}
