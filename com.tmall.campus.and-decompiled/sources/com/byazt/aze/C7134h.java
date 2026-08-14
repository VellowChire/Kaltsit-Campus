package com.byazt.aze;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.aze.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, 417})
public final class C7134h {
    /* JADX INFO: renamed from: vf */
    public static String m29155vf(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            m29156vf(stackTraceElement, sb);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static StringBuilder m29156vf(StackTraceElement stackTraceElement, StringBuilder sb) {
        String className = stackTraceElement.getClassName();
        sb.append("  at ");
        sb.append(className);
        sb.append(".");
        sb.append(stackTraceElement.getMethodName());
        sb.append("(");
        sb.append(stackTraceElement.getFileName());
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(stackTraceElement.getLineNumber());
        sb.append(")\n");
        return sb;
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static String m29154vf(@NonNull Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            if (m29153t(th)) {
                m29159vf(th, printWriter);
            } else {
                th.printStackTrace(printWriter);
            }
            String string = stringWriter.toString();
            printWriter.close();
            return string;
        } catch (Exception unused) {
            printWriter.close();
            return "";
        } catch (Throwable th2) {
            printWriter.close();
            throw th2;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    public static JSONObject m29157vf(String str) {
        try {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            JSONObject jSONObject = new JSONObject();
            if (allStackTraces == null) {
                return null;
            }
            jSONObject.put("thread_all_count", allStackTraces.size());
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
                JSONObject jSONObject2 = new JSONObject();
                Thread key = entry.getKey();
                String name = key.getName();
                if (!m29151a(name) && (str == null || (!str.equals(name) && !name.startsWith(str) && !name.endsWith(str)))) {
                    jSONObject2.put(CrashHianalyticsData.THREAD_NAME, key.getName() + "(" + key.getId() + ")");
                    StackTraceElement[] value = entry.getValue();
                    if (value != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (StackTraceElement stackTraceElement : value) {
                            jSONArray2.put(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "(" + stackTraceElement.getLineNumber() + ")");
                        }
                        jSONObject2.put("thread_stack", jSONArray2);
                        if (jSONArray2.length() > 0) {
                        }
                    }
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("thread_stacks", jSONArray);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m29151a(String str) {
        Set<String> setM29162vf = C7135i.m29162vf();
        if (setM29162vf.contains(str)) {
            return true;
        }
        for (String str2 : setM29162vf) {
            if (!TextUtils.isEmpty(str) && str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m29152a(Throwable th) {
        if (th == null) {
            return false;
        }
        int i = 0;
        while (th != null) {
            if (th instanceof OutOfMemoryError) {
                return true;
            }
            if (i > 20) {
                return false;
            }
            i++;
            try {
                th = th.getCause();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.byazt.aze.h$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 431, MediaPlayer.MEDIA_PLAYER_OPTION_FORCE_CLOSE_CODEC})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public final PrintWriter f29795vf;

        public vf(PrintWriter printWriter) {
            this.f29795vf = printWriter;
        }

        /* JADX INFO: renamed from: vf */
        public Object m29160vf() {
            return this.f29795vf;
        }

        /* JADX INFO: renamed from: vf */
        public void m29161vf(Object obj) {
            this.f29795vf.println(obj);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m29159vf(Throwable th, PrintWriter printWriter) {
        if (th == null || printWriter == null) {
            return;
        }
        vf vfVar = new vf(printWriter);
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.add(th);
        synchronized (vfVar.m29160vf()) {
            try {
                vfVar.m29161vf(th);
                StackTraceElement[] stackTrace = th.getStackTrace();
                int length = stackTrace.length;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    StackTraceElement stackTraceElement = stackTrace[i];
                    if (i2 > 256) {
                        vfVar.m29161vf("\t... skip " + (stackTrace.length - i2) + " lines");
                        break;
                    }
                    vfVar.m29161vf("\tat " + stackTraceElement);
                    i2++;
                    i++;
                }
                for (Throwable th2 : th.getSuppressed()) {
                    m29158vf(th2, vfVar, stackTrace, "Suppressed: ", "\t", setNewSetFromMap);
                }
                Throwable cause = th.getCause();
                if (cause != null) {
                    m29158vf(cause, vfVar, stackTrace, "Caused by: ", "", setNewSetFromMap);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m29158vf(Throwable th, vf vfVar, StackTraceElement[] stackTraceElementArr, String str, String str2, Set<Throwable> set) {
        if (set.contains(th)) {
            vfVar.m29161vf("\t[CIRCULAR REFERENCE:" + th + "]");
            return;
        }
        set.add(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        int iMin = Math.min(stackTrace.length, 256);
        int i = iMin - 1;
        int i2 = i;
        for (int iMin2 = Math.min(stackTraceElementArr.length, 256) - 1; i2 >= 0 && iMin2 >= 0 && stackTrace[i2].equals(stackTraceElementArr[iMin2]); iMin2--) {
            i2--;
        }
        int i3 = i - i2;
        vfVar.m29161vf(str2 + str + th);
        for (int i4 = 0; i4 <= i2; i4++) {
            vfVar.m29161vf(str2 + "\tat " + stackTrace[i4]);
        }
        if (iMin < stackTrace.length) {
            vfVar.m29161vf("\t... skip " + (stackTrace.length - iMin) + " lines");
        }
        if (i3 != 0) {
            vfVar.m29161vf(str2 + "\t... " + i3 + " more");
        }
        for (Throwable th2 : th.getSuppressed()) {
            m29158vf(th2, vfVar, stackTrace, "Suppressed: ", str2 + "\t", set);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            m29158vf(cause, vfVar, stackTrace, "Caused by: ", str2, set);
        }
    }

    /* JADX INFO: renamed from: t */
    private static boolean m29153t(Throwable th) {
        int i = 0;
        while (th != null) {
            if (th instanceof StackOverflowError) {
                return true;
            }
            if (i > 20) {
                return false;
            }
            th = th.getCause();
            i++;
        }
        return false;
    }
}
