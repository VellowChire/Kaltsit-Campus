package com.mobile.auth;

import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.nirvana.tools.logger.model.ACMMonitorRecord;

/* JADX INFO: loaded from: classes5.dex */
public class OO00o00 extends OO00OOO<ACMMonitorRecord> {
    @Override // com.mobile.auth.OO00OOO
    public boolean O000000o(String str) {
        try {
            com.mobile.auth.gatewayauth.O000000o o000000o = this.O000000o;
            if (o000000o != null) {
                return o000000o.O000000o(str);
            }
            return false;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }
}
