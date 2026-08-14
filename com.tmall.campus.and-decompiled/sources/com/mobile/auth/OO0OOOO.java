package com.mobile.auth;

import android.content.Context;
import com.mobile.auth.gatewayauth.ExceptionProcessor;

/* JADX INFO: loaded from: classes5.dex */
public final class OO0OOOO {
    private static boolean O000000o = false;

    public static boolean O000000o(Context context) {
        try {
            if (O000000o) {
                return true;
            }
            Long lO00000Oo = OO0OOo0.O00000Oo(context, "success_limit_time");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (lO00000Oo == null) {
                OO0OOo0.O000000o(context, "success_limit_time", Long.valueOf(jCurrentTimeMillis));
                return true;
            }
            if (jCurrentTimeMillis - lO00000Oo.longValue() > 600000) {
                OO0OOo0.O000000o(context, "success_limit_time", Long.valueOf(jCurrentTimeMillis));
                OO0OOo0.O000000o(context, "success_limit_count", (Long) 0L);
                return true;
            }
            Long lO00000Oo2 = OO0OOo0.O00000Oo(context, "success_limit_count");
            if (lO00000Oo2 != null) {
                return lO00000Oo2.longValue() <= 50;
            }
            OO0OOo0.O000000o(context, "success_limit_count", (Long) 0L);
            return true;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static void O00000Oo(Context context) {
        try {
            Long lO00000Oo = OO0OOo0.O00000Oo(context, "success_limit_count");
            if (lO00000Oo == null) {
                OO0OOo0.O000000o(context, "success_limit_count", (Long) 0L);
            } else {
                OO0OOo0.O000000o(context, "success_limit_count", Long.valueOf(lO00000Oo.longValue() + 1));
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static void O00000o(Context context) {
        try {
            Long lO00000Oo = OO0OOo0.O00000Oo(context, "count_limit_count");
            if (lO00000Oo == null) {
                OO0OOo0.O000000o(context, "count_limit_count", (Long) 0L);
            } else {
                OO0OOo0.O000000o(context, "count_limit_count", Long.valueOf(lO00000Oo.longValue() + 1));
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static boolean O00000o0(Context context) {
        try {
            if (O000000o) {
                return true;
            }
            Long lO00000Oo = OO0OOo0.O00000Oo(context, "failed_limit_time");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (lO00000Oo == null) {
                OO0OOo0.O000000o(context, "failed_limit_time", Long.valueOf(jCurrentTimeMillis));
                return true;
            }
            if (jCurrentTimeMillis - lO00000Oo.longValue() > 600000) {
                OO0OOo0.O000000o(context, "failed_limit_time", Long.valueOf(jCurrentTimeMillis));
                OO0OOo0.O000000o(context, "count_limit_count", (Long) 0L);
                return true;
            }
            Long lO00000Oo2 = OO0OOo0.O00000Oo(context, "count_limit_count");
            if (lO00000Oo2 != null) {
                return lO00000Oo2.longValue() <= 50;
            }
            OO0OOo0.O000000o(context, "count_limit_count", (Long) 0L);
            return true;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }
}
