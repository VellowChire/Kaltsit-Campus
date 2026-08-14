package com.ali.user.open.ucc.biz;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.ali.user.open.core.model.RpcRequestCallbackWithCode;
import com.ali.user.open.core.model.RpcResponse;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.ucc.UccCallback;
import com.ali.user.open.ucc.UccServiceProviderFactory;
import com.ali.user.open.ucc.data.DataRepository;
import com.ali.user.open.ucc.model.UccParams;
import com.ali.user.open.ucc.util.UTHitConstants;
import com.ali.user.open.ucc.util.UTHitUtils;
import com.ali.user.open.ucc.util.UccConstants;
import com.ali.user.open.ucc.util.Utils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.sns4android.jsbridge.SNSJsbridge;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UccOauthLoginPresenter {
    private static volatile UccOauthLoginPresenter instance;

    public static UccOauthLoginPresenter getInstance() {
        if (instance == null) {
            synchronized (UccOauthLoginPresenter.class) {
                try {
                    if (instance == null) {
                        instance = new UccOauthLoginPresenter();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void doUccOAuthLogin(final Activity activity, final UccParams uccParams, final Map<String, String> map, final UccCallback uccCallback) {
        DataRepository.uccOAuthLogin(uccParams, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccOauthLoginPresenter.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                if (rpcResponse != null) {
                    rpcResultHit(rpcResponse.code + "", rpcResponse.actionType, "");
                    if (rpcResponse.code == 3000 || TextUtils.equals("SUCCESS", rpcResponse.actionType)) {
                        UccBizContants.mBusyControlMap.put(uccParams.bindSite, Long.valueOf(System.currentTimeMillis()));
                        String str = (String) rpcResponse.returnValue;
                        UccServiceProviderFactory.getInstance().getUccServiceProvider(uccParams.bindSite).refreshWhenLogin(uccParams.bindSite, str, UccOauthLoginPresenter.isCookieOnly(map));
                        if (uccCallback != null) {
                            HashMap map2 = new HashMap();
                            map2.put(UccConstants.PARAM_LOGIN_DATA, JSON.parseObject(str).getString("authorizationResponse"));
                            uccCallback.onSuccess(uccParams.bindSite, map2);
                            return;
                        }
                        return;
                    }
                    rpcResultHit(rpcResponse.code + "", "", "");
                    UccCallback uccCallback2 = uccCallback;
                    if (uccCallback2 != null) {
                        uccCallback2.onFail(uccParams.bindSite, rpcResponse.code, Utils.buidErrorMessage(rpcResponse, "免登response为空"));
                    }
                }
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str, RpcResponse rpcResponse) {
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1005);
                rpcResultHit(iBuidErrorCode + "", rpcResponse == null ? "" : rpcResponse.actionType, "");
                Integer num = UccBizContants.mTrustLoginErrorTime.get(uccParams.bindSite);
                if (num == null) {
                    num = 0;
                }
                UccBizContants.mTrustLoginErrorTime.put(uccParams.bindSite, Integer.valueOf(num.intValue() + 1));
                UccCallback uccCallback2 = uccCallback;
                if (uccCallback2 != null) {
                    uccCallback2.onFail(uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str, RpcResponse rpcResponse) {
                T t;
                String string;
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1005);
                String string2 = "";
                if (TextUtils.equals("NEED_BIND", rpcResponse.actionType)) {
                    rpcResultHit(iBuidErrorCode + "", rpcResponse.actionType, "");
                    JSONObject object = JSON.parseObject((String) rpcResponse.returnValue);
                    if (object != null) {
                        string2 = object.getString("returnUrl");
                        string = object.getString("h5Type");
                    } else {
                        string = "";
                    }
                    Map map2 = map;
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    if (!TextUtils.isEmpty(string2)) {
                        map2.put(UccConstants.PARAM_BIND_URL, string2);
                    }
                    map2.put("needSession", "1");
                    map2.put(ParamsConstants.Key.PARAM_NEED_TOAST, "0");
                    map2.put("h5Type", string);
                    UccH5Presenter.showH5BindPage(activity, uccParams, map2, false, uccCallback);
                    return;
                }
                if (TextUtils.equals("H5", rpcResponse.actionType) && (t = rpcResponse.returnValue) != 0) {
                    JSONObject object2 = JSON.parseObject((String) t);
                    if (object2 != null) {
                        JSONObject object3 = JSON.parseObject(object2.getString("authorizationResponse"));
                        if (object3 != null) {
                            String string3 = object3.getString(ParamsConstants.Key.PARAM_H5URL);
                            String string4 = object3.getString("token");
                            String string5 = object3.getString("scene");
                            Bundle bundle = new Bundle();
                            bundle.putString("url", string3);
                            bundle.putString(UccConstants.PARAM_UCC_PARAMS, JSON.toJSONString(uccParams));
                            bundle.putString("needSession", "1");
                            bundle.putString("token", string4);
                            bundle.putString("scene", string5);
                            bundle.putString("params", Utils.convertMapToJsonStr(map));
                            UccH5Presenter.openUrl(activity, bundle, uccCallback);
                        } else {
                            UccCallback uccCallback2 = uccCallback;
                            if (uccCallback2 != null) {
                                uccCallback2.onFail(uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                            }
                        }
                        rpcResultHit(iBuidErrorCode + "", rpcResponse.actionType, "");
                        return;
                    }
                    rpcResultHit(iBuidErrorCode + "", rpcResponse.actionType, "");
                    UccCallback uccCallback3 = uccCallback;
                    if (uccCallback3 != null) {
                        uccCallback3.onFail(uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                        return;
                    }
                    return;
                }
                rpcResultHit(iBuidErrorCode + "", rpcResponse.actionType, "");
                UccCallback uccCallback4 = uccCallback;
                if (uccCallback4 != null) {
                    uccCallback4.onFail(uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                }
            }

            private void rpcResultHit(String str, String str2, String str3) {
                HashMap map2 = new HashMap();
                map2.put("code", str);
                map2.put("actionType", str2);
                map2.put("h5Type", str3);
                UTHitUtils.send(UTHitConstants.PageUccOAuthLogin, "UccOAuthLogin_Result", uccParams, map2);
            }
        });
    }

    public static boolean isCookieOnly(Map<String, String> map) {
        return map != null && "1".equals(map.get(ParamsConstants.Key.PARAM_NEED_LOCAL_COOKIE_ONLY));
    }
}
