package com.taobao.login4android.qrcode.task;

import android.text.TextUtils;
import com.ali.user.mobile.base.helper.LoginDataHelper;
import com.ali.user.mobile.rpc.login.model.DefaultLoginResponseData;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.taobao.login4android.UIHavanaComponent;
import com.taobao.login4android.qrcode.callback.ICallback;
import com.taobao.login4android.qrcode.result.LoginResult;
import com.taobao.login4android.qrcode.result.Result;
import com.taobao.login4android.qrcode.util.ThreadPool;

/* JADX INFO: loaded from: classes6.dex */
public class QrLoginTask2 implements Runnable {
    private ICallback<LoginResult> mCallback;
    private long mQrCheckInterval;
    volatile boolean mStop;
    private String mToken;

    public QrLoginTask2(String str, long j, ICallback<LoginResult> iCallback) {
        this.mToken = str;
        this.mQrCheckInterval = j;
        this.mCallback = iCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        DefaultLoginResponseData defaultLoginResponseDataQrLogin;
        T t;
        ICallback<LoginResult> iCallback = this.mCallback;
        if (this.mStop || TextUtils.isEmpty(this.mToken)) {
            release();
            if (iCallback != null) {
                new LoginResult().setResultCode(Result.ERROR_PARAM_INVALID);
                return;
            }
            return;
        }
        LoginResult loginResult = new LoginResult();
        try {
            defaultLoginResponseDataQrLogin = UIHavanaComponent.qrLogin(this.mToken);
        } catch (Throwable th) {
            th.printStackTrace();
            defaultLoginResponseDataQrLogin = null;
        }
        boolean z = false;
        if (defaultLoginResponseDataQrLogin != null) {
            int i = defaultLoginResponseDataQrLogin.code;
            if (i == 14030) {
                z = true;
            } else if (i == 14031) {
                loginResult.setResultCode(Result.SCANED);
                z = true;
            } else if (i == 3000 && (t = defaultLoginResponseDataQrLogin.returnValue) != 0) {
                LoginDataHelper.processLoginReturnData(true, (LoginReturnData) t);
                loginResult.setResultCode(3000);
            } else {
                loginResult.setResultCode(i);
                loginResult.setActionType(defaultLoginResponseDataQrLogin.actionType);
                T t2 = defaultLoginResponseDataQrLogin.returnValue;
                if (t2 != 0) {
                    loginResult.setUrl(((LoginReturnData) t2).h5Url);
                    loginResult.setLoginData((LoginReturnData) defaultLoginResponseDataQrLogin.returnValue);
                } else {
                    loginResult.setUrl(null);
                    loginResult.setLoginData(null);
                }
            }
        }
        if ((!z || !this.mStop) && z) {
            if (iCallback != null && 14031 == loginResult.getResultCode()) {
                iCallback.onScaned(loginResult);
            }
            execute();
            return;
        }
        release();
        if (iCallback != null) {
            if (3000 == loginResult.getResultCode()) {
                iCallback.onSuccess(loginResult);
            } else {
                iCallback.onFailure(loginResult);
            }
        }
    }

    public void release() {
        this.mStop = true;
    }

    public void execute() {
        ThreadPool.getInstance().remove(this);
        ThreadPool.getInstance().postDelayed(this, this.mQrCheckInterval);
    }

    public void stop() {
        this.mStop = true;
        this.mToken = null;
        release();
        ThreadPool.getInstance().remove(this);
    }
}
