package com.byazt.p815zl;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.zl.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_MALDETECT_UNSUPPORTED, 71})
public class C11085dt {

    /* JADX INFO: renamed from: vf */
    public static Map<String, C11084a> f50833vf = new HashMap();

    /* JADX INFO: renamed from: vf */
    public static void m54096vf(List<C11084a> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (C11084a c11084a : list) {
            if (c11084a != null) {
                f50833vf.put(c11084a.m54094vf(), c11084a);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C11084a m54095vf(String str) {
        return f50833vf.get(str);
    }
}
