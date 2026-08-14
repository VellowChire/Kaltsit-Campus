package com.ali.user.mobile.rpc.login.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ApplyTokenRequest implements Serializable {
    public String appName;
    public String appVersion;
    public String deviceTokenKey;
    public String deviceTokenSign;
    public String sdkVersion;
    public String sid;
    public int site;

    /* JADX INFO: renamed from: t */
    public long f4299t;
    public boolean useDeviceToken = true;
}
