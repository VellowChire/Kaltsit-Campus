package com.baidu.mobads.sdk.internal;

import android.util.Log;
import androidx.annotation.NonNull;
import com.baidu.mobads.sdk.internal.C5719az;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ax */
/* JADX INFO: loaded from: classes2.dex */
public class C5717ax extends C5719az.a {

    /* JADX INFO: renamed from: a */
    public static final String f21120a = "local";

    /* JADX INFO: renamed from: b */
    private static final int f21121b = 4000;

    /* JADX INFO: renamed from: c */
    private static final int f21122c = 23;

    /* JADX INFO: renamed from: d */
    private static final int f21123d = 5;

    /* JADX INFO: renamed from: e */
    private static final Pattern f21124e = Pattern.compile("(\\$\\d+)+$");

    /* JADX INFO: renamed from: f */
    private static final char f21125f = 9556;

    /* JADX INFO: renamed from: g */
    private static final char f21126g = 9562;

    /* JADX INFO: renamed from: h */
    private static final char f21127h = 9567;

    /* JADX INFO: renamed from: i */
    private static final char f21128i = 9553;

    /* JADX INFO: renamed from: j */
    private static final String f21129j = "════════════════════════════════════════════";

    /* JADX INFO: renamed from: k */
    private static final String f21130k = "------------------------------------------";

    /* JADX INFO: renamed from: l */
    private static final String f21131l = "╔════════════════════════════════════════════════════════════════════════════════════════";

    /* JADX INFO: renamed from: m */
    private static final String f21132m = "╚════════════════════════════════════════════════════════════════════════════════════════";

    /* JADX INFO: renamed from: n */
    private static final String f21133n = "╟------------------------------------------------------------------------------------";

    @Override // com.baidu.mobads.sdk.internal.C5719az.a
    @NonNull
    /* JADX INFO: renamed from: a */
    public String mo18066a() {
        return "local";
    }

    /* JADX INFO: renamed from: a */
    public String m18070a(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        Matcher matcher = f21124e.matcher(className);
        if (matcher.find()) {
            className = matcher.replaceAll("");
        }
        String strSubstring = className.substring(className.lastIndexOf(46) + 1);
        strSubstring.length();
        return strSubstring;
    }

    @Override // com.baidu.mobads.sdk.internal.C5719az.a
    /* JADX INFO: renamed from: b */
    public final String mo18071b() {
        String strMo18071b = super.mo18071b();
        if (strMo18071b != null) {
            return strMo18071b;
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace.length <= 5) {
            return "";
        }
        return m18070a(stackTrace[5]);
    }

    @Override // com.baidu.mobads.sdk.internal.C5719az.a
    /* JADX INFO: renamed from: a */
    public void mo18067a(int i, String str, String str2, Throwable th) {
        int iMin;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("当前线程：");
            sb.append(Thread.currentThread().getName());
            sb.append(";  ");
            sb.append("调用位置：");
            sb.append(m18072c());
            sb.append(";  ");
            sb.append("打印消息：");
            if (str2.length() > 4000) {
                ArrayList arrayList = new ArrayList();
                int length = str2.length();
                int i2 = 0;
                while (i2 < length) {
                    int iIndexOf = str2.indexOf(10, i2);
                    if (iIndexOf == -1) {
                        iIndexOf = length;
                    }
                    while (true) {
                        iMin = Math.min(iIndexOf, i2 + 4000);
                        arrayList.add(str2.substring(i2, iMin));
                        if (iMin >= iIndexOf) {
                            break;
                        } else {
                            i2 = iMin;
                        }
                    }
                    i2 = iMin + 1;
                }
                for (String str3 : (String[]) arrayList.toArray(new String[arrayList.size()])) {
                    m18069a(i, str, sb.toString() + str3);
                }
                return;
            }
            sb.append(str2);
            m18069a(i, str, sb.toString());
        } catch (Throwable th2) {
            m18069a(6, str, th2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m18069a(int i, String str, String str2) {
        if (i == 7) {
            Log.wtf(str, str2);
        } else {
            Log.println(i, str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public String m18072c() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        boolean z = false;
        int i = 0;
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            Matcher matcher = f21124e.matcher(className);
            if (matcher.find()) {
                className = matcher.replaceAll("");
            }
            if (!className.equals(C5719az.class.getName()) && !className.equals(C5743bv.class.getName())) {
                if (z) {
                    break;
                }
            } else {
                z = true;
            }
            i++;
        }
        return "   (" + stackTrace[i].getFileName() + SymbolExpUtil.SYMBOL_COLON + stackTrace[i].getLineNumber() + ")# " + stackTrace[i].getMethodName();
    }
}
