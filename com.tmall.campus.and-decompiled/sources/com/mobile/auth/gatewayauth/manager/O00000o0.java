package com.mobile.auth.gatewayauth.manager;

import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;

/* JADX INFO: loaded from: classes5.dex */
public class O00000o0 {
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long O000000o(String str) {
        byte b;
        try {
            int iHashCode = str.hashCode();
            if (iHashCode != -1350608857) {
                if (iHashCode != 95009260) {
                    b = (iHashCode == 880617272 && str.equals(Constant.VENDOR_CMCC)) ? (byte) 0 : (byte) -1;
                } else if (str.equals(Constant.VENDOR_CUCC)) {
                    b = 2;
                }
            } else if (str.equals(Constant.VENDOR_CTCC)) {
                b = 1;
            }
            if (b != 0) {
                return (b == 1 || b == 2) ? 600000L : 0L;
            }
            return 20000L;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return -1L;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return -1L;
            }
        }
    }
}
