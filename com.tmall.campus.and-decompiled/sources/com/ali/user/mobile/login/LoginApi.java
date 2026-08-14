package com.ali.user.mobile.login;

import android.app.Activity;
import com.ali.user.mobile.base.BaseView;
import com.ali.user.mobile.callback.LoginTasksCallback;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.login.tasks.AutoLoginTask;
import com.ali.user.mobile.login.tasks.BaseLoginTask;
import com.ali.user.mobile.login.tasks.FaceLoginTask;
import com.ali.user.mobile.login.tasks.FingerTask;
import com.ali.user.mobile.login.tasks.MobileVerifyLoginTask;
import com.ali.user.mobile.login.tasks.NickSmsLoginTask;
import com.ali.user.mobile.login.tasks.NickSmsSendTask;
import com.ali.user.mobile.login.tasks.PwdLoginTask;
import com.ali.user.mobile.login.tasks.SNSLoginTask;
import com.ali.user.mobile.login.tasks.SimLoginTask;
import com.ali.user.mobile.login.tasks.SmsLoginTask;
import com.ali.user.mobile.login.tasks.SmsSendTask;
import com.ali.user.mobile.login.tasks.TokenLoginTask;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TrackingModel;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.taobao.android.sns4android.SNSPlatform;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class LoginApi {
    private static final String TAG = "LoginManager";
    private static LoginApi instance;
    public Map<String, Class<? extends BaseLoginTask>> mTaskMap;

    private LoginApi() {
        HashMap map = new HashMap();
        this.mTaskMap = map;
        map.put(LoginApiKey.fingerLogin.apiKey, FingerTask.class);
        this.mTaskMap.put(LoginApiKey.pwdLogin.apiKey, PwdLoginTask.class);
        this.mTaskMap.put(LoginApiKey.smsSend.apiKey, SmsSendTask.class);
        this.mTaskMap.put(LoginApiKey.nickSmsSend.apiKey, NickSmsSendTask.class);
        this.mTaskMap.put(LoginApiKey.smsLogin.apiKey, SmsLoginTask.class);
        this.mTaskMap.put(LoginApiKey.nickSmsLogin.apiKey, NickSmsLoginTask.class);
        this.mTaskMap.put(LoginApiKey.simLogin.apiKey, SimLoginTask.class);
        this.mTaskMap.put(LoginApiKey.mobileVerifyLogin.apiKey, MobileVerifyLoginTask.class);
        this.mTaskMap.put(LoginApiKey.faceLogin.apiKey, FaceLoginTask.class);
        this.mTaskMap.put(LoginApiKey.autoLogin.apiKey, AutoLoginTask.class);
    }

    public static LoginApi getInstance() {
        if (instance == null) {
            synchronized (LoginApi.class) {
                try {
                    if (instance == null) {
                        instance = new LoginApi();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public enum LoginApiKey {
        fingerLogin("fingerLogin"),
        pwdLogin(LoginType.LocalLoginType.PWD_LOGIN),
        smsSend("smsSend"),
        nickSmsSend("nickSmsSend"),
        smsLogin(LoginType.LocalLoginType.SMS_LOGIN),
        nickSmsLogin(LoginType.LocalLoginType.NICK_SMS_LOGIN),
        simLogin(LoginType.LocalLoginType.SIM_LOGIN),
        mobileVerifyLogin(LoginType.LocalLoginType.MOBILE_VERIFY_LOGIN),
        tokenLogin("tokenLogin"),
        faceLogin("faceLogin"),
        autoLogin("autoLogin");

        public String apiKey;

        LoginApiKey(String str) {
            this.apiKey = str;
        }
    }

    public void replaceLoginTask(LoginApiKey loginApiKey, Class<? extends BaseLoginTask> cls) {
        if (this.mTaskMap == null) {
            this.mTaskMap = new HashMap();
        }
        this.mTaskMap.put(loginApiKey.apiKey, cls);
    }

    public boolean login(LoginApiKey loginApiKey, LoginParam loginParam, TrackingModel trackingModel, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        Map<String, Class<? extends BaseLoginTask>> map = this.mTaskMap;
        if (map == null || !map.containsKey(loginApiKey.apiKey)) {
            TLogAdapter.m1848w(TAG, "login key:" + loginApiKey.apiKey + " no impl");
            return false;
        }
        try {
            this.mTaskMap.get(loginApiKey.apiKey).newInstance().login(loginParam, trackingModel, baseView, loginTasksCallback);
            return true;
        } catch (IllegalAccessException e) {
            TLogAdapter.m1844e(TAG, "login key:" + loginApiKey.apiKey + " error:" + e.getMessage());
            return false;
        } catch (InstantiationException e2) {
            TLogAdapter.m1844e(TAG, "login key:" + loginApiKey.apiKey + "error:" + e2.getMessage());
            return false;
        }
    }

    public static void fingerLogin(LoginParam loginParam, TrackingModel trackingModel, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        new FingerTask().login(loginParam, trackingModel, baseView, loginTasksCallback);
    }

    public static void pwdLogin(LoginParam loginParam, TrackingModel trackingModel, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        new PwdLoginTask().login(loginParam, trackingModel, baseView, loginTasksCallback);
    }

    public static void smsSend(LoginParam loginParam, TrackingModel trackingModel, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        new SmsSendTask().login(loginParam, trackingModel, baseView, loginTasksCallback);
    }

    public static void nickSmsSend(LoginParam loginParam, TrackingModel trackingModel, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        new NickSmsSendTask().login(loginParam, trackingModel, baseView, loginTasksCallback);
    }

    public static void smsLogin(LoginParam loginParam, TrackingModel trackingModel, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        new SmsLoginTask().login(loginParam, trackingModel, baseView, loginTasksCallback);
    }

    public static void nickSmsLogin(LoginParam loginParam, TrackingModel trackingModel, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        new NickSmsLoginTask().login(loginParam, trackingModel, baseView, loginTasksCallback);
    }

    public static void simLogin(LoginParam loginParam, TrackingModel trackingModel, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        new SimLoginTask().login(loginParam, trackingModel, baseView, loginTasksCallback);
    }

    public static void mobileVerifyLogin(LoginParam loginParam, TrackingModel trackingModel, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        new MobileVerifyLoginTask().login(loginParam, trackingModel, baseView, loginTasksCallback);
    }

    public static void tokenLogin(LoginParam loginParam, TrackingModel trackingModel, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        new TokenLoginTask().login(loginParam, trackingModel, baseView, loginTasksCallback);
    }

    public static void faceLogin(LoginParam loginParam, TrackingModel trackingModel, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        new FaceLoginTask().login(loginParam, trackingModel, baseView, loginTasksCallback);
    }

    public static void autoLogin(LoginParam loginParam, TrackingModel trackingModel, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        new AutoLoginTask().login(loginParam, trackingModel, baseView, loginTasksCallback);
    }

    public static void commonLogin(String str, LoginBaseParam loginBaseParam, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        TrackingModel trackingModel = new TrackingModel();
        trackingModel.pageName = loginBaseParam.utPageName;
        trackingModel.pageSpm = loginBaseParam.spm;
        trackingModel.traceId = loginBaseParam.sdkTraceId;
        if (LoginType.LocalLoginType.SCAN_FACE_LOGIN.equals(str)) {
            trackingModel.loginType = LoginType.ServerLoginType.FaceLogin.getType();
            new FaceLoginTask().login(loginBaseParam, trackingModel, baseView, loginTasksCallback);
            return;
        }
        if (LoginType.LocalLoginType.MOBILE_VERIFY_LOGIN.equals(str)) {
            trackingModel.loginType = str;
            new MobileVerifyLoginTask().login(loginBaseParam, trackingModel, baseView, loginTasksCallback);
            return;
        }
        if (LoginType.LocalLoginType.SIM_LOGIN.equals(str)) {
            trackingModel.loginType = str;
            new SimLoginTask().login(loginBaseParam, trackingModel, baseView, loginTasksCallback);
            return;
        }
        if (LoginType.LocalLoginType.NICK_SMS_LOGIN.equals(str)) {
            trackingModel.loginType = LoginType.ServerLoginType.SMSLogin.getType();
            new NickSmsLoginTask().login(loginBaseParam, trackingModel, baseView, loginTasksCallback);
            return;
        }
        if (LoginType.LocalLoginType.SMS_LOGIN.equals(str)) {
            trackingModel.loginType = LoginType.ServerLoginType.SMSLogin.getType();
            new SmsLoginTask().login(loginBaseParam, trackingModel, baseView, loginTasksCallback);
        } else if (LoginType.LocalLoginType.PWD_LOGIN.equals(str)) {
            trackingModel.loginType = LoginType.ServerLoginType.PasswordLogin.getType();
            new PwdLoginTask().login(loginBaseParam, trackingModel, baseView, loginTasksCallback);
        } else if (LoginType.LocalLoginType.BIO_LOGIN.equals(str)) {
            trackingModel.loginType = LoginType.ServerLoginType.BIOLOGIN.getType();
            new FingerTask().login(loginBaseParam, trackingModel, baseView, loginTasksCallback);
        }
    }

    public static void snsLogin(SNSPlatform sNSPlatform, LoginBaseParam loginBaseParam, Activity activity, JSONObject jSONObject, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        TrackingModel trackingModel = new TrackingModel();
        trackingModel.pageName = loginBaseParam.utPageName;
        trackingModel.pageSpm = loginBaseParam.spm;
        trackingModel.traceId = loginBaseParam.sdkTraceId;
        trackingModel.loginType = LoginType.convert(sNSPlatform.getPlatform());
        new SNSLoginTask(sNSPlatform, activity, jSONObject).login(loginBaseParam, trackingModel, null, loginTasksCallback);
    }

    public static void commonSend(String str, LoginBaseParam loginBaseParam, BaseView baseView, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        TrackingModel trackingModel = new TrackingModel();
        trackingModel.pageName = loginBaseParam.utPageName;
        trackingModel.pageSpm = loginBaseParam.spm;
        trackingModel.traceId = loginBaseParam.sdkTraceId;
        if (LoginType.LocalLoginType.NICK_SMS_LOGIN.equals(str)) {
            trackingModel.loginType = LoginType.ServerLoginType.SMSLogin.getType();
            new NickSmsSendTask().login(loginBaseParam, trackingModel, baseView, loginTasksCallback);
        } else if (LoginType.LocalLoginType.SMS_LOGIN.equals(str)) {
            trackingModel.loginType = LoginType.ServerLoginType.SMSLogin.getType();
            new SmsSendTask().login(loginBaseParam, trackingModel, baseView, loginTasksCallback);
        }
    }
}
