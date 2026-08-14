package com.ali.user.open.oauth.alipay3;

import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.service.MemberExecutorService;
import com.ali.user.open.core.service.UserTrackerService;
import com.ali.user.open.core.task.AbsAsyncTask;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.trace.TLogAdapter;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.oauth.AppCredential;
import com.ali.user.open.oauth.OauthCallback;
import com.ali.user.open.oauth.base.BaseOauthServiceProviderImpl;
import com.alipay.android.phone.inside.api.model.accountopenauth.AOAuthModel;
import com.alipay.android.phone.inside.api.model.accountopenauth.MCAccountStatusEnum;
import com.alipay.android.phone.inside.api.model.accountopenauth.McAccountStatusChangeModel;
import com.alipay.android.phone.inside.api.result.OperationResult;
import com.alipay.android.phone.inside.service.InsideOperationService;
import com.alipay.sdk.app.AuthTask;
import com.alipay.sdk.auth.OpenAuthTask;
import com.alipay.sdk.p048m.p087u.C3784l;
import com.alipay.sdk.p048m.p087u.C3786n;
import com.amap.api.services.core.AMapException;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.security.util.SignConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AlipayOauthServiceProviderImpl extends BaseOauthServiceProviderImpl {
    public static final String TAG = "Login.AlipayOauthServiceProviderImpl";
    private boolean mLoginAfterOauth = true;

    @Override // com.ali.user.open.oauth.OauthServiceProvider
    public boolean isLoginUrl(String str) {
        return false;
    }

    @Override // com.ali.user.open.oauth.OauthServiceProvider
    public void oauth(Activity activity, String str, AppCredential appCredential, Map<String, String> map, OauthCallback oauthCallback) {
        this.mLoginAfterOauth = true;
        ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_AlipayOauth", "Page_AlipayOauth_Invoke", new HashMap());
        if (map != null && "1".equals(map.get(ParamsConstants.Key.PARAM_INSIDE_ALIPAY))) {
            authInsideTask(activity, map, oauthCallback);
            return;
        }
        if (activity == null) {
            oauthCallback.onFail(str, 102, "param is null");
        } else if (appCredential == null || TextUtils.isEmpty(appCredential.appKey)) {
            oauthCallback.onFail(str, 101, "app credential is null");
        } else {
            authTask(activity, str, appCredential, map, oauthCallback);
        }
    }

    public void authInsideTask(Activity activity, Map<String, String> map, final OauthCallback oauthCallback) {
        AlipayRpcPresenter.getAlipayInsideSign(map, new GetSignCallback() { // from class: com.ali.user.open.oauth.alipay3.AlipayOauthServiceProviderImpl.1
            @Override // com.ali.user.open.core.callback.FailureCallback
            public void onFailure(int i, String str) {
                SDKLogger.m1852e(AlipayOauthServiceProviderImpl.TAG, "inside genAlipaySign error:" + i + ",msg=" + str);
                oauthCallback.onFail("alipay", i, str);
            }

            @Override // com.ali.user.open.oauth.alipay3.GetSignCallback
            public void onGetSignSuccessed(String str) {
                AlipayOauthServiceProviderImpl.this.new InsideAuthTask(str, oauthCallback).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            }
        });
    }

    public class InsideAuthTask extends AbsAsyncTask<Void, Void, Void> {
        private String mSign;
        private OauthCallback memberCallback;

        @Override // com.ali.user.open.core.task.AbsAsyncTask
        public void doFinally() {
        }

        public InsideAuthTask(String str, OauthCallback oauthCallback) {
            this.memberCallback = oauthCallback;
            this.mSign = str;
        }

        @Override // com.ali.user.open.core.task.AbsAsyncTask
        public Void asyncExecute(Void... voidArr) {
            AOAuthModel aOAuthModel = new AOAuthModel();
            aOAuthModel.setAuthUrl(this.mSign);
            try {
                final OperationResult operationResultStartAction = InsideOperationService.getInstance().startAction(KernelContext.getApplicationContext(), aOAuthModel);
                if (operationResultStartAction != null && operationResultStartAction.getResult() != null && operationResultStartAction.getCodeValue() != null) {
                    if ("account_open_auth_9000".equals(operationResultStartAction.getCodeValue()) && !TextUtils.isEmpty(operationResultStartAction.getResult())) {
                        JSONObject jSONObject = new JSONObject(operationResultStartAction.getResult());
                        final HashMap map = new HashMap();
                        map.put(SignConstants.MIDDLE_PARAM_AUTHCODE, jSONObject.optString("auth_code"));
                        ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.oauth.alipay3.AlipayOauthServiceProviderImpl.InsideAuthTask.1
                            @Override // java.lang.Runnable
                            public void run() {
                                InsideAuthTask.this.memberCallback.onSuccess("alipay", map);
                            }
                        });
                        return null;
                    }
                    if (operationResultStartAction.getCodeValue() != null) {
                        SDKLogger.m1852e(AlipayOauthServiceProviderImpl.TAG, "alipay inside auth: " + operationResultStartAction.getCodeValue());
                        ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.oauth.alipay3.AlipayOauthServiceProviderImpl.InsideAuthTask.2
                            @Override // java.lang.Runnable
                            public void run() {
                                InsideAuthTask.this.memberCallback.onFail("alipay", 202, operationResultStartAction.getCodeValue());
                            }
                        });
                        return null;
                    }
                }
            } catch (InsideOperationService.RunInMainThreadException e) {
                SDKLogger.m1852e(AlipayOauthServiceProviderImpl.TAG, "alipay inside auth exception");
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            failCallback();
            return null;
        }

        @Override // com.ali.user.open.core.task.AbsAsyncTask
        public void doWhenException(Throwable th) {
            th.printStackTrace();
            failCallback();
        }

        public void failCallback() {
            ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.oauth.alipay3.AlipayOauthServiceProviderImpl.InsideAuthTask.3
                @Override // java.lang.Runnable
                public void run() {
                    InsideAuthTask.this.memberCallback.onFail("alipay", 202, AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
                }
            });
        }
    }

    private void authTask(final Activity activity, final String str, AppCredential appCredential, Map<String, String> map, final OauthCallback oauthCallback) {
        try {
            Class.forName("com.alipay.sdk.auth.OpenAuthTask");
            HashMap map2 = new HashMap();
            if (map != null && !TextUtils.isEmpty(map.get(ParamsConstants.Key.PARAM_ALIPAY_URL))) {
                map2.put("url", map.get(ParamsConstants.Key.PARAM_ALIPAY_URL));
            } else if (map != null && "1".equals(map.get(ParamsConstants.Key.PARAM_ALIPAY_QUICK_LOGIN))) {
                map2.put("url", "https://render.alipay.com/p/yuyan/180020010001205638/fast-login.html?auth_type=PURE_OAUTH_SDK&third_party=TAO_BAO&app_id=" + appCredential.appKey + "&scope=login_getPayInfo&auth_token_type=once&state=init");
            } else {
                map2.put("url", "https://authweb.alipay.com/auth?auth_type=PURE_OAUTH_SDK&app_id=" + appCredential.appKey + "&scope=auth_user&auth_token_type=once&state=init");
            }
            TLogAdapter.m1857e(TAG, "in authTask,URL=" + ((String) map2.get("url")));
            new OpenAuthTask(activity).execute(activity.getPackageName() + "__alipaysdkauth__", OpenAuthTask.BizType.AccountAuth, map2, new OpenAuthTask.Callback() { // from class: com.ali.user.open.oauth.alipay3.AlipayOauthServiceProviderImpl.2
                public void onResult(int i, String str2, Bundle bundle) {
                    TLogAdapter.m1857e(AlipayOauthServiceProviderImpl.TAG, "in onResult");
                    HashMap map3 = new HashMap();
                    if (i == 9000) {
                        if (!TextUtils.isEmpty(bundle.getString("auth_code"))) {
                            map3.put(SignConstants.MIDDLE_PARAM_AUTHCODE, bundle.getString("auth_code"));
                            oauthCallback.onSuccess(str, map3);
                            return;
                        } else if (TextUtils.equals(bundle.getString("authStatus"), LoginConstant.FETCH_IV_FAIL_CANCEL) || TextUtils.equals(bundle.getString("authStatus"), "USER_BACK")) {
                            oauthCallback.onFail(str, 204, "");
                            return;
                        } else {
                            oauthCallback.onFail(str, 202, "");
                            return;
                        }
                    }
                    map3.put(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
                    map3.put("code", "202");
                    oauthCallback.onFail(str, 202, "");
                }
            }, true);
            TLogAdapter.m1857e(TAG, "after task.execute");
        } catch (Throwable th) {
            th.printStackTrace();
            SignRequest signRequest = new SignRequest();
            signRequest.app_id = appCredential.appKey;
            signRequest.pid = appCredential.pid;
            signRequest.sign_type = appCredential.signType;
            signRequest.target_id = appCredential.targetId;
            signRequest.scope = appCredential.scope;
            AlipayRpcPresenter.getAlipaySign(new GetSignCallback() { // from class: com.ali.user.open.oauth.alipay3.AlipayOauthServiceProviderImpl.3
                @Override // com.ali.user.open.oauth.alipay3.GetSignCallback
                public void onGetSignSuccessed(final String str2) {
                    ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postTask(new Runnable() { // from class: com.ali.user.open.oauth.alipay3.AlipayOauthServiceProviderImpl.3.1
                        /* JADX WARN: Removed duplicated region for block: B:23:0x00c4  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void run() {
                            String str3;
                            ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_AlipayOauth", "Page_AlipayOauth_signResult", new HashMap());
                            SDKLogger.m1851d(AlipayOauthServiceProviderImpl.TAG, "sign=" + str2);
                            Map<String, String> mapAuthV2 = new AuthTask(activity).authV2(str2, true);
                            if (mapAuthV2 != null) {
                                SDKLogger.m1851d(AlipayOauthServiceProviderImpl.TAG, "result=" + mapAuthV2.toString());
                                String str4 = mapAuthV2.get("result");
                                if (!TextUtils.isEmpty(str4)) {
                                    HashMap map3 = new HashMap();
                                    String[] strArrSplit = str4.split("&");
                                    if (strArrSplit == null) {
                                        str3 = "";
                                    } else {
                                        str3 = "";
                                        for (String str5 : strArrSplit) {
                                            String[] strArrSplit2 = str5.split("=");
                                            if (strArrSplit2 != null) {
                                                if (strArrSplit2.length == 2) {
                                                    if ("auth_code".equals(strArrSplit2[0])) {
                                                        str3 = strArrSplit2[1];
                                                        map3.put(SignConstants.MIDDLE_PARAM_AUTHCODE, str3);
                                                    } else if ("alipay_open_id".equals(strArrSplit2[0])) {
                                                        map3.put("openId", strArrSplit2[1]);
                                                    } else if ("user_id".equals(strArrSplit2[0])) {
                                                        map3.put("userId", strArrSplit2[1]);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    HashMap map4 = new HashMap();
                                    if (!TextUtils.isEmpty(str3)) {
                                        map4.put(UTConstant.Args.UT_PROPERTY_SUCCESS, "T");
                                        map4.put(SignConstants.MIDDLE_PARAM_AUTHCODE, map3.get(SignConstants.MIDDLE_PARAM_AUTHCODE));
                                        map4.put("openId", map3.get("openId"));
                                        map4.put("userId", map3.get("userId"));
                                        C30403 c30403 = C30403.this;
                                        oauthCallback.onSuccess(str, map3);
                                    } else {
                                        map4.put(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
                                        map4.put("code", "202");
                                        C30403 c304032 = C30403.this;
                                        oauthCallback.onFail(str, 202, "");
                                    }
                                    ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_AlipayOauth", "Page_AlipayOauth_Result", map4);
                                    return;
                                }
                                C30403 c304033 = C30403.this;
                                oauthCallback.onFail(str, 201, mapAuthV2.get(C3784l.f5617b));
                            }
                        }
                    });
                }

                @Override // com.ali.user.open.core.callback.FailureCallback
                public void onFailure(int i, String str2) {
                    HashMap map3 = new HashMap();
                    map3.put("code", i + "");
                    ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_AlipayOauth", "Page_AlipayOauth_signResult", map3);
                    oauthCallback.onFail(str, i, str2);
                }
            }, signRequest);
        }
    }

    @Override // com.ali.user.open.oauth.OauthServiceProvider
    public void logout(Context context, String str) {
        SDKLogger.m1852e(TAG, "logout alipay inside");
        new InsideUnAuthTask(context).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public class InsideUnAuthTask extends AbsAsyncTask<Void, Void, Void> {
        private Context mContext;

        @Override // com.ali.user.open.core.task.AbsAsyncTask
        public void doFinally() {
        }

        @Override // com.ali.user.open.core.task.AbsAsyncTask
        public void doWhenException(Throwable th) {
        }

        public InsideUnAuthTask(Context context) {
            this.mContext = context;
        }

        @Override // com.ali.user.open.core.task.AbsAsyncTask
        public Void asyncExecute(Void... voidArr) {
            try {
                McAccountStatusChangeModel mcAccountStatusChangeModel = new McAccountStatusChangeModel();
                mcAccountStatusChangeModel.setMcAccountStatus(MCAccountStatusEnum.MC_LOGOUT);
                OperationResult operationResultStartAction = InsideOperationService.getInstance().startAction(this.mContext, mcAccountStatusChangeModel);
                if (operationResultStartAction == null) {
                    return null;
                }
                SDKLogger.m1852e(AlipayOauthServiceProviderImpl.TAG, "code = " + operationResultStartAction.getCodeValue());
                return null;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
    }

    @Override // com.ali.user.open.oauth.base.BaseOauthServiceProviderImpl, com.ali.user.open.oauth.OauthServiceProvider
    public boolean isAppAuthSurpport(Context context) {
        try {
            Class.forName("com.alipay.sdk.auth.OpenAuthTask");
            if (context instanceof Activity) {
                return new OpenAuthTask((Activity) context).isAliPaySupportOpenAuth();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (context == null) {
            context = KernelContext.getApplicationContext();
        }
        try {
            context.getPackageManager().getPackageInfo(C3786n.f5621b, 0);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
