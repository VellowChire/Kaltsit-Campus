package com.byazt.p602qc;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.qc.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1769, 16})
public class C9570vf {

    /* JADX INFO: renamed from: vf */
    public static final Map<String, vf> f42943vf = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.byazt.qc.vf$vf */
    public interface vf {
    }

    /* JADX INFO: renamed from: vf */
    public static void m45892vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m45891a(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m45893vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m45891a(str);
    }

    /* JADX INFO: renamed from: a */
    private static vf m45891a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f42943vf.remove(str);
    }
}
