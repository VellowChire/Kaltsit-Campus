package com.byazt.p646sa;

import com.byazt.bfq.InterfaceC7193i;
import com.byazt.p281bi.C7240dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.sa.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.f51877xf1b57e33, 71})
public class C9882dt extends C7240dt {

    /* JADX INFO: renamed from: vf */
    public final WeakReference<InterfaceC7193i> f44496vf;

    public C9882dt(InterfaceC7193i interfaceC7193i) {
        this.f44496vf = new WeakReference<>(interfaceC7193i);
    }

    @Override // com.byazt.p592pr.AbstractC9516vf
    /* JADX INFO: renamed from: vf */
    public void mo45503vf() {
        if (this.f44496vf.get() != null) {
            this.f44496vf.get().mo29484vf(0);
        }
    }

    @Override // com.byazt.p592pr.AbstractC9516vf
    /* JADX INFO: renamed from: vf */
    public void mo45504vf(int i, String str) {
        WeakReference<InterfaceC7193i> weakReference = this.f44496vf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f44496vf.get();
    }
}
