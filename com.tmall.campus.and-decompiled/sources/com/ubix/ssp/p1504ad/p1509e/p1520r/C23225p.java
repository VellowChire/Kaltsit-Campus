package com.ubix.ssp.p1504ad.p1509e.p1520r;

import android.os.Process;
import com.ubix.ssp.BuildConfig;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.p */
/* JADX INFO: loaded from: classes7.dex */
public class C23225p implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: b */
    private static C23225p f72506b;

    /* JADX INFO: renamed from: d */
    private Thread.UncaughtExceptionHandler f72508d;

    /* JADX INFO: renamed from: a */
    private static final ArrayList<String> f72505a = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    private static boolean f72507c = false;

    private C23225p() {
        if (!(Thread.getDefaultUncaughtExceptionHandler() instanceof C23225p)) {
            this.f72508d = Thread.getDefaultUncaughtExceptionHandler();
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* JADX INFO: renamed from: a */
    public static void m79580a() {
        f72507c = true;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m79581b() {
        if (f72506b == null) {
            ArrayList<String> arrayList = f72505a;
            arrayList.add(BuildConfig.LIBRARY_PACKAGE_NAME);
            arrayList.add("com.ubixnow");
            f72506b = new C23225p();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m79582c() {
        try {
            Process.killProcess(Process.myPid());
            System.exit(10);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[Catch: Exception -> 0x005a, TryCatch #0 {Exception -> 0x005a, blocks: (B:4:0x0004, B:15:0x003e, B:16:0x0044, B:18:0x004a, B:20:0x0052, B:28:0x0061, B:14:0x003b, B:6:0x000f, B:7:0x001d, B:9:0x0023, B:12:0x0029), top: B:46:0x0004, outer: #3, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x005c A[SYNTHETIC] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void uncaughtException(Thread thread, Throwable th) {
        Iterator<String> it;
        boolean z;
        StringWriter stringWriter;
        PrintWriter printWriter;
        Throwable cause;
        try {
            if (f72507c) {
                try {
                    HashMap<String, Object> map = new HashMap<>();
                    JSONObject jSONObject = new JSONObject();
                    String string = null;
                    try {
                        stringWriter = new StringWriter();
                        printWriter = new PrintWriter(stringWriter);
                        th.printStackTrace(printWriter);
                        cause = th;
                    } catch (Exception e) {
                        C23217h.m79522a(e);
                    }
                    while (true) {
                        cause = cause.getCause();
                        if (cause == null) {
                            break;
                        } else {
                            cause.printStackTrace(printWriter);
                        }
                        it = f72505a.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                String next = it.next();
                                if (string != null && string.contains(next)) {
                                    z = true;
                                    break;
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                        if (string != null && z) {
                            C23215f.m79515a(C23312c.m80008e()).mo79512j(map);
                        }
                    }
                    printWriter.close();
                    string = stringWriter.toString();
                    map.put("EVENT_CODE_ERROR", string);
                    jSONObject.put("app_crashed_reason", string);
                    it = f72505a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                        }
                    }
                    if (string != null) {
                        C23215f.m79515a(C23312c.m80008e()).mo79512j(map);
                    }
                } catch (Exception e2) {
                    C23217h.m79522a(e2);
                }
            }
            C23223n.m79571l().mo79574e();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e3) {
                C23217h.m79522a(e3);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f72508d;
            if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this || (uncaughtExceptionHandler instanceof C23225p)) {
                m79582c();
            } else {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Exception unused) {
        }
    }
}
