package com.smartdigimkt.p1442y4;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4556f;
import com.smartdigimkt.p1399r4.C18806c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.C19229g;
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

/* JADX INFO: renamed from: com.smartdigimkt.y4.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C19248l implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: c */
    public static volatile C19248l f71007c = null;

    /* JADX INFO: renamed from: d */
    public static volatile boolean f71008d = false;

    /* JADX INFO: renamed from: a */
    public Thread.UncaughtExceptionHandler f71009a;

    /* JADX INFO: renamed from: b */
    public final Context f71010b;

    public C19248l(Context context) {
        this.f71010b = context;
    }

    /* JADX INFO: renamed from: a */
    public final String m78344a() {
        try {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            HashMap map = new HashMap(4);
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it = allStackTraces.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                Thread key = it.next().getKey();
                if (key.getName().startsWith("sdm")) {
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
                jSONObject.put("sdm_thread_count", i);
                try {
                    ActivityManager activityManager = (ActivityManager) this.f71010b.getSystemService("activity");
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

    /* JADX INFO: renamed from: b */
    public final void m78346b(Throwable th) {
        String strGroup;
        String str = "";
        try {
            String strM78343a = m78343a(th);
            C19181a c19181aM78058a = C19111d.m78055c().m78058a();
            if (c19181aM78058a != null) {
                if (c19181aM78058a.f70686z == 0) {
                    return;
                }
                String str2 = c19181aM78058a.f70630A;
                if (!TextUtils.isEmpty(str2)) {
                    JSONArray jSONArray = new JSONArray(str2);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        if (!strM78343a.contains(jSONArray.optString(i))) {
                        }
                    }
                    return;
                }
            } else if (!strM78343a.contains("com.sdm")) {
                return;
            }
            try {
                Matcher matcher = Pattern.compile(".*?(Exception|Error|Death)", 2).matcher(strM78343a);
                strGroup = matcher.find() ? matcher.group(0) : "";
            } catch (Exception unused) {
            }
            try {
                if (!TextUtils.isEmpty(strGroup)) {
                    strGroup = strGroup.replaceAll("Caused by:", "").replaceAll(TextNode.PADDING_TEXT, "");
                }
            } catch (Exception unused2) {
                str = strGroup;
                strGroup = str;
            }
            String strM78342a = m78342a(strM78343a);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("crash_type", URLEncoder.encode(strGroup));
            jSONObject.put("crash_msg", URLEncoder.encode(m78344a() + "\n" + strM78343a));
            jSONObject.put(C4556f.f11235c, C19229g.m78213f().m78227g());
            jSONObject.put("crash_sdk_type", strM78342a);
            String str3 = System.currentTimeMillis() + "_crash";
            Context context = this.f71010b;
            String string = jSONObject.toString();
            if (context == null) {
                return;
            }
            C18806c.m77581a().m77582a(context, "sdm_adx_rp_crash").mo77578a(str3, string, 2);
        } catch (Throwable unused3) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th != null) {
            try {
                if (f71008d) {
                    return;
                }
                f71008d = true;
                m78346b(th);
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f71009a;
                if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this || (uncaughtExceptionHandler instanceof C19248l)) {
                    return;
                }
                uncaughtExceptionHandler.uncaughtException(thread, th);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m78345b() {
        Map all;
        Context context;
        Context context2 = this.f71010b;
        if (context2 == null) {
            all = null;
        } else {
            try {
                all = C18806c.m77581a().m77582a(context2, "sdm_adx_rp_crash").getAll();
                if (all == null) {
                    all = new HashMap();
                }
            } catch (Throwable unused) {
                all = null;
            }
        }
        Iterator it = all.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String string = next != null ? next.toString() : "";
            if (!TextUtils.isEmpty(string)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    AbstractC19029h.m77935a(jSONObject.optString("crash_type"), jSONObject.optString("crash_msg"), jSONObject.optString(C4556f.f11235c), jSONObject.optString("crash_sdk_type"));
                } catch (Exception unused2) {
                }
            }
        }
        if (all.size() <= 0 || (context = this.f71010b) == null) {
            return;
        }
        try {
            C18806c.m77581a().m77582a(context, "sdm_adx_rp_crash").clear();
        } catch (Throwable unused3) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m78343a(Throwable th) throws Throwable {
        PrintWriter printWriter;
        StringWriter stringWriter;
        StringWriter stringWriter2 = null;
        if (th == null) {
            return "";
        }
        try {
            for (Throwable th2 = new Throwable(AbstractC19246j.m78316a(), th); th2 != null; th2 = th2.getCause()) {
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

    /* JADX INFO: renamed from: a */
    public static String m78342a(String str) {
        if (!TextUtils.isEmpty(str) && str.contains("com.sdm")) {
            try {
                for (String str2 : str.split("Caused by:")) {
                    if (str2.contains("com.sdm")) {
                        String[] strArrSplit = str2.split("\\n");
                        for (int i = 0; i < strArrSplit.length; i++) {
                            if (strArrSplit[i].contains("com.sdm") && i <= 4) {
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
