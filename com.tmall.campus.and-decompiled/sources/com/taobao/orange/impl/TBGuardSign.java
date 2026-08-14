package com.taobao.orange.impl;

import android.content.Context;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.taobao.orange.inner.ISign;
import com.taobao.orange.util.OLog;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TBGuardSign implements ISign {
    public static boolean mSecurityGuardValid = false;

    static {
        try {
            int i = SecurityGuardManager.$r8$clinit;
            mSecurityGuardValid = true;
        } catch (ClassNotFoundException unused) {
            mSecurityGuardValid = false;
        }
    }

    @Override // com.taobao.orange.inner.ISign
    public String sign(Context context, String str, String str2, String str3, String str4) {
        SecurityGuardManager securityGuardManager;
        if (!mSecurityGuardValid) {
            OLog.m78562e("TBGuardSign", "no security guard exist", new Object[0]);
            return null;
        }
        try {
            securityGuardManager = SecurityGuardManager.getInstance(context);
        } catch (SecException e) {
            OLog.m78561e("TBGuardSign", "sign", e, new Object[0]);
            securityGuardManager = null;
        }
        if (securityGuardManager == null) {
            OLog.m78562e("TBGuardSign", "get SecurityGuardManager null", new Object[0]);
            return null;
        }
        ISecureSignatureComponent secureSignatureComp = securityGuardManager.getSecureSignatureComp();
        HashMap map = new HashMap();
        map.put("INPUT", str3);
        SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
        securityGuardParamContext.appKey = str;
        securityGuardParamContext.paramMap = map;
        securityGuardParamContext.requestType = 3;
        try {
            return secureSignatureComp.signRequest(securityGuardParamContext, str4);
        } catch (SecException e2) {
            OLog.m78561e("TBGuardSign", "sign", e2, new Object[0]);
            return null;
        }
    }
}
