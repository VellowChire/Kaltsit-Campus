package com.taobao.android.sns4android;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.base.helper.LoginDataHelper;
import com.ali.user.mobile.callback.CommonDataCallback;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.helper.ActivityUIHelper;
import com.ali.user.mobile.helper.DialogHelper;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.tasks.SNSLoginTask;
import com.ali.user.mobile.model.CommonCallback;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.SNSSignInAccount;
import com.ali.user.mobile.model.UrlParam;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.rpc.login.model.SNSReturnData;
import com.ali.user.mobile.service.SNSBindService;
import com.ali.user.mobile.service.SNSService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.url.service.impl.UrlUtil;
import com.ali.user.mobile.utils.ResourceUtil;
import com.ali.user.open.ucc.util.UccConstants;
import com.alibaba.fastjson.JSON;
import com.taobao.android.sns4android.alipay3.Alipay3SignInHelper;
import com.taobao.android.sns4android.alipayinside.AlipayInsideSignInHelper;
import com.taobao.android.sns4android.bind.SNSBindContext;
import com.taobao.android.sns4android.dingtalk.DingTalkSignHelper;
import com.taobao.android.sns4android.handler.LoginFailHandler;
import com.taobao.android.sns4android.honor.HonorSignInHelper;
import com.taobao.android.sns4android.huawei.HuaweiSignInHelper;
import com.taobao.android.sns4android.jsbridge.AccountBindJSBridge;
import com.taobao.android.sns4android.model.SnsCainiaoBindResult;
import com.taobao.android.sns4android.p1458qq.QQSignInHelper;
import com.taobao.android.sns4android.p1459uc.UCSignInHelper;
import com.taobao.android.sns4android.p1460wc.WCSignInHelper;
import com.taobao.android.sns4android.rpc.ExtraBindResult;
import com.taobao.android.sns4android.rpc.SNSDataRepository;
import com.taobao.android.sns4android.taobao3.TaobaoSignInHelper;
import com.taobao.android.sns4android.util.AlertModel;
import com.taobao.android.sns4android.util.AlertUtil;
import com.taobao.android.sns4android.util.UTConstans;
import com.taobao.android.sns4android.weibo.WeiboSignInHelper;
import com.taobao.android.sns4android.weixin.WeixinSignInHelper;
import com.taobao.login4android.constants.LoginConstants;
import com.taobao.login4android.constants.LoginStatus;
import com.taobao.login4android.thread.LoginThreadHelper;
import com.taobao.login4android.utils.ReflectionHelper;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class SNSAuth {
    private static boolean isBind = false;
    public static SNSListenerImpl mListener;
    private static LoginFailHandler mLoginFailHandler;

    public static SNSListenerImpl getListener() {
        return mListener;
    }

    public static void init(SNSConfig sNSConfig) {
        if (sNSConfig == null) {
            return;
        }
        if (mListener == null) {
            mListener = new SNSListenerImpl();
        }
        if (isAlipay(sNSConfig.platform)) {
            Alipay3SignInHelper alipay3SignInHelperCreate = Alipay3SignInHelper.create(sNSConfig);
            alipay3SignInHelperCreate.setSNSSignInListener(mListener);
            SNSProviderFactory.getInstance().putSNSProvider(sNSConfig.platform, alipay3SignInHelperCreate);
        } else if (isAlipayInside(sNSConfig.platform)) {
            AlipayInsideSignInHelper alipayInsideSignInHelperCreate = AlipayInsideSignInHelper.create(sNSConfig);
            alipayInsideSignInHelperCreate.setSNSSignInListener(mListener);
            SNSProviderFactory.getInstance().putSNSProvider(sNSConfig.platform, alipayInsideSignInHelperCreate);
        } else {
            if (isDingtalkEa(sNSConfig.platform) || isDingtDing(sNSConfig.platform)) {
                DingTalkSignHelper dingTalkSignHelperCreate = DingTalkSignHelper.create(sNSConfig, isDingtalkEa(sNSConfig.platform));
                dingTalkSignHelperCreate.setSNSSignInListener(mListener);
                SNSProviderFactory.getInstance().putSNSProvider(sNSConfig.platform, dingTalkSignHelperCreate);
                return;
            }
            init(sNSConfig.platform, sNSConfig.app_id, sNSConfig.callback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void init(SNSPlatform sNSPlatform, String str, String str2, String str3) {
        SNSSignInAbstractHelper sNSSignInAbstractHelperCreate;
        if (mListener == null) {
            mListener = new SNSListenerImpl();
        }
        try {
            if (isGoogle(sNSPlatform) || isFacebook(sNSPlatform) || isTwitter(sNSPlatform) || isLinkedin(sNSPlatform) || isLine(sNSPlatform)) {
                try {
                    Class<?> cls = Class.forName("com.taobao.android.sns4android.SNSOverseaAuth");
                    ReflectionHelper.invokeMethod(cls, cls.getDeclaredMethod("init", SNSPlatform.class, String.class, String.class, String.class, SNSListenerImpl.class), sNSPlatform, str, str2, str3, mListener);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } else {
                if (isQQ(sNSPlatform)) {
                    sNSSignInAbstractHelperCreate = QQSignInHelper.create(str, str2);
                } else if (isWeibo(sNSPlatform)) {
                    sNSSignInAbstractHelperCreate = WeiboSignInHelper.create(str, str2, str3);
                } else if (isWeixin(sNSPlatform)) {
                    sNSSignInAbstractHelperCreate = WeixinSignInHelper.create(str, str2);
                } else if (isTaobao(sNSPlatform)) {
                    sNSSignInAbstractHelperCreate = TaobaoSignInHelper.create();
                } else if (isHuawei(sNSPlatform)) {
                    sNSSignInAbstractHelperCreate = HuaweiSignInHelper.create();
                } else if (isUC(sNSPlatform)) {
                    sNSSignInAbstractHelperCreate = UCSignInHelper.create(str, str3);
                } else if (isWC(sNSPlatform)) {
                    sNSSignInAbstractHelperCreate = WCSignInHelper.create(str, str2);
                } else if (isHonor(sNSPlatform)) {
                    sNSSignInAbstractHelperCreate = HonorSignInHelper.create(str);
                }
                if (sNSSignInAbstractHelperCreate != null) {
                    sNSSignInAbstractHelperCreate.setSNSSignInListener(mListener);
                    SNSProviderFactory.getInstance().putSNSProvider(sNSPlatform, sNSSignInAbstractHelperCreate);
                }
                WVPluginManager.registerPlugin("aluAccountBindJSBridge", AccountBindJSBridge.class);
                return;
            }
            WVPluginManager.registerPlugin("aluAccountBindJSBridge", AccountBindJSBridge.class);
            return;
        } catch (Throwable unused) {
            return;
        }
        sNSSignInAbstractHelperCreate = null;
        if (sNSSignInAbstractHelperCreate != null) {
        }
    }

    public static void init(SNSPlatform sNSPlatform, String str, String str2) {
        init(sNSPlatform, str, str2, "");
    }

    public static void setLoginFailHandler(LoginFailHandler loginFailHandler) {
        mLoginFailHandler = loginFailHandler;
    }

    public static void invokeTokenLogin(SNSSignInAccount sNSSignInAccount) {
        if (mListener != null) {
            if (sNSSignInAccount != null && TextUtils.equals(sNSSignInAccount.snsType, WeixinSignInHelper.SNS_TYPE)) {
                mListener.onSucceed(WeixinSignInHelper.getContext(), sNSSignInAccount);
            } else {
                mListener.onSucceed(null, sNSSignInAccount);
            }
        }
    }

    public static void invokeTokenLogin(SNSSignInListener sNSSignInListener, SNSSignInAccount sNSSignInAccount) {
        if (sNSSignInListener != null) {
            if (sNSSignInAccount != null && TextUtils.equals(sNSSignInAccount.snsType, WeixinSignInHelper.SNS_TYPE)) {
                sNSSignInListener.onSucceed(WeixinSignInHelper.getContext(), sNSSignInAccount);
            } else {
                sNSSignInListener.onSucceed(null, sNSSignInAccount);
            }
        }
    }

    public static void invokeError(SNSSignInListener sNSSignInListener, String str, int i, String str2) {
        if (sNSSignInListener != null) {
            if (TextUtils.equals(str, WeixinSignInHelper.SNS_TYPE)) {
                sNSSignInListener.onError(WeixinSignInHelper.getContext(), str, i, str2);
            } else {
                sNSSignInListener.onError(null, str, i, str2);
            }
        }
    }

    public static void invokeError(String str, int i, String str2) {
        if (mListener != null) {
            if (TextUtils.equals(str, WeixinSignInHelper.SNS_TYPE)) {
                mListener.onError(WeixinSignInHelper.getContext(), str, i, str2);
            } else {
                mListener.onError(null, str, i, str2);
            }
        }
    }

    public static void signIn(SNSPlatform sNSPlatform, Activity activity) {
        signIn(sNSPlatform, activity, null);
    }

    public static void signIn(SNSPlatform sNSPlatform, Activity activity, Map<String, String> map) {
        if (activity == null) {
            return;
        }
        isBind = false;
        LoginStatus.loginEntrance = null;
        if (SNSProviderFactory.getInstance().getSNSProvider(sNSPlatform) != null) {
            Properties monitorProperties = SNSLoginTask.getMonitorProperties();
            if (map == null) {
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstans.CustomEvent.UT_SNS_AUTHCODE_COMMIT, "", UTConstans.convertSnsPlatformToLoginType(sNSPlatform.getPlatform()), monitorProperties);
            } else {
                String str = map.get(UTConstant.PageName.UT_KEY_PAGE_NAME);
                if (TextUtils.isEmpty(str)) {
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstans.CustomEvent.UT_SNS_AUTHCODE_COMMIT, "", UTConstans.convertSnsPlatformToLoginType(sNSPlatform.getPlatform()), monitorProperties);
                } else {
                    UserTrackAdapter.sendUT(str, UTConstans.CustomEvent.UT_SNS_AUTHCODE_COMMIT, "", UTConstans.convertSnsPlatformToLoginType(sNSPlatform.getPlatform()), monitorProperties);
                }
            }
            SNSProviderFactory.getInstance().getSNSProvider(sNSPlatform).signIn(activity, map);
            return;
        }
        ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, ResourceUtil.getStringById("aliuser_SNS_auth_init_failed"));
        BroadCastHelper.sendLoginFailBroadcast(703, "exception");
    }

    public static void uccOAuthLogin(Activity activity, SNSPlatform sNSPlatform) {
        if (activity == null) {
            return;
        }
        isBind = false;
        if (isTaobao(sNSPlatform)) {
            TaobaoSignInHelper.create().uccOAuthLogin(activity);
        }
    }

    public static void auth(SNSPlatform sNSPlatform, Activity activity, SNSSignInListener sNSSignInListener) {
        auth(sNSPlatform, activity, null, null);
    }

    public static void auth(SNSPlatform sNSPlatform, Activity activity, SNSSignInListener sNSSignInListener, JSONObject jSONObject) {
        if (activity == null) {
            return;
        }
        isBind = false;
        if (SNSProviderFactory.getInstance().getSNSProvider(sNSPlatform) != null) {
            SNSProviderFactory.getInstance().getSNSProvider(sNSPlatform).auth(activity, sNSSignInListener, jSONObject);
        }
    }

    public static void bind(SNSPlatform sNSPlatform, Activity activity) {
        if (activity == null) {
            return;
        }
        isBind = true;
        if (SNSProviderFactory.getInstance().getSNSProvider(sNSPlatform) != null) {
            SNSProviderFactory.getInstance().getSNSProvider(sNSPlatform).signIn(activity);
        }
    }

    public static void onActivityResult(SNSPlatform sNSPlatform, int i, int i2, Intent intent) {
        if (SNSProviderFactory.getInstance().getSNSProvider(sNSPlatform) != null) {
            SNSProviderFactory.getInstance().getSNSProvider(sNSPlatform).onActivityResult(i, i2, intent);
        }
    }

    public static void signOut(SNSPlatform sNSPlatform) {
        if (SNSProviderFactory.getInstance().getSNSProvider(sNSPlatform) != null) {
            SNSProviderFactory.getInstance().getSNSProvider(sNSPlatform).signOut(null);
        }
    }

    public static class SNSListenerImpl implements SNSSignInListener {
        @Override // com.taobao.android.sns4android.SNSSignInListener
        public void onSucceed(final Activity activity, final SNSSignInAccount sNSSignInAccount) {
            if (SNSAuth.isBind) {
                if (SNSBindContext.sBindCallback == null || ServiceFactory.getService(SNSBindService.class) == null) {
                    return;
                }
                ((SNSBindService) ServiceFactory.getService(SNSBindService.class)).doBind(activity, sNSSignInAccount, (CommonCallback) SNSBindContext.sBindCallback);
                return;
            }
            if (activity != null) {
                ((SNSService) ServiceFactory.getService(SNSService.class)).showLoading(activity);
            }
            if (sNSSignInAccount != null) {
                Properties monitorProperties = SNSLoginTask.getMonitorProperties();
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstans.CustomEvent.UT_SNS_AUTHCODE_SUCCESS, "", UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), monitorProperties);
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_SINGLE_LOGIN_COMMIT, "", UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), monitorProperties);
            }
            SNSDataRepository.getInstance().snsLogin(sNSSignInAccount, new RpcRequestCallback() { // from class: com.taobao.android.sns4android.SNSAuth.SNSListenerImpl.1
                @Override // com.ali.user.mobile.callback.RpcRequestCallback
                public void onSuccess(RpcResponse rpcResponse) {
                    SNSListenerImpl.this.handleLoginResult(activity, sNSSignInAccount, rpcResponse);
                }

                @Override // com.ali.user.mobile.callback.RpcRequestCallback
                public void onError(RpcResponse rpcResponse) {
                    SNSListenerImpl.this.handleLoginResult(activity, sNSSignInAccount, rpcResponse);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void handleLoginResult(final Activity activity, final SNSSignInAccount sNSSignInAccount, final RpcResponse<LoginReturnData> rpcResponse) {
            if (activity != null) {
                ((SNSService) ServiceFactory.getService(SNSService.class)).dismissLoading(activity);
            }
            try {
                UTConstans.setLoginFrom(sNSSignInAccount.snsType);
                if (rpcResponse == null) {
                    SNSAuth.snsTokenUT(rpcResponse, UTConstant.PageName.UT_PAGE_EXTEND, "Other");
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_SINGLE_LOGIN_FAILURE, "704", UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), SNSLoginTask.getMonitorProperties());
                    BroadCastHelper.sendLoginFailBroadcast(704, "sns auth code login with empty response");
                    if (activity != null) {
                        ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, ResourceUtil.getNetworkError());
                        return;
                    }
                    return;
                }
                String str = rpcResponse.actionType;
                String str2 = rpcResponse.codeGroup;
                String networkError = rpcResponse.message;
                if (TextUtils.isEmpty(networkError)) {
                    networkError = ResourceUtil.getNetworkError();
                }
                if ("SUCCESS".equals(str) && rpcResponse.returnValue != null) {
                    if (activity != null) {
                        ((SNSService) ServiceFactory.getService(SNSService.class)).onLoginSuccess(activity, sNSSignInAccount, rpcResponse);
                    }
                    try {
                        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_SINGLE_LOGIN_SUCCESS, "", UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), SNSLoginTask.getMonitorProperties());
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                if (ApiConstants.ResultActionType.TOAST.equalsIgnoreCase(str)) {
                    SNSAuth.snsTokenUT(rpcResponse, UTConstant.PageName.UT_PAGE_EXTEND, "Other");
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_SINGLE_LOGIN_FAILURE, String.valueOf(rpcResponse.code), UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), SNSLoginTask.getMonitorProperties());
                    if (SNSAuth.mLoginFailHandler == null || !SNSAuth.mLoginFailHandler.loginFailHandler(rpcResponse)) {
                        if (activity != null) {
                            ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, networkError);
                        }
                        BroadCastHelper.sendLoginFailBroadcast(703, networkError);
                        return;
                    }
                    return;
                }
                if ("H5".equals(str) && rpcResponse.returnValue != null) {
                    SNSAuth.snsTokenUT(rpcResponse, UTConstant.PageName.UT_PAGE_EXTEND, "h5");
                    UrlParam urlParam = new UrlParam();
                    urlParam.loginType = sNSSignInAccount.snsType;
                    LoginParam loginParam = new LoginParam();
                    loginParam.sdkTraceId = ApiReferer.generateTraceId(UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), UTConstant.PageName.UT_PAGE_EXTEND);
                    urlParam.loginParam = loginParam;
                    urlParam.isTransparent = rpcResponse.returnValue.transparent;
                    if (activity != null) {
                        ((SNSService) ServiceFactory.getService(SNSService.class)).onH5(activity, rpcResponse, urlParam);
                        return;
                    }
                    return;
                }
                if (ApiConstants.ResultActionType.ALERT_WITH_H5.equals(str)) {
                    SNSAuth.snsTokenUT(rpcResponse, UTConstant.PageName.UT_PAGE_EXTEND, "alert_with_h5");
                    final DialogHelper dialogHelper = new DialogHelper(activity);
                    dialogHelper.alert("", rpcResponse.message, activity.getResources().getString(C20133R.string.aliuser_confirm), new DialogInterface.OnClickListener() { // from class: com.taobao.android.sns4android.SNSAuth.SNSListenerImpl.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            dialogHelper.dismissAlertDialog();
                            if (activity != null) {
                                UrlParam urlParam2 = new UrlParam();
                                urlParam2.needTitle = false;
                                LoginParam loginParam2 = new LoginParam();
                                loginParam2.sdkTraceId = ApiReferer.generateTraceId(UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), UTConstant.PageName.UT_PAGE_EXTEND);
                                urlParam2.loginParam = loginParam2;
                                ((SNSService) ServiceFactory.getService(SNSService.class)).onH5(activity, rpcResponse, urlParam2);
                            }
                        }
                    }, null, null);
                    return;
                }
                if (ApiConstants.ResultActionType.UCC_H5.equals(str) && rpcResponse.returnValue != null) {
                    SNSAuth.snsTokenUT(rpcResponse, UTConstant.PageName.UT_PAGE_EXTEND, "ucc_h5");
                    String str3 = rpcResponse.returnValue.h5Url;
                    final UrlParam urlParam2 = new UrlParam();
                    urlParam2.loginType = sNSSignInAccount.snsType;
                    LoginReturnData loginReturnData = rpcResponse.returnValue;
                    urlParam2.token = loginReturnData.token;
                    urlParam2.scene = loginReturnData.scene;
                    urlParam2.url = str3;
                    UrlUtil.OpenUCC(activity, urlParam2, new CommonDataCallback() { // from class: com.taobao.android.sns4android.SNSAuth.SNSListenerImpl.3
                        @Override // com.ali.user.mobile.callback.CommonDataCallback
                        public void onSuccess(Map<String, String> map) {
                            if (map != null) {
                                Properties monitorProperties = SNSLoginTask.getMonitorProperties();
                                monitorProperties.setProperty("site", DataProviderFactory.getDataProvider().getSite() + "");
                                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_SINGLE_LOGIN_SUCCESS, "", UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), monitorProperties);
                                String str4 = map.get(UccConstants.PARAM_LOGIN_DATA);
                                if (!TextUtils.isEmpty(str4)) {
                                    HashMap map2 = new HashMap();
                                    Log.e(LoginThreadHelper.TAG, "loginType=" + urlParam2.loginType);
                                    if (!TextUtils.isEmpty(urlParam2.loginType)) {
                                        map2.put(LoginConstants.LOGIN_TYPE, urlParam2.loginType);
                                    }
                                    LoginDataHelper.processLoginReturnData(true, (LoginReturnData) JSON.parseObject(str4, LoginReturnData.class), (Map<String, String>) map2);
                                    return;
                                }
                                BroadCastHelper.sendLoginFailBroadcast(702, "");
                                return;
                            }
                            BroadCastHelper.sendLoginFailBroadcast(702, "");
                        }

                        @Override // com.ali.user.mobile.callback.CommonDataCallback
                        public void onFail(int i, String str4) {
                            Properties monitorProperties = SNSLoginTask.getMonitorProperties();
                            monitorProperties.setProperty("site", DataProviderFactory.getDataProvider().getSite() + "");
                            if (i == 10003 || i == 10004 || i == 15 || i == 1403) {
                                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_SINGLE_LOGIN_CANCEL, "", UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), monitorProperties);
                                BroadCastHelper.sendLoginFailBroadcast(701, "user cancel");
                                return;
                            }
                            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_SINGLE_LOGIN_FAILURE, i + "", UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), monitorProperties);
                            BroadCastHelper.sendLoginFailBroadcast(i, str4);
                            if (activity != null) {
                                ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, str4);
                            }
                        }
                    });
                    return;
                }
                if (ApiConstants.ResultActionType.ALERT.equals(str)) {
                    SNSAuth.snsTokenUT(rpcResponse, UTConstant.PageName.UT_PAGE_EXTEND, "Alert");
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_SINGLE_LOGIN_FAILURE, String.valueOf(rpcResponse.code), UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), SNSLoginTask.getMonitorProperties());
                    if (activity != null) {
                        final DialogHelper dialogHelper2 = new DialogHelper(activity);
                        String string = activity.getResources().getString(C20133R.string.aliuser_SNS_cancel);
                        String string2 = activity.getResources().getString(C20133R.string.aliuser_confirm);
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.taobao.android.sns4android.SNSAuth.SNSListenerImpl.4
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                BroadCastHelper.sendLoginFailBroadcast(703, rpcResponse.message);
                                dialogHelper2.dismissAlertDialog();
                            }
                        };
                        dialogHelper2.alert("", rpcResponse.message, string2, onClickListener, string, onClickListener);
                        return;
                    }
                    return;
                }
                if (ApiConstants.CodeGroup.SNSFAILED.equals(str2) && rpcResponse.returnValue != null) {
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_SINGLE_LOGIN_FAILURE, String.valueOf(rpcResponse.code), UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), SNSLoginTask.getMonitorProperties());
                    SNSAuth.handleSNSFailCase(activity, rpcResponse, sNSSignInAccount, UTConstant.PageName.UT_PAGE_EXTEND);
                } else {
                    SNSAuth.snsTokenUT(rpcResponse, UTConstant.PageName.UT_PAGE_EXTEND, "Other");
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_SINGLE_LOGIN_FAILURE, String.valueOf(rpcResponse.code), UTConstans.convertSnsTypeToLoginType(sNSSignInAccount.snsType), SNSLoginTask.getMonitorProperties());
                    if (activity != null) {
                        ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, networkError);
                    }
                    BroadCastHelper.sendLoginFailBroadcast(rpcResponse.code, rpcResponse.message);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                if (activity != null) {
                    ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, ResourceUtil.getNetworkError());
                }
                BroadCastHelper.sendLoginFailBroadcast(703, "exception");
            }
        }

        @Override // com.taobao.android.sns4android.SNSSignInListener
        public void onCancel(Activity activity, String str) {
            if (SNSAuth.isBind) {
                if (SNSBindContext.sBindCallback != null) {
                    ((CommonCallback) SNSBindContext.sBindCallback).onFail(701, "绑定取消");
                }
            } else {
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstans.CustomEvent.UT_SNS_AUTHCODE_CANCEL, "", UTConstans.convertSnsTypeToLoginType(str), SNSLoginTask.getMonitorProperties());
                BroadCastHelper.sendCancelBroadcast("701", "用户取消");
            }
        }

        @Override // com.taobao.android.sns4android.SNSSignInListener
        public void onError(Activity activity, String str, int i, String str2) {
            if (SNSAuth.isBind) {
                if (SNSBindContext.sBindCallback != null) {
                    ((CommonCallback) SNSBindContext.sBindCallback).onFail(i, "绑定失败");
                    return;
                }
                return;
            }
            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstans.CustomEvent.UT_SNS_AUTHCODE_FAILURE, i + "", UTConstans.convertSnsTypeToLoginType(str), SNSLoginTask.getMonitorProperties());
            if (activity != null && !activity.isFinishing()) {
                ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, str2);
            }
            BroadCastHelper.sendLoginFailBroadcast(i, str2);
        }
    }

    public static void snsTokenUT(RpcResponse<LoginReturnData> rpcResponse, String str, String str2) {
        Properties properties = new Properties();
        properties.setProperty("result", str2);
        UserTrackAdapter.sendUT(str, UTConstans.CustomEvent.UT_SNS_LOGIN_RESULT, String.valueOf(rpcResponse != null ? rpcResponse.code : -1), properties);
    }

    private static boolean isHonor(SNSPlatform sNSPlatform) {
        return TextUtils.equals(SNSPlatform.PLATFORM_HONOR.getPlatform(), sNSPlatform.getPlatform());
    }

    private static boolean isHuawei(SNSPlatform sNSPlatform) {
        return TextUtils.equals(SNSPlatform.PLATFORM_HUAWEI.getPlatform(), sNSPlatform.getPlatform());
    }

    private static boolean isTaobao(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_TAOBAO.getPlatform());
    }

    public static boolean isLinkedin(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_LINKEDIN.getPlatform());
    }

    public static boolean isTwitter(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_TWITTER.getPlatform());
    }

    public static boolean isFacebook(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_FACEBOOK.getPlatform());
    }

    public static boolean isGoogle(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_GOOGLE.getPlatform());
    }

    private static boolean isQQ(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_QQ.getPlatform());
    }

    private static boolean isWeibo(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_WEIBO.getPlatform());
    }

    private static boolean isWeixin(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_WEIXIN.getPlatform());
    }

    private static boolean isAlipay(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_ALIPAY.getPlatform());
    }

    private static boolean isAlipayInside(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_ALIPAYINSIDE.getPlatform());
    }

    private static boolean isNetease(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_NETEASE.getPlatform());
    }

    public static boolean isLine(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_LINE.getPlatform());
    }

    private static boolean isUC(SNSPlatform sNSPlatform) {
        return TextUtils.equals(SNSPlatform.PLATFORM_UC.getPlatform(), sNSPlatform.getPlatform());
    }

    public static boolean isWC(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_WC.getPlatform());
    }

    public static boolean isDingtalkEa(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_DINGTALK_EA.getPlatform());
    }

    public static boolean isDingtDing(SNSPlatform sNSPlatform) {
        return TextUtils.equals(sNSPlatform.getPlatform(), SNSPlatform.PLATFORM_DINGDING.getPlatform());
    }

    public static void handleSNSFailCase(final Activity activity, RpcResponse<LoginReturnData> rpcResponse, SNSSignInAccount sNSSignInAccount, String str) {
        Map<String, String> map;
        String string;
        AlertModel alertModel;
        LoginReturnData loginReturnData = rpcResponse.returnValue;
        if (loginReturnData != null && (map = loginReturnData.extMap) != null) {
            sNSSignInAccount.supportOverseaMobile = Boolean.parseBoolean(map.get("supportOverseaCountry"));
            sNSSignInAccount.bindProtocolUrl = loginReturnData.extMap.get("bindProtocolUrl");
            String str2 = loginReturnData.extMap.get(ApiConstants.ApiField.SNS_USER_INFO);
            String str3 = loginReturnData.extMap.get(ApiConstants.ApiField.SNS_RESULT_CODE);
            String str4 = loginReturnData.extMap.get(ApiConstants.ApiField.SNS_LOGIN_TOKEN);
            final String str5 = loginReturnData.extMap.get("token");
            if (str3 != null && str2 != null) {
                if (SNSResultCode.REGISTER_BIND.equals(str3) || SNSResultCode.NO_EMAIL_NEED_REGISTER_BIND.equals(str3) || SNSResultCode.CONFLICT_FOR_REGISTER_BIND.equals(str3)) {
                    SNSReturnData sNSReturnData = (SNSReturnData) JSON.parseObject(str2, SNSReturnData.class);
                    if (sNSReturnData != null) {
                        sNSSignInAccount.firstName = sNSReturnData.firstName;
                        sNSSignInAccount.lastName = sNSReturnData.lastName;
                        sNSSignInAccount.email = sNSReturnData.email;
                        sNSSignInAccount.userId = sNSReturnData.openId;
                        ((SNSService) ServiceFactory.getService(SNSService.class)).onRegBind(activity, JSON.toJSONString(sNSSignInAccount));
                    } else {
                        ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, ResourceUtil.getNetworkError());
                        BroadCastHelper.sendLoginFailBroadcast(703, str3);
                    }
                    snsTokenUT(rpcResponse, str, "RegisterToBind");
                    return;
                }
                if (SNSResultCode.LOGIN_BIND.equals(str3)) {
                    SNSReturnData sNSReturnData2 = (SNSReturnData) JSON.parseObject(str2, SNSReturnData.class);
                    if (sNSReturnData2 != null) {
                        sNSSignInAccount.firstName = sNSReturnData2.firstName;
                        sNSSignInAccount.lastName = sNSReturnData2.lastName;
                        sNSSignInAccount.email = sNSReturnData2.email;
                        ((SNSService) ServiceFactory.getService(SNSService.class)).onLoginBind(activity, str4, sNSReturnData2.email, sNSReturnData2.headUrl, sNSSignInAccount.snsType);
                    }
                    snsTokenUT(rpcResponse, str, "LoginToBind");
                    return;
                }
                if (SNSResultCode.UNBIND_AND_REBIND.equals(str3)) {
                    ((SNSService) ServiceFactory.getService(SNSService.class)).onRebind(activity, str2, str4, str3);
                    snsTokenUT(rpcResponse, str, "ChangeBind");
                    return;
                }
                if (SNSResultCode.FAST_REG_OR_LOGIN_BIND.equals(str3)) {
                    snsTokenUT(rpcResponse, str, SNSResultCode.FAST_REG_OR_LOGIN_BIND);
                    ((SNSService) ServiceFactory.getService(SNSService.class)).onFastRegOrLoginBind(activity, str4, ((SNSReturnData) JSON.parseObject(str2, SNSReturnData.class)).email, sNSSignInAccount.snsType);
                    return;
                }
                if (SNSResultCode.ALIPAY_AUTH_LOGIN.equals(str3)) {
                    signIn(SNSPlatform.PLATFORM_ALIPAY, activity);
                    return;
                }
                if (ApiConstants.ResultActionType.ALERT_CONFIRM.equals(str3)) {
                    String str6 = loginReturnData.extMap.get(ApiConstants.ApiField.SNS_BIND_CONTENT);
                    try {
                        alertModel = (AlertModel) JSON.parseObject(str6, AlertModel.class);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        alertModel = null;
                    }
                    ActivityUIHelper activityUIHelper = new ActivityUIHelper(activity);
                    if (alertModel != null) {
                        AlertUtil.alertConfirm(activity, alertModel, activityUIHelper);
                        return;
                    }
                    if (TextUtils.isEmpty(str6)) {
                        str6 = rpcResponse.message;
                    }
                    ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, str6);
                    return;
                }
                if (SNSResultCode.GO_BIND_ALIPAY.equals(str3) || SNSResultCode.GO_UNBIND_AND_BIND_ALIPAY.equals(str3)) {
                    snsTokenUT(rpcResponse, str, str3);
                    String str7 = loginReturnData.extMap.get(ApiConstants.ApiField.SNS_BIND_TITLE);
                    String str8 = loginReturnData.extMap.get(ApiConstants.ApiField.SNS_BIND_CONTENT);
                    String string2 = activity.getResources().getString(C20133R.string.aliuser_SNS_cancel);
                    if (SNSResultCode.GO_BIND_ALIPAY.equals(str3)) {
                        string = activity.getResources().getString(C20133R.string.aliuser_SNS_bind_alipay);
                    } else {
                        string = activity.getResources().getString(C20133R.string.aliuser_SNS_change_alipay);
                    }
                    String str9 = string;
                    final ActivityUIHelper activityUIHelper2 = new ActivityUIHelper(activity);
                    activityUIHelper2.alert(activity, str7, str8, str9, new DialogInterface.OnClickListener() { // from class: com.taobao.android.sns4android.SNSAuth.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            SNSDataRepository.getInstance().newBind(str5, new RpcRequestCallback() { // from class: com.taobao.android.sns4android.SNSAuth.1.1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // com.ali.user.mobile.callback.RpcRequestCallback
                                public void onSuccess(RpcResponse rpcResponse2) {
                                    if (rpcResponse2 == null) {
                                        ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, ResourceUtil.getStringById("aliuser_SNS_platform_auth_fail"));
                                        return;
                                    }
                                    String stringById = ResourceUtil.getStringById("aliuser_SNS_platform_auth_fail");
                                    if (!TextUtils.isEmpty(rpcResponse2.message)) {
                                        stringById = rpcResponse2.message;
                                    }
                                    if (rpcResponse2.returnValue != 0 && rpcResponse2.code == 200 && (rpcResponse2 instanceof SnsCainiaoBindResult)) {
                                        T t = ((SnsCainiaoBindResult) rpcResponse2).returnValue;
                                        ((SNSService) ServiceFactory.getService(SNSService.class)).onTokenLogin(activity, ((ExtraBindResult) t).trustLoginToken, ((ExtraBindResult) t).scene);
                                        return;
                                    }
                                    ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, stringById);
                                }

                                @Override // com.ali.user.mobile.callback.RpcRequestCallback
                                public void onError(RpcResponse rpcResponse2) {
                                    ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, ResourceUtil.getStringById("aliuser_SNS_platform_auth_fail"));
                                }
                            });
                            activityUIHelper2.dismissAlertDialog();
                        }
                    }, string2, new DialogInterface.OnClickListener() { // from class: com.taobao.android.sns4android.SNSAuth.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            activityUIHelper2.dismissAlertDialog();
                        }
                    });
                    return;
                }
                if (SNSResultCode.SNS_TO_SMSLOGIN.equals(str3)) {
                    sNSSignInAccount.token = str4;
                    if (activity != null) {
                        ((SNSService) ServiceFactory.getService(SNSService.class)).onSMSLogin(activity, sNSSignInAccount);
                        return;
                    }
                    return;
                }
                ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, ResourceUtil.getNetworkError());
                BroadCastHelper.sendLoginFailBroadcast(705, "sns auth code login with empty return value");
                snsTokenUT(rpcResponse, str, "Other");
                return;
            }
            ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, ResourceUtil.getNetworkError());
            BroadCastHelper.sendLoginFailBroadcast(705, "sns auth code login with empty return value");
            snsTokenUT(rpcResponse, str, "Other");
            return;
        }
        ((SNSService) ServiceFactory.getService(SNSService.class)).toast(activity, ResourceUtil.getNetworkError());
        BroadCastHelper.sendLoginFailBroadcast(705, "sns auth code login with empty return value");
        snsTokenUT(rpcResponse, str, "Other");
    }

    public static void toastBusy(String str) {
        if (TextUtils.isEmpty(str)) {
            str = DataProviderFactory.getApplicationContext().getResources().getString(C20133R.string.aliuser_network_error);
        }
        Toast.makeText(DataProviderFactory.getApplicationContext(), str, 0).show();
    }
}
