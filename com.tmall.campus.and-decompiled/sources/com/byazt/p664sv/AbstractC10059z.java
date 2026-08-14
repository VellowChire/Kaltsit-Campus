package com.byazt.p664sv;

import android.view.View;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sv.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public abstract class AbstractC10059z extends RecyclerView.AbstractC10043w {

    /* JADX INFO: renamed from: y */
    public boolean f45474y = true;

    /* JADX INFO: renamed from: a */
    public abstract boolean mo48956a(RecyclerView.AbstractC10038p abstractC10038p);

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo48961vf(RecyclerView.AbstractC10038p abstractC10038p);

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo48962vf(RecyclerView.AbstractC10038p abstractC10038p, int i, int i2, int i3, int i4);

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo48963vf(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10038p abstractC10038p2, int i, int i2, int i3, int i4);

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10043w
    /* JADX INFO: renamed from: mj */
    public boolean mo48774mj(RecyclerView.AbstractC10038p abstractC10038p) {
        return !this.f45474y || abstractC10038p.m48672h();
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10043w
    /* JADX INFO: renamed from: vf */
    public boolean mo48781vf(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10043w.a aVar, RecyclerView.AbstractC10043w.a aVar2) {
        int i = aVar.f45319vf;
        int i2 = aVar.f45316a;
        View view = abstractC10038p.f45280vf;
        int left = aVar2 == null ? view.getLeft() : aVar2.f45319vf;
        int top2 = aVar2 == null ? view.getTop() : aVar2.f45316a;
        if (abstractC10038p.m48667cz() || (i == left && i2 == top2)) {
            return mo48961vf(abstractC10038p);
        }
        view.layout(left, top2, view.getWidth() + left, view.getHeight() + top2);
        return mo48962vf(abstractC10038p, i, i2, left, top2);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10043w
    /* JADX INFO: renamed from: a */
    public boolean mo48767a(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10043w.a aVar, RecyclerView.AbstractC10043w.a aVar2) {
        int i;
        int i2;
        return (aVar == null || ((i = aVar.f45319vf) == (i2 = aVar2.f45319vf) && aVar.f45316a == aVar2.f45316a)) ? mo48956a(abstractC10038p) : mo48962vf(abstractC10038p, i, aVar.f45316a, i2, aVar2.f45316a);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10043w
    /* JADX INFO: renamed from: t */
    public boolean mo48775t(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10043w.a aVar, RecyclerView.AbstractC10043w.a aVar2) {
        int i = aVar.f45319vf;
        int i2 = aVar2.f45319vf;
        if (i == i2 && aVar.f45316a == aVar2.f45316a) {
            m49013g(abstractC10038p);
            return false;
        }
        return mo48962vf(abstractC10038p, i, aVar.f45316a, i2, aVar2.f45316a);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10043w
    /* JADX INFO: renamed from: vf */
    public boolean mo48780vf(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10038p abstractC10038p2, RecyclerView.AbstractC10043w.a aVar, RecyclerView.AbstractC10043w.a aVar2) {
        int i;
        int i2;
        int i3 = aVar.f45319vf;
        int i4 = aVar.f45316a;
        if (abstractC10038p2.m48661R_()) {
            int i5 = aVar.f45319vf;
            i2 = aVar.f45316a;
            i = i5;
        } else {
            i = aVar2.f45319vf;
            i2 = aVar2.f45316a;
        }
        return mo48963vf(abstractC10038p, abstractC10038p2, i3, i4, i, i2);
    }

    /* JADX INFO: renamed from: y */
    public final void m49015y(RecyclerView.AbstractC10038p abstractC10038p) {
        m48784w(abstractC10038p);
    }

    /* JADX INFO: renamed from: g */
    public final void m49013g(RecyclerView.AbstractC10038p abstractC10038p) {
        m48784w(abstractC10038p);
    }

    /* JADX INFO: renamed from: fo */
    public final void m49012fo(RecyclerView.AbstractC10038p abstractC10038p) {
        m48784w(abstractC10038p);
    }

    /* JADX INFO: renamed from: vf */
    public final void m49014vf(RecyclerView.AbstractC10038p abstractC10038p, boolean z) {
        m48784w(abstractC10038p);
    }
}
