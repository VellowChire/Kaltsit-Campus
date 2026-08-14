package com.ali.user.mobile.register.model;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BaseRegistRequest implements Serializable {
    public String countryCode;
    public Map<String, String> ext;
    public String mobileNo;
    public String regFrom;
    public int registSite;
    public String sessionId;
}
