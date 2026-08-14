package com.mobile.auth.gatewayauth.utils;

import android.content.Context;
import android.text.TextUtils;
import com.mobile.auth.O0Oo000;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.annotations.SafeProtector;
import com.mobile.auth.gatewayauth.manager.SystemManager;
import com.mobile.auth.gatewayauth.manager.VendorSdkInfoManager;
import com.mobile.auth.gatewayauth.model.CustomizeToken;
import com.mobile.auth.gatewayauth.utils.security.PackageUtils;
import com.nirvana.tools.core.CryptUtil;
import com.nirvana.tools.core.ExecutorManager;
import com.nirvana.tools.jsoner.JSONUtils;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class TokenGenerator {
    private O0Oo000 O000000o;
    private SystemManager O00000Oo;
    private VendorSdkInfoManager O00000o0;

    public TokenGenerator(O0Oo000 o0Oo000, SystemManager systemManager, VendorSdkInfoManager vendorSdkInfoManager) {
        this.O000000o = o0Oo000;
        this.O00000Oo = systemManager;
        this.O00000o0 = vendorSdkInfoManager;
    }

    @SafeProtector
    private String assembleCustomizeToken(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        String strEncode = null;
        try {
            try {
                String packageName = PackageUtils.getPackageName(context);
                CustomizeToken customizeToken = new CustomizeToken();
                HashMap map = new HashMap(3);
                map.put("token", str2);
                map.put("appid", str3);
                map.put("appkey", str4);
                String strEncryptString2Base64 = AESUtils.encryptString2Base64(new JSONObject((Map<?, ?>) map).toString(), str, packageName);
                if (strEncryptString2Base64 != null && !TextUtils.isEmpty(strEncryptString2Base64) && !TextUtils.isEmpty(strEncryptString2Base64.trim())) {
                    customizeToken.setEncryptToken(strEncryptString2Base64);
                    customizeToken.setKey(EncryptUtils.encrpytAESKey(str6, str));
                    customizeToken.setVendorName(str5);
                    if (Constant.VENDOR_CUCC.equals(str5)) {
                        customizeToken.setVendorName(Constant.VENDOR_CUXZ);
                    } else {
                        customizeToken.setVendorName(str5);
                    }
                    strEncode = CryptUtil.Base64.encode(JSONUtils.toJson(customizeToken, null).toString().getBytes());
                    return strEncode;
                }
                return "";
            } catch (Exception e) {
                this.O000000o.O00000o(ExecutorManager.getErrorInfoFromException(e));
                return strEncode;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return strEncode;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return strEncode;
            }
        }
    }

    @SafeProtector
    private String generateCsrf(String str) {
        try {
            try {
                return CryptUtil.encryptBy3DesAndBase64(str, this.O00000Oo.O000000o() + this.O00000Oo.O00000Oo());
            } catch (Exception e) {
                this.O000000o.O00000o("Generate csrf failed!", ExecutorManager.getErrorInfoFromException(e));
                return "";
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public String O000000o(Context context, String str, String str2, String str3, boolean z, String str4, String str5, String str6, boolean z2, String str7, boolean z3, String str8) {
        try {
            return assembleToken(context, null, null, null, str, str2, str3, z, str4, str5, str6, z2, str7, z3, str8);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @SafeProtector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String assembleToken(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, String str8, String str9, boolean z2, String str10, boolean z3, String str11) {
        String strO000000o;
        boolean z4;
        int i;
        String strEncode;
        String strGenerateCsrf = "";
        if (z) {
            try {
                strGenerateCsrf = generateCsrf(str5);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return null;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return null;
                }
            }
        }
        String str12 = strGenerateCsrf;
        if (z2) {
            strO000000o = O0000o0.O000000o(context, "rpk");
            if (!TextUtils.isEmpty(strO000000o)) {
                z4 = true;
            }
            if (z4) {
                try {
                    strEncode = CryptUtil.Base64.encode(EncryptUtils.encryptToken(context, str, str2, str3, this.O00000o0.O00000Oo(), str4, str5, str6, str12, true, str10, z3, str11).getBytes("UTF-8"));
                    return strEncode;
                } catch (UnsupportedEncodingException e) {
                    e = e;
                    i = 1;
                    O0Oo000 o0Oo000 = this.O000000o;
                    String[] strArr = new String[i];
                    strArr[0] = ExecutorManager.getErrorInfoFromException(e);
                    o0Oo000.O00000o(strArr);
                    return null;
                }
            }
            i = 1;
            try {
                strEncode = assembleCustomizeToken(context, str4, str5, str7, str8, str9, strO000000o);
                return strEncode;
            } catch (UnsupportedEncodingException e2) {
                e = e2;
                O0Oo000 o0Oo0002 = this.O000000o;
                String[] strArr2 = new String[i];
                strArr2[0] = ExecutorManager.getErrorInfoFromException(e);
                o0Oo0002.O00000o(strArr2);
                return null;
            }
        }
        strO000000o = null;
        z4 = false;
        if (z4) {
        }
    }
}
