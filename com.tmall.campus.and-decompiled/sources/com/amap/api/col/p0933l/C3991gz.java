package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.android.dinamicx.DXRenderPipeline;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.gz */
/* JADX INFO: compiled from: NativeCrashHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3991gz {

    /* JADX INFO: renamed from: com.amap.api.col.3l.gz$a */
    /* JADX INFO: compiled from: NativeCrashHandler.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static C3991gz f7148a = new C3991gz();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m4816a(Context context, String str, String str2, List<C3956fr> list, boolean z, C3956fr c3956fr) {
        String string;
        C3956fr c3956fr2 = null;
        if (str2 != null) {
            for (Thread thread : Thread.getAllStackTraces().keySet()) {
                if (thread != null && !TextUtils.isEmpty(thread.getName()) && (str2.contains(thread.getName()) || thread.getName().contains(str2))) {
                    StackTraceElement[] stackTrace = thread.getStackTrace();
                    if (stackTrace == null) {
                        string = "";
                    } else {
                        StringBuffer stringBuffer = new StringBuffer();
                        for (StackTraceElement stackTraceElement : stackTrace) {
                            stringBuffer.append("at ");
                            stringBuffer.append(stackTraceElement);
                            stringBuffer.append("<br />");
                        }
                        string = stringBuffer.toString();
                    }
                }
            }
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            int i = 0;
            loop2: while (true) {
                if (list == null || i >= list.size()) {
                    break;
                }
                C3956fr c3956fr3 = list.get(i);
                if (c3956fr3 != null) {
                    String[] strArrM4511f = c3956fr3.m4511f();
                    for (String str3 : strArrM4511f) {
                        if (!TextUtils.isEmpty(strArrM4511f[i]) && string.contains(str3)) {
                            c3956fr2 = c3956fr3;
                            break loop2;
                        }
                    }
                }
                i++;
            }
        }
        if (z && c3956fr2 == null) {
            return false;
        }
        String str4 = str + "<br />" + string;
        if (str2 == null) {
            str2 = "";
        }
        String[] strArr = {"AMapPboRenderThread", "GLThread", "AMapGlRenderThread", "AMapThreadUtil", "GNaviMap", "main"};
        JSONArray jSONArray = new JSONArray();
        for (Thread thread2 : Thread.getAllStackTraces().keySet()) {
            if (thread2 != null && !str2.equals(thread2.getName())) {
                for (int i2 = 0; i2 < 6; i2++) {
                    String str5 = strArr[i2];
                    String name = thread2.getName();
                    if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(name) && ((str5.contains(name) || name.contains(str5)) && m4815a(thread2) != null)) {
                        jSONArray.put(m4815a(thread2));
                    }
                }
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("crashStack", str4);
            jSONObject.put("backStacks", jSONArray);
        } catch (Throwable unused) {
        }
        String string2 = jSONObject.toString();
        if (TextUtils.isEmpty(string2)) {
            return false;
        }
        if (z || c3956fr2 != null) {
            C3987gv.m4782a(context, c3956fr2, string2, "NATIVE_CRASH_CLS_NAME", "NATIVE_CRASH_MHD_NAME");
            return true;
        }
        C3987gv.m4787b(context, c3956fr, string2, "NATIVE_APP_CRASH_CLS_NAME", "NATIVE_CRASH_MHD_NAME");
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m4815a(Thread thread) {
        if (thread == null || thread.getStackTrace() == null) {
            return null;
        }
        StackTraceElement[] stackTrace = thread.getStackTrace();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("threadId", thread.getId());
            jSONObject.put(DXRenderPipeline.THREAD_NAME, thread.getName());
            jSONObject.put("threadGroup", thread.getThreadGroup());
            StringBuffer stringBuffer = new StringBuffer();
            for (StackTraceElement stackTraceElement : stackTrace) {
                stringBuffer.append(stackTraceElement);
                stringBuffer.append("<br />");
            }
            jSONObject.put("stacks", stringBuffer.toString());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
