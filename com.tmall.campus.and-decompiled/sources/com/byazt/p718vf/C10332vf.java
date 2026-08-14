package com.byazt.p718vf;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.vf.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 16, 16})
public class C10332vf {

    /* JADX INFO: renamed from: vf */
    public ConcurrentHashMap<String, Object> f46940vf = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: vf */
    public void m50472vf(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.f46940vf.put(str, str2);
    }

    /* JADX INFO: renamed from: vf */
    public String m50470vf(String str) {
        return m50468a(str, "");
    }

    /* JADX INFO: renamed from: a */
    private String m50468a(String str, String str2) {
        return (str == null || !this.f46940vf.containsKey(str)) ? str2 : (String) this.f46940vf.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m50471vf(String str, int i) {
        if (str != null) {
            this.f46940vf.put(str, Integer.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: a */
    public int m50469a(String str) {
        return m50467a(str, 0);
    }

    /* JADX INFO: renamed from: a */
    private int m50467a(String str, int i) {
        return (str == null || !this.f46940vf.containsKey(str)) ? i : ((Integer) this.f46940vf.get(str)).intValue();
    }
}
