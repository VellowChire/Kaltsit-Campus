package com.kwad.components.p890ad.reward.retryReward;

import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.manager.RewardRetryTaskManager;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.utils.C15600bz;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.retryReward.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13454a {
    @InvokeBy(invokerClass = C15534c.class, methodId = "initModeImplForInvoker")
    public static void register() {
        try {
            if (C15600bz.m71285aE(C15472o.m70427Gs().getApiVersion(), "4.9.20.1")) {
                C15534c.m70662a(RewardRetryTaskManager.class, RewardRetryTaskManagerImpl.class);
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }
}
