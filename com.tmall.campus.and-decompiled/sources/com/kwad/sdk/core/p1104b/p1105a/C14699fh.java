package com.kwad.sdk.core.p1104b.p1105a;

import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.crash.C15260a;
import com.kwad.sdk.crash.message.BackTraceElement;
import com.kwad.sdk.crash.message.Backtrace;
import com.kwad.sdk.crash.message.JavaBackTraceElement;
import com.kwad.sdk.crash.message.NativeBackTraceElement;
import com.kwad.sdk.crash.model.C15286b;
import com.kwad.sdk.crash.model.message.AnrReason;
import com.kwad.sdk.crash.online.monitor.block.BlockEvent;
import com.kwad.sdk.crash.online.monitor.block.C15298d;
import com.kwad.sdk.crash.online.monitor.p1144a.C15290a;
import com.kwad.sdk.crash.online.monitor.p1144a.C15291b;
import com.kwad.sdk.crash.online.monitor.p1144a.C15292c;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.fh */
/* JADX INFO: loaded from: classes5.dex */
public final class C14699fh {
    @InvokeBy(invokerClass = C14757hl.class, methodId = "registerHolder")
    /* JADX INFO: renamed from: LS */
    public static void m67524LS() {
        C14757hl.m67636LT().put(AnrReason.class, new C14593bj());
        C14757hl.m67636LT().put(C15298d.class, new C14618ch());
        C14757hl.m67636LT().put(C15286b.class, new C14682er());
        C14757hl.m67636LT().put(C15290a.class, new C14616cf());
        C14757hl.m67636LT().put(JavaBackTraceElement.class, new C14755hj());
        C14757hl.m67636LT().put(NativeBackTraceElement.class, new C14804je());
        C14757hl.m67636LT().put(C15291b.class, new C14687ew());
        C14757hl.m67636LT().put(BackTraceElement.class, new C14606bw());
        C14757hl.m67636LT().put(C15260a.class, new C14652do());
        C14757hl.m67636LT().put(BlockEvent.C15293a.class, new C14918nk());
        C14757hl.m67636LT().put(C15292c.class, new C14796ix());
        C14757hl.m67636LT().put(BlockEvent.class, new C14617cg());
        C14757hl.m67636LT().put(Backtrace.class, new C14607bx());
    }
}
