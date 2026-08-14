package com.mobile.auth.gatewayauth.utils;

import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.manager.FeatureManager;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes5.dex */
public class O00000o {
    private static O00000o O00000Oo;
    private ConcurrentHashMap<String, StringBuffer> O000000o = new ConcurrentHashMap<>();

    private O00000o() {
    }

    public static O00000o O000000o() {
        try {
            if (O00000Oo == null) {
                synchronized (O00000o.class) {
                    try {
                        if (O00000Oo == null) {
                            O00000Oo = new O00000o();
                        }
                    } finally {
                    }
                }
            }
            return O00000Oo;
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

    public String O000000o(String str) {
        StringBuffer stringBufferRemove;
        try {
            if (FeatureManager.getInstance().get(FeatureManager.FEATURE_KEY_PERFORMANCE_TRACKER) == null && (stringBufferRemove = this.O000000o.remove(str)) != null) {
                return stringBufferRemove.toString();
            }
            return null;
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

    public void O000000o(String str, String str2, long j) {
        try {
            O000000o(str, str2, O0000o00.O000000o(j));
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(String str, String str2, String str3) {
        StringBuffer stringBuffer;
        try {
            if (FeatureManager.getInstance().get(FeatureManager.FEATURE_KEY_PERFORMANCE_TRACKER) != null) {
                return;
            }
            if (this.O000000o.containsKey(str)) {
                stringBuffer = this.O000000o.get(str);
            } else {
                synchronized (this.O000000o) {
                    try {
                        if (this.O000000o.containsKey(str)) {
                            stringBuffer = null;
                        } else {
                            stringBuffer = new StringBuffer(str);
                            this.O000000o.put(str, stringBuffer);
                        }
                    } finally {
                    }
                }
            }
            stringBuffer.append("[" + str2 + SymbolExpUtil.SYMBOL_COLON + str3 + "]");
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }
}
