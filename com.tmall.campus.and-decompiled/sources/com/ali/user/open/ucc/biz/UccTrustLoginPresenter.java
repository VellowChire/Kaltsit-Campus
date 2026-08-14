package com.ali.user.open.ucc.biz;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.Site;
import com.ali.user.open.core.callback.CallbackManager;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.model.ResultCode;
import com.ali.user.open.core.model.RpcRequestCallbackWithCode;
import com.ali.user.open.core.model.RpcResponse;
import com.ali.user.open.core.util.DialogHelper;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.ucc.C3077R;
import com.ali.user.open.ucc.UccCallback;
import com.ali.user.open.ucc.UccServiceImpl;
import com.ali.user.open.ucc.UccServiceProviderFactory;
import com.ali.user.open.ucc.context.UccContext;
import com.ali.user.open.ucc.data.DataRepository;
import com.ali.user.open.ucc.model.UccParams;
import com.ali.user.open.ucc.remote.broadcast.UccBroadcastHelper;
import com.ali.user.open.ucc.remote.broadcast.UccResultAction;
import com.ali.user.open.ucc.util.UTHitConstants;
import com.ali.user.open.ucc.util.UTHitUtils;
import com.ali.user.open.ucc.util.UccConstants;
import com.ali.user.open.ucc.util.Utils;
import com.ali.user.open.ucc.webview.UccWebViewActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.amap.api.maps.model.amap3dmodeltile.AMap3DTileBuildType;
import com.taobao.android.sns4android.jsbridge.SNSJsbridge;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UccTrustLoginPresenter {
    private static volatile UccTrustLoginPresenter instance;

    public static UccTrustLoginPresenter getInstance() {
        if (instance == null) {
            synchronized (UccTrustLoginPresenter.class) {
                try {
                    if (instance == null) {
                        instance = new UccTrustLoginPresenter();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void doTrustLogin(final Activity activity, final UccParams uccParams, final String str, final Map<String, String> map, final UccCallback uccCallback) {
        UccContext.startTrustLoginTime = System.currentTimeMillis();
        DataRepository.trustLogin(uccParams, map, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccTrustLoginPresenter.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                if (rpcResponse != null) {
                    rpcResultHit(rpcResponse.code + "", rpcResponse.actionType, "");
                    if (rpcResponse.code == 3000 || TextUtils.equals("SUCCESS", rpcResponse.actionType)) {
                        UccBizContants.mBusyControlMap.put(str, Long.valueOf(System.currentTimeMillis()));
                        boolean zIsCookieOnly = UccOauthLoginPresenter.isCookieOnly(map);
                        String str2 = (String) rpcResponse.returnValue;
                        Map map2 = map;
                        boolean z = map2 == null || !TextUtils.equals((CharSequence) map2.get(ParamsConstants.Key.PARAM_NEED_LOCAL_SESSION), "0");
                        if (!TextUtils.isEmpty(str2) && z) {
                            String string = JSON.parseObject(str2).getString("authorizationResponse");
                            if (!TextUtils.isEmpty(string)) {
                                UccServiceProviderFactory.getInstance().getUccServiceProvider(str).refreshWhenLogin(str, string, zIsCookieOnly);
                            } else {
                                UccServiceProviderFactory.getInstance().getUccServiceProvider(str).refreshWhenLogin(str, str2, zIsCookieOnly);
                            }
                            Intent intent = new Intent();
                            intent.setAction(UccResultAction.NOTIFY_UCC_LOGIN_SUCCESS.name());
                            intent.setPackage(KernelContext.getApplicationContext().getPackageName());
                            Map map3 = map;
                            intent.putExtra("process", map3 != null ? (String) map3.get("process") : "");
                            intent.putExtra("site", str);
                            UccBroadcastHelper.sendBroadcast(intent);
                        }
                        if (uccCallback != null) {
                            HashMap map4 = new HashMap();
                            String string2 = JSON.parseObject(str2).getString("authorizationResponse");
                            if (TextUtils.isEmpty(string2)) {
                                map4.put(UccConstants.PARAM_LOGIN_DATA, str2);
                            } else {
                                map4.put(UccConstants.PARAM_LOGIN_DATA, string2);
                            }
                            uccCallback.onSuccess(str, map4);
                            return;
                        }
                        return;
                    }
                    rpcResultHit(rpcResponse.code + "", "", "");
                    UccCallback uccCallback2 = uccCallback;
                    if (uccCallback2 != null) {
                        uccCallback2.onFail(str, rpcResponse.code, Utils.buidErrorMessage(rpcResponse, "免登response为空"));
                    }
                }
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str2, RpcResponse rpcResponse) {
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1005);
                rpcResultHit(iBuidErrorCode + "", rpcResponse == null ? "" : rpcResponse.actionType, "");
                Integer num = UccBizContants.mTrustLoginErrorTime.get(str);
                if (num == null) {
                    num = 0;
                }
                UccBizContants.mTrustLoginErrorTime.put(str, Integer.valueOf(num.intValue() + 1));
                UccCallback uccCallback2 = uccCallback;
                if (uccCallback2 != null) {
                    uccCallback2.onFail(str, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str2, RpcResponse rpcResponse) {
                T t;
                String string;
                Map map2 = map;
                if (map2 != null && TextUtils.equals((CharSequence) map2.get(ParamsConstants.Key.PARAM_AUTOLOGIN_ONLY), "1")) {
                    UccCallback uccCallback2 = uccCallback;
                    if (uccCallback2 != null) {
                        uccCallback2.onFail(str, 1118, rpcResponse.message);
                        return;
                    }
                    return;
                }
                Map map3 = map;
                boolean z = false;
                boolean z2 = map3 == null || !TextUtils.equals((CharSequence) map3.get(ParamsConstants.Key.PARAM_NEED_UI), "0");
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1005);
                String string2 = "";
                if (z2 && TextUtils.equals("NEED_BIND", rpcResponse.actionType)) {
                    rpcResultHit(iBuidErrorCode + "", rpcResponse.actionType, "");
                    String str3 = (String) rpcResponse.returnValue;
                    Map map4 = map;
                    if (map4 != null && "0".equals(map4.get(ParamsConstants.Key.PARAM_NEED_BIND))) {
                        z = true;
                    }
                    if ((Site.ICBU.equals(str) && Site.DING.equals(AliMemberSDK.getMasterSite())) || z) {
                        UccCallback uccCallback3 = uccCallback;
                        if (uccCallback3 != null) {
                            uccCallback3.onFail(str, rpcResponse.code, rpcResponse.message);
                            return;
                        }
                        return;
                    }
                    JSONObject object = JSON.parseObject(str3);
                    if (object != null) {
                        string2 = object.getString(ParamsConstants.Key.PARAM_H5URL);
                        string = object.getString("h5Type");
                    } else {
                        string = "";
                    }
                    Map<String, String> map5 = map;
                    if (map5 == null) {
                        map5 = new HashMap<>();
                    }
                    if (!TextUtils.isEmpty(string2)) {
                        map5.put(UccConstants.PARAM_BIND_URL, string2);
                    }
                    map5.put("needSession", "1");
                    map5.put(ParamsConstants.Key.PARAM_NEED_LOCAL_COOKIE_ONLY, UccOauthLoginPresenter.isCookieOnly(map) ? "1" : "0");
                    map5.put(ParamsConstants.Key.PARAM_NEED_TOAST, "0");
                    map5.put("h5Type", string);
                    UccServiceImpl.getInstance().bind(activity, uccParams.userToken, str, map5, uccCallback);
                    return;
                }
                if (z2 && TextUtils.equals("H5", rpcResponse.actionType) && (t = rpcResponse.returnValue) != 0) {
                    JSONObject object2 = JSON.parseObject((String) t);
                    if (object2 != null) {
                        String string3 = object2.getString(ParamsConstants.Key.PARAM_H5URL);
                        String string4 = object2.getString("token");
                        String string5 = object2.getString("scene");
                        String string6 = object2.getString("h5Type");
                        Bundle bundle = new Bundle();
                        bundle.putString("url", string3);
                        bundle.putString(UccConstants.PARAM_UCC_PARAMS, JSON.toJSONString(uccParams));
                        bundle.putString("needSession", "1");
                        bundle.putString("token", string4);
                        bundle.putString("scene", string5);
                        bundle.putString("params", Utils.convertMapToJsonStr(map));
                        UccH5Presenter.openUrl(activity, bundle, uccCallback);
                        rpcResultHit(iBuidErrorCode + "", rpcResponse.actionType, string6);
                        return;
                    }
                    rpcResultHit(iBuidErrorCode + "", rpcResponse.actionType, "");
                    UccCallback uccCallback4 = uccCallback;
                    if (uccCallback4 != null) {
                        uccCallback4.onFail(str, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                        return;
                    }
                    return;
                }
                rpcResultHit(iBuidErrorCode + "", rpcResponse == null ? "" : rpcResponse.actionType, "");
                UccCallback uccCallback5 = uccCallback;
                if (uccCallback5 != null) {
                    uccCallback5.onFail(str, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                }
            }

            private void rpcResultHit(String str2, String str3, String str4) {
                HashMap map2 = new HashMap();
                map2.put("code", str2);
                map2.put("actionType", str3);
                map2.put("h5Type", str4);
                UTHitUtils.send(UTHitConstants.PageUccLogin, "UccLogin_Result", uccParams, map2);
            }
        });
    }

    public void tokenLogin(Activity activity, UccParams uccParams, String str, String str2, String str3, Map<String, String> map, UccCallback uccCallback) {
        HashMap map2 = new HashMap();
        map2.put("token", str2);
        UTHitUtils.send(UTHitConstants.PageUccLogin, "UccLogin_TokenLogin", uccParams, map2);
        loginByIVToken(activity, uccParams, map, str2, str, str3, uccCallback);
    }

    public void upgradeLogin(final Activity activity, UccParams uccParams, final String str, String str2, String str3, final String str4, final Map<String, String> map, final UccCallback uccCallback) {
        HashMap map2 = new HashMap();
        map2.put("type", str4);
        map2.put("scene", str2);
        map2.put("requestToken", str3);
        UTHitUtils.send(UTHitConstants.PageUccBind, "UccLogin_UpgradeAccount", uccParams, map2);
        DataRepository.upgrade(uccParams, str2, str3, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccTrustLoginPresenter.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                T t;
                if (rpcResponse != null) {
                    rpcResultHit(rpcResponse.code + "", rpcResponse.actionType, "");
                    if (rpcResponse.code == 3000 || TextUtils.equals("SUCCESS", rpcResponse.actionType)) {
                        UccBizContants.mBusyControlMap.put(str, Long.valueOf(System.currentTimeMillis()));
                        String str5 = (String) rpcResponse.returnValue;
                        Map map3 = map;
                        boolean z = map3 == null || !TextUtils.equals((CharSequence) map3.get(ParamsConstants.Key.PARAM_NEED_LOCAL_SESSION), "0");
                        if (!TextUtils.isEmpty(str5) && z) {
                            UccServiceProviderFactory.getInstance().getUccServiceProvider(str).refreshWhenLogin(str, str5, UccOauthLoginPresenter.isCookieOnly(map));
                        }
                        UccTrustLoginPresenter.this.finishActivity(activity);
                        if (uccCallback != null) {
                            Map<String, String> mapBuildSessionInfo = UccBindPresenter.buildSessionInfo(str, str5);
                            String string = JSON.parseObject(str5).getString("authorizationResponse");
                            if (TextUtils.isEmpty(string)) {
                                mapBuildSessionInfo.put(UccConstants.PARAM_LOGIN_DATA, str5);
                            } else {
                                mapBuildSessionInfo.put(UccConstants.PARAM_LOGIN_DATA, string);
                            }
                            uccCallback.onSuccess(str, mapBuildSessionInfo);
                            return;
                        }
                        return;
                    }
                    if (TextUtils.equals("H5", rpcResponse.actionType) && (t = rpcResponse.returnValue) != 0) {
                        JSONObject object = JSON.parseObject((String) t);
                        if (object == null) {
                            UccTrustLoginPresenter.this.finishActivity(activity);
                            UccCallback uccCallback2 = uccCallback;
                            if (uccCallback2 != null) {
                                uccCallback2.onFail(str, 1500, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                                return;
                            }
                            return;
                        }
                        String string2 = object.getString(ParamsConstants.Key.PARAM_H5URL);
                        Bundle bundle = new Bundle();
                        bundle.putString("url", string2);
                        bundle.putString("token", object.getString("token"));
                        bundle.putString("scene", object.getString("scene"));
                        bundle.putString(UccConstants.PARAM_UCC_PARAMS, JSON.toJSONString(new UccParams()));
                        bundle.putString("needSession", "1");
                        UccH5Presenter.openUrl(activity, bundle, uccCallback);
                        Activity activity2 = activity;
                        if (activity2 == null || (activity2 instanceof UccWebViewActivity)) {
                            return;
                        }
                        activity2.finish();
                        return;
                    }
                    rpcResultHit(rpcResponse.code + "", "", "");
                    UccCallback uccCallback3 = uccCallback;
                    if (uccCallback3 != null) {
                        uccCallback3.onFail(str, rpcResponse.code, Utils.buidErrorMessage(rpcResponse, "免登response为空"));
                    }
                }
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str5, RpcResponse rpcResponse) {
                rpcResultHit(Utils.buidErrorCode(rpcResponse, 1500) + "", "", "");
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str5, RpcResponse rpcResponse) {
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1500);
                rpcResultHit(iBuidErrorCode + "", "", "");
                if (!TextUtils.equals(str4, "h5")) {
                    UccTrustLoginPresenter.this.finishActivity(activity);
                    UccCallback uccCallback2 = uccCallback;
                    if (uccCallback2 != null) {
                        uccCallback2.onFail(str, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "OauthLogin接口错误"));
                        return;
                    }
                    return;
                }
                String str6 = rpcResponse != null ? rpcResponse.message : "";
                DialogHelper dialogHelper = DialogHelper.getInstance();
                Activity activity2 = activity;
                dialogHelper.alert(activity2, "", str6, activity2.getString(C3077R.string.member_sdk_iknow), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccTrustLoginPresenter.2.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                }, "", null);
            }

            private void rpcResultHit(String str5, String str6, String str7) {
                HashMap map3 = new HashMap();
                map3.put("code", str5);
                map3.put("actionType", str6);
                map3.put("h5Type", str7);
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccLogin_UpgradeAccountResult", null, map3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishActivity(Context context) {
        if (context == null || !(context instanceof UccWebViewActivity)) {
            return;
        }
        ((Activity) context).finish();
        CallbackManager.unregisterCallback(UccConstants.UCC_H5_CALLBACK_TYPE);
    }

    public static void loginByIVToken(final Activity activity, final UccParams uccParams, Map<String, String> map, final String str, String str2, String str3, final UccCallback uccCallback) {
        int havanaSite = Site.getHavanaSite(uccParams.bindSite);
        final boolean zIsCookieOnly = UccOauthLoginPresenter.isCookieOnly(map);
        DataRepository.loginByIVToken(havanaSite, str, str2, str3, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccTrustLoginPresenter.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                if (rpcResponse == null || rpcResponse.returnValue == 0) {
                    UccCallback uccCallback2 = uccCallback;
                    String str4 = uccParams.bindSite;
                    ResultCode resultCode = ResultCode.SYSTEM_EXCEPTION;
                    uccCallback2.onFail(str4, resultCode.code, resultCode.message);
                }
                int i = rpcResponse.code;
                if (i == 3000) {
                    rpcResultHit(AMap3DTileBuildType.HOUSING);
                    Activity activity2 = activity;
                    if (activity2 != null && (activity2 instanceof UccWebViewActivity)) {
                        activity2.finish();
                    }
                    String str5 = (String) rpcResponse.returnValue;
                    UccServiceProviderFactory.getInstance().getUccServiceProvider(uccParams.bindSite).refreshWhenLogin(uccParams.bindSite, str5, zIsCookieOnly);
                    HashMap map2 = new HashMap();
                    map2.put(UccConstants.PARAM_LOGIN_DATA, str5);
                    uccCallback.onSuccess(uccParams.bindSite, map2);
                    return;
                }
                uccCallback.onFail(uccParams.bindSite, i, rpcResponse.message);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str4, RpcResponse rpcResponse) {
                rpcResultHit(str4 + "");
                uccCallback.onFail(uccParams.bindSite, rpcResponse.code, rpcResponse.message);
                Activity activity2 = activity;
                if (activity2 == null || !(activity2 instanceof UccWebViewActivity)) {
                    return;
                }
                activity2.finish();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str4, RpcResponse rpcResponse) {
                T t;
                rpcResultHit(str4 + "");
                if (TextUtils.equals("H5", rpcResponse.actionType) && (t = rpcResponse.returnValue) != 0) {
                    JSONObject object = JSON.parseObject((String) t);
                    if (object != null && activity != null) {
                        String string = object.getString(ParamsConstants.Key.PARAM_H5URL);
                        Bundle bundle = new Bundle();
                        bundle.putString("url", string);
                        bundle.putString("token", object.getString("token"));
                        bundle.putString("scene", object.getString("scene"));
                        bundle.putString(UccConstants.PARAM_UCC_PARAMS, JSON.toJSONString(uccParams));
                        bundle.putString("needSession", "1");
                        UccH5Presenter.openUrl(activity, bundle, uccCallback);
                        return;
                    }
                    Activity activity2 = activity;
                    if (activity2 != null && (activity2 instanceof UccWebViewActivity)) {
                        activity2.finish();
                    }
                    uccCallback.onFail(uccParams.bindSite, rpcResponse.code, rpcResponse.message);
                    return;
                }
                Activity activity3 = activity;
                if (activity3 != null && (activity3 instanceof UccWebViewActivity)) {
                    activity3.finish();
                }
                uccCallback.onFail(uccParams.bindSite, rpcResponse.code, rpcResponse.message);
            }

            private void rpcResultHit(String str4) {
                HashMap map2 = new HashMap();
                map2.put("code", "" + str4);
                map2.put("token", str);
                UTHitUtils.send(UTHitConstants.PageUccLogin, "UccLogin_TokenLoginResult", uccParams, map2);
            }
        });
    }

    public void userGrowLogin(final Activity activity, final UccParams uccParams, @Site.SiteName final String str, final Map<String, String> map, final UccCallback uccCallback) {
        DataRepository.userGrowLogin(uccParams.requestToken, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccTrustLoginPresenter.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                if (rpcResponse != null) {
                    rpcResultHit(rpcResponse.code + "", rpcResponse.actionType, "");
                    if (rpcResponse.code == 3000 || TextUtils.equals("SUCCESS", rpcResponse.actionType)) {
                        UccBizContants.mBusyControlMap.put(str, Long.valueOf(System.currentTimeMillis()));
                        boolean zIsCookieOnly = UccOauthLoginPresenter.isCookieOnly(map);
                        String str2 = (String) rpcResponse.returnValue;
                        JSONObject object = JSON.parseObject(str2);
                        String string = object.getString("authorizationResponse");
                        if (!TextUtils.isEmpty(string)) {
                            UccServiceProviderFactory.getInstance().getUccServiceProvider(str).refreshWhenLogin(str, string, zIsCookieOnly);
                        } else {
                            UccServiceProviderFactory.getInstance().getUccServiceProvider(str).refreshWhenLogin(str, str2, zIsCookieOnly);
                        }
                        if (uccCallback != null) {
                            HashMap map2 = new HashMap();
                            if (!TextUtils.isEmpty(string)) {
                                map2.put(UccConstants.PARAM_LOGIN_DATA, string);
                            } else {
                                map2.put(UccConstants.PARAM_LOGIN_DATA, str2);
                            }
                            map2.put("callbackUrl", object.getString("callbackUrl"));
                            uccCallback.onSuccess(str, map2);
                            return;
                        }
                        return;
                    }
                    rpcResultHit(rpcResponse.code + "", "", "");
                    UccCallback uccCallback2 = uccCallback;
                    if (uccCallback2 != null) {
                        uccCallback2.onFail(str, rpcResponse.code, Utils.buidErrorMessage(rpcResponse, "免登response为空"));
                    }
                }
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str2, RpcResponse rpcResponse) {
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1005);
                rpcResultHit(iBuidErrorCode + "", rpcResponse == null ? "" : rpcResponse.actionType, "");
                Integer num = UccBizContants.mTrustLoginErrorTime.get(str);
                if (num == null) {
                    num = 0;
                }
                UccBizContants.mTrustLoginErrorTime.put(str, Integer.valueOf(num.intValue() + 1));
                UccCallback uccCallback2 = uccCallback;
                if (uccCallback2 != null) {
                    uccCallback2.onFail(str, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str2, RpcResponse rpcResponse) {
                T t;
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1005);
                if (TextUtils.equals("H5", rpcResponse.actionType) && (t = rpcResponse.returnValue) != 0) {
                    String str3 = (String) t;
                    JSONObject object = JSON.parseObject(str3);
                    if (object != null) {
                        String string = object.getString(ParamsConstants.Key.PARAM_H5URL);
                        if (!TextUtils.isEmpty(string)) {
                            String string2 = object.getString("token");
                            String string3 = object.getString("scene");
                            String string4 = object.getString("h5Type");
                            Bundle bundle = new Bundle();
                            bundle.putString("url", string);
                            bundle.putString(UccConstants.PARAM_UCC_PARAMS, JSON.toJSONString(uccParams));
                            bundle.putString("needSession", "1");
                            bundle.putString("token", string2);
                            bundle.putString("scene", string3);
                            bundle.putString("params", Utils.convertMapToJsonStr(map));
                            UccH5Presenter.openUrl(activity, bundle, uccCallback);
                            rpcResultHit(iBuidErrorCode + "", rpcResponse.actionType, string4);
                            return;
                        }
                        if (!TextUtils.isEmpty(object.getString("returnUrl"))) {
                            UccCallback uccCallback2 = uccCallback;
                            if (uccCallback2 != null) {
                                uccCallback2.onFail(str, 3000, str3);
                                return;
                            }
                            return;
                        }
                        UccCallback uccCallback3 = uccCallback;
                        if (uccCallback3 != null) {
                            uccCallback3.onFail(str, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                            return;
                        }
                        return;
                    }
                    rpcResultHit(iBuidErrorCode + "", rpcResponse.actionType, "");
                    UccCallback uccCallback4 = uccCallback;
                    if (uccCallback4 != null) {
                        uccCallback4.onFail(str, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                        return;
                    }
                    return;
                }
                rpcResultHit(iBuidErrorCode + "", rpcResponse.actionType, "");
                UccCallback uccCallback5 = uccCallback;
                if (uccCallback5 != null) {
                    uccCallback5.onFail(str, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                }
            }

            private void rpcResultHit(String str2, String str3, String str4) {
                HashMap map2 = new HashMap();
                map2.put("code", str2);
                map2.put("actionType", str3);
                map2.put("h5Type", str4);
                UTHitUtils.send(UTHitConstants.PageUccLogin, "UccLogin_Result", uccParams, map2);
            }
        });
    }
}
