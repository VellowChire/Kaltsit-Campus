package com.ali.user.open.mtop.rpc;

import android.text.TextUtils;
import com.ali.user.open.callback.LoginCallback;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.service.UserTrackerService;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.util.ReflectionUtils;
import com.ali.user.open.service.SessionService;
import com.ali.user.open.session.Session;
import com.ali.user.open.tbauth.TbAuthServiceImpl;
import com.ali.user.open.ucc.util.MtopRemoteLogin;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.login.IRemoteLogin;
import com.taobao.tao.remotebusiness.login.LoginContext;
import com.taobao.tao.remotebusiness.login.onLoginListener;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class UccTaobaoMtopImpl implements IRemoteLogin {
    public static String TAG = "ucc.taobaoMtopImpl";

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public boolean isLogining() {
        return false;
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public void login(final onLoginListener onloginlistener, boolean z) {
        sendUT("LOGIN_ENTER");
        if (!z && !autoLoginOnlySwitch()) {
            if (onloginlistener != null) {
                sendUT("LOGIN_FAIL_NOT_SHOWUI");
                onloginlistener.onLoginFail();
                return;
            } else {
                sendUT("LOGIN_FAIL_NULL_LISTENER");
                return;
            }
        }
        LoginCallback loginCallback = new LoginCallback() { // from class: com.ali.user.open.mtop.rpc.UccTaobaoMtopImpl.1
            @Override // com.ali.user.open.callback.LoginCallback
            public void onSuccess(Session session) {
                if (onloginlistener != null) {
                    UccTaobaoMtopImpl.this.sendUT("LOGIN_SUCCESS");
                    SDKLogger.m1852e(UccTaobaoMtopImpl.TAG, "UCC_LOGIN_SUCCESS");
                    onloginlistener.onLoginSuccess();
                }
            }

            @Override // com.ali.user.open.core.callback.FailureCallback
            public void onFailure(int i, String str) {
                SDKLogger.m1852e(UccTaobaoMtopImpl.TAG, "UCC_LOGIN_FAIL code=" + i);
                if (onloginlistener == null) {
                    UccTaobaoMtopImpl.this.sendUT("LOGIN_FAIL_NULL_LISTENER");
                } else if (i == 10003) {
                    UccTaobaoMtopImpl.this.sendUT("LOGIN_CANCEL");
                    onloginlistener.onLoginCancel();
                } else {
                    UccTaobaoMtopImpl.this.sendUT("LOGIN_FAIL");
                    onloginlistener.onLoginFail();
                }
            }
        };
        try {
            MtopRemoteLogin.class.getMethod("login", String.class, Boolean.TYPE, LoginCallback.class).invoke(null, "taobao", Boolean.valueOf(z), loginCallback);
        } catch (Throwable th) {
            th.printStackTrace();
            sendUT("LOGIN_FAIL_EXCEPTION");
            try {
                ReflectionUtils.invoke("com.ali.user.open.tbauth.TbAuthServiceImpl", "auth", new String[]{"com.ali.user.open.callback.LoginCallback"}, TbAuthServiceImpl.class.newInstance(), new Object[]{loginCallback});
            } catch (Throwable th2) {
                th2.printStackTrace();
                sendUT("LOGIN_FAIL_THROWABLE");
            }
        }
    }

    private boolean autoLoginOnlySwitch() {
        try {
            return Boolean.parseBoolean(OrangeConfig.getInstance().getConfig("login4android", "autoLoginOnlySwitch", "true"));
        } catch (Throwable unused) {
            return true;
        }
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public boolean isSessionValid() {
        return isSessionValid(getSite());
    }

    public String getSite() {
        return "taobao";
    }

    public boolean isSessionValid(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        SDKLogger.m1851d(TAG, "func isSessionValid");
        SessionService sessionService = (SessionService) AliMemberSDK.getService(SessionService.class);
        if (sessionService == null) {
            SDKLogger.m1851d(TAG, "isSessionValid()  service is null");
            return false;
        }
        Session session = sessionService.getSession(getSite());
        if (session == null || TextUtils.isEmpty(session.sid)) {
            SDKLogger.m1851d(TAG, "isSessionValid()  session is null");
            return false;
        }
        if (session.loginTime == 0 || session.expireIn == 0) {
            SDKLogger.m1851d(TAG, "isSessionValid()  loginTime is 0 or expireIn is 0");
            return false;
        }
        String str2 = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("isSessionValid()  ");
        sb.append(System.currentTimeMillis() / 1000 < session.expireIn);
        SDKLogger.m1851d(str2, sb.toString());
        return System.currentTimeMillis() / 1000 < session.expireIn;
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public LoginContext getLoginContext() {
        LoginContext loginContext = new LoginContext();
        try {
            Session session = ((SessionService) AliMemberSDK.getService(SessionService.class)).getSession(getSite());
            if (session != null) {
                loginContext.nickname = session.nick;
                loginContext.userId = session.hid;
                loginContext.sid = session.sid;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return loginContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendUT(String str) {
        try {
            ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("Page_UccTaobaoMtopImpl", str, null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
