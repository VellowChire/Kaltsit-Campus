package com.kwad.sdk.crash.p1143b;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.library.solder.lib.C14377i;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.C15267e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.sdk.crash.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15263a {
    private static Set<String> ben;

    static {
        HashSet hashSet = new HashSet();
        ben = hashSet;
        hashSet.add("commonHT");
        ben.add("reportHT");
        ben.add("IpDirectHelper");
        ben.add("filedownloader serial thread");
        ben.add("RemitHandoverToDB");
        ben.add("source-status-callback");
        ben.add("ObiwanMMAPTracer");
        ben.add("FrameSequence decoding thread");
    }

    /* JADX INFO: renamed from: O */
    private static boolean m69619O(@NonNull List<StackTraceElement[]> list) {
        Iterator<StackTraceElement[]> it = list.iterator();
        while (it.hasNext()) {
            if (m69620a(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m69620a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return false;
        }
        String[] strArrM69697Qe = C15267e.m69696Qd().m69697Qe();
        if (strArrM69697Qe == null || strArrM69697Qe.length == 0) {
            return true;
        }
        boolean zM69621a = false;
        for (String str : strArrM69697Qe) {
            zM69621a = m69621a(stackTraceElementArr, str);
            if (zM69621a) {
                break;
            }
        }
        if (zM69621a) {
            for (String str2 : C15267e.m69696Qd().m69698Qf()) {
                if (m69622b(stackTraceElementArr, str2)) {
                    return false;
                }
            }
        }
        return zM69621a;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m69621a(@NonNull StackTraceElement[] stackTraceElementArr, String str) {
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            if (!TextUtils.isEmpty(className) && className.contains(str)) {
                C14994c.m68247d("AnrAndNativeAdExceptionCollector", "CrashFilter filterTags element className=" + className + " filter tag=" + str);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m69622b(StackTraceElement[] stackTraceElementArr, String str) {
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            if (!TextUtils.isEmpty(className) && className.contains(str)) {
                C14994c.m68247d("AnrAndNativeAdExceptionCollector", "CrashFilter excludeTags element className=" + className + " exclude tag=" + str);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m69627v(@NonNull Throwable th) {
        ArrayList arrayList = new ArrayList(5);
        for (int i = 0; i < 5; i++) {
            arrayList.add(th.getStackTrace());
            th = th.getCause();
            if (th == null) {
                break;
            }
        }
        return m69619O(arrayList);
    }

    /* JADX INFO: renamed from: go */
    private static boolean m69623go(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return m69624gp(str) || str.startsWith("ksad-") || str.startsWith("filedownloader serial thread");
    }

    /* JADX INFO: renamed from: gp */
    private static boolean m69624gp(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("kwad.kwadsdk")) {
            return false;
        }
        C14994c.m68247d("CrashFilter", "needReportByThreadStr:" + str);
        return true;
    }

    /* JADX INFO: renamed from: gq */
    public static boolean m69625gq(String str) {
        if (m69623go(str) || C14377i.m66278cA(str)) {
            return true;
        }
        Set<String> set = ben;
        if (set == null || !set.contains(str)) {
            return false;
        }
        C14994c.m68247d("CrashFilter", "needReportByThreadName:" + str);
        return true;
    }

    /* JADX INFO: renamed from: gr */
    public static boolean m69626gr(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArrM69697Qe = C15267e.m69696Qd().m69697Qe();
        if (strArrM69697Qe == null || strArrM69697Qe.length == 0) {
            return true;
        }
        boolean zContains = false;
        for (String str2 : strArrM69697Qe) {
            zContains = str.contains(str2);
            if (zContains) {
                break;
            }
        }
        if (zContains) {
            for (String str3 : C15267e.m69696Qd().m69698Qf()) {
                if (str.contains(str3)) {
                    return false;
                }
            }
        }
        return zContains;
    }
}
