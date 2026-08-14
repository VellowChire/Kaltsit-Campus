package com.alipay.sdk.p048m.p054c0;

import com.alipay.sdk.p048m.p092z.C3799a;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.alipay.sdk.m.c0.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3669d {

    /* JADX INFO: renamed from: a */
    public static String f4958a = "";

    /* JADX INFO: renamed from: b */
    public static String f4959b = "";

    /* JADX INFO: renamed from: c */
    public static String f4960c = "";

    /* JADX INFO: renamed from: a */
    public static synchronized void m2484a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        m2487a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2485a(String str, String str2, String str3) {
        f4958a = str;
        f4959b = str2;
        f4960c = str3;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2486a(Throwable th) {
        String string;
        try {
            ArrayList arrayList = new ArrayList();
            if (th != null) {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                string = stringWriter.toString();
            } else {
                string = "";
            }
            arrayList.add(string);
            m2487a(arrayList);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2487a(List<String> list) {
        try {
            if (!C3799a.m3146a(f4959b) && !C3799a.m3146a(f4960c)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(f4960c);
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    stringBuffer.append(", " + it.next());
                }
                stringBuffer.append("\n");
                try {
                    File file = new File(f4958a);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(f4958a, f4959b);
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    FileWriter fileWriter = ((long) stringBuffer.length()) + file2.length() <= 51200 ? new FileWriter(file2, true) : new FileWriter(file2);
                    fileWriter.write(stringBuffer.toString());
                    fileWriter.flush();
                    fileWriter.close();
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
