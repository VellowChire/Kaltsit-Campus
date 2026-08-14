package com.meishu.sdk.core.loader.strategy;

import android.text.TextUtils;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.loadbean.C15988a;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.strategy.b */
/* JADX INFO: compiled from: PriceFirstStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15990b extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15993e f59944a;

    public C15990b(C15993e c15993e) {
        this.f59944a = c15993e;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        SdkAdInfo sdkAdInfo;
        C15993e c15993e = this.f59944a;
        c15993e.getClass();
        try {
            c15993e.f59971x = true;
            c15993e.m71754f();
            for (int i = 0; i < c15993e.f59954g.size(); i++) {
                C15988a c15988a = c15993e.f59954g.get(i);
                if (c15988a.f59938c != 1 && (sdkAdInfo = c15988a.f59936a) != null) {
                    String err = sdkAdInfo.getErr();
                    if (err.contains("__MS_ERRNO__")) {
                        String strReplace = err.replace("__MS_ERRNO__", "1025").replace("__TIMEOUT__", String.valueOf(10));
                        c15988a.f59936a.setErr(strReplace);
                        if (!TextUtils.isEmpty(strReplace)) {
                            C16063a0.m71815a(c15993e.f59948a.getContext().getApplicationContext(), C16088i0.m71902a(strReplace), new C16087i());
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
