package com.ali.user.open.tbauth.task;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.open.callback.LoginCallback;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.model.LoginReturnData;
import com.ali.user.open.core.model.ResultCode;
import com.ali.user.open.core.model.RpcRequestCallbackWithCode;
import com.ali.user.open.core.model.RpcResponse;
import com.ali.user.open.core.service.MemberExecutorService;
import com.ali.user.open.core.service.UserTrackerService;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.util.CommonUtils;
import com.ali.user.open.device.DeviceTokenAccount;
import com.ali.user.open.device.DeviceTokenManager;
import com.ali.user.open.service.SessionService;
import com.ali.user.open.session.Session;
import com.ali.user.open.tbauth.RequestCode;
import com.ali.user.open.tbauth.context.TbAuthContext;
import com.ali.user.open.tbauth.p028ui.TbAuthActivity;
import com.ali.user.open.tbauth.p028ui.TbAuthWebViewActivity;
import com.ali.user.open.tbauth.p028ui.context.CallbackContext;
import com.ali.user.open.tbauth.util.SessionConvert;
import com.p1580ut.mini.UTHitBuilders;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class RpcPresenter {
    public static String TAG = "login.tbRpc";

    public static void refreshPageAfterOpenTb(final Activity activity, String str, final LoginCallback loginCallback) {
        RpcRepository.refreshPageAfterOpenTb(str, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.1
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                RpcPresenter.handleSuccess(rpcResponse, activity, loginCallback);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str2, RpcResponse rpcResponse) {
                HashMap map = new HashMap();
                map.put("code", "10010");
                map.put(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
                map.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
                ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_Result", map);
                CommonUtils.onFailure(loginCallback, ResultCode.create(10010, rpcResponse.message));
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str2, RpcResponse rpcResponse) {
                HashMap map = new HashMap();
                map.put("code", "10010");
                map.put(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
                map.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
                ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_Result", map);
                CommonUtils.onFailure(loginCallback, ResultCode.create(10010, rpcResponse.message));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static void handleSuccess(final RpcResponse rpcResponse, final Activity activity, final LoginCallback loginCallback) {
        final Session sessionConvertLoginDataToSeesion;
        LoginReturnData loginReturnData = (LoginReturnData) rpcResponse.returnValue;
        final int i = rpcResponse.code;
        SDKLogger.m1851d(TAG, "asyncExecute code = " + i);
        try {
            if (i == 3000) {
                if (rpcResponse.returnValue != 0) {
                    SDKLogger.m1851d(TAG, "asyncExecute returnValue not null ");
                    if (TbAuthContext.needSession && !TextUtils.equals(TbAuthContext.sSceneCode, "10010")) {
                        ((SessionService) AliMemberSDK.getService(SessionService.class)).refreshWhenLogin("taobao", loginReturnData);
                        sessionConvertLoginDataToSeesion = ((SessionService) AliMemberSDK.getService(SessionService.class)).getSession();
                    } else {
                        sessionConvertLoginDataToSeesion = SessionConvert.convertLoginDataToSeesion(loginReturnData);
                    }
                } else {
                    sessionConvertLoginDataToSeesion = null;
                }
                ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.2
                    @Override // java.lang.Runnable
                    public void run() {
                        RpcPresenter.doWhenResultOk(activity, loginCallback, sessionConvertLoginDataToSeesion);
                    }
                });
                return;
            }
            if (i == 13060) {
                String str = loginReturnData.h5Url;
                SDKLogger.m1851d(TAG, "asyncExecute doubleCheckUrl = " + str);
                if (TextUtils.isEmpty(str) || activity == null) {
                    return;
                }
                CallbackContext.setActivity(activity);
                Intent intent = new Intent(activity, (Class<?>) TbAuthWebViewActivity.class);
                intent.putExtra("url", str);
                intent.putExtra("token", loginReturnData.token);
                intent.putExtra("scene", loginReturnData.scene);
                TbAuthWebViewActivity.token = loginReturnData.token;
                TbAuthWebViewActivity.scene = loginReturnData.scene;
                activity.startActivityForResult(intent, RequestCode.OPEN_DOUBLE_CHECK);
                return;
            }
            ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.3
                @Override // java.lang.Runnable
                public void run() {
                    SDKLogger.m1851d(RpcPresenter.TAG, "15 : " + rpcResponse.message);
                    RpcPresenter.doWhenResultFail(activity, loginCallback, 15, "login:code " + i + TextNode.PADDING_TEXT + rpcResponse.message);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void doWhenResultOk(Activity activity, LoginCallback loginCallback, Session session) {
        if (loginCallback != null) {
            SDKLogger.m1851d(TAG, "asyncExecute returnValue doWhenResultOk loginCallback not null,session = " + session.toString());
            loginCallback.onSuccess(session);
            HashMap map = new HashMap();
            map.put("type", "Native");
            map.put(UTConstant.Args.UT_PROPERTY_SUCCESS, "T");
            map.put("authcode", session.topAuthCode);
            map.put("openId", session.openId);
            map.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
            ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_Result", map);
        }
        LoginCallback loginCallback2 = CallbackContext.mGlobalLoginCallback;
        if (loginCallback2 != null) {
            loginCallback2.onSuccess(session);
        }
        finishTempActivity(activity);
    }

    public static void doWhenResultFail(Activity activity, LoginCallback loginCallback, int i, String str) {
        if (loginCallback != null) {
            loginCallback.onFailure(i, str);
            HashMap map = new HashMap();
            map.put("code", i + "");
            map.put(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
            map.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
            ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_Result", map);
        }
        LoginCallback loginCallback2 = CallbackContext.mGlobalLoginCallback;
        if (loginCallback2 != null) {
            loginCallback2.onFailure(i, str);
        }
        finishTempActivity(activity);
    }

    public static void loginByIVToken(final Activity activity, int i, String str, String str2, String str3, final LoginCallback loginCallback) {
        RpcRepository.loginByIVToken(i, str, str2, str3, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                if (rpcResponse == null || rpcResponse.returnValue == 0) {
                    LoginCallback loginCallback2 = loginCallback;
                    ResultCode resultCode = ResultCode.SYSTEM_EXCEPTION;
                    RpcPresenter.doWhenResultFail2(loginCallback2, resultCode.code, resultCode.message);
                }
                int i2 = rpcResponse.code;
                if (i2 == 3000) {
                    Activity activity2 = activity;
                    if (activity2 != null && (activity2 instanceof TbAuthActivity)) {
                        activity2.finish();
                    }
                    if (!TbAuthContext.needSession) {
                        RpcPresenter.doWhenResultOk2(loginCallback, SessionConvert.convertLoginDataToSeesion((LoginReturnData) rpcResponse.returnValue));
                        return;
                    } else {
                        ((SessionService) AliMemberSDK.getService(SessionService.class)).refreshWhenLogin("taobao", (LoginReturnData) rpcResponse.returnValue);
                        RpcPresenter.doWhenResultOk2(loginCallback, ((SessionService) AliMemberSDK.getService(SessionService.class)).getSession());
                        return;
                    }
                }
                RpcPresenter.doWhenResultFail2(loginCallback, i2, rpcResponse.message);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str4, RpcResponse rpcResponse) {
                RpcPresenter.doWhenResultFail2(loginCallback, rpcResponse.code, rpcResponse.message);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str4, RpcResponse rpcResponse) {
                T t;
                if (TextUtils.equals("H5", rpcResponse.actionType) && (t = rpcResponse.returnValue) != 0) {
                    LoginReturnData loginReturnData = (LoginReturnData) t;
                    String str5 = loginReturnData.h5Url;
                    SDKLogger.m1851d(RpcPresenter.TAG, "asyncExecute doubleCheckUrl = " + str5);
                    if (!TextUtils.isEmpty(str5) && activity != null) {
                        Intent intent = new Intent(activity, (Class<?>) TbAuthWebViewActivity.class);
                        intent.putExtra("url", str5);
                        intent.putExtra("token", loginReturnData.token);
                        intent.putExtra("scene", loginReturnData.scene);
                        TbAuthWebViewActivity.token = loginReturnData.token;
                        TbAuthWebViewActivity.scene = loginReturnData.scene;
                        activity.startActivityForResult(intent, RequestCode.OPEN_DOUBLE_CHECK);
                        return;
                    }
                    RpcPresenter.doWhenResultFail2(loginCallback, rpcResponse.code, rpcResponse.message);
                    return;
                }
                RpcPresenter.doWhenResultFail2(loginCallback, rpcResponse.code, rpcResponse.message);
            }
        });
    }

    public static void doWhenResultFail2(final LoginCallback loginCallback, final int i, final String str) {
        ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.5
            @Override // java.lang.Runnable
            public void run() {
                HashMap map = new HashMap();
                map.put("code", i + "");
                map.put(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
                map.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
                ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_Result", map);
                LoginCallback loginCallback2 = loginCallback;
                if (loginCallback2 != null) {
                    loginCallback2.onFailure(i, str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void doWhenResultOk2(final LoginCallback loginCallback, final Session session) {
        ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.6
            @Override // java.lang.Runnable
            public void run() {
                LoginCallback loginCallback2 = loginCallback;
                if (loginCallback2 != null) {
                    loginCallback2.onSuccess(session);
                }
            }
        });
    }

    public static void loginByRefreshToken(final LoginCallback loginCallback) {
        RpcRepository.loginByRefreshToken(new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(final RpcResponse rpcResponse) {
                final Session sessionConvertLoginDataToSeesion;
                final int i = rpcResponse.code;
                SDKLogger.m1851d(RpcPresenter.TAG, "asyncExecute code = " + i);
                try {
                    if (i == 3000) {
                        T t = rpcResponse.returnValue;
                        if (t == 0) {
                            sessionConvertLoginDataToSeesion = null;
                        } else if (TbAuthContext.needSession) {
                            ((SessionService) AliMemberSDK.getService(SessionService.class)).refreshWhenLogin("taobao", (LoginReturnData) rpcResponse.returnValue);
                            sessionConvertLoginDataToSeesion = ((SessionService) AliMemberSDK.getService(SessionService.class)).getSession();
                        } else {
                            sessionConvertLoginDataToSeesion = SessionConvert.convertLoginDataToSeesion((LoginReturnData) t);
                        }
                        ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                RpcPresenter.doWhenResultOk3(loginCallback, sessionConvertLoginDataToSeesion);
                            }
                        });
                        return;
                    }
                    ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.7.2
                        @Override // java.lang.Runnable
                        public void run() {
                            SDKLogger.m1851d(RpcPresenter.TAG, "15 : " + rpcResponse.message);
                            RpcPresenter.doWhenResultFail3(loginCallback, 15, "login:code " + i + TextNode.PADDING_TEXT + rpcResponse.message);
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str, RpcResponse rpcResponse) {
                RpcPresenter.doWhenResultFail3(loginCallback, rpcResponse.code, rpcResponse.message);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str, RpcResponse rpcResponse) {
                RpcPresenter.doWhenResultFail3(loginCallback, rpcResponse.code, rpcResponse.message);
            }
        });
    }

    public static void doWhenResultFail3(LoginCallback loginCallback, int i, String str) {
        if (loginCallback != null) {
            HashMap map = new HashMap();
            map.put("code", i + "");
            map.put(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
            map.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
            ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_Result", map);
            loginCallback.onFailure(i, str);
        }
    }

    public static void doWhenResultOk3(LoginCallback loginCallback, Session session) {
        if (loginCallback != null) {
            HashMap map = new HashMap();
            map.put("type", "Native");
            map.put(UTConstant.Args.UT_PROPERTY_SUCCESS, "T");
            map.put("authcode", session.topAuthCode);
            map.put("openId", session.openId);
            map.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
            ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_Result", map);
            loginCallback.onSuccess(session);
        }
    }

    public static void getAccessTokenWithAuthCode(final Activity activity, final String str, String str2, final LoginCallback loginCallback) {
        HashMap map = new HashMap();
        map.put("authcode", str);
        map.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
        ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_openId", map);
        RpcRepository.getAccessTokenWithAuthCode(str, str2, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                if (ResultCode.SUCCESS.message.equals(rpcResponse.actionType)) {
                    final ConvertAuthCodeToAccessTokenData convertAuthCodeToAccessTokenData = (ConvertAuthCodeToAccessTokenData) rpcResponse.returnValue;
                    if (convertAuthCodeToAccessTokenData != null) {
                        RpcPresenter.saveDeviceToken(convertAuthCodeToAccessTokenData);
                        ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                HashMap map2 = new HashMap();
                                map2.put("authcode", str);
                                map2.put(UTConstant.Args.UT_PROPERTY_SUCCESS, "T");
                                map2.put("openId", convertAuthCodeToAccessTokenData.openId);
                                map2.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
                                ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_openIdResult", map2);
                                RpcPresenter.finishTempActivity(activity);
                                Session session = new Session();
                                ConvertAuthCodeToAccessTokenData convertAuthCodeToAccessTokenData2 = convertAuthCodeToAccessTokenData;
                                session.openId = convertAuthCodeToAccessTokenData2.openId;
                                session.bindToken = convertAuthCodeToAccessTokenData2.bindToken;
                                session.topAccessToken = convertAuthCodeToAccessTokenData2.accessToken;
                                session.topAuthCode = convertAuthCodeToAccessTokenData2.authCode;
                                session.openSid = convertAuthCodeToAccessTokenData2.openSid;
                                loginCallback.onSuccess(session);
                            }
                        });
                        return;
                    }
                    return;
                }
                rpcResultFailHit("10010");
                CommonUtils.onFailure(loginCallback, ResultCode.create(10010, ""));
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str3, RpcResponse rpcResponse) {
                rpcResultFailHit(str3);
                RpcPresenter.finishTempActivity(activity);
                if (rpcResponse != null) {
                    CommonUtils.onFailure(loginCallback, rpcResponse.code, rpcResponse.message);
                } else {
                    CommonUtils.onFailure(loginCallback, ResultCode.create(10010, ""));
                }
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str3, RpcResponse rpcResponse) {
                rpcResultFailHit(str3);
                RpcPresenter.finishTempActivity(activity);
                if (rpcResponse != null) {
                    CommonUtils.onFailure(loginCallback, rpcResponse.code, rpcResponse.message);
                } else {
                    CommonUtils.onFailure(loginCallback, ResultCode.create(10010, ""));
                }
            }

            private void rpcResultFailHit(String str3) {
                HashMap map2 = new HashMap();
                map2.put(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
                map2.put("code", str3);
                map2.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, TbAuthContext.traceId);
                ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_TaobaoOauth", "Page_TaobaoOauth_openIdResult", map2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void finishTempActivity(Activity activity) {
        if (activity == null || !(activity instanceof TbAuthActivity)) {
            return;
        }
        CallbackContext.activity = null;
        activity.finish();
    }

    public static void saveDeviceToken(ConvertAuthCodeToAccessTokenData convertAuthCodeToAccessTokenData) {
        if (convertAuthCodeToAccessTokenData == null || convertAuthCodeToAccessTokenData.deviceToken == null) {
            return;
        }
        DeviceTokenAccount deviceTokenAccount = new DeviceTokenAccount();
        deviceTokenAccount.site = "taobao";
        deviceTokenAccount.tokenKey = convertAuthCodeToAccessTokenData.deviceToken.key;
        deviceTokenAccount.openId = convertAuthCodeToAccessTokenData.openId;
        deviceTokenAccount.hid = convertAuthCodeToAccessTokenData.hid;
        DeviceTokenManager.getInstance().putDeviceToken(deviceTokenAccount, convertAuthCodeToAccessTokenData.deviceToken.salt);
    }

    public static void validataAuthCode(String str, String str2, String str3, final LoginCallback loginCallback) {
        RpcRepository.validateAuthCode(str, str2, str3, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                if (ResultCode.SUCCESS.message.equals(rpcResponse.actionType)) {
                    final ConvertAuthCodeToAccessTokenData convertAuthCodeToAccessTokenData = (ConvertAuthCodeToAccessTokenData) rpcResponse.returnValue;
                    if (convertAuthCodeToAccessTokenData != null) {
                        RpcPresenter.saveDeviceToken(convertAuthCodeToAccessTokenData);
                        ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.task.RpcPresenter.9.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Session session = new Session();
                                ConvertAuthCodeToAccessTokenData convertAuthCodeToAccessTokenData2 = convertAuthCodeToAccessTokenData;
                                session.openId = convertAuthCodeToAccessTokenData2.openId;
                                session.bindToken = convertAuthCodeToAccessTokenData2.bindToken;
                                session.topAccessToken = convertAuthCodeToAccessTokenData2.accessToken;
                                session.topAuthCode = convertAuthCodeToAccessTokenData2.authCode;
                                session.hid = convertAuthCodeToAccessTokenData2.hid;
                                loginCallback.onSuccess(session);
                            }
                        });
                        return;
                    }
                    return;
                }
                CommonUtils.onFailure(loginCallback, ResultCode.create(10010, ""));
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str4, RpcResponse rpcResponse) {
                CommonUtils.onFailure(loginCallback, rpcResponse.code, rpcResponse.message);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str4, RpcResponse rpcResponse) {
                CommonUtils.onFailure(loginCallback, rpcResponse.code, rpcResponse.message);
            }
        });
    }
}
