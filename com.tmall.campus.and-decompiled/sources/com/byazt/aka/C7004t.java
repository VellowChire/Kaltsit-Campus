package com.byazt.aka;

import com.byazt.p423hv.C8169t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10172w;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.aka.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 524, 15})
public class C7004t {
    /* JADX INFO: renamed from: vf */
    public static C10172w m26928vf(C8169t c8169t) {
        if (c8169t == null) {
            return null;
        }
        C10172w c10172w = new C10172w();
        c10172w.m49645vf(c8169t.m36993a());
        c10172w.m49637dt(c8169t.m36999w());
        c10172w.m49635a(c8169t.m36997t());
        c10172w.m49642t(c8169t.m36994dt());
        c10172w.m49644vf(c8169t.m36995i());
        c10172w.m49639i(c8169t.m36996mj());
        c10172w.m49646vf(c8169t.m36998vf());
        return c10172w;
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, String> m26929vf(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue().toString());
            }
        }
        return map2;
    }
}
