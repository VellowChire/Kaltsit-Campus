package com.mobile.auth;

import android.content.Context;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class OooOO {
    private static volatile JSONObject O000000o;
    private static volatile long O00000Oo;

    public static synchronized JSONObject O000000o(Context context) {
        try {
            if (System.currentTimeMillis() - O00000Oo > 1000 || O000000o == null) {
                O000000o = O00O00o0.O000000o(context).O00000Oo(context);
                O00000Oo = System.currentTimeMillis();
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
        return O000000o;
    }
}
