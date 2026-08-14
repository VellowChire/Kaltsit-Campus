package com.byazt.p290bv;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.byazt.p350em.InterfaceC7652t;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.bv.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 876, 15})
public class C7285t {

    /* JADX INFO: renamed from: a */
    public int f30605a;

    /* JADX INFO: renamed from: dt */
    public final InterfaceC7652t f30606dt;

    /* JADX INFO: renamed from: t */
    public final AtomicBoolean f30607t;

    /* JADX INFO: renamed from: vf */
    public final Queue<a> f30608vf;

    /* JADX INFO: renamed from: com.byazt.bv.t$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo30310vf() throws Exception;
    }

    /* JADX INFO: renamed from: com.byazt.bv.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 876, 77})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static final C7285t f30612vf = new C7285t();
    }

    private C7285t() {
        this.f30608vf = new ConcurrentLinkedQueue();
        this.f30607t = new AtomicBoolean(false);
        InterfaceC7652t interfaceC7652t = new InterfaceC7652t() { // from class: com.byazt.bv.t.1
            @Override // com.byazt.p350em.InterfaceC7652t
            public void onNetworkChanged(Context context, Intent intent, boolean z, int i) {
                if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                    if (!C9420y.m44864qa().m44899gn()) {
                        if (C7285t.this.f30605a == 0 && i != 0) {
                            C7285t.this.f30608vf.size();
                            C7285t.this.m30300a();
                        }
                        C7285t.this.f30605a = i;
                        return;
                    }
                    C7285t.this.m30309vf(this);
                }
            }
        };
        this.f30606dt = interfaceC7652t;
        ((InterfaceC9811ju) C9619dt.getService("device_info_new")).registerNetworkMonitor(interfaceC7652t);
        this.f30605a = C8816jq.m41020t(C9390c.getContext());
    }

    /* JADX INFO: renamed from: vf */
    public static C7285t m30305vf() {
        return vf.f30612vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m30308vf(a aVar) {
        if (C9420y.m44864qa().m44899gn()) {
            m30309vf(this.f30606dt);
        } else {
            if (this.f30607t.get()) {
                C8826qa.m41121a("NetWorkRetryManager", "Manager is destroyed, task rejected");
                return;
            }
            this.f30605a = 0;
            this.f30608vf.offer(aVar);
            this.f30608vf.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m30300a() {
        while (!this.f30608vf.isEmpty()) {
            a aVarPoll = this.f30608vf.poll();
            if (aVarPoll != null) {
                m30301a(aVarPoll);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m30301a(final a aVar) {
        C10182i.m49719a(new AbstractRunnableC10183mj("pl download retry") { // from class: com.byazt.bv.t.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    aVar.mo30310vf();
                } catch (Exception e) {
                    C7285t.this.m30306vf(aVar, e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m30306vf(a aVar, Exception exc) {
        C8826qa.m41121a("NetWorkRetryManager", Log.getStackTraceString(exc));
    }

    /* JADX INFO: renamed from: vf */
    public void m30309vf(InterfaceC7652t interfaceC7652t) {
        this.f30607t.set(true);
        ((InterfaceC9811ju) C9619dt.getService("device_info_new")).removeNetworkMonitor(interfaceC7652t);
        this.f30608vf.clear();
    }
}
