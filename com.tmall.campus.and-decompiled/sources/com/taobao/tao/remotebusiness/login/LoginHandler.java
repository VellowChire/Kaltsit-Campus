package com.taobao.tao.remotebusiness.login;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.tao.remotebusiness.IRequestManager;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import com.taobao.tao.remotebusiness.RequestService;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.ssrcore.requestpool.SsrRequestPoolManager;

/* JADX INFO: loaded from: classes6.dex */
public class LoginHandler extends Handler implements onLoginListener {
    public static HandlerThread handlerThread;
    public static Map<String, LoginHandler> mtopLoginHandlerMap = new ConcurrentHashMap();

    @NonNull
    public Mtop mtopInstance;

    @Nullable
    public String userInfo;

    public LoginHandler(@NonNull Mtop mtop, @Nullable String str, Looper looper) {
        super(looper);
        this.mtopInstance = mtop;
        this.userInfo = str;
    }

    public static LoginHandler instance(@NonNull Mtop mtop, @Nullable String str) {
        Mtop mtopInstance = mtop == null ? Mtop.instance(null) : mtop;
        if (StringUtils.isBlank(str)) {
            str = "DEFAULT";
        }
        String key = getKey(mtop, str);
        LoginHandler loginHandler = mtopLoginHandlerMap.get(key);
        if (loginHandler == null) {
            synchronized (LoginHandler.class) {
                try {
                    loginHandler = mtopLoginHandlerMap.get(key);
                    if (loginHandler == null) {
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("mtopsdk.LoginHandler");
                            handlerThread = handlerThread2;
                            handlerThread2.start();
                        }
                        loginHandler = new LoginHandler(mtopInstance, str, handlerThread.getLooper());
                        mtopLoginHandlerMap.put(key, loginHandler);
                    }
                } finally {
                }
            }
        }
        return loginHandler;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        String key = getKey(this.mtopInstance, this.userInfo);
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.ErrorEnable;
        if (TBSdkLog.isLogEnable(logEnable)) {
            TBSdkLog.m86610e("mtopsdk.LoginHandler", key + " [handleMessage]The MtopBusiness LoginHandler receive message .");
        }
        switch (message.what) {
            case SsrRequestPoolManager.LOGIN_SUCCESS /* 911101 */:
                if (TBSdkLog.isLogEnable(logEnable)) {
                    TBSdkLog.m86610e("mtopsdk.LoginHandler", key + " [handleMessage]onReceive: NOTIFY_LOGIN_SUCCESS.");
                }
                updateXStateSessionInfo(key);
                RequestPoolManager.getPool("SESSION").retryAllRequest(this.mtopInstance, this.userInfo);
                removeMessages(SsrRequestPoolManager.LOGIN_TIMEOUT);
                break;
            case SsrRequestPoolManager.LOGIN_FAILED /* 911102 */:
                if (TBSdkLog.isLogEnable(logEnable)) {
                    TBSdkLog.m86610e("mtopsdk.LoginHandler", key + "[handleMessage]onReceive: NOTIFY_LOGIN_FAILED.");
                }
                RequestPoolManager.getPool("SESSION").failAllRequest(this.mtopInstance, this.userInfo, ErrorConstant.ERRCODE_ANDROID_SYS_LOGIN_FAIL, "登录失败");
                removeMessages(SsrRequestPoolManager.LOGIN_TIMEOUT);
                break;
            case SsrRequestPoolManager.LOGIN_CANCEL /* 911103 */:
                if (TBSdkLog.isLogEnable(logEnable)) {
                    TBSdkLog.m86610e("mtopsdk.LoginHandler", key + "[handleMessage]onReceive: NOTIFY_LOGIN_CANCEL.");
                }
                RequestPoolManager.getPool("SESSION").failAllRequest(this.mtopInstance, this.userInfo, ErrorConstant.ERRCODE_ANDROID_SYS_LOGIN_CANCEL, "登录被取消");
                removeMessages(SsrRequestPoolManager.LOGIN_TIMEOUT);
                break;
            case SsrRequestPoolManager.LOGIN_TIMEOUT /* 911104 */:
                if (TBSdkLog.isLogEnable(logEnable)) {
                    TBSdkLog.m86610e("mtopsdk.LoginHandler", key + "[handleMessage]onReceive: NOTIFY_LOGIN_TIMEOUT.");
                }
                if (RemoteLogin.isSessionValid(this.mtopInstance, this.userInfo)) {
                    if (TBSdkLog.isLogEnable(logEnable)) {
                        TBSdkLog.m86610e("mtopsdk.LoginHandler", "Session valid, Broadcast may missed!");
                    }
                    updateXStateSessionInfo(key);
                    RequestPoolManager.getPool("SESSION").retryAllRequest(this.mtopInstance, this.userInfo);
                }
                break;
        }
        IRequestManager requestManager = RequestService.getRequestManager();
        if (requestManager != null) {
            requestManager.doLoginStatus(message.what, this.mtopInstance);
        }
    }

    public final void updateXStateSessionInfo(String str) {
        LoginContext loginContext = RemoteLogin.getLoginContext(this.mtopInstance, this.userInfo);
        if (loginContext == null) {
            TBSdkLog.m86610e("mtopsdk.LoginHandler", str + " [updateXStateSessionInfo] LoginContext is null.");
            return;
        }
        try {
            if (!StringUtils.isNotBlank(loginContext.sid) || loginContext.sid.equals(this.mtopInstance.getMultiAccountSid(this.userInfo))) {
                return;
            }
            this.mtopInstance.registerMultiAccountSession(this.userInfo, loginContext.sid, loginContext.userId);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m86610e("mtopsdk.LoginHandler", str + " [updateXStateSessionInfo] invoked.");
            }
        } catch (Exception e) {
            TBSdkLog.m86613e("mtopsdk.LoginHandler", str + " [updateXStateSessionInfo] error.", e);
        }
    }

    public static String getKey(@NonNull Mtop mtop, @Nullable String str) {
        if (StringUtils.isBlank(str)) {
            str = "DEFAULT";
        }
        return StringUtils.concatStr(mtop.getInstanceId(), str);
    }

    @Override // com.taobao.tao.remotebusiness.login.onLoginListener
    public void onLoginSuccess() {
        sendEmptyMessage(SsrRequestPoolManager.LOGIN_SUCCESS);
    }

    @Override // com.taobao.tao.remotebusiness.login.onLoginListener
    public void onLoginFail() {
        sendEmptyMessage(SsrRequestPoolManager.LOGIN_FAILED);
    }

    @Override // com.taobao.tao.remotebusiness.login.onLoginListener
    public void onLoginCancel() {
        sendEmptyMessage(SsrRequestPoolManager.LOGIN_CANCEL);
    }
}
