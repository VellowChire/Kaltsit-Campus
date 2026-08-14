package com.byazt.wuu;

import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p386gf.C7966vf;
import com.byazt.p587pl.C9488fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.wuu.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 180, 63})
public class C10555a {
    /* JADX INFO: renamed from: vf */
    public static Class<?> m51551vf(boolean z, C7088k c7088k, boolean z2, Map<String, Object> map) {
        if (C7115tn.m28853i(c7088k)) {
            return TTSevenScreenWebPageActivity.class;
        }
        return (!C7115tn.m28862w(c7088k) || c7088k.m28377s()) ? (C7088k.m28108t(c7088k) && !z && C11136po.m54523mj(c7088k)) ? C9488fo.m45377w(c7088k) ? TTNativePageActivity.class : c7088k.m28377s() ? TTWebPageActivity.class : m51550vf(TTVideoWebPageActivity.class, z2, c7088k, map) : C9488fo.m45377w(c7088k) ? TTNativePageActivity.class : TTWebPageActivity.class : TTVideoWebPageActivity.class;
    }

    /* JADX INFO: renamed from: vf */
    private static Class m51550vf(Class cls, boolean z, C7088k c7088k, Map<String, Object> map) {
        if (!TTVideoWebPageActivity.class.equals(cls) || !z) {
            return cls;
        }
        if (map != null) {
            try {
                C7966vf c7966vf = new C7966vf();
                c7966vf.f34338mj = 100L;
                c7966vf.f34340vf = true;
                c7966vf.f34336dt = C11136po.m54493e(c7088k);
                map.put("multi_process_data", c7966vf.m35517vf().toString());
            } catch (Throwable unused) {
            }
        }
        if (c7088k.m28215gb() == 0) {
            return TTVideoScrollWebPageActivity.class;
        }
        if (c7088k.m28215gb() > 0 && 100 > c7088k.m28215gb()) {
            if (C11136po.m54493e(c7088k)) {
                return TTVideoScrollWebPageActivity.class;
            }
        }
        return cls;
    }
}
