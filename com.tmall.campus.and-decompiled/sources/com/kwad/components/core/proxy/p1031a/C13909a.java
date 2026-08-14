package com.kwad.components.core.proxy.p1031a;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.proxy.PageCreateStage;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13909a {
    private String ajo;
    private long ajp;
    private long ajq;
    private long ajr;
    private boolean ajs;

    @Nullable
    private InterfaceC13911c ajt;

    public C13909a(@Nullable InterfaceC13911c interfaceC13911c) {
        this.ajt = interfaceC13911c;
    }

    /* JADX INFO: renamed from: bg */
    public final void m64519bg(String str) {
        this.ajo = str;
    }

    /* JADX INFO: renamed from: R */
    public final void m64517R(long j) {
        this.ajp = j;
        this.ajq = SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: vK */
    public final void m64520vK() {
        if (this.ajs) {
            return;
        }
        this.ajs = true;
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.proxy.a.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13909a.this.ajr = SystemClock.uptimeMillis();
                C13909a.this.report();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m64518a(PageCreateStage pageCreateStage) {
        InterfaceC13911c interfaceC13911c = this.ajt;
        if (interfaceC13911c != null) {
            interfaceC13911c.onCreateStageChange(pageCreateStage);
        }
    }

    public final void report() {
        C13910b c13910b = new C13910b();
        c13910b.ajo = this.ajo;
        long j = this.ajp;
        c13910b.ajw = j != 0 ? this.ajq - j : 0L;
        long j2 = this.ajq;
        c13910b.ajx = j2 != 0 ? this.ajr - j2 : 0L;
        c13910b.ajv = j != 0 ? this.ajr - j : 0L;
        C13823a.m64115vL().m64117a(c13910b);
        C14994c.m68247d("PageMonitor", c13910b.toString());
    }
}
