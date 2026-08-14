package com.alipay.sdk.p048m.p054c0;

import com.alipay.sdk.p048m.p062g0.InterfaceC3696a;
import com.alipay.sdk.p048m.p092z.C3800b;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.c0.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3667b {

    /* JADX INFO: renamed from: a */
    public File f4955a;

    /* JADX INFO: renamed from: b */
    public InterfaceC3696a f4956b;

    public C3667b(String str, InterfaceC3696a interfaceC3696a) {
        this.f4955a = null;
        this.f4956b = null;
        this.f4955a = new File(str);
        this.f4956b = interfaceC3696a;
    }

    /* JADX INFO: renamed from: a */
    public static String m2480a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "id");
            jSONObject.put("error", str);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized void m2482b() {
        try {
            File file = this.f4955a;
            if (file == null) {
                return;
            }
            if (file.exists() && this.f4955a.isDirectory() && this.f4955a.list().length != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : this.f4955a.list()) {
                    arrayList.add(str);
                }
                Collections.sort(arrayList);
                String str2 = (String) arrayList.get(arrayList.size() - 1);
                int size = arrayList.size();
                if (str2.equals(new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log")) {
                    if (arrayList.size() < 2) {
                        return;
                    }
                    str2 = (String) arrayList.get(arrayList.size() - 2);
                    size--;
                }
                if (!this.f4956b.logCollect(m2480a(C3800b.m3155a(this.f4955a.getAbsolutePath(), str2)))) {
                    size--;
                }
                for (int i = 0; i < size; i++) {
                    new File(this.f4955a, (String) arrayList.get(i)).delete();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2483a() {
        new Thread(new RunnableC3668c(this)).start();
    }
}
