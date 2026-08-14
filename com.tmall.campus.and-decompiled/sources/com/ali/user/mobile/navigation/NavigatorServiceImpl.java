package com.ali.user.mobile.navigation;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.ali.user.mobile.app.LoginContext;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.UIBaseConstants;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.data.RegisterComponent;
import com.ali.user.mobile.eventbus.EventBus;
import com.ali.user.mobile.filter.LoginFilterCallback;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.action.LoginResActions;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.model.CommonCallback;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.RegType;
import com.ali.user.mobile.model.RegistParam;
import com.ali.user.mobile.model.TokenType;
import com.ali.user.mobile.model.UrlParam;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.p025ui.WebConstant;
import com.ali.user.mobile.register.model.BaseRegistRequest;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.LoginHistory;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.safe.AES;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.NavigatorService;
import com.ali.user.mobile.verify.VerifyApi;
import com.ali.user.mobile.webview.AliUserRegisterWebviewActivity;
import com.ali.user.mobile.webview.LoginPostHandler;
import com.ali.user.mobile.webview.TransparentWebViewActivity;
import com.ali.user.mobile.webview.WebViewActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.constants.LoginSceneConstants;
import com.taobao.login4android.log.LoginTLogAdapter;
import com.taobao.login4android.scan.QrScanActivity;
import com.taobao.login4android.scan.QrScanTransparentActivity;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NavigatorServiceImpl implements NavigatorService {
    private static final String TAG = "Login.NavigatorServiceImpl";

    @Override // com.ali.user.mobile.service.NavigatorService
    @SuppressLint({"StaticFieldLeak"})
    public void openLoginPage(final Context context, final String str, final Bundle bundle) {
        try {
            new CoordinatorWrapper().execute(new AsyncTask<Object, Void, LoginHistory>() { // from class: com.ali.user.mobile.navigation.NavigatorServiceImpl.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.AsyncTask
                public LoginHistory doInBackground(Object... objArr) {
                    try {
                        LoginTLogAdapter.m78552e(NavigatorServiceImpl.TAG, "login progress:get login history");
                        return SecurityGuardManagerWraper.getLoginHistory();
                    } catch (Throwable unused) {
                        return null;
                    }
                }

                @Override // android.os.AsyncTask
                public void onPostExecute(LoginHistory loginHistory) {
                    List<HistoryAccount> list;
                    LoginTLogAdapter.m78552e(NavigatorServiceImpl.TAG, "login progress:onPostExecute");
                    if (DataProviderFactory.getDataProvider().isTaobaoApp()) {
                        try {
                            try {
                                Class<?> cls = Class.forName("com.taobao.taobaocompat.lifecycle.AppForgroundObserver");
                                if (!cls.getField("isForeground").getBoolean(cls)) {
                                    Bundle bundle2 = bundle;
                                    boolean zIsProcessSupportLogin = bundle2 != null ? NavigatorServiceImpl.this.isProcessSupportLogin(context, bundle2.getString(ContentProviderManager.PLUGIN_PROCESS_NAME)) : false;
                                    if (DataProviderFactory.getDataProvider().isForbidLoginFromBackground() && !zIsProcessSupportLogin) {
                                        Intent intent = new Intent();
                                        intent.setAction("NOTIFY_LOGIN_FAILED");
                                        intent.setPackage(DataProviderFactory.getApplicationContext().getPackageName());
                                        DataProviderFactory.getApplicationContext().sendBroadcast(intent);
                                        return;
                                    }
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    } else if (DataProviderFactory.getDataProvider().isForbidLoginFromBackground() && DataProviderFactory.getDataProvider().isAppInBackground()) {
                        BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_LOGIN_FAILED, false, LoginResActions.LoginFailCode.FORBID_BACKGROUND_EXCEPTION, "", "");
                        return;
                    }
                    Bundle bundle3 = bundle;
                    if (bundle3 != null && (TextUtils.equals(bundle3.getString(LoginType.LocalLoginType.SMS_LOGIN), "true") || bundle.getBoolean(LoginConstant.LAUCNH_MOBILE_LOGIN_FRAGMENT_LABEL, false))) {
                        bundle.putString(UIBaseConstants.LoginPage.PAGE_LOGIN_TYPE, UIBaseConstants.LoginPage.PAGE_SMS_LOGIN);
                    }
                    Bundle bundle4 = bundle;
                    boolean z = bundle4 != null && bundle4.getBoolean(LoginConstant.LAUNCH_PASS_GUIDE_FRAGMENT, false);
                    Bundle bundle5 = bundle;
                    if (bundle5 != null && bundle5.getBoolean(LoginConstant.LAUCNH_USER_LOGIN_FRAGMENT_LABEL, false)) {
                        bundle.putString(UIBaseConstants.LoginPage.PAGE_LOGIN_TYPE, UIBaseConstants.LoginPage.PAGE_PWD_LOGIN);
                    }
                    boolean z2 = (!DataProviderFactory.getDataProvider().isTaobaoApp() || loginHistory == null || (list = loginHistory.accountHistory) == null || list.size() <= 0) ? z : true;
                    Bundle bundle6 = bundle;
                    String string = bundle6 != null ? bundle6.getString(LoginConstant.LOGINPARAM) : null;
                    LoginParam loginParam = TextUtils.isEmpty(string) ? null : (LoginParam) JSON.parseObject(string, LoginParam.class);
                    if (loginParam == null) {
                        loginParam = new LoginParam();
                    }
                    Bundle bundle7 = bundle;
                    loginParam.source = bundle7 != null ? bundle7.getString("source") : "";
                    Bundle bundle8 = bundle;
                    String string2 = bundle8 != null ? bundle8.getString("loginUIType") : "";
                    LoginContext.mFrom = loginParam.source;
                    LoginContext.loginUIType = string2;
                    if (!TextUtils.isEmpty(str)) {
                        HashMap map = new HashMap();
                        loginParam.ext = map;
                        map.put("apiReferer", str);
                    }
                    NavigatorManager.getInstance().navToLoginPage(context, bundle, JSON.toJSONString(loginParam), z2);
                }
            }, new Object[0]);
        } catch (Exception e) {
            try {
                Intent intent = new Intent();
                intent.setAction("NOTIFY_LOGIN_FAILED");
                intent.setPackage(DataProviderFactory.getApplicationContext().getPackageName());
                DataProviderFactory.getApplicationContext().sendBroadcast(intent);
            } catch (Exception unused) {
            }
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isProcessSupportLogin(Context context, String str) {
        String[] strArrSplit;
        try {
            String config = LoginSwitch.getConfig("process_whitelist", "com.taobao.taobao;com.taobao.taobao:wml");
            if (!TextUtils.isEmpty(config) && (strArrSplit = config.split(";")) != null && strArrSplit.length > 0) {
                for (String str2 : strArrSplit) {
                    if (TextUtils.equals(str2, str)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void openRegisterPage(final Context context, final RegistParam registParam) {
        int i = registParam.registSite;
        if (i == 6) {
            fetchRegisterUrl(context, registParam);
            return;
        }
        if (i == 3 && DataProviderFactory.getDataProvider().needEnterPriseRegister()) {
            AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(context, R.style.Theme.Holo.Light.Dialog));
            View viewInflate = LayoutInflater.from(context).inflate(C2956R.layout.aliuser_cbu_register_dialog, (ViewGroup) null);
            final AlertDialog alertDialogCreate = builder.setView(viewInflate).create();
            Window window = alertDialogCreate.getWindow();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -1;
            window.setAttributes(layoutParams);
            window.setGravity(80);
            alertDialogCreate.show();
            viewInflate.findViewById(C2956R.id.aliuser_register_enterprise).setOnClickListener(new View.OnClickListener() { // from class: com.ali.user.mobile.navigation.NavigatorServiceImpl.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    RegistParam registParam2 = registParam;
                    registParam2.regFrom = "CBU_ENTERPRISE";
                    NavigatorServiceImpl.this.fetchRegisterUrl(context, registParam2);
                    alertDialogCreate.dismiss();
                }
            });
            viewInflate.findViewById(C2956R.id.aliuser_register_person).setOnClickListener(new View.OnClickListener() { // from class: com.ali.user.mobile.navigation.NavigatorServiceImpl.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NavigatorManager.getInstance().navToRegisterPage(context, registParam);
                    alertDialogCreate.dismiss();
                }
            });
            viewInflate.findViewById(C2956R.id.aliuser_register_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.ali.user.mobile.navigation.NavigatorServiceImpl.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    alertDialogCreate.dismiss();
                }
            });
            return;
        }
        if (RegType.H5_REG.equals(DataProviderFactory.getDataProvider().getRegType())) {
            fetchRegisterUrl(context, registParam);
        } else {
            NavigatorManager.getInstance().navToRegisterPage(context, registParam);
        }
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void fetchRegisterUrl(final Context context, final RegistParam registParam) {
        BaseRegistRequest baseRegistRequest = new BaseRegistRequest();
        baseRegistRequest.regFrom = registParam.regFrom;
        baseRegistRequest.registSite = registParam.registSite;
        RegisterComponent.getInstance().getRegisterH5Url(baseRegistRequest, new RpcRequestCallback() { // from class: com.ali.user.mobile.navigation.NavigatorServiceImpl.5
            @Override // com.ali.user.mobile.callback.RpcRequestCallback
            public void onError(RpcResponse rpcResponse) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.mobile.callback.RpcRequestCallback
            public void onSuccess(RpcResponse rpcResponse) {
                T t;
                if (rpcResponse == null || (t = rpcResponse.returnValue) == 0) {
                    return;
                }
                String str = (String) t;
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    Context applicationContext = context;
                    if (applicationContext == null) {
                        applicationContext = DataProviderFactory.getApplicationContext();
                    }
                    Intent intent = new Intent(applicationContext, (Class<?>) AliUserRegisterWebviewActivity.class);
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    intent.putExtra("site", registParam.registSite);
                    intent.putExtra(WebConstant.WEBURL, str);
                    applicationContext.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                } catch (Throwable th) {
                    throw th;
                }
            }
        });
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void openWebViewPage(Context context, UrlParam urlParam) {
        Intent intent = new Intent(context, (Class<?>) WebViewActivity.class);
        if (urlParam != null && urlParam.isTransparent) {
            intent = new Intent(context, (Class<?>) TransparentWebViewActivity.class);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        addData(urlParam, intent);
        context.startActivity(intent);
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void navToWebViewPage(String str, UrlParam urlParam) {
        if (DataProviderFactory.getApplicationContext() != null) {
            Intent intent = new Intent(DataProviderFactory.getApplicationContext(), (Class<?>) WebViewActivity.class);
            if (urlParam != null && urlParam.isTransparent) {
                intent = new Intent(DataProviderFactory.getApplicationContext(), (Class<?>) TransparentWebViewActivity.class);
            }
            addData(urlParam, intent);
            intent.putExtra("eventName", str);
            intent.addFlags(268435456);
            DataProviderFactory.getApplicationContext().startActivity(intent);
            return;
        }
        EventBus.getDefault().sendEvent(str);
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void openRegWebViewPage(Context context, String str, String str2, LoginParam loginParam) {
        NavigatorManager.getInstance().navToRegWebViewPage(context, str, str2, "", loginParam);
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void openRegWebViewPage(String str, String str2, String str3, LoginParam loginParam) {
        if (DataProviderFactory.getApplicationContext() != null) {
            Intent callingIntent = AliUserRegisterWebviewActivity.getCallingIntent(DataProviderFactory.getApplicationContext(), str, str3, loginParam);
            callingIntent.putExtra("eventName", str2);
            callingIntent.addFlags(268435456);
            DataProviderFactory.getApplicationContext().startActivity(callingIntent);
            return;
        }
        EventBus.getDefault().sendEvent(str2);
    }

    public static void addData(UrlParam urlParam, Intent intent) {
        intent.putExtra(WebConstant.WEBURL, urlParam.url);
        intent.putExtra("requestCode", urlParam.requestCode);
        if (LoginSceneConstants.SCENE_CHANGEPASSWORD.equals(urlParam.scene) || LoginSceneConstants.SCENE_FOUNDPASSWORD.equals(urlParam.scene)) {
            intent.putExtra(WebConstant.WEB_LOGIN_TOKEN_TYPE, TokenType.FIND_PWD);
        } else {
            intent.putExtra(WebConstant.WEB_LOGIN_TOKEN_TYPE, urlParam.tokenType);
        }
        if (!TextUtils.isEmpty(urlParam.ivScene)) {
            intent.putExtra(WebConstant.WEB_IV_SCENE, urlParam.ivScene);
        }
        if (!TextUtils.isEmpty(urlParam.scene)) {
            intent.putExtra("scene", urlParam.scene);
        }
        if (!TextUtils.isEmpty(urlParam.token)) {
            intent.putExtra("token", urlParam.token);
        }
        if (!TextUtils.isEmpty(urlParam.userid)) {
            intent.putExtra(WebConstant.WEB_IV_USERID, urlParam.userid);
        }
        LoginBaseParam loginBaseParam = urlParam.loginParam;
        if (loginBaseParam != null) {
            intent.putExtra("loginParam", loginBaseParam);
            intent.putExtra(WebConstant.WEB_NATIVE_LOGIN_TYPE, urlParam.loginParam.nativeLoginType);
            intent.putExtra(WebConstant.WEB_SNS_TRUST_LOGIN_TOKEN, urlParam.loginParam.snsTrustLoginToken);
            intent.putExtra(WebConstant.WEB_LOGIN_TOKEN_TYPE, urlParam.loginParam.tokenType);
            intent.putExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, JSON.toJSONString(urlParam.loginParam));
            intent.putExtra(WebConstant.WEB_CANCEL_BROADCAST, urlParam.loginParam.sendLoginFailWhenWebviewCancel);
            if (LoginSceneConstants.SCENE_CHANGEPASSWORD.equals(urlParam.scene) || LoginSceneConstants.SCENE_FOUNDPASSWORD.equals(urlParam.scene)) {
                intent.putExtra(WebConstant.WEB_LOGIN_TOKEN_TYPE, TokenType.FIND_PWD);
            } else {
                intent.putExtra(WebConstant.WEB_LOGIN_TOKEN_TYPE, urlParam.loginParam.tokenType);
            }
            intent.putExtra("site", urlParam.loginParam.site);
        }
        if (urlParam.ext != null) {
            intent.putExtra("ext", new JSONObject(urlParam.ext).toJSONString());
        }
        if (!TextUtils.isEmpty(urlParam.loginId)) {
            intent.putExtra(WebConstant.WEB_LOGIN_ID, urlParam.loginId);
        } else {
            LoginBaseParam loginBaseParam2 = urlParam.loginParam;
            if (loginBaseParam2 != null && !TextUtils.isEmpty(loginBaseParam2.loginId)) {
                intent.putExtra(WebConstant.WEB_LOGIN_ID, urlParam.loginParam.loginId);
            }
        }
        if (urlParam.needTitle) {
            intent.putExtra(WebConstant.WEB_ALLOW_TITLE, true);
        }
        intent.putExtra(WebConstant.WEB_CLOSE_IF_LOAD_FAILED, urlParam.closeIfLoadFailed);
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void startWebViewForResult(Activity activity, UrlParam urlParam) {
        Intent intent = new Intent(activity, (Class<?>) WebViewActivity.class);
        addData(urlParam, intent);
        activity.startActivityForResult(intent, urlParam.requestCode);
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void navToTargetLogin(Context context, String str, Bundle bundle) {
        NavigatorManager.getInstance().navToLoginPage(context, str, bundle);
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void navToLoginPage(Context context, String str, boolean z) {
        NavigatorManager.getInstance().navToLoginPage(context, null, str, z);
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void navToLoginPostPage(Context context, String str, LoginFilterCallback loginFilterCallback) {
        LoginPostHandler.openPostPage(context, str, loginFilterCallback);
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void navToShowLoginCouponPage(Context context, @NonNull Bundle bundle, LoginFilterCallback loginFilterCallback) {
        try {
            LoginPostHandler.sCallback = loginFilterCallback;
            Intent intent = new Intent();
            intent.setPackage(context.getPackageName());
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setAction("android.aliuser.login.ShowLoginCoupon");
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.putExtras(bundle);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            LoginPostHandler.sCallback = null;
        }
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void fingerSet(Context context, CommonCallback commonCallback) {
        NavigatorManager.getInstance().navToFingerSet(context, commonCallback);
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void fingerLogin(final Context context, final CommonCallback commonCallback) {
        try {
            UserTrackAdapter.sendUT("fingerLogin");
            new AES().checkValid(new CommonCallback() { // from class: com.ali.user.mobile.navigation.NavigatorServiceImpl.6
                @Override // com.ali.user.mobile.model.CommonCallback
                public void onSuccess() {
                    UserTrackAdapter.sendUT("fingerLogin_checkSuccess");
                    NavigatorManager.getInstance().navToFingerLogin(context, commonCallback);
                }

                @Override // com.ali.user.mobile.model.CommonCallback
                public void onFail(int i, String str) {
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "fingerLogin_checkFail", String.valueOf(i), null);
                    commonCallback.onFail(1602, "指纹登录失败，请换个方式登录");
                    VerifyApi.invalidAll();
                }
            });
        } catch (Throwable th) {
            try {
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "fingerLogin_checkFail", th.getMessage(), null);
            } catch (Throwable unused) {
            }
            th.printStackTrace();
            commonCallback.onFail(1602, "指纹登录失败，请换个方式登录");
        }
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void fingerIV(final Context context, final CommonCallback commonCallback) {
        if (commonCallback == null) {
            return;
        }
        try {
            UserTrackAdapter.sendUT("fingerIV");
            new AES().checkValid(new CommonCallback() { // from class: com.ali.user.mobile.navigation.NavigatorServiceImpl.7
                @Override // com.ali.user.mobile.model.CommonCallback
                public void onSuccess() {
                    UserTrackAdapter.sendUT("fingerIV_checkSuccess");
                    NavigatorManager.getInstance().navToFinger(context, 3, commonCallback);
                }

                @Override // com.ali.user.mobile.model.CommonCallback
                public void onFail(int i, String str) {
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "fingerIV_checkFail", String.valueOf(i), null);
                    commonCallback.onFail(1602, "指纹核身失败");
                    VerifyApi.invalidAll();
                }
            });
        } catch (Throwable unused) {
            commonCallback.onFail(1602, "指纹核身失败");
        }
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void openScanActivity(Context context, String str) {
        openScanActivity(context, str, false);
    }

    @Override // com.ali.user.mobile.service.NavigatorService
    public void openScanActivity(Context context, String str, boolean z) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent intent = new Intent(context, (Class<?>) QrScanActivity.class);
            if (z) {
                intent = new Intent(context, (Class<?>) QrScanTransparentActivity.class);
            }
            intent.addFlags(268435456);
            intent.putExtra(LoginConstant.SCAN_KEY, str);
            context.startActivity(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
