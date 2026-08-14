package com.byazt.p582pf;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.pf.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_LBSRISK_INIT_WUA_FAILED, 16})
public class C9455vf {

    /* JADX INFO: renamed from: a */
    public static Map<String, Map<String, Object>> f42153a = new HashMap();

    /* JADX INFO: renamed from: vf */
    public static volatile C9455vf f42154vf;

    private C9455vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C9455vf m45130vf() {
        if (f42154vf != null) {
            return f42154vf;
        }
        synchronized (C9455vf.class) {
            try {
                if (f42154vf != null) {
                    return f42154vf;
                }
                C9455vf c9455vf = new C9455vf();
                f42154vf = c9455vf;
                return c9455vf;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, Object> m45131vf(String str) {
        Map<String, Object> map = f42153a.get(str);
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap();
        f42153a.put(str, map2);
        return map2;
    }
}
