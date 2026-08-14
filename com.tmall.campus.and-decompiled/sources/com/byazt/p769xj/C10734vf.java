package com.byazt.p769xj;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.xj.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1282, 16})
public class C10734vf {

    /* JADX INFO: renamed from: vf */
    public volatile Map<String, InterfaceC10733t> f49144vf = new HashMap();

    /* JADX INFO: renamed from: vf */
    public InterfaceC10733t m52723vf(String str) {
        if (this.f49144vf.containsKey(str) && this.f49144vf.get(str) != null) {
            return this.f49144vf.get(str);
        }
        C10731a c10731a = new C10731a();
        this.f49144vf.put(str, c10731a);
        return c10731a;
    }

    /* JADX INFO: renamed from: vf */
    public void m52724vf(String str, InterfaceC10733t interfaceC10733t) {
        if (!this.f49144vf.containsKey(str) || this.f49144vf.get(str) == null) {
            this.f49144vf.put(str, interfaceC10733t);
        }
    }
}
