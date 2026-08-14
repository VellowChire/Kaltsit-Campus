package com.xiaomi.push;

import java.net.UnknownHostException;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.gv */
/* JADX INFO: loaded from: classes8.dex */
public final class C24340gv {

    /* JADX INFO: renamed from: com.xiaomi.push.gv$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public EnumC24287ew f76854a;

        /* JADX INFO: renamed from: a */
        public String f76855a;
    }

    /* JADX INFO: renamed from: a */
    public static a m85078a(Exception exc) {
        m85079a(exc);
        boolean z = exc instanceof C24314fw;
        Throwable thM84947a = exc;
        if (z) {
            C24314fw c24314fw = (C24314fw) exc;
            thM84947a = exc;
            if (c24314fw.m84947a() != null) {
                thM84947a = c24314fw.m84947a();
            }
        }
        a aVar = new a();
        String message = thM84947a.getMessage();
        if (thM84947a.getCause() != null) {
            message = thM84947a.getCause().getMessage();
        }
        String str = thM84947a.getClass().getSimpleName() + SymbolExpUtil.SYMBOL_COLON + message;
        int iM84927a = C24305fn.m84927a(thM84947a);
        if (iM84927a != 0) {
            aVar.f76854a = EnumC24287ew.m84773a(EnumC24287ew.GSLB_REQUEST_SUCCESS.m84774a() + iM84927a);
        }
        if (aVar.f76854a == null) {
            aVar.f76854a = EnumC24287ew.GSLB_TCP_ERR_OTHER;
        }
        if (aVar.f76854a == EnumC24287ew.GSLB_TCP_ERR_OTHER) {
            aVar.f76855a = str;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public static void m85079a(Exception exc) {
        exc.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a m85080b(Exception exc) {
        EnumC24287ew enumC24287ew;
        EnumC24287ew enumC24287ew2;
        Throwable cause;
        m85079a(exc);
        boolean z = exc instanceof C24314fw;
        Throwable thM84947a = exc;
        if (z) {
            C24314fw c24314fw = (C24314fw) exc;
            thM84947a = exc;
            if (c24314fw.m84947a() != null) {
                thM84947a = c24314fw.m84947a();
            }
        }
        a aVar = new a();
        String message = thM84947a.getMessage();
        if (thM84947a.getCause() != null) {
            message = thM84947a.getCause().getMessage();
        }
        int iM84927a = C24305fn.m84927a(thM84947a);
        String str = thM84947a.getClass().getSimpleName() + SymbolExpUtil.SYMBOL_COLON + message;
        if (iM84927a != 0) {
            EnumC24287ew enumC24287ewM84773a = EnumC24287ew.m84773a(EnumC24287ew.CONN_SUCCESS.m84774a() + iM84927a);
            aVar.f76854a = enumC24287ewM84773a;
            if (enumC24287ewM84773a == EnumC24287ew.CONN_BOSH_ERR && (cause = thM84947a.getCause()) != null && (cause instanceof UnknownHostException)) {
                enumC24287ew = EnumC24287ew.CONN_BOSH_UNKNOWNHOST;
            }
            enumC24287ew2 = aVar.f76854a;
            if (enumC24287ew2 != EnumC24287ew.CONN_TCP_ERR_OTHER || enumC24287ew2 == EnumC24287ew.CONN_XMPP_ERR || enumC24287ew2 == EnumC24287ew.CONN_BOSH_ERR) {
                aVar.f76855a = str;
            }
            return aVar;
        }
        enumC24287ew = EnumC24287ew.CONN_XMPP_ERR;
        aVar.f76854a = enumC24287ew;
        enumC24287ew2 = aVar.f76854a;
        if (enumC24287ew2 != EnumC24287ew.CONN_TCP_ERR_OTHER) {
            aVar.f76855a = str;
        }
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a m85081c(Exception exc) {
        EnumC24287ew enumC24287ew;
        EnumC24287ew enumC24287ew2;
        m85079a(exc);
        boolean z = exc instanceof C24314fw;
        Throwable thM84947a = exc;
        if (z) {
            C24314fw c24314fw = (C24314fw) exc;
            thM84947a = exc;
            if (c24314fw.m84947a() != null) {
                thM84947a = c24314fw.m84947a();
            }
        }
        a aVar = new a();
        String message = thM84947a.getMessage();
        if (thM84947a.getCause() != null) {
            message = thM84947a.getCause().getMessage();
        }
        int iM84927a = C24305fn.m84927a(thM84947a);
        String str = thM84947a.getClass().getSimpleName() + SymbolExpUtil.SYMBOL_COLON + message;
        if (iM84927a == 105) {
            enumC24287ew = EnumC24287ew.BIND_TCP_READ_TIMEOUT;
        } else if (iM84927a == 199) {
            enumC24287ew = EnumC24287ew.BIND_TCP_ERR;
        } else {
            if (iM84927a == 499) {
                aVar.f76854a = EnumC24287ew.BIND_BOSH_ERR;
                if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                    enumC24287ew = EnumC24287ew.BIND_BOSH_ITEM_NOT_FOUND;
                }
                enumC24287ew2 = aVar.f76854a;
                if (enumC24287ew2 != EnumC24287ew.BIND_TCP_ERR || enumC24287ew2 == EnumC24287ew.BIND_XMPP_ERR || enumC24287ew2 == EnumC24287ew.BIND_BOSH_ERR) {
                    aVar.f76855a = str;
                }
                return aVar;
            }
            enumC24287ew = iM84927a != 109 ? iM84927a != 110 ? EnumC24287ew.BIND_XMPP_ERR : EnumC24287ew.BIND_TCP_BROKEN_PIPE : EnumC24287ew.BIND_TCP_CONNRESET;
        }
        aVar.f76854a = enumC24287ew;
        enumC24287ew2 = aVar.f76854a;
        if (enumC24287ew2 != EnumC24287ew.BIND_TCP_ERR) {
            aVar.f76855a = str;
        }
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a m85082d(Exception exc) {
        EnumC24287ew enumC24287ew;
        EnumC24287ew enumC24287ew2;
        m85079a(exc);
        boolean z = exc instanceof C24314fw;
        Throwable thM84947a = exc;
        if (z) {
            C24314fw c24314fw = (C24314fw) exc;
            thM84947a = exc;
            if (c24314fw.m84947a() != null) {
                thM84947a = c24314fw.m84947a();
            }
        }
        a aVar = new a();
        String message = thM84947a.getMessage();
        int iM84927a = C24305fn.m84927a(thM84947a);
        String str = thM84947a.getClass().getSimpleName() + SymbolExpUtil.SYMBOL_COLON + message;
        if (iM84927a == 105) {
            enumC24287ew = EnumC24287ew.CHANNEL_TCP_READTIMEOUT;
        } else if (iM84927a == 199) {
            enumC24287ew = EnumC24287ew.CHANNEL_TCP_ERR;
        } else {
            if (iM84927a == 499) {
                aVar.f76854a = EnumC24287ew.CHANNEL_BOSH_EXCEPTION;
                if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                    enumC24287ew = EnumC24287ew.CHANNEL_BOSH_ITEMNOTFIND;
                }
                enumC24287ew2 = aVar.f76854a;
                if (enumC24287ew2 != EnumC24287ew.CHANNEL_TCP_ERR || enumC24287ew2 == EnumC24287ew.CHANNEL_XMPPEXCEPTION || enumC24287ew2 == EnumC24287ew.CHANNEL_BOSH_EXCEPTION) {
                    aVar.f76855a = str;
                }
                return aVar;
            }
            enumC24287ew = iM84927a != 109 ? iM84927a != 110 ? EnumC24287ew.CHANNEL_XMPPEXCEPTION : EnumC24287ew.CHANNEL_TCP_BROKEN_PIPE : EnumC24287ew.CHANNEL_TCP_CONNRESET;
        }
        aVar.f76854a = enumC24287ew;
        enumC24287ew2 = aVar.f76854a;
        if (enumC24287ew2 != EnumC24287ew.CHANNEL_TCP_ERR) {
            aVar.f76855a = str;
        }
        return aVar;
    }
}
