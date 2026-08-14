package com.xiaomi.push;

import com.alibaba.wireless.security.SecExceptionCode;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: com.xiaomi.push.fn */
/* JADX INFO: loaded from: classes8.dex */
public class C24305fn {
    /* JADX INFO: renamed from: a */
    public static int m84927a(Throwable th) {
        boolean z = th instanceof C24314fw;
        if (z) {
            C24314fw c24314fw = (C24314fw) th;
            if (c24314fw.m84947a() != null) {
                th = c24314fw.m84947a();
            }
        }
        String message = th.getMessage();
        if (th.getCause() != null) {
            message = th.getCause().getMessage();
        }
        if (th instanceof SocketTimeoutException) {
            return 105;
        }
        if (!(th instanceof SocketException)) {
            if (th instanceof UnknownHostException) {
                return 107;
            }
            if (z) {
                return SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR;
            }
            return 0;
        }
        if (message.indexOf("Network is unreachable") != -1) {
            return 102;
        }
        if (message.indexOf("Connection refused") != -1) {
            return 103;
        }
        if (message.indexOf("Connection timed out") != -1) {
            return 105;
        }
        if (message.endsWith("EACCES (Permission denied)")) {
            return 101;
        }
        if (message.indexOf("Connection reset by peer") != -1) {
            return 109;
        }
        if (message.indexOf("Broken pipe") != -1) {
            return 110;
        }
        if (message.indexOf("No route to host") != -1) {
            return 104;
        }
        return message.endsWith("EINVAL (Invalid argument)") ? 106 : 199;
    }
}
