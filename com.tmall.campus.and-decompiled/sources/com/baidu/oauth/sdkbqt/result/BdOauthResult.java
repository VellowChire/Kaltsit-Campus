package com.baidu.oauth.sdkbqt.result;

/* JADX INFO: loaded from: classes2.dex */
public class BdOauthResult extends OauthResult {

    /* JADX INFO: renamed from: a */
    public String f22009a;

    /* JADX INFO: renamed from: b */
    public String f22010b;

    public String getCode() {
        return this.f22009a;
    }

    public void setCode(String str) {
        this.f22009a = str;
    }

    public void setState(String str) {
        this.f22010b = str;
    }

    public String toString() {
        return "BdOauthResult: , code=" + this.f22009a + ", state = " + this.f22010b + ", isDegrade = " + this.isDegrade + ", isVisibleAuth = " + this.isVisibleAuth + ", isInstallBdApp = " + this.isInstallBdApp + ", isPassNewVersion = " + this.isPassNewVersion + ", retCode = " + getResultCode() + ", retMsg = " + getResultMsg() + ", retSubCode = " + this.resultSubCode + ", retSubMsg = " + this.resultSubMsg + ", appVersion = " + this.appVersion + ", passSdkVersion = " + this.passSdkVersion + ", allowLaunchAuthApp = " + this.allowLaunchAuthApp + ", loginStateBeforeAuth = " + this.loginStateBeforeAuth + ", loginStateAfterAuth = " + this.loginStateAfterAuth;
    }
}
