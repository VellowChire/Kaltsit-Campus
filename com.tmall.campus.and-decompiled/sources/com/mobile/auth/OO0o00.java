package com.mobile.auth;

import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.unionpay.tsmservice.mini.data.Constant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class OO0o00 {
    public OO0O0o0 O000000o = null;

    public final void O000000o(int i, int i2, String str, String str2, String str3) {
        try {
            OOO0OO0.O00000o0("typeTokenUaid=".concat(String.valueOf(i)));
            try {
                if (this.O000000o == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Constant.KEY_RESULT_CODE, i2);
                jSONObject.put("resultMsg", str);
                jSONObject.put("resultData", str2);
                jSONObject.put("seq", str3);
                this.O000000o.onResult(jSONObject.toString());
                this.O000000o = null;
                return;
            } catch (Exception unused) {
                OOO0OO0.O00000Oo();
                return;
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
        ExceptionProcessor.processException(th);
    }
}
