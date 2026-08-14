package com.mobile.auth;

import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.PnsLoggerHandler;
import com.mobile.auth.gatewayauth.PnsReporter;
import com.nirvana.tools.logger.utils.ConsoleLogUtils;

/* JADX INFO: loaded from: classes5.dex */
public class O0OOo implements PnsReporter {
    private O0Oo000 O000000o;
    private com.mobile.auth.gatewayauth.manager.O00000o O00000Oo;
    private com.mobile.auth.gatewayauth.manager.O0000O0o O00000o0;

    public O0OOo(O0Oo000 o0Oo000, com.mobile.auth.gatewayauth.manager.O00000o o00000o) {
        this.O000000o = o0Oo000;
        this.O00000Oo = o00000o;
    }

    private static boolean O000000o() {
        try {
            int i = ConsoleLogUtils.$r8$clinit;
            return true;
        } catch (ClassNotFoundException unused) {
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

    public void O000000o(com.mobile.auth.gatewayauth.manager.O0000O0o o0000O0o) {
        try {
            this.O00000o0 = o0000O0o;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.PnsReporter
    public void setLogExtension(String str) {
        try {
            this.O00000Oo.O00000o0(str);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.PnsReporter
    public void setLoggerEnable(boolean z) {
        try {
            System.currentTimeMillis();
            com.mobile.auth.gatewayauth.utils.O0000Oo.O000000o(z);
            O000000o();
            ConsoleLogUtils.setLoggerEnable(z);
            com.mobile.auth.gatewayauth.manager.O0000O0o o0000O0o = this.O00000o0;
            if (o0000O0o != null) {
                for (com.mobile.auth.gatewayauth.manager.O000000o o000000o : o0000O0o.O00000Oo()) {
                    if (o000000o != null) {
                        o000000o.O000000o(z);
                    }
                }
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.PnsReporter
    public void setLoggerHandler(PnsLoggerHandler pnsLoggerHandler) {
        try {
            this.O000000o.O000000o(pnsLoggerHandler);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.PnsReporter
    public void setUploadEnable(boolean z) {
        try {
            System.currentTimeMillis();
            com.mobile.auth.gatewayauth.utils.O0000Oo.O00000Oo(z);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }
}
