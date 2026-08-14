package com.ali.user.mobile.login.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AppLaunchInfo implements Serializable {
    public boolean biometricOpen;
    public String crowdType;
    public List<String> deviceMaskMobiles;
    public int expireTime;
    public boolean fromOversea = true;
    public String leadPicUrl;
    public LoginValidator loginValidators;
    public boolean mobileAvailable;
    public boolean pad;
    public String[] snsAppOrderResult;
    public List<String> sortedRecommendLoginTypes;
    public ABTestValue testValue;
    public boolean userNotFound;

    public boolean isAutoLoginTrusted() {
        List<String> list = this.sortedRecommendLoginTypes;
        return list != null && list.contains("autoLogin");
    }
}
