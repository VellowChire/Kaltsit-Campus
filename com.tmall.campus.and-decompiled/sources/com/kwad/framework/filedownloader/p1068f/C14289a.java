package com.kwad.framework.filedownloader.p1068f;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14289a {
    /* JADX INFO: renamed from: h */
    public static boolean m65861h(String str, String str2, boolean z) {
        m65857b("request start the task([%s], [%s], [%B]) in the download service", str, str2, Boolean.valueOf(z));
        return false;
    }

    /* JADX INFO: renamed from: cv */
    public static boolean m65858cv(int i) {
        m65857b("request pause the task[%d] in the download service", Integer.valueOf(i));
        return false;
    }

    /* JADX INFO: renamed from: cw */
    public static byte m65859cw(int i) {
        m65857b("request get the status for the task[%d] in the download service", Integer.valueOf(i));
        return (byte) 0;
    }

    /* JADX INFO: renamed from: cx */
    public static boolean m65860cx(int i) {
        m65857b("request clear the task[%d] data in the database", Integer.valueOf(i));
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static void m65857b(String str, Object... objArr) {
        C14292d.m65881d(C14289a.class, str + ", but the download service isn't connected yet.\nYou can use FileDownloader#isServiceConnected() to check whether the service has been connected, \nbesides you can use following functions easier to control your requestHttpCode invoke after the service has been connected: \n1. FileDownloader#bindService(Runnable)\n2. FileDownloader#insureServiceBind()\n3. FileDownloader#insureServiceBindAsync()", objArr);
    }
}
