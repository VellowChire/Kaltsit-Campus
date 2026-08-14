package com.p1580ut.mini.core.sign;

import android.content.Context;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
class SecuritySDK {
    private static final String TAG = "SecuritySDK";
    private String mAppkey;
    private String mAuthcode;
    private Object s_securityGuardManagerObj = null;
    private Object s_secureSignatureCompObj = null;
    private Class s_securityGuardParamContextClz = null;
    private Field s_securityGuardParamContext_appKey = null;
    private Field s_securityGuardParamContext_paramMap = null;
    private Field s_securityGuardParamContext_requestType = null;
    private Method s_signRequestMethod = null;
    private int s_secureIndex = 3;
    private boolean isInitSecurityCheck = false;

    public SecuritySDK(String str, String str2) {
        this.mAppkey = str;
        this.mAuthcode = str2;
    }

    public String getSign(String str) {
        Class cls;
        Logger.m1865d(TAG, "toBeSignedStr", str);
        if (!this.isInitSecurityCheck) {
            initSecurityCheck();
        }
        String str2 = null;
        if (this.mAppkey == null) {
            Logger.m1865d(TAG, "There is no appkey,please check it!");
            return null;
        }
        if (str == null) {
            return null;
        }
        Object obj = this.s_securityGuardManagerObj;
        if (obj != null && (cls = this.s_securityGuardParamContextClz) != null && this.s_securityGuardParamContext_appKey != null && this.s_securityGuardParamContext_paramMap != null && this.s_securityGuardParamContext_requestType != null && this.s_signRequestMethod != null && this.s_secureSignatureCompObj != null) {
            try {
                Object objNewInstance = cls.newInstance();
                this.s_securityGuardParamContext_appKey.set(objNewInstance, this.mAppkey);
                ((Map) this.s_securityGuardParamContext_paramMap.get(objNewInstance)).put("INPUT", str);
                this.s_securityGuardParamContext_requestType.set(objNewInstance, Integer.valueOf(this.s_secureIndex));
                str2 = (String) this.s_signRequestMethod.invoke(this.s_secureSignatureCompObj, objNewInstance, this.mAuthcode);
            } catch (Exception e) {
                Logger.m1867e(TAG, e, new Object[0]);
            }
        } else {
            Logger.m1873w(TAG, "UTSecurityThridRequestAuthentication.getSign s_securityGuardManagerObj", obj, "s_securityGuardParamContextClz", this.s_securityGuardParamContextClz, "s_securityGuardParamContext_appKey", this.s_securityGuardParamContext_appKey, "s_securityGuardParamContext_paramMap", this.s_securityGuardParamContext_paramMap, "s_securityGuardParamContext_requestType", this.s_securityGuardParamContext_requestType, "s_signRequestMethod", this.s_signRequestMethod);
        }
        Logger.m1865d(TAG, "lSignedStr", str2);
        return str2;
    }

    private synchronized void initSecurityCheck() {
        Class<SecurityGuardManager> cls;
        Object th;
        try {
            if (this.isInitSecurityCheck) {
                return;
            }
            try {
                cls = SecurityGuardManager.class;
                int i = SecurityGuardManager.$r8$clinit;
                try {
                    this.s_securityGuardManagerObj = cls.getMethod("getInstance", Context.class).invoke(null, Variables.getInstance().getContext());
                    this.s_secureSignatureCompObj = cls.getMethod("getSecureSignatureComp", new Class[0]).invoke(this.s_securityGuardManagerObj, new Object[0]);
                } catch (Throwable th2) {
                    th = th2;
                    Logger.m1873w(TAG, "initSecurityCheck", th);
                }
            } catch (Throwable th3) {
                cls = null;
                th = th3;
            }
            if (cls != null) {
                try {
                    this.s_securityGuardParamContextClz = SecurityGuardParamContext.class;
                    this.s_securityGuardParamContext_appKey = SecurityGuardParamContext.class.getDeclaredField("appKey");
                    this.s_securityGuardParamContext_paramMap = this.s_securityGuardParamContextClz.getDeclaredField("paramMap");
                    this.s_securityGuardParamContext_requestType = this.s_securityGuardParamContextClz.getDeclaredField("requestType");
                    this.s_signRequestMethod = ISecureSignatureComponent.class.getMethod("signRequest", this.s_securityGuardParamContextClz, String.class);
                } catch (Throwable th4) {
                    Logger.m1873w(TAG, "initSecurityCheck", th4);
                }
            }
            this.isInitSecurityCheck = true;
        } catch (Throwable th5) {
            throw th5;
        }
    }
}
