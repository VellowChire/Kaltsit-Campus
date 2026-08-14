package com.byazt.p699ui;

import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p364fe.C7762a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.p817zn.C11149yz;

/* JADX INFO: renamed from: com.byazt.ui.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_UNSUPPORTED, 63})
public class C10218a {
    /* JADX INFO: renamed from: vf */
    public C7762a m49878vf(String str, String str2) {
        try {
            return C11149yz.m54701vf(C10726dt.m52709vf(str, "full_reward_adslot").get(str2, (String) null), str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49879vf(String str, C7762a c7762a) {
        if (c7762a != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                C10726dt.m52709vf(c7762a.m34116s(), "full_reward_adslot").put(str, C11149yz.m54703vf(c7762a, str).toString());
            } catch (Throwable unused) {
            }
        }
    }
}
