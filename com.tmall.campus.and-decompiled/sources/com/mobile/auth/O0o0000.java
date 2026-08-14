package com.mobile.auth;

import android.content.Context;
import com.mobile.auth.gatewayauth.ExceptionProcessor;

/* JADX INFO: loaded from: classes5.dex */
public class O0o0000 {
    public static int O000000o(Context context, int i) {
        try {
            try {
                return Integer.parseInt(O00O00o0.O000000o(context).O00000Oo(context).optString("operatortype"));
            } catch (Exception e) {
                com.mobile.auth.gatewayauth.utils.O0000Oo.O000000o(e);
                return i;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return -1;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return -1;
            }
        }
    }

    public static String O000000o(Context context) {
        try {
            try {
                OooOO.O000000o(context);
                O0OO00O.O000000o(context);
                return O0OO00O.O000000o().O00000Oo();
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return null;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return null;
                }
            }
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }
}
