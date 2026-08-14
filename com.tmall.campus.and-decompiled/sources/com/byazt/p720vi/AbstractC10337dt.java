package com.byazt.p720vi;

import android.text.TextUtils;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.C7898l;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p809zf.C11065a;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.byazt.vi.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 429, 71})
public abstract class AbstractC10337dt {

    /* JADX INFO: renamed from: a */
    public Object f46968a;

    /* JADX INFO: renamed from: t */
    public C7898l f46972t;

    /* JADX INFO: renamed from: vf */
    public Map<String, Object> f46973vf;

    /* JADX INFO: renamed from: dt */
    public String f46969dt = null;

    /* JADX INFO: renamed from: i */
    public final Map<String, String> f46970i = new HashMap();

    /* JADX INFO: renamed from: w */
    public String f46974w = null;

    /* JADX INFO: renamed from: mj */
    public boolean f46971mj = false;

    /* JADX INFO: renamed from: vf */
    public abstract C11065a mo50499vf();

    public AbstractC10337dt(C7898l c7898l) {
        this.f46972t = c7898l;
        m50503a(UUID.randomUUID().toString());
    }

    /* JADX INFO: renamed from: vf */
    public void m50510vf(String str) {
        this.f46974w = str;
    }

    /* JADX INFO: renamed from: a */
    public void m50504a(String str, String str2) {
        this.f46970i.put(str, str2);
    }

    /* JADX INFO: renamed from: dt */
    public void m50506dt(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f46970i.put(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m50503a(String str) {
        this.f46969dt = str;
    }

    /* JADX INFO: renamed from: a */
    public String m50502a() {
        return this.f46969dt;
    }

    /* JADX INFO: renamed from: t */
    public Map<String, Object> m50508t() {
        return this.f46973vf;
    }

    /* JADX INFO: renamed from: i */
    public void m50507i(Map<String, Object> map) {
        this.f46973vf = map;
    }

    /* JADX INFO: renamed from: dt */
    public Object m50505dt() {
        return this.f46968a;
    }

    /* JADX INFO: renamed from: vf */
    public void m50509vf(AbstractC7894h.vf vfVar) {
        if (vfVar != null && this.f46970i.size() > 0) {
            for (Map.Entry<String, String> entry : this.f46970i.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    vfVar.m34919a(key, value);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50511vf(boolean z) {
        this.f46971mj = z;
    }
}
