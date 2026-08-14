package com.alibaba.motu.tbrest.rest;

import android.content.Context;
import com.alibaba.motu.tbrest.utils.LogUtil;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.SecurityGuardParamContext;
import com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent;
import com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RestSecuritySDKRequestAuthentication {
    public String mAppkey;
    public Context mContext;
    public Object s_securityGuardManagerObj = null;
    public Object s_secureSignatureCompObj = null;
    public Class s_securityGuardParamContextClz = null;
    public Field s_securityGuardParamContext_appKey = null;
    public Field s_securityGuardParamContext_paramMap = null;
    public Field s_securityGuardParamContext_requestType = null;
    public Method s_signRequestMethod = null;
    public int s_secureIndex = 1;
    public boolean mBInitSecurityCheck = false;

    public RestSecuritySDKRequestAuthentication(Context context, String str) {
        this.mContext = context;
        this.mAppkey = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public final synchronized void _initSecurityCheck() {
        Class<SecurityGuardManager> cls;
        Method method;
        try {
            if (this.mBInitSecurityCheck) {
                return;
            }
            try {
                cls = SecurityGuardManager.class;
                int i = SecurityGuardManager.$r8$clinit;
            } catch (Throwable unused) {
                cls = null;
            }
            try {
                this.s_securityGuardManagerObj = cls.getMethod("getInstance", Context.class).invoke(null, this.mContext);
                this.s_secureSignatureCompObj = cls.getMethod("getSecureSignatureComp", new Class[0]).invoke(this.s_securityGuardManagerObj, new Object[0]);
            } catch (Throwable unused2) {
                LogUtil.m1947i("initSecurityCheck failure, It's ok ");
            }
            if (cls != null) {
                try {
                    this.s_securityGuardParamContextClz = SecurityGuardParamContext.class;
                    this.s_securityGuardParamContext_appKey = SecurityGuardParamContext.class.getDeclaredField("appKey");
                    this.s_securityGuardParamContext_paramMap = this.s_securityGuardParamContextClz.getDeclaredField("paramMap");
                    this.s_securityGuardParamContext_requestType = this.s_securityGuardParamContextClz.getDeclaredField("requestType");
                    try {
                        method = cls.getMethod("isOpen", new Class[0]);
                    } catch (Throwable unused3) {
                        LogUtil.m1947i("initSecurityCheck failure, It's ok");
                        method = null;
                    }
                    this.s_secureIndex = (method == null ? ISecurityBodyComponent.class != 0 : !((Boolean) method.invoke(this.s_securityGuardManagerObj, new Object[0])).booleanValue()) ? 12 : 1;
                    this.s_signRequestMethod = ISecureSignatureComponent.class.getMethod("signRequest", this.s_securityGuardParamContextClz);
                } catch (Throwable unused4) {
                    LogUtil.m1947i("initSecurityCheck failure, It's ok");
                }
            }
            this.mBInitSecurityCheck = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public String getSign(String str) {
        Class cls;
        if (!this.mBInitSecurityCheck) {
            _initSecurityCheck();
        }
        if (this.mAppkey == null) {
            LogUtil.m1945e("RestSecuritySDKRequestAuthentication:getSign There is no appkey,please check it!");
            return null;
        }
        if (str == null || this.s_securityGuardManagerObj == null || (cls = this.s_securityGuardParamContextClz) == null || this.s_securityGuardParamContext_appKey == null || this.s_securityGuardParamContext_paramMap == null || this.s_securityGuardParamContext_requestType == null || this.s_signRequestMethod == null || this.s_secureSignatureCompObj == null) {
            return null;
        }
        try {
            Object objNewInstance = cls.newInstance();
            this.s_securityGuardParamContext_appKey.set(objNewInstance, this.mAppkey);
            ((Map) this.s_securityGuardParamContext_paramMap.get(objNewInstance)).put("INPUT", str);
            this.s_securityGuardParamContext_requestType.set(objNewInstance, Integer.valueOf(this.s_secureIndex));
            return (String) this.s_signRequestMethod.invoke(this.s_secureSignatureCompObj, objNewInstance);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return null;
        } catch (InstantiationException e3) {
            e3.printStackTrace();
            return null;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return null;
        }
    }
}
