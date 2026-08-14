package com.anythink.core.common.p117d;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.d.j */
/* JADX INFO: loaded from: classes2.dex */
public class C4560j implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: d */
    private static volatile C4560j f11612d = null;

    /* JADX INFO: renamed from: i */
    private static final String f11613i = "0";

    /* JADX INFO: renamed from: j */
    private static final String f11614j = "1";

    /* JADX INFO: renamed from: k */
    private static final int f11615k = 4;

    /* JADX INFO: renamed from: l */
    private static volatile boolean f11616l = false;

    /* JADX INFO: renamed from: b */
    private Thread.UncaughtExceptionHandler f11618b;

    /* JADX INFO: renamed from: c */
    private Context f11619c;

    /* JADX INFO: renamed from: e */
    private final String f11620e = "crash_type";

    /* JADX INFO: renamed from: f */
    private final String f11621f = "crash_msg";

    /* JADX INFO: renamed from: g */
    private final String f11622g = C4556f.f11235c;

    /* JADX INFO: renamed from: h */
    private final String f11623h = "crash_sdk_type";

    /* JADX INFO: renamed from: a */
    String f11617a = "com.anythink";

    /* JADX INFO: renamed from: a */
    public static C4560j m8119a(Context context) {
        if (f11612d == null) {
            synchronized (C4560j.class) {
                try {
                    if (f11612d == null) {
                        f11612d = new C4560j(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11612d;
    }

    private C4560j(Context context) {
        this.f11619c = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m8127a() {
        C5263b c5263bM15374b = C5265d.m15352a(this.f11619c).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b == null || c5263bM15374b.m15174A() != 0) {
            try {
                Map<String, ?> mapM14313b = C5173ad.m14313b(this.f11619c, C4570t.b.f11859e);
                Iterator<?> it = mapM14313b.values().iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    String string = next != null ? next.toString() : "";
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            JSONObject jSONObject = new JSONObject(string);
                            C5160f.m14181b(jSONObject.optString("crash_type"), jSONObject.optString("crash_msg"), jSONObject.optString(C4556f.f11235c), jSONObject.optString("crash_sdk_type"));
                        } catch (Exception unused) {
                        }
                    }
                }
                if (mapM14313b.size() > 0) {
                    C5173ad.m14305a(this.f11619c, C4570t.b.f11859e);
                }
                if (!(Thread.getDefaultUncaughtExceptionHandler() instanceof C4560j)) {
                    this.f11618b = Thread.getDefaultUncaughtExceptionHandler();
                }
                Thread.setDefaultUncaughtExceptionHandler(this);
            } catch (Exception unused2) {
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (th != null) {
            try {
                if (f11616l) {
                    return;
                }
                f11616l = true;
                try {
                    String strM8124b = m8124b(th);
                    if (m8121a(strM8124b)) {
                        String strM8123b = m8123b(strM8124b);
                        String strM8125c = m8125c(strM8124b);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("crash_type", URLEncoder.encode(strM8123b));
                        jSONObject.put("crash_msg", URLEncoder.encode(m8122b() + "\n" + strM8124b));
                        jSONObject.put(C4556f.f11235c, C4569s.m8182b().m8338r());
                        jSONObject.put("crash_sdk_type", strM8125c);
                        C5173ad.m14309a(this.f11619c, C4570t.b.f11859e, System.currentTimeMillis() + "_crash", jSONObject.toString());
                    }
                } catch (Throwable unused) {
                }
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f11618b;
                if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this || (uncaughtExceptionHandler instanceof C4560j)) {
                    return;
                }
                uncaughtExceptionHandler.uncaughtException(thread, th);
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8120a(Throwable th) {
        try {
            String strM8124b = m8124b(th);
            if (m8121a(strM8124b)) {
                String strM8123b = m8123b(strM8124b);
                String strM8125c = m8125c(strM8124b);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("crash_type", URLEncoder.encode(strM8123b));
                jSONObject.put("crash_msg", URLEncoder.encode(m8122b() + "\n" + strM8124b));
                jSONObject.put(C4556f.f11235c, C4569s.m8182b().m8338r());
                jSONObject.put("crash_sdk_type", strM8125c);
                C5173ad.m14309a(this.f11619c, C4570t.b.f11859e, System.currentTimeMillis() + "_crash", jSONObject.toString());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private String m8122b() {
        try {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            HashMap map = new HashMap(4);
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it = allStackTraces.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                Thread key = it.next().getKey();
                if (key.getName().startsWith("anythink")) {
                    String str = key.getName() + "-" + key.getState();
                    if (map.containsKey(str)) {
                        map.put(str, Integer.valueOf(((Integer) map.get(str)).intValue() + 1));
                    } else {
                        map.put(str, 1);
                    }
                    i++;
                }
            }
            try {
                JSONObject jSONObject = new JSONObject((Map<?, ?>) map);
                jSONObject.put("anythink_thread_count", i);
                try {
                    ActivityManager activityManager = (ActivityManager) this.f11619c.getSystemService("activity");
                    Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()});
                    if (processMemoryInfo.length > 0) {
                        jSONObject.put("app_memory", (processMemoryInfo[0].getTotalPss() / 1024) + "MB");
                    }
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    jSONObject.put("sys_total_memory", (memoryInfo.totalMem / 1048576) + "MB");
                    jSONObject.put("sys_avail_memory", (memoryInfo.availMem / 1048576) + "MB");
                } catch (Throwable unused) {
                }
                return jSONObject.toString();
            } catch (Throwable th) {
                return th.getMessage();
            }
        } catch (Throwable th2) {
            return th2.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m8121a(String str) {
        C5263b c5263bM15374b = C5265d.m15352a(this.f11619c).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b != null) {
            if (c5263bM15374b.m15174A() == 0) {
                return false;
            }
            String strM15176C = c5263bM15374b.m15176C();
            try {
                if (TextUtils.isEmpty(strM15176C)) {
                    return true;
                }
                JSONArray jSONArray = new JSONArray(strM15176C);
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (str.contains(jSONArray.optString(i))) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        } else if (str.contains(this.f11617a)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private void m8126c() {
        Map<String, ?> mapM14313b = C5173ad.m14313b(this.f11619c, C4570t.b.f11859e);
        Iterator<?> it = mapM14313b.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String string = next != null ? next.toString() : "";
            if (!TextUtils.isEmpty(string)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    C5160f.m14181b(jSONObject.optString("crash_type"), jSONObject.optString("crash_msg"), jSONObject.optString(C4556f.f11235c), jSONObject.optString("crash_sdk_type"));
                } catch (Exception unused) {
                }
            }
        }
        if (mapM14313b.size() > 0) {
            C5173ad.m14305a(this.f11619c, C4570t.b.f11859e);
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m8124b(Throwable th) throws Throwable {
        PrintWriter printWriter;
        StringWriter stringWriter;
        if (th == null) {
            return "";
        }
        StringWriter stringWriter2 = null;
        try {
            for (Throwable th2 = new Throwable(C5201o.m14605a(), th); th2 != null; th2 = th2.getCause()) {
                if (th2 instanceof UnknownHostException) {
                    return "";
                }
            }
            stringWriter = new StringWriter();
            try {
                printWriter = new PrintWriter(stringWriter);
            } catch (Exception unused) {
                printWriter = null;
            } catch (Throwable th3) {
                th = th3;
                printWriter = null;
            }
        } catch (Exception unused2) {
            printWriter = null;
        } catch (Throwable th4) {
            th = th4;
            printWriter = null;
        }
        try {
            th.printStackTrace(printWriter);
            printWriter.flush();
            printWriter.close();
            stringWriter.close();
            String string = stringWriter.toString();
            try {
                stringWriter.close();
                stringWriter.close();
            } catch (Throwable unused3) {
            }
            return string;
        } catch (Exception unused4) {
            stringWriter2 = stringWriter;
            if (stringWriter2 != null) {
                try {
                    stringWriter2.close();
                } catch (Throwable unused5) {
                    return "";
                }
            }
            if (printWriter != null) {
                stringWriter2.close();
            }
            return "";
        } catch (Throwable th5) {
            th = th5;
            stringWriter2 = stringWriter;
            if (stringWriter2 != null) {
                try {
                    stringWriter2.close();
                } catch (Throwable unused6) {
                    throw th;
                }
            }
            if (printWriter != null) {
                stringWriter2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m8123b(String str) {
        String strGroup;
        String str2 = "";
        try {
            Matcher matcher = Pattern.compile(".*?(Exception|Error|Death)", 2).matcher(str);
            if (!matcher.find()) {
                strGroup = "";
            } else {
                strGroup = matcher.group(0);
            }
        } catch (Exception unused) {
        }
        try {
            return !TextUtils.isEmpty(strGroup) ? strGroup.replaceAll("Caused by:", "").replaceAll(TextNode.PADDING_TEXT, "") : strGroup;
        } catch (Exception unused2) {
            str2 = strGroup;
            return str2;
        }
    }

    /* JADX INFO: renamed from: c */
    private String m8125c(String str) {
        String str2 = this.f11617a;
        if (!TextUtils.isEmpty(str) && str.contains(str2)) {
            try {
                for (String str3 : str.split("Caused by:")) {
                    if (str3.contains(str2)) {
                        String[] strArrSplit = str3.split("\\n");
                        for (int i = 0; i < strArrSplit.length; i++) {
                            if (strArrSplit[i].contains(str2) && i <= 4) {
                                return "1";
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return "0";
    }
}
