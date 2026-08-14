package com.byazt.p815zl;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.zl.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_MALDETECT_UNSUPPORTED, 88})
public class C11086fo {

    /* JADX INFO: renamed from: vf */
    public static Map<String, C11092mj> f50834vf = new HashMap();

    /* JADX INFO: renamed from: vf */
    public static void m54098vf(List<C11092mj> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (C11092mj c11092mj : list) {
            if (c11092mj != null) {
                f50834vf.put(c11092mj.m54124vf(), c11092mj);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C11092mj m54097vf(String str) {
        return f50834vf.get(str);
    }
}
