package com.byazt.p527mr;

import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p448iu.C8443tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mr.ot */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 5})
public class C8976ot implements AbstractC10688vf.vf, InterfaceC8978t {

    /* JADX INFO: renamed from: a */
    public final boolean f39890a;

    /* JADX INFO: renamed from: dt */
    public final C8443tn.vf f39891dt;

    /* JADX INFO: renamed from: i */
    public final AbstractC10688vf<?, Float> f39892i;

    /* JADX INFO: renamed from: mj */
    public final AbstractC10688vf<?, Float> f39893mj;

    /* JADX INFO: renamed from: t */
    public final List<AbstractC10688vf.vf> f39894t = new ArrayList();

    /* JADX INFO: renamed from: vf */
    public final String f39895vf;

    /* JADX INFO: renamed from: w */
    public final AbstractC10688vf<?, Float> f39896w;

    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
    }

    public C8976ot(AbstractC7487t abstractC7487t, C8443tn c8443tn) {
        this.f39895vf = c8443tn.m38590vf();
        this.f39890a = c8443tn.m38588i();
        this.f39891dt = c8443tn.getType();
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf = c8443tn.m38589t().mo31024vf();
        this.f39892i = abstractC10688vfMo31024vf;
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf2 = c8443tn.m38586a().mo31024vf();
        this.f39896w = abstractC10688vfMo31024vf2;
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf3 = c8443tn.m38587dt().mo31024vf();
        this.f39893mj = abstractC10688vfMo31024vf3;
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf2);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf3);
        abstractC10688vfMo31024vf.m52482vf(this);
        abstractC10688vfMo31024vf2.m52482vf(this);
        abstractC10688vfMo31024vf3.m52482vf(this);
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        for (int i = 0; i < this.f39894t.size(); i++) {
            this.f39894t.get(i).mo31970vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42015vf(AbstractC10688vf.vf vfVar) {
        this.f39894t.add(vfVar);
    }

    public C8443tn.vf getType() {
        return this.f39891dt;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC10688vf<?, Float> m42011a() {
        return this.f39892i;
    }

    /* JADX INFO: renamed from: t */
    public AbstractC10688vf<?, Float> m42014t() {
        return this.f39896w;
    }

    /* JADX INFO: renamed from: dt */
    public AbstractC10688vf<?, Float> m42012dt() {
        return this.f39893mj;
    }

    /* JADX INFO: renamed from: i */
    public boolean m42013i() {
        return this.f39890a;
    }
}
