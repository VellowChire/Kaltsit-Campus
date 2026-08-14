package com.byazt.p444iq;

import com.byazt.p298ce.C7335vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p735wa.C10399vf;
import com.byazt.p775xr.C10823vf;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.byazt.iq.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 776, 15})
public class CallableC8393t implements Callable<C10399vf> {

    /* JADX INFO: renamed from: a */
    public Long f36949a;

    /* JADX INFO: renamed from: vf */
    public final AbstractC8394vf f36950vf;

    public CallableC8393t(AbstractC8394vf abstractC8394vf, Long l) {
        this.f36950vf = abstractC8394vf;
        this.f36949a = l;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public C10399vf call() throws Exception {
        Future futureM30976vf = C7335vf.m30976vf(new Callable<C10399vf>() { // from class: com.byazt.iq.t.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public C10399vf call() throws Exception {
                try {
                    return CallableC8393t.this.f36950vf.m38442vf();
                } catch (Exception e) {
                    C10823vf.m52887a("__kiteFingerTask#future call error " + e.getMessage());
                    return new C10399vf();
                }
            }
        });
        try {
            if (this.f36949a.longValue() > 0) {
                return (C10399vf) futureM30976vf.get(this.f36949a.longValue(), TimeUnit.SECONDS);
            }
            return (C10399vf) futureM30976vf.get();
        } catch (TimeoutException e) {
            C10823vf.m52887a("__kiteFingerTask# collection timed out" + e.getMessage());
            return new C10399vf();
        }
    }
}
