package com.ali.user.mobile.rpc.login.model;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class LoginRequestBase extends MemberRequestBase {
    public String biometricId;
    public String biometricState;
    public String deviceTokenKey;
    public String deviceTokenSign;
    public String hid;
    public String maskMobile;
    public String sid;
    public String snsToken;
    public String supportBiometricType;

    /* JADX INFO: renamed from: t */
    public long f4300t;
    public boolean useDeviceToken = true;
    public String deviceName = Build.BRAND + "(" + Build.MODEL + ")";
    public boolean useAcitonType = true;
}
