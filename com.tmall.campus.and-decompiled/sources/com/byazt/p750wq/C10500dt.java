package com.byazt.p750wq;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.wbk.InterfaceC10408t;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.wq.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 989, 71})
public class C10500dt {

    /* JADX INFO: renamed from: vf */
    public static Map<String, InterfaceC10408t> f47968vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10408t m51409vf(String str) {
        if (!C10501i.m51414i(str)) {
            return null;
        }
        InterfaceC10408t interfaceC10408t = f47968vf.get(str);
        if (interfaceC10408t != null) {
            return interfaceC10408t;
        }
        C10502t c10502t = new C10502t(str);
        f47968vf.put(str, c10502t);
        return c10502t;
    }

    /* JADX INFO: renamed from: vf */
    public static Set<String> m51410vf() {
        return f47968vf.keySet();
    }
}
