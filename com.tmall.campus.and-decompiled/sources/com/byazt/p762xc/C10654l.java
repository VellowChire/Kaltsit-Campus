package com.byazt.p762xc;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.InterfaceC10649fo;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.xc.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TypedValues.CycleType.TYPE_WAVE_PHASE, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C10654l implements InterfaceC10649fo.vf {

    /* JADX INFO: renamed from: a */
    public List<InterfaceC10649fo> f48591a;

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f48592dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t */
    public InterfaceC10650g f48593t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10655lg f48594vf;

    public C10654l(List<InterfaceC10649fo> list, InterfaceC10650g interfaceC10650g) {
        this.f48591a = list;
        this.f48593t = interfaceC10650g;
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo.vf
    /* JADX INFO: renamed from: vf */
    public void mo51955vf() {
        this.f48593t.mo34496w();
        Iterator<InterfaceC10649fo> it = this.f48591a.iterator();
        while (it.hasNext() && !it.next().mo45324vf(this)) {
        }
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo.vf
    /* JADX INFO: renamed from: vf */
    public void mo51956vf(InterfaceC10649fo interfaceC10649fo) {
        int iIndexOf = this.f48591a.indexOf(interfaceC10649fo);
        if (iIndexOf < 0) {
            return;
        }
        do {
            iIndexOf++;
            if (iIndexOf >= this.f48591a.size()) {
                return;
            }
        } while (!this.f48591a.get(iIndexOf).mo45324vf(this));
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo.vf
    /* JADX INFO: renamed from: a */
    public boolean mo51953a(InterfaceC10649fo interfaceC10649fo) {
        int iIndexOf = this.f48591a.indexOf(interfaceC10649fo);
        return iIndexOf < this.f48591a.size() - 1 && iIndexOf >= 0;
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo.vf
    /* JADX INFO: renamed from: a */
    public InterfaceC10655lg mo51952a() {
        return this.f48594vf;
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo.vf
    /* JADX INFO: renamed from: vf */
    public void mo51957vf(InterfaceC10655lg interfaceC10655lg) {
        this.f48594vf = interfaceC10655lg;
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo.vf
    /* JADX INFO: renamed from: vf */
    public void mo51958vf(boolean z) {
        this.f48592dt.getAndSet(z);
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo.vf
    /* JADX INFO: renamed from: t */
    public boolean mo51954t() {
        return this.f48592dt.get();
    }
}
