package com.ali.user.open.ucc.biz;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.callback.CallbackManager;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.model.RpcRequestCallbackWithCode;
import com.ali.user.open.core.model.RpcResponse;
import com.ali.user.open.core.service.MemberExecutorService;
import com.ali.user.open.core.util.DialogHelper;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.core.util.ToastUtil;
import com.ali.user.open.ucc.C3077R;
import com.ali.user.open.ucc.UccCallback;
import com.ali.user.open.ucc.UccServiceProvider;
import com.ali.user.open.ucc.UccServiceProviderFactory;
import com.ali.user.open.ucc.data.DataRepository;
import com.ali.user.open.ucc.model.BindResult;
import com.ali.user.open.ucc.model.MLoginTokenReturnValue;
import com.ali.user.open.ucc.model.UccParams;
import com.ali.user.open.ucc.p030ui.UccActivity;
import com.ali.user.open.ucc.remote.broadcast.UccBroadcastHelper;
import com.ali.user.open.ucc.remote.broadcast.UccResultAction;
import com.ali.user.open.ucc.util.UTHitConstants;
import com.ali.user.open.ucc.util.UTHitUtils;
import com.ali.user.open.ucc.util.UccConstants;
import com.ali.user.open.ucc.util.Utils;
import com.ali.user.open.ucc.webview.UccWebViewActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.sns4android.jsbridge.SNSJsbridge;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UccBindPresenter {
    public static final String TAG = "TaobaoUccServiceProviderImpl";
    private static volatile UccBindPresenter instance;

    public static UccBindPresenter getInstance() {
        if (instance == null) {
            synchronized (UccBindPresenter.class) {
                try {
                    if (instance == null) {
                        instance = new UccBindPresenter();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void bindByNativeAuth(final Activity activity, UccParams uccParams, String str, String str2, final Map<String, String> map, final UccCallback uccCallback) {
        String str3;
        HashMap map2 = new HashMap();
        if (activity != null && (activity instanceof UccWebViewActivity)) {
            str3 = "H5";
        } else {
            str3 = "native";
        }
        final String str4 = str3;
        map2.put("type", str4);
        UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_NativeAuthBind", uccParams, map2);
        if (uccParams == null) {
            uccParams = new UccParams();
        }
        if (map != null && !TextUtils.isEmpty(map.get("site"))) {
            uccParams.site = map.get("site");
        } else {
            uccParams.site = AliMemberSDK.getMasterSite();
        }
        uccParams.bindSite = uccParams.bindSite;
        uccParams.userToken = uccParams.userToken;
        uccParams.bindUserToken = str;
        uccParams.bindUserTokenType = str2;
        uccParams.requestToken = map.get("requestToken");
        uccParams.scene = map.get("scene");
        if (TextUtils.equals("1", map.get("needSession"))) {
            uccParams.createBindSiteSession = true;
        } else {
            uccParams.createBindSiteSession = false;
        }
        final UccParams uccParams2 = uccParams;
        RpcRequestCallbackWithCode rpcRequestCallbackWithCode = new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                UccBindPresenter.dismissProgress(activity);
                rpcResultlHit(rpcResponse.code + "", rpcResponse.actionType);
                String str5 = (String) rpcResponse.returnValue;
                if (TextUtils.equals("CHANGEBIND", rpcResponse.actionType)) {
                    UccBindPresenter.this.changeBind(activity, uccParams2, 0, rpcResponse.message, ((BindResult) JSON.parseObject(str5, BindResult.class)).changeBindToken, "0", map, uccCallback);
                    return;
                }
                if (TextUtils.equals("CONFLICTUPGRADE", rpcResponse.actionType)) {
                    UccBindPresenter.this.conflictupgrade(activity, uccParams2, 0, rpcResponse.message, ((BindResult) JSON.parseObject(str5, BindResult.class)).requestToken, "0", map, uccCallback);
                    return;
                }
                HashMap map3 = new HashMap();
                map3.put("needLogin", uccParams2.createBindSiteSession ? "T" : UTConstant.Args.UT_SUCCESS_F);
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_Success", uccParams2, map3);
                UccBindPresenter.this.finishActivity(activity);
                UccBindPresenter.this.onBindSuccess(uccParams2, map, str5, rpcResponse, uccCallback);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str5, RpcResponse rpcResponse) {
                UccBindPresenter.dismissProgress(activity);
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1007);
                rpcResultlHit(iBuidErrorCode + "", "");
                UccBindPresenter.this.finishActivity(activity);
                UccCallback uccCallback2 = uccCallback;
                if (uccCallback2 != null) {
                    uccCallback2.onFail(uccParams2.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "bindByNativeAuth接口报错"));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str5, final RpcResponse rpcResponse) {
                UccCallback uccCallback2;
                T t;
                UccBindPresenter.dismissProgress(activity);
                final int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1007);
                rpcResultlHit(iBuidErrorCode + "", "");
                if (TextUtils.equals("H5", rpcResponse.actionType) && (t = rpcResponse.returnValue) != 0) {
                    JSONObject object = JSON.parseObject((String) t);
                    if (object == null) {
                        UccBindPresenter.this.finishActivity(activity);
                        UccCallback uccCallback3 = uccCallback;
                        if (uccCallback3 != null) {
                            uccCallback3.onFail(uccParams2.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "bindByNativeAuth接口报错"));
                            return;
                        }
                        return;
                    }
                    String string = object.getString("returnUrl");
                    Bundle bundle = new Bundle();
                    bundle.putString("url", string);
                    bundle.putString(UccConstants.PARAM_UCC_PARAMS, JSON.toJSONString(uccParams2));
                    bundle.putString("needSession", uccParams2.createBindSiteSession ? "1" : "0");
                    bundle.putString("params", Utils.convertMapToJsonStr(map));
                    UccH5Presenter.openUrl(activity, bundle, uccCallback);
                    return;
                }
                if (TextUtils.equals(ApiConstants.ResultActionType.TOAST, rpcResponse.actionType) && !TextUtils.isEmpty(rpcResponse.message)) {
                    ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ToastUtil.showToast(activity.getApplicationContext(), rpcResponse.message, 0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    });
                    if ((activity instanceof UccWebViewActivity) || (uccCallback2 = uccCallback) == null) {
                        return;
                    }
                    uccCallback2.onFail(uccParams2.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "bindByNativeAuth接口报错"));
                    return;
                }
                if (!TextUtils.equals(ApiConstants.ResultActionType.ALERT, rpcResponse.actionType) || TextUtils.isEmpty(rpcResponse.message)) {
                    UccBindPresenter.this.finishActivity(activity);
                    UccCallback uccCallback4 = uccCallback;
                    if (uccCallback4 != null) {
                        uccCallback4.onFail(uccParams2.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "bindByNativeAuth接口报错"));
                        return;
                    }
                    return;
                }
                DialogHelper dialogHelper = DialogHelper.getInstance();
                Activity activity2 = activity;
                dialogHelper.alert(activity2, "", rpcResponse.message, activity2.getString(C3077R.string.member_sdk_iknow), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.1.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        UccCallback uccCallback5;
                        C30951 c30951 = C30951.this;
                        Activity activity3 = activity;
                        if (activity3 == null || (activity3 instanceof UccWebViewActivity) || (uccCallback5 = uccCallback) == null) {
                            return;
                        }
                        uccCallback5.onFail(uccParams2.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "bindByNativeAuth接口报错"));
                    }
                }, "", null);
            }

            private void rpcResultlHit(String str5, String str6) {
                HashMap map3 = new HashMap();
                map3.put("code", str5);
                map3.put("type", str4);
                map3.put("actionType", str6);
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_NativeAuthBindResult", uccParams2, map3);
            }
        };
        if (!TextUtils.isEmpty(uccParams.requestToken)) {
            showProgress(activity);
            DataRepository.bindByRequestToken(uccParams, rpcRequestCallbackWithCode);
        } else {
            showProgress(activity);
            DataRepository.bindByNativeAuth(uccParams, rpcRequestCallbackWithCode);
        }
    }

    public void bindByRequestToken(final Activity activity, UccParams uccParams, String str, String str2, String str3, final Map<String, String> map, final UccCallback uccCallback) {
        String str4;
        if (activity != null && (activity instanceof UccWebViewActivity)) {
            str4 = "H5";
        } else {
            str4 = "native";
        }
        final String str5 = str4;
        HashMap map2 = new HashMap();
        map2.put("type", str5);
        UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_BindByRequestToken", uccParams, map2);
        if (uccParams == null) {
            uccParams = new UccParams();
        }
        if (map != null && !TextUtils.isEmpty(map.get("site"))) {
            uccParams.site = map.get("site");
        } else {
            uccParams.site = AliMemberSDK.getMasterSite();
        }
        uccParams.bindSite = uccParams.bindSite;
        uccParams.userToken = uccParams.userToken;
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        uccParams.bindUserToken = str2;
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        uccParams.bindUserTokenType = str3;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        uccParams.requestToken = str;
        uccParams.scene = map.get("scene");
        if (TextUtils.equals("1", map.get("needSession"))) {
            uccParams.createBindSiteSession = true;
        } else {
            uccParams.createBindSiteSession = false;
        }
        final UccParams uccParams2 = uccParams;
        RpcRequestCallbackWithCode rpcRequestCallbackWithCode = new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                rpcResultlHit(rpcResponse.code + "", rpcResponse.actionType);
                String str6 = (String) rpcResponse.returnValue;
                if (TextUtils.equals("CHANGEBIND", rpcResponse.actionType)) {
                    UccBindPresenter.this.changeBind(activity, uccParams2, 0, rpcResponse.message, ((BindResult) JSON.parseObject(str6, BindResult.class)).changeBindToken, "0", map, uccCallback);
                    return;
                }
                if (TextUtils.equals("CONFLICTUPGRADE", rpcResponse.actionType)) {
                    UccBindPresenter.this.conflictupgrade(activity, uccParams2, 0, rpcResponse.message, ((BindResult) JSON.parseObject(str6, BindResult.class)).requestToken, "0", map, uccCallback);
                    return;
                }
                HashMap map3 = new HashMap();
                map3.put("needLogin", uccParams2.createBindSiteSession ? "T" : UTConstant.Args.UT_SUCCESS_F);
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_Success", uccParams2, map3);
                UccBindPresenter.this.finishActivity(activity);
                UccBindPresenter.this.onBindSuccess(uccParams2, map, str6, rpcResponse, uccCallback);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str6, RpcResponse rpcResponse) {
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1007);
                rpcResultlHit(iBuidErrorCode + "", "");
                UccBindPresenter.this.finishActivity(activity);
                UccCallback uccCallback2 = uccCallback;
                if (uccCallback2 != null) {
                    uccCallback2.onFail(uccParams2.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "bindByNativeAuth接口报错"));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str6, RpcResponse rpcResponse) {
                T t;
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1007);
                rpcResultlHit(iBuidErrorCode + "", "");
                if (!TextUtils.equals("H5", rpcResponse.actionType) || (t = rpcResponse.returnValue) == 0) {
                    UccBindPresenter.this.finishActivity(activity);
                    UccCallback uccCallback2 = uccCallback;
                    if (uccCallback2 != null) {
                        uccCallback2.onFail(uccParams2.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "bindByNativeAuth接口报错"));
                        return;
                    }
                    return;
                }
                JSONObject object = JSON.parseObject((String) t);
                if (object == null) {
                    UccBindPresenter.this.finishActivity(activity);
                    UccCallback uccCallback3 = uccCallback;
                    if (uccCallback3 != null) {
                        uccCallback3.onFail(uccParams2.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "bindByNativeAuth接口报错"));
                        return;
                    }
                    return;
                }
                String string = object.getString("returnUrl");
                Bundle bundle = new Bundle();
                bundle.putString("url", string);
                bundle.putString(UccConstants.PARAM_UCC_PARAMS, JSON.toJSONString(uccParams2));
                bundle.putString("needSession", "1");
                bundle.putString("params", Utils.convertMapToJsonStr(map));
                UccH5Presenter.openUrl(activity, bundle, uccCallback);
                Activity activity2 = activity;
                if (activity2 == null || (activity2 instanceof UccWebViewActivity)) {
                    return;
                }
                activity2.finish();
            }

            private void rpcResultlHit(String str6, String str7) {
                HashMap map3 = new HashMap();
                map3.put("code", str6);
                map3.put("type", str5);
                map3.put("actionType", str7);
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_BindByRequestTokenResult", uccParams2, map3);
            }
        };
        if (!TextUtils.isEmpty(uccParams.requestToken)) {
            DataRepository.bindByRequestToken(uccParams, rpcRequestCallbackWithCode);
        } else {
            uccCallback.onFail(uccParams.bindSite, -1, "token.authcode入参报错");
        }
    }

    public void changeBind(final Activity activity, final UccParams uccParams, final int i, String str, final String str2, final String str3, final Map<String, String> map, final UccCallback uccCallback) {
        if (activity == null) {
            finishActivity(activity);
            if (uccCallback != null) {
                uccCallback.onFail(uccParams.bindSite, 1008, "换绑失败");
                return;
            }
            return;
        }
        final HashMap map2 = new HashMap();
        map2.put("changeBindToken", str2);
        if (activity instanceof UccWebViewActivity) {
            map2.put("type", "H5");
        } else {
            map2.put("type", "native");
        }
        DialogHelper.getInstance().alert(activity, "", str, activity.getString(C3077R.string.member_sdk_continue_bind), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_ChangeBind", uccParams, map2);
                UccBindPresenter.this.doChangeBind(activity, uccParams, i, str2, str3, map, uccCallback);
            }
        }, activity.getString(C3077R.string.member_sdk_cancel), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                UccCallback uccCallback2;
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_ChangeBindCancel", uccParams, map2);
                if (i == 1) {
                    Activity activity2 = activity;
                    if (activity2 instanceof UccWebViewActivity) {
                        ((UccWebViewActivity) activity2).finish();
                        UccCallback uccCallback3 = uccCallback;
                        if (uccCallback3 != null) {
                            uccCallback3.onFail(uccParams.bindSite, 1006, "用户取消换绑");
                            return;
                        }
                        return;
                    }
                }
                if ((activity instanceof UccWebViewActivity) || (uccCallback2 = uccCallback) == null) {
                    return;
                }
                uccCallback2.onFail(uccParams.bindSite, 1006, "用户取消换绑");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void conflictupgrade(final Context context, final UccParams uccParams, int i, String str, final String str2, String str3, final Map<String, String> map, final UccCallback uccCallback) {
        String str4;
        if (context == null || !(context instanceof Activity)) {
            finishActivity(context);
            if (uccCallback != null) {
                uccCallback.onFail(uccParams.bindSite, 1008, "换绑失败");
                return;
            }
            return;
        }
        final HashMap map2 = new HashMap();
        map2.put("requestToken", str2);
        if (context instanceof UccWebViewActivity) {
            str4 = "H5";
            map2.put("type", "H5");
        } else {
            str4 = "native";
            map2.put("type", "native");
        }
        final String str5 = str4;
        DialogHelper.getInstance().alert((Activity) context, "", str, context.getString(C3077R.string.member_sdk_continue_upgrade), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_ConflictUpgradePositive", uccParams, map2);
                UccTrustLoginPresenter uccTrustLoginPresenter = UccTrustLoginPresenter.getInstance();
                Activity activity = (Activity) context;
                UccParams uccParams2 = uccParams;
                uccTrustLoginPresenter.upgradeLogin(activity, uccParams2, uccParams2.bindSite, uccParams2.scene, str2, str5, map, uccCallback);
            }
        }, context.getString(C3077R.string.member_sdk_cancel), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_ConflictUpgradeNagetive", uccParams, map2);
                UccBindPresenter.this.skipUpgrade(context, uccParams, str5, map, uccCallback);
            }
        });
    }

    public void doChangeBind(final Activity activity, final UccParams uccParams, final int i, String str, final String str2, final Map<String, String> map, final UccCallback uccCallback) {
        DataRepository.changeBind(uccParams, str, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(final RpcResponse rpcResponse) {
                rpcResultlHit(rpcResponse.code + "");
                String str3 = (String) rpcResponse.returnValue;
                if (TextUtils.equals("CONFLICTUPGRADE", rpcResponse.actionType)) {
                    UccBindPresenter.this.conflictupgrade(activity, uccParams, 0, rpcResponse.message, ((BindResult) JSON.parseObject(str3, BindResult.class)).requestToken, "0", map, uccCallback);
                    return;
                }
                if (TextUtils.equals("H5", rpcResponse.actionType) && rpcResponse.returnValue != 0) {
                    JSONObject object = JSON.parseObject(str3);
                    if (object == null) {
                        UccBindPresenter.this.finishActivity(activity);
                        UccCallback uccCallback2 = uccCallback;
                        if (uccCallback2 != null) {
                            uccCallback2.onFail(uccParams.bindSite, 1008, Utils.buidErrorMessage(rpcResponse, "换绑失败"));
                            return;
                        }
                        return;
                    }
                    String string = object.getString("returnUrl");
                    Bundle bundle = new Bundle();
                    bundle.putString("url", string);
                    bundle.putString("token", object.getString("trustLoginToken"));
                    bundle.putString("scene", object.getString("scene"));
                    bundle.putString(UccConstants.PARAM_UCC_PARAMS, JSON.toJSONString(uccParams));
                    bundle.putString("needSession", uccParams.createBindSiteSession ? "1" : "0");
                    bundle.putString("params", Utils.convertMapToJsonStr(map));
                    UccH5Presenter.openUrl(activity, bundle, uccCallback);
                    return;
                }
                HashMap map2 = new HashMap();
                map2.put("needLogin", (TextUtils.isEmpty(str3) || str3.length() < 10) ? UTConstant.Args.UT_SUCCESS_F : "T");
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_Success", uccParams, map2);
                if (activity != null && !TextUtils.isEmpty(rpcResponse.message) && TextUtils.equals(str2, "1")) {
                    ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ToastUtil.showToast(activity.getApplicationContext(), rpcResponse.message, 0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    });
                }
                UccBindPresenter.this.finishActivity(activity);
                UccBindPresenter.this.onBindSuccess(uccParams, map, str3, rpcResponse, uccCallback);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str3, final RpcResponse rpcResponse) {
                final int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1008);
                rpcResultlHit(iBuidErrorCode + "");
                final String str4 = rpcResponse != null ? rpcResponse.message : "";
                if (i == 1) {
                    DialogHelper dialogHelper = DialogHelper.getInstance();
                    Activity activity2 = activity;
                    dialogHelper.alert(activity2, "", str4, activity2.getString(C3077R.string.member_sdk_iknow), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.7.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            C31077 c31077 = C31077.this;
                            UccBindPresenter.this.finishActivity(activity);
                            C31077 c310772 = C31077.this;
                            UccCallback uccCallback2 = uccCallback;
                            if (uccCallback2 != null) {
                                uccCallback2.onFail(uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "换绑失败"));
                            }
                        }
                    }, "", null);
                    return;
                }
                ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.7.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ToastUtil.showToast(activity.getApplicationContext(), str4, 0);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        C31077 c31077 = C31077.this;
                        UccBindPresenter.this.finishActivity(activity);
                    }
                });
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str3, final RpcResponse rpcResponse) {
                final int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1008);
                rpcResultlHit(iBuidErrorCode + "");
                final String str4 = rpcResponse != null ? rpcResponse.message : "";
                if (i == 1) {
                    DialogHelper dialogHelper = DialogHelper.getInstance();
                    Activity activity2 = activity;
                    dialogHelper.alert(activity2, "", str4, activity2.getString(C3077R.string.member_sdk_iknow), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.7.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            C31077 c31077 = C31077.this;
                            UccBindPresenter.this.finishActivity(activity);
                            C31077 c310772 = C31077.this;
                            UccCallback uccCallback2 = uccCallback;
                            if (uccCallback2 != null) {
                                uccCallback2.onFail(uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "换绑失败"));
                            }
                        }
                    }, "", null);
                    return;
                }
                ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.7.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ToastUtil.showToast(activity.getApplicationContext(), str4, 0);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        C31077 c31077 = C31077.this;
                        UccBindPresenter.this.finishActivity(activity);
                    }
                });
            }

            private void rpcResultlHit(String str3) {
                HashMap map2 = new HashMap();
                map2.put("code", str3);
                Activity activity2 = activity;
                if (activity2 != null && (activity2 instanceof UccWebViewActivity)) {
                    map2.put("type", "H5");
                } else {
                    map2.put("type", "native");
                }
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_ChangeBindResult", uccParams, map2);
            }
        });
    }

    public void bindAfterRecommend(Activity activity, String str, UccParams uccParams, String str2, String str3, Map<String, String> map, UccCallback uccCallback) {
        HashMap map2 = new HashMap();
        map2.put("requestToken", str);
        map2.put("bindUserToken", str2);
        UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_RecommendBind", uccParams, map2);
        uccParams.requestToken = str;
        uccParams.bindUserToken = str2;
        showProgress(activity);
        DataRepository.bindAfterRecommend(uccParams, new BindRpcRequestCallback(activity, 1, 0, uccParams, str3, map, uccCallback));
    }

    public void bindIdentify(Activity activity, String str, UccParams uccParams, String str2, String str3, String str4, Map<String, String> map, UccCallback uccCallback) {
        int i;
        HashMap map2 = new HashMap();
        map2.put("bindUserToken", str3);
        if (!TextUtils.isEmpty(str2)) {
            map2.put("bizToken", str2);
            UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_BindIdentify_IV", uccParams, map2);
            i = 1;
        } else if (TextUtils.isEmpty(str)) {
            i = 0;
        } else {
            map2.put("bizToken", str);
            UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_BindIdentify_oauthLogin", uccParams, map2);
            i = 2;
        }
        int i2 = i;
        uccParams.requestToken = str;
        uccParams.bindUserToken = str3;
        uccParams.ivToken = str2;
        showProgress(activity);
        DataRepository.bindIdentify(uccParams, new BindRpcRequestCallback(activity, 2, i2, uccParams, str4, map, uccCallback));
    }

    public static void showProgress(Activity activity) {
        if ("true".equals(getProgressOrange())) {
            DialogHelper.getInstance().showProgressDialog(activity, "", true, null);
        }
    }

    public static void dismissProgress(Activity activity) {
        if ("true".equals(getProgressOrange())) {
            DialogHelper.getInstance().dismissProgressDialog(activity);
        }
    }

    public static String getProgressOrange() {
        try {
            return OrangeConfig.getInstance().getConfig("login4android", "progress", "false");
        } catch (Throwable unused) {
            return "false";
        }
    }

    public class BindRpcRequestCallback implements RpcRequestCallbackWithCode {
        private Map<String, String> bizParams;
        private int bizType;
        private Activity context;
        private String needToast;
        private int type;
        private UccCallback uccCallback;
        private UccParams uccParams;

        public BindRpcRequestCallback(Activity activity, int i, int i2, UccParams uccParams, String str, Map<String, String> map, UccCallback uccCallback) {
            this.context = activity;
            this.uccParams = uccParams;
            this.uccCallback = uccCallback;
            this.needToast = str;
            this.type = i;
            this.bizType = i2;
            this.bizParams = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
        public void onSuccess(final RpcResponse rpcResponse) {
            UccBindPresenter.dismissProgress(this.context);
            rpcResultlHit(rpcResponse.code + "", rpcResponse.actionType);
            String str = (String) rpcResponse.returnValue;
            if (TextUtils.equals("CHANGEBIND", rpcResponse.actionType)) {
                UccBindPresenter.this.changeBind(this.context, this.uccParams, this.bizType, rpcResponse.message, ((BindResult) JSON.parseObject(str, BindResult.class)).changeBindToken, this.needToast, this.bizParams, this.uccCallback);
                return;
            }
            if (TextUtils.equals("CONFLICTUPGRADE", rpcResponse.actionType)) {
                UccBindPresenter.this.conflictupgrade(this.context, this.uccParams, 0, rpcResponse.message, ((BindResult) JSON.parseObject(str, BindResult.class)).requestToken, "0", this.bizParams, this.uccCallback);
                return;
            }
            if (TextUtils.equals("H5", rpcResponse.actionType) && rpcResponse.returnValue != 0) {
                JSONObject object = JSON.parseObject(str);
                if (object == null) {
                    UccBindPresenter.this.finishActivity(this.context);
                    UccCallback uccCallback = this.uccCallback;
                    if (uccCallback != null) {
                        uccCallback.onFail(this.uccParams.bindSite, 1005, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                        return;
                    }
                    return;
                }
                String string = object.getString("returnUrl");
                Bundle bundle = new Bundle();
                bundle.putString("url", string);
                bundle.putString("token", object.getString("trustLoginToken"));
                bundle.putString("scene", object.getString("scene"));
                bundle.putString(UccConstants.PARAM_UCC_PARAMS, JSON.toJSONString(this.uccParams));
                bundle.putString("needSession", "1");
                bundle.putString("params", Utils.convertMapToJsonStr(this.bizParams));
                UccH5Presenter.openUrl(this.context, bundle, this.uccCallback);
                Activity activity = this.context;
                if (activity == null || (activity instanceof UccWebViewActivity)) {
                    return;
                }
                activity.finish();
                return;
            }
            HashMap map = new HashMap();
            map.put("needLogin", (TextUtils.isEmpty(str) || str.length() < 10) ? UTConstant.Args.UT_SUCCESS_F : "T");
            UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_Success", this.uccParams, map);
            if (this.context != null && !TextUtils.isEmpty(rpcResponse.message) && TextUtils.equals(this.needToast, "1")) {
                ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.BindRpcRequestCallback.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Toast.makeText(BindRpcRequestCallback.this.context.getApplicationContext(), rpcResponse.message, 0).show();
                    }
                });
            }
            UccBindPresenter.this.finishActivity(this.context);
            UccBindPresenter.this.onBindSuccess(this.uccParams, this.bizParams, str, rpcResponse, this.uccCallback);
        }

        @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
        public void onSystemError(String str, RpcResponse rpcResponse) {
            onError(str, rpcResponse);
        }

        @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
        public void onError(String str, final RpcResponse rpcResponse) {
            UccBindPresenter.dismissProgress(this.context);
            final int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1007);
            rpcResultlHit(iBuidErrorCode + "", "");
            if (TextUtils.equals(this.needToast, "1")) {
                DialogHelper.getInstance().alert(this.context, "", Utils.buidErrorMessage(rpcResponse, "绑定失败"), this.context.getString(C3077R.string.member_sdk_iknow), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.BindRpcRequestCallback.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        if (BindRpcRequestCallback.this.bizType == 1) {
                            BindRpcRequestCallback bindRpcRequestCallback = BindRpcRequestCallback.this;
                            UccBindPresenter.this.finishActivity(bindRpcRequestCallback.context);
                            if (BindRpcRequestCallback.this.uccCallback != null) {
                                BindRpcRequestCallback.this.uccCallback.onFail(BindRpcRequestCallback.this.uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "绑定失败"));
                            }
                        }
                    }
                }, "", null);
                return;
            }
            if (this.bizType == 1) {
                UccBindPresenter.this.finishActivity(this.context);
                UccCallback uccCallback = this.uccCallback;
                if (uccCallback != null) {
                    uccCallback.onFail(this.uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "绑定失败"));
                    return;
                }
                return;
            }
            ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.BindRpcRequestCallback.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ToastUtil.showToast(BindRpcRequestCallback.this.context.getApplicationContext(), Utils.buidErrorMessage(rpcResponse, "绑定失败"), 0);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }

        private void rpcResultlHit(String str, String str2) {
            HashMap map = new HashMap();
            map.put("code", str);
            map.put("bindUserToken", this.uccParams.bindUserToken);
            map.put("actionType", str2);
            if (this.type == 1) {
                map.put("bizToken", this.uccParams.requestToken);
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_RecommendBindResult", this.uccParams, map);
            } else if (!TextUtils.isEmpty(this.uccParams.ivToken)) {
                map.put("bizToken", this.uccParams.ivToken);
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_BindIdentifyResult_IV", this.uccParams, map);
            } else {
                if (TextUtils.isEmpty(this.uccParams.requestToken)) {
                    return;
                }
                map.put("bizToken", this.uccParams.requestToken);
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_BindIdentifyResult_oauthLogin", this.uccParams, map);
            }
        }
    }

    public void tokenLoginAfterBind(final Context context, final UccParams uccParams, final String str, final String str2, final String str3, final String str4, final Map<String, String> map, final UccCallback uccCallback) {
        HashMap map2 = new HashMap();
        map2.put("trustToken", str);
        map2.put("action", str2);
        UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_OauthLogin", uccParams, map2);
        DataRepository.tokenLoginAfterBind(str, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                rpcResultlHit(rpcResponse.code + "");
                String str5 = (String) rpcResponse.returnValue;
                if (context != null && !TextUtils.isEmpty(str4) && TextUtils.equals(str3, "1")) {
                    ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(context.getApplicationContext(), str4, 0).show();
                        }
                    });
                }
                UccBindPresenter.this.finishActivity(context);
                UccBindPresenter.this.onBindSuccess(uccParams, map, str5, rpcResponse, uccCallback);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str5, final RpcResponse rpcResponse) {
                final int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1007);
                rpcResultlHit(iBuidErrorCode + "");
                String str6 = rpcResponse != null ? rpcResponse.message : "";
                DialogHelper dialogHelper = DialogHelper.getInstance();
                Context context2 = context;
                dialogHelper.alert((Activity) context2, "", str6, context2.getString(C3077R.string.member_sdk_iknow), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.8.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        C31088 c31088 = C31088.this;
                        UccBindPresenter.this.finishActivity(context);
                        C31088 c310882 = C31088.this;
                        UccCallback uccCallback2 = uccCallback;
                        if (uccCallback2 != null) {
                            uccCallback2.onFail(uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "OauthLogin接口错误"));
                        }
                    }
                }, "", null);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str5, final RpcResponse rpcResponse) {
                final int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1007);
                rpcResultlHit(iBuidErrorCode + "");
                String str6 = rpcResponse != null ? rpcResponse.message : "";
                DialogHelper dialogHelper = DialogHelper.getInstance();
                Context context2 = context;
                dialogHelper.alert((Activity) context2, "", str6, context2.getString(C3077R.string.member_sdk_iknow), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.8.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        C31088 c31088 = C31088.this;
                        UccBindPresenter.this.finishActivity(context);
                        C31088 c310882 = C31088.this;
                        UccCallback uccCallback2 = uccCallback;
                        if (uccCallback2 != null) {
                            uccCallback2.onFail(uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "OauthLogin接口错误"));
                        }
                    }
                }, "", null);
            }

            private void rpcResultlHit(String str5) {
                HashMap map3 = new HashMap();
                map3.put("code", str5);
                map3.put("action", str2);
                map3.put("trustToken", str);
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_OauthLoginResult", uccParams, map3);
            }
        });
    }

    public void getUserInfo(final Context context, final UccParams uccParams, String str, String str2, final String str3, final Map<String, String> map, final UccCallback uccCallback) {
        HashMap map2 = new HashMap();
        map2.put("type", str3);
        UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_GetAuthInfo", uccParams, map2);
        final UccParams uccParams2 = new UccParams();
        if (map != null && !TextUtils.isEmpty(map.get("site"))) {
            uccParams2.site = map.get("site");
        } else {
            uccParams2.site = AliMemberSDK.getMasterSite();
        }
        if (map != null && !TextUtils.isEmpty(map.get("bindSite"))) {
            uccParams2.bindSite = map.get("bindSite");
        } else {
            uccParams2.bindSite = uccParams.bindSite;
        }
        uccParams2.userToken = uccParams.userToken;
        uccParams2.bindUserToken = str;
        uccParams2.bindUserTokenType = str2;
        uccParams2.createBindSiteSession = true;
        if (map != null && !TextUtils.isEmpty(map.get("scene"))) {
            uccParams2.scene = map.get("scene");
        }
        DataRepository.getUserInfo(uccParams2, str3, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                rpcResultlHit(rpcResponse.code + "", rpcResponse.actionType);
                T t = rpcResponse.returnValue;
                if (t == 0) {
                    UccCallback uccCallback2 = uccCallback;
                    if (uccCallback2 != null) {
                        uccCallback2.onFail(uccParams.bindSite, 1013, Utils.buidErrorMessage(rpcResponse, "GetUserInfo接口错误"));
                        return;
                    }
                    return;
                }
                String str4 = (String) t;
                if (TextUtils.equals("H5", rpcResponse.actionType) && rpcResponse.returnValue != 0) {
                    JSONObject object = JSON.parseObject(str4);
                    if (object == null) {
                        UccBindPresenter.this.finishActivity(context);
                        UccCallback uccCallback3 = uccCallback;
                        if (uccCallback3 != null) {
                            uccCallback3.onFail(uccParams.bindSite, 1005, Utils.buidErrorMessage(rpcResponse, SNSJsbridge.TAOBAO_ERROR_MESSAGE));
                            return;
                        }
                        return;
                    }
                    String string = object.getString(ParamsConstants.Key.PARAM_H5URL);
                    Bundle bundle = new Bundle();
                    bundle.putString("url", string);
                    bundle.putString("token", object.getString("token"));
                    bundle.putString("scene", object.getString("scene"));
                    bundle.putString(UccConstants.PARAM_UCC_PARAMS, JSON.toJSONString(uccParams));
                    bundle.putString("needSession", "1");
                    bundle.putString("params", Utils.convertMapToJsonStr(map));
                    UccH5Presenter.openUrl(context, bundle, uccCallback);
                    Context context2 = context;
                    if (context2 == null || (context2 instanceof UccWebViewActivity)) {
                        return;
                    }
                    ((Activity) context2).finish();
                    return;
                }
                HashMap map3 = new HashMap();
                map3.put("needLogin", uccParams2.createBindSiteSession ? "T" : UTConstant.Args.UT_SUCCESS_F);
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_Success", uccParams, map3);
                UccBindPresenter.this.finishActivity(context);
                UccBindPresenter.this.onBindSuccess(uccParams, map, str4, rpcResponse, uccCallback);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str4, RpcResponse rpcResponse) {
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1007);
                rpcResultlHit(iBuidErrorCode + "", "");
                if (!TextUtils.equals(str3, "h5")) {
                    UccBindPresenter.this.finishActivity(context);
                    UccCallback uccCallback2 = uccCallback;
                    if (uccCallback2 != null) {
                        uccCallback2.onFail(uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "OauthLogin接口错误"));
                        return;
                    }
                    return;
                }
                String str5 = rpcResponse != null ? rpcResponse.message : "";
                DialogHelper dialogHelper = DialogHelper.getInstance();
                Context context2 = context;
                dialogHelper.alert((Activity) context2, "", str5, context2.getString(C3077R.string.member_sdk_iknow), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.9.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                }, "", null);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str4, RpcResponse rpcResponse) {
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1007);
                rpcResultlHit(iBuidErrorCode + "", "");
                if (!TextUtils.equals(str3, "h5")) {
                    UccBindPresenter.this.finishActivity(context);
                    UccCallback uccCallback2 = uccCallback;
                    if (uccCallback2 != null) {
                        uccCallback2.onFail(uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "OauthLogin接口错误"));
                        return;
                    }
                    return;
                }
                String str5 = rpcResponse != null ? rpcResponse.message : "";
                DialogHelper dialogHelper = DialogHelper.getInstance();
                Context context2 = context;
                dialogHelper.alert((Activity) context2, "", str5, context2.getString(C3077R.string.member_sdk_iknow), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.9.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                }, "", null);
            }

            private void rpcResultlHit(String str4, String str5) {
                HashMap map3 = new HashMap();
                map3.put("code", str4);
                map3.put("type", TextUtils.isEmpty(str3) ? "" : str3);
                map3.put("actionType", str5);
                if (!TextUtils.isEmpty(uccParams2.bindUserToken)) {
                    map3.put("bindUserToken", uccParams2.bindUserToken);
                }
                if (!TextUtils.isEmpty(uccParams2.scene)) {
                    map3.put("scene", uccParams2.scene);
                }
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_GetAuthInfoResult", uccParams, map3);
            }
        });
    }

    private void sendLoginSuccessBroadcast(String str, Map<String, String> map) {
        Intent intent = new Intent();
        intent.setAction(UccResultAction.NOTIFY_UCC_LOGIN_SUCCESS.name());
        intent.setPackage(KernelContext.getApplicationContext().getPackageName());
        intent.putExtra("process", map == null ? "" : map.get("process"));
        intent.putExtra("site", str);
        UccBroadcastHelper.sendBroadcast(intent);
    }

    public void skipUpgrade(final Context context, final UccParams uccParams, final String str, final Map<String, String> map, final UccCallback uccCallback) {
        HashMap map2 = new HashMap();
        map2.put("type", str);
        UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_LoginContinue", uccParams, map2);
        final UccParams uccParams2 = new UccParams();
        if (map != null && !TextUtils.isEmpty(map.get("site"))) {
            uccParams2.site = map.get("site");
        } else {
            uccParams2.site = AliMemberSDK.getMasterSite();
        }
        if (map != null && !TextUtils.isEmpty(map.get("bindSite"))) {
            uccParams2.bindSite = map.get("bindSite");
        } else {
            uccParams2.bindSite = uccParams.bindSite;
        }
        uccParams2.userToken = uccParams.userToken;
        uccParams2.requestToken = uccParams.requestToken;
        uccParams2.createBindSiteSession = true;
        if (map != null && !TextUtils.isEmpty(map.get("scene"))) {
            uccParams2.scene = map.get("scene");
        }
        DataRepository.skipUpgrade(uccParams, str, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.10
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                rpcResultlHit(rpcResponse.code + "", rpcResponse.actionType);
                T t = rpcResponse.returnValue;
                if (t == 0) {
                    UccCallback uccCallback2 = uccCallback;
                    if (uccCallback2 != null) {
                        uccCallback2.onFail(uccParams.bindSite, 1012, Utils.buidErrorMessage(rpcResponse, "skipUpgrade接口错误"));
                        return;
                    }
                    return;
                }
                UccBindPresenter.this.finishActivity(context);
                UccBindPresenter.this.onBindSuccess(uccParams, map, (String) t, rpcResponse, uccCallback);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str2, RpcResponse rpcResponse) {
                onFail(str2, rpcResponse);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str2, RpcResponse rpcResponse) {
                onFail(str2, rpcResponse);
            }

            public void onFail(String str2, RpcResponse rpcResponse) {
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1012);
                rpcResultlHit(iBuidErrorCode + "", "");
                if (!TextUtils.equals(str, "h5")) {
                    UccBindPresenter.this.finishActivity(context);
                    UccCallback uccCallback2 = uccCallback;
                    if (uccCallback2 != null) {
                        uccCallback2.onFail(uccParams.bindSite, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "skipUpgrade接口错误"));
                        return;
                    }
                    return;
                }
                String str3 = rpcResponse != null ? rpcResponse.message : "";
                DialogHelper dialogHelper = DialogHelper.getInstance();
                Context context2 = context;
                dialogHelper.alert((Activity) context2, "", str3, context2.getString(C3077R.string.member_sdk_iknow), new DialogInterface.OnClickListener() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.10.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                }, "", null);
            }

            private void rpcResultlHit(String str2, String str3) {
                HashMap map3 = new HashMap();
                map3.put("code", str2);
                map3.put("type", TextUtils.isEmpty(str) ? "" : str);
                map3.put("actionType", str3);
                map3.put("requestToken", uccParams.requestToken);
                if (!TextUtils.isEmpty(uccParams2.scene)) {
                    map3.put("scene", uccParams2.scene);
                }
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_LoginContinueResult", uccParams, map3);
            }
        });
    }

    public void applyToken(final UccParams uccParams, String str, Map<String, String> map, final UccCallback uccCallback) {
        DataRepository.applyToken(uccParams.bindSite, map, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.11
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                T t;
                MLoginTokenReturnValue mLoginTokenReturnValue;
                if (rpcResponse != null && (t = rpcResponse.returnValue) != 0 && (mLoginTokenReturnValue = (MLoginTokenReturnValue) t) != null && !TextUtils.isEmpty(mLoginTokenReturnValue.token)) {
                    HashMap map2 = new HashMap();
                    map2.put("token", mLoginTokenReturnValue.token);
                    uccCallback.onSuccess(uccParams.bindSite, map2);
                    return;
                }
                uccCallback.onFail(uccParams.bindSite, 1602, "parse data error");
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str2, RpcResponse rpcResponse) {
                onError(str2, rpcResponse);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str2, RpcResponse rpcResponse) {
                UccCallback uccCallback2 = uccCallback;
                String str3 = uccParams.bindSite;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "rpc error";
                }
                uccCallback2.onFail(str3, 1602, str2);
            }
        });
    }

    public void queryBind(final UccParams uccParams, Map<String, String> map, final UccCallback uccCallback) {
        DataRepository.queryBind(uccParams, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.12
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                String str = (String) rpcResponse.returnValue;
                HashMap map2 = new HashMap();
                map2.put("data", str);
                uccCallback.onSuccess(uccParams.bindSite, map2);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str, RpcResponse rpcResponse) {
                onError(str, rpcResponse);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str, RpcResponse rpcResponse) {
                if (uccCallback != null) {
                    uccCallback.onFail(uccParams.bindSite, Utils.buidErrorCode(rpcResponse, 1600), Utils.buidErrorMessage(rpcResponse, "queryBind接口失败"));
                }
            }
        });
    }

    public void updateGrantAuthorization(final UccParams uccParams, Map<String, String> map, final UccCallback uccCallback) {
        DataRepository.updateGrantAuthorization(uccParams, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.13
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                String str = (String) rpcResponse.returnValue;
                HashMap map2 = new HashMap();
                map2.put("data", str);
                uccCallback.onSuccess(uccParams.bindSite, map2);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str, RpcResponse rpcResponse) {
                onError(str, rpcResponse);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str, RpcResponse rpcResponse) {
                if (uccCallback != null) {
                    uccCallback.onFail(uccParams.bindSite, Utils.buidErrorCode(rpcResponse, 1700), Utils.buidErrorMessage(rpcResponse, "updateGrantAuthorization接口失败"));
                }
            }
        });
    }

    public void noActionBindWithChangeBind(Activity activity, UccParams uccParams, Map<String, String> map, UccCallback uccCallback) {
        String str = "0";
        if (map != null && !TextUtils.isEmpty(map.get(ParamsConstants.Key.PARAM_NEED_TOAST))) {
            str = map.get(ParamsConstants.Key.PARAM_NEED_TOAST);
        }
        DataRepository.noActionBind(uccParams, new BindRpcRequestCallback(activity, 3, 0, uccParams, str, new HashMap(), uccCallback));
    }

    public void noActionBind(final UccParams uccParams, final UccCallback uccCallback) {
        DataRepository.noActionBind(uccParams, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.14
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                String str = (String) rpcResponse.returnValue;
                HashMap map = new HashMap();
                map.put("data", str);
                uccCallback.onSuccess(uccParams.bindSite, map);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str, RpcResponse rpcResponse) {
                onError(str, rpcResponse);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str, RpcResponse rpcResponse) {
                T t;
                if (uccCallback != null) {
                    int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1800);
                    String strBuidErrorMessage = Utils.buidErrorMessage(rpcResponse, "noActionBind接口失败");
                    if (rpcResponse != null && "CHANGEBIND".equals(rpcResponse.actionType) && (t = rpcResponse.returnValue) != 0) {
                        HashMap map = new HashMap();
                        map.put("data", (String) t);
                        uccCallback.onSuccess(uccParams.bindSite, map);
                        return;
                    }
                    uccCallback.onFail(uccParams.bindSite, iBuidErrorCode, strBuidErrorMessage);
                }
            }
        });
    }

    public void noActionUnbind(final UccParams uccParams, final UccCallback uccCallback) {
        DataRepository.noActionUnbind(uccParams, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccBindPresenter.15
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                String str = (String) rpcResponse.returnValue;
                HashMap map = new HashMap();
                map.put("data", str);
                uccCallback.onSuccess(uccParams.bindSite, map);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str, RpcResponse rpcResponse) {
                onError(str, rpcResponse);
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str, RpcResponse rpcResponse) {
                uccCallback.onFail(uccParams.bindSite, Utils.buidErrorCode(rpcResponse, 1800), Utils.buidErrorMessage(rpcResponse, "noActionBind接口失败"));
            }
        });
    }

    private void refreshWhenLogin(String str, String str2, boolean z) {
        String string = JSON.parseObject(str2).getString("authorizationResponse");
        UccServiceProvider uccServiceProvider = UccServiceProviderFactory.getInstance().getUccServiceProvider(str);
        if (!TextUtils.isEmpty(string)) {
            uccServiceProvider.refreshWhenLogin(str, string, z);
        } else {
            uccServiceProvider.refreshWhenLogin(str, str2, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBindSuccess(UccParams uccParams, Map<String, String> map, String str, RpcResponse rpcResponse, UccCallback uccCallback) {
        JSONObject object;
        boolean z = map == null || !TextUtils.equals(map.get(ParamsConstants.Key.PARAM_NEED_LOCAL_SESSION), "0");
        boolean zIsCookieOnly = UccOauthLoginPresenter.isCookieOnly(map);
        if (!TextUtils.isEmpty(str) && z) {
            refreshWhenLogin(uccParams.bindSite, str, zIsCookieOnly);
        }
        if (uccCallback != null) {
            Map<String, String> mapBuildSessionInfo = buildSessionInfo(uccParams.bindSite, str);
            if (!TextUtils.isEmpty(str) && (object = JSON.parseObject(str)) != null) {
                String string = object.getString("authorizationResponse");
                if (TextUtils.isEmpty(string)) {
                    mapBuildSessionInfo.put(UccConstants.PARAM_LOGIN_DATA, str);
                } else {
                    mapBuildSessionInfo.put(UccConstants.PARAM_LOGIN_DATA, string);
                }
            }
            if (rpcResponse != null) {
                mapBuildSessionInfo.put("code", String.valueOf(rpcResponse.code));
                mapBuildSessionInfo.put("msg", rpcResponse.message);
                mapBuildSessionInfo.put(UccConstants.PARAM_ACTION_CODEG_ROUP, rpcResponse.codeGroup);
                mapBuildSessionInfo.put("actionType", rpcResponse.actionType);
            }
            sendLoginSuccessBroadcast(uccParams.bindSite, map);
            uccCallback.onSuccess(uccParams.bindSite, mapBuildSessionInfo);
        }
    }

    public static Map<String, String> buildSessionInfo(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return new HashMap();
        }
        String string = JSON.parseObject(str2).getString("authorizationResponse");
        UccServiceProvider uccServiceProvider = UccServiceProviderFactory.getInstance().getUccServiceProvider(str);
        if (!TextUtils.isEmpty(string)) {
            return uccServiceProvider.buildSessionInfo(str, string);
        }
        return uccServiceProvider.buildSessionInfo(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishActivity(Context context) {
        if (context != null) {
            if ((context instanceof UccWebViewActivity) || (context instanceof UccActivity)) {
                ((Activity) context).finish();
                CallbackManager.unregisterCallback(UccConstants.UCC_H5_CALLBACK_TYPE);
            }
        }
    }
}
