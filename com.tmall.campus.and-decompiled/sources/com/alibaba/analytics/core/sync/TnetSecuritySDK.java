package com.alibaba.analytics.core.sync;

import android.content.Context;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import com.p1580ut.mini.core.sign.IUTRequestAuthentication;
import com.p1580ut.mini.core.sign.UTBaseRequestAuthentication;
import com.p1580ut.mini.core.sign.UTSecurityThridRequestAuthentication;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class TnetSecuritySDK {
    public static volatile TnetSecuritySDK mTnetSecuritySDK;
    public Object mSecurityGuardManagerObj = null;
    public Object mStaticDataEncryptCompObj = null;
    public Method staticBinarySafeDecryptNoB64Method = null;
    public Object mDynamicDataStoreCompObj = null;
    public Method putByteArrayMethod = null;
    public Method getByteArrayMethod = null;
    public boolean mInitSecurityCheck = false;
    public String authcode = "";

    public static TnetSecuritySDK getInstance() {
        TnetSecuritySDK tnetSecuritySDK;
        if (mTnetSecuritySDK == null) {
            synchronized (TnetSecuritySDK.class) {
                try {
                    if (mTnetSecuritySDK == null) {
                        mTnetSecuritySDK = new TnetSecuritySDK();
                        mTnetSecuritySDK.initSecurityCheck();
                    }
                    tnetSecuritySDK = mTnetSecuritySDK;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return tnetSecuritySDK;
        }
        return mTnetSecuritySDK;
    }

    public boolean getInitSecurityCheck() {
        Logger.m1871sd("", "mInitSecurityCheck", Boolean.valueOf(this.mInitSecurityCheck));
        return this.mInitSecurityCheck;
    }

    public final synchronized void initSecurityCheck() {
        Logger.m1870sd();
        try {
            IUTRequestAuthentication requestAuthenticationInstance = Variables.getInstance().getRequestAuthenticationInstance();
            if (requestAuthenticationInstance instanceof UTBaseRequestAuthentication) {
                this.mInitSecurityCheck = false;
            }
            if (requestAuthenticationInstance != null) {
                int i = SecurityGuardManager.$r8$clinit;
                if (requestAuthenticationInstance instanceof UTSecurityThridRequestAuthentication) {
                    this.authcode = ((UTSecurityThridRequestAuthentication) requestAuthenticationInstance).getAuthcode();
                }
                this.mSecurityGuardManagerObj = SecurityGuardManager.class.getMethod("getInstance", Context.class).invoke(null, Variables.getInstance().getContext());
                this.mStaticDataEncryptCompObj = SecurityGuardManager.class.getMethod("getStaticDataEncryptComp", new Class[0]).invoke(this.mSecurityGuardManagerObj, new Object[0]);
                this.mDynamicDataStoreCompObj = SecurityGuardManager.class.getMethod("getDynamicDataStoreComp", new Class[0]).invoke(this.mSecurityGuardManagerObj, new Object[0]);
                this.staticBinarySafeDecryptNoB64Method = IStaticDataEncryptComponent.class.getMethod("staticBinarySafeDecryptNoB64", Integer.TYPE, String.class, byte[].class, String.class);
                this.putByteArrayMethod = IDynamicDataStoreComponent.class.getMethod("putByteArray", String.class, byte[].class);
                this.getByteArrayMethod = IDynamicDataStoreComponent.class.getMethod("getByteArray", String.class);
                this.mInitSecurityCheck = true;
            }
        } catch (Throwable th) {
            this.mInitSecurityCheck = false;
            Logger.m1868e("initSecurityCheck", "e.getCode", th.getCause(), th, th.getMessage());
        }
    }

    public byte[] staticBinarySafeDecryptNoB64(int i, String str, byte[] bArr) {
        Object obj;
        Method method = this.staticBinarySafeDecryptNoB64Method;
        if (method != null && (obj = this.mStaticDataEncryptCompObj) != null) {
            try {
                Object objInvoke = method.invoke(obj, Integer.valueOf(i), str, bArr, this.authcode);
                Logger.m1869i("", "mStaticDataEncryptCompObj", this.mStaticDataEncryptCompObj, "i", Integer.valueOf(i), "str", str, "bArr", bArr, "authcode", this.authcode, "obj", objInvoke);
                if (objInvoke == null) {
                    return null;
                }
                return (byte[]) objInvoke;
            } catch (Throwable th) {
                Logger.m1867e(null, th, new Object[0]);
            }
        }
        return null;
    }

    public int putByteArray(String str, byte[] bArr) {
        Object obj;
        Method method = this.putByteArrayMethod;
        if (method == null || (obj = this.mDynamicDataStoreCompObj) == null) {
            return 0;
        }
        try {
            Object objInvoke = method.invoke(obj, str, bArr);
            if (objInvoke == null) {
                return 0;
            }
            Integer num = (Integer) objInvoke;
            int iIntValue = num.intValue();
            Logger.m1865d("", "ret", num);
            return iIntValue;
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
            return -1;
        }
    }

    public byte[] getByteArray(String str) {
        Object obj;
        Method method = this.getByteArrayMethod;
        if (method != null && (obj = this.mDynamicDataStoreCompObj) != null) {
            try {
                Object objInvoke = method.invoke(obj, str);
                if (objInvoke == null) {
                    return null;
                }
                return (byte[]) objInvoke;
            } catch (Throwable th) {
                Logger.m1867e(null, th, new Object[0]);
            }
        }
        return null;
    }
}
