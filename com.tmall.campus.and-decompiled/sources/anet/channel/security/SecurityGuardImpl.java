package anet.channel.security;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.AmdcAesStatistic;
import anet.channel.util.ALog;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SecurityGuardImpl implements ISecurity {
    public static String TAG = "awcn.DefaultSecurityGuard";
    public static Map<String, Integer> algorithMap = null;
    public static boolean mSecurityGuardValid = false;
    public static SharedPreferences mSharedPreferences;
    public static Map<String, byte[]> mSslTicketMap = new ConcurrentHashMap();
    public String authCode;

    @Override // anet.channel.security.ISecurity
    public boolean isSecOff() {
        return false;
    }

    static {
        try {
            int i = SecurityGuardManager.$r8$clinit;
            mSecurityGuardValid = true;
            HashMap map = new HashMap();
            algorithMap = map;
            map.put("HMAC_SHA1", 3);
            algorithMap.put("ASE128", 16);
        } catch (Throwable unused) {
            mSecurityGuardValid = false;
        }
    }

    public SecurityGuardImpl(String str) {
        this.authCode = str;
        if (GlobalAppRuntimeInfo.getContext() != null) {
            mSharedPreferences = GlobalAppRuntimeInfo.getContext().getSharedPreferences("network_ssl_ticket", 0);
        }
    }

    public final byte[] getSslTicket(String str) {
        Context context = GlobalAppRuntimeInfo.getContext();
        byte[] bArrDynamicDecryptByteArray = mSslTicketMap.get(str);
        if (bArrDynamicDecryptByteArray == null && context != null) {
            try {
                SharedPreferences sharedPreferences = mSharedPreferences;
                if (sharedPreferences != null) {
                    byte[] bytes = null;
                    String string = sharedPreferences.getString(str, null);
                    if (string != null && string.length() > 0) {
                        bytes = string.getBytes("UTF-8");
                    }
                    bArrDynamicDecryptByteArray = dynamicDecryptByteArray(context, bytes);
                    if (bArrDynamicDecryptByteArray != null && bArrDynamicDecryptByteArray.length > 0) {
                        mSslTicketMap.put(str, bArrDynamicDecryptByteArray);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return bArrDynamicDecryptByteArray;
    }

    @Override // anet.channel.security.ISecurity
    public String sign(Context context, String str, String str2, String str3) {
        if (mSecurityGuardValid && context != null && !TextUtils.isEmpty(str2) && algorithMap.containsKey(str)) {
            try {
                ISecureSignatureComponent secureSignatureComp = SecurityGuardManager.getInstance(context).getSecureSignatureComp();
                if (secureSignatureComp != null) {
                    SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                    securityGuardParamContext.appKey = str2;
                    securityGuardParamContext.paramMap.put("INPUT", str3);
                    securityGuardParamContext.requestType = algorithMap.get(str).intValue();
                    return secureSignatureComp.signRequest(securityGuardParamContext, this.authCode);
                }
            } catch (Throwable th) {
                ALog.m355e(TAG, "Securityguard sign request failed.", null, th, new Object[0]);
            }
        }
        return null;
    }

    @Override // anet.channel.security.ISecurity
    public byte[] decrypt(Context context, String str, String str2, byte[] bArr) {
        Integer num;
        IStaticDataEncryptComponent staticDataEncryptComp;
        if (!mSecurityGuardValid || context == null || bArr == null || TextUtils.isEmpty(str2) || !algorithMap.containsKey(str) || (num = algorithMap.get(str)) == null) {
            return null;
        }
        try {
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
            if (securityGuardManager != null && (staticDataEncryptComp = securityGuardManager.getStaticDataEncryptComp()) != null) {
                return staticDataEncryptComp.staticBinarySafeDecryptNoB64(num.intValue(), str2, bArr, this.authCode);
            }
        } catch (Throwable th) {
            ALog.m355e(TAG, "staticBinarySafeDecryptNoB64", null, th, new Object[0]);
        }
        return null;
    }

    @Override // anet.channel.security.ISecurity
    public boolean saveBytes(Context context, String str, byte[] bArr) {
        IDynamicDataStoreComponent dynamicDataStoreComp;
        if (AwcnConfig.isTicketStoreUpgrade()) {
            return putSSLMeta(context, str, bArr);
        }
        if (context == null || bArr == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
            if (securityGuardManager == null || (dynamicDataStoreComp = securityGuardManager.getDynamicDataStoreComp()) == null) {
                return false;
            }
            return dynamicDataStoreComp.putByteArray(str, bArr) != 0;
        } catch (Throwable th) {
            ALog.m355e(TAG, "saveBytes", null, th, new Object[0]);
            return false;
        }
    }

    @Override // anet.channel.security.ISecurity
    public byte[] getBytes(Context context, String str) {
        if (AwcnConfig.isTicketStoreUpgrade()) {
            return getSSLMeta(context, str);
        }
        return getSafeBytes(context, str);
    }

    public final byte[] getSafeBytes(Context context, String str) {
        IDynamicDataStoreComponent dynamicDataStoreComp;
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
            if (securityGuardManager == null || (dynamicDataStoreComp = securityGuardManager.getDynamicDataStoreComp()) == null) {
                return null;
            }
            return dynamicDataStoreComp.getByteArray(str);
        } catch (Throwable th) {
            ALog.m355e(TAG, "getBytes", null, th, new Object[0]);
            return null;
        }
    }

    public byte[] getSSLMeta(Context context, String str) {
        byte[] sslTicket = getSslTicket(str);
        if ((sslTicket == null || sslTicket.length == 0) && (sslTicket = getSafeBytes(context, str)) != null && sslTicket.length > 0) {
            putSSLMeta(context, str, sslTicket);
        }
        return sslTicket;
    }

    public boolean putSSLMeta(Context context, String str, byte[] bArr) {
        byte[] bArrDynamicEncryptByteArray;
        if (bArr == null || bArr.length <= 0) {
            bArrDynamicEncryptByteArray = null;
        } else {
            mSslTicketMap.put(str, bArr);
            bArrDynamicEncryptByteArray = dynamicEncryptByteArray(context, bArr);
        }
        if (bArrDynamicEncryptByteArray == null || bArrDynamicEncryptByteArray.length == 0) {
            return false;
        }
        try {
            SharedPreferences sharedPreferences = mSharedPreferences;
            if (sharedPreferences == null) {
                return true;
            }
            sharedPreferences.edit().putString(str, new String(bArrDynamicEncryptByteArray, "UTF-8")).apply();
            return true;
        } catch (Exception e) {
            ALog.m355e(TAG, "putSSLMeta error", null, e, new Object[0]);
            return true;
        }
    }

    public byte[] dynamicDecryptByteArray(Context context, byte[] bArr) {
        IDynamicDataEncryptComponent dynamicDataEncryptComp;
        if (context == null || bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
            if (securityGuardManager == null || (dynamicDataEncryptComp = securityGuardManager.getDynamicDataEncryptComp()) == null) {
                return null;
            }
            return dynamicDataEncryptComp.dynamicDecryptByteArray(bArr);
        } catch (Throwable th) {
            ALog.m355e(TAG, "dynamicEncryptByteArray", null, th, new Object[0]);
            return null;
        }
    }

    public byte[] dynamicEncryptByteArray(Context context, byte[] bArr) {
        IDynamicDataEncryptComponent dynamicDataEncryptComp;
        if (context == null || bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
            if (securityGuardManager == null || (dynamicDataEncryptComp = securityGuardManager.getDynamicDataEncryptComp()) == null) {
                return null;
            }
            return dynamicDataEncryptComp.dynamicEncryptByteArray(bArr);
        } catch (Throwable th) {
            ALog.m355e(TAG, "dynamicEncryptByteArray", null, th, new Object[0]);
            return null;
        }
    }

    @Override // anet.channel.security.ISecurity
    public String aesEncryptStr(String str, String str2) {
        IStaticDataEncryptComponent staticDataEncryptComp;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(GlobalAppRuntimeInfo.getContext());
            if (securityGuardManager != null && (staticDataEncryptComp = securityGuardManager.getStaticDataEncryptComp()) != null) {
                String strStaticSafeEncrypt = staticDataEncryptComp.staticSafeEncrypt(16, str, str2, "");
                commitStatistic("AES_ENCRYPT", "encrypt success", System.currentTimeMillis() - jCurrentTimeMillis);
                return strStaticSafeEncrypt;
            }
        } catch (SecException e) {
            commitStatistic("AES_ENCRYPT", "encrypt fail", System.currentTimeMillis() - jCurrentTimeMillis);
            ALog.m355e(TAG, "ASEEncryptStr error", null, e, new Object[0]);
        }
        return null;
    }

    @Override // anet.channel.security.ISecurity
    public String aesDecryptStr(String str, String str2) {
        IStaticDataEncryptComponent staticDataEncryptComp;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(GlobalAppRuntimeInfo.getContext());
            if (securityGuardManager != null && (staticDataEncryptComp = securityGuardManager.getStaticDataEncryptComp()) != null) {
                String strStaticSafeDecrypt = staticDataEncryptComp.staticSafeDecrypt(16, str, str2, "");
                commitStatistic("AES_DECRYPT", "decrypt success", System.currentTimeMillis() - jCurrentTimeMillis);
                return strStaticSafeDecrypt;
            }
        } catch (SecException e) {
            commitStatistic("AES_DECRYPT", "decrypt fail", System.currentTimeMillis() - jCurrentTimeMillis);
            ALog.m355e(TAG, "ASEDecryptStr error", null, e, new Object[0]);
        }
        return null;
    }

    public void commitStatistic(String str, String str2, long j) {
        try {
            AmdcAesStatistic amdcAesStatistic = new AmdcAesStatistic();
            amdcAesStatistic.amdcAesResult = str2;
            amdcAesStatistic.amdcAesTime = j;
            amdcAesStatistic.amdcAesType = str;
            AppMonitor.getInstance().commitStat(amdcAesStatistic);
        } catch (Exception unused) {
        }
    }
}
