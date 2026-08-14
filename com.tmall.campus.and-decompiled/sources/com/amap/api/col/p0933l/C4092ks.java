package com.amap.api.col.p0933l;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: com.amap.api.col.3l.ks */
/* JADX INFO: compiled from: ALLog.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4092ks {
    /* JADX INFO: renamed from: a */
    public static void m5427a(Throwable th) {
        if (C4081kh.f7584a) {
            m5428b(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m5428b(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }
}
