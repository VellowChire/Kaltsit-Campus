package com.baidu.oauth.sdkbqt.result;

import android.text.TextUtils;
import android.util.SparseArray;
import com.mobile.auth.gatewayauth.ResultCode;
import com.p1574uc.webview.base.cyclone.ZipError;

/* JADX INFO: loaded from: classes2.dex */
public class OauthResult {

    /* JADX INFO: renamed from: a */
    public int f22011a;
    public boolean allowLaunchAuthApp;
    public String appVersion;

    /* JADX INFO: renamed from: b */
    public String f22012b;
    public boolean isDegrade;
    public boolean isInstallBdApp;
    public boolean isPassNewVersion;
    public boolean isVisibleAuth;
    public String loginStateAfterAuth;
    public String loginStateBeforeAuth;
    public SparseArray<String> msgMap;
    public String passSdkVersion;
    public int resultSubCode;
    public String resultSubMsg;

    public OauthResult() {
        SparseArray<String> sparseArray = new SparseArray<>();
        this.msgMap = sparseArray;
        this.isVisibleAuth = true;
        this.isDegrade = false;
        this.isPassNewVersion = false;
        this.isInstallBdApp = false;
        this.appVersion = "";
        this.passSdkVersion = "";
        this.allowLaunchAuthApp = true;
        this.loginStateBeforeAuth = "";
        this.loginStateAfterAuth = "";
        this.f22011a = ZipError.MZ_ZIP_UNDEFINED_ERROR;
        sparseArray.put(0, ResultCode.MSG_SUCCESS);
        this.msgMap.put(ZipError.MZ_ZIP_UNDEFINED_ERROR, "其他错误");
        this.msgMap.put(-202, "参数错误");
        this.msgMap.put(ZipError.MZ_ZIP_FILE_TOO_LARGE, "网络异常");
        this.msgMap.put(ZipError.MZ_ZIP_UNSUPPORTED_METHOD, "服务返回异常");
        this.msgMap.put(-205, "用户取消");
        this.msgMap.put(ZipError.MZ_ZIP_FAILED_FINDING_CENTRAL_DIR, "当前设备未安装百度APP");
        this.msgMap.put(ZipError.MZ_ZIP_NOT_AN_ARCHIVE, "百度APP版本太低，请升级到最新版本");
        this.msgMap.put(ZipError.MZ_ZIP_INVALID_HEADER_OR_CORRUPTED, "用户拒绝打开APP");
    }

    public int getResultCode() {
        return this.f22011a;
    }

    public void setResultCode(int i) {
        this.f22011a = i;
    }

    public String getResultMsg() {
        SparseArray<String> sparseArray;
        int i;
        if (!TextUtils.isEmpty(this.f22012b)) {
            return this.f22012b;
        }
        if (this.msgMap.get(this.f22011a) != null) {
            sparseArray = this.msgMap;
            i = this.f22011a;
        } else {
            sparseArray = this.msgMap;
            i = ZipError.MZ_ZIP_UNDEFINED_ERROR;
        }
        return sparseArray.get(i);
    }

    public void setResultMsg(String str) {
        this.f22012b = str;
    }
}
