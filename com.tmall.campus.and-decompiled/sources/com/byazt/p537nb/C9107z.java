package com.byazt.p537nb;

import android.text.TextUtils;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.nb.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 166, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C9107z implements InterfaceC9099mj {

    /* JADX INFO: renamed from: a */
    public AtomicInteger f40375a;

    /* JADX INFO: renamed from: dt */
    public AtomicInteger f40376dt;

    /* JADX INFO: renamed from: g */
    public InterfaceC9103tn f40377g;

    /* JADX INFO: renamed from: i */
    public AtomicInteger f40378i;

    /* JADX INFO: renamed from: mj */
    public InterfaceC9097l f40379mj;

    /* JADX INFO: renamed from: t */
    public AtomicInteger f40380t;

    /* JADX INFO: renamed from: vf */
    public AtomicInteger f40381vf;

    /* JADX INFO: renamed from: w */
    public float f40382w;

    /* JADX INFO: renamed from: y */
    public InterfaceC9088cp f40383y;

    /* JADX INFO: renamed from: vf */
    public void m42734vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if ((TextUtils.equals(str, "src") || TextUtils.equals(str, "backgroundImage")) && str2.startsWith("http")) {
            this.f40375a.incrementAndGet();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m42730a() {
        int i = (int) (this.f40382w * this.f40375a.get());
        this.f40381vf.set(i);
        return i;
    }

    /* JADX INFO: renamed from: t */
    public boolean m42731t() {
        return this.f40381vf.get() > 0;
    }

    /* JADX INFO: renamed from: vf */
    public void m42733vf(InterfaceC9103tn interfaceC9103tn) {
        this.f40377g = interfaceC9103tn;
    }

    /* JADX INFO: renamed from: vf */
    public void m42732vf(InterfaceC9088cp interfaceC9088cp) {
        this.f40383y = interfaceC9088cp;
    }

    @Override // com.byazt.p537nb.InterfaceC9099mj
    /* JADX INFO: renamed from: vf */
    public void mo42678vf() {
        this.f40376dt.incrementAndGet();
        if (this.f40376dt.get() == 1) {
            synchronized (this) {
                this.f40376dt.get();
            }
        }
    }

    @Override // com.byazt.p537nb.InterfaceC9099mj
    /* JADX INFO: renamed from: vf */
    public void mo42679vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str) {
        if (this.f40380t.incrementAndGet() == this.f40381vf.get()) {
            synchronized (this) {
                try {
                    if (this.f40380t.get() == this.f40381vf.get()) {
                        if (this.f40379mj != null) {
                            this.f40375a.get();
                        }
                        if (this.f40377g != null) {
                            C9100ot c9100ot = new C9100ot();
                            c9100ot.m42681vf(0);
                            c9100ot.m42682vf(abstractViewOnTouchListenerC8137t.m36658a(abstractViewOnTouchListenerC8137t));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.byazt.p537nb.InterfaceC9099mj
    /* JADX INFO: renamed from: a */
    public void mo42677a(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str) {
        int iIncrementAndGet = this.f40378i.incrementAndGet();
        if (iIncrementAndGet > this.f40375a.get() - this.f40381vf.get()) {
            synchronized (this) {
                try {
                    if (iIncrementAndGet > this.f40375a.get() - this.f40381vf.get() && this.f40377g != null) {
                        C9100ot c9100ot = new C9100ot();
                        c9100ot.m42681vf(-3);
                        c9100ot.m42683vf("image download fail");
                        c9100ot.m42682vf(abstractViewOnTouchListenerC8137t.m36658a(abstractViewOnTouchListenerC8137t));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
