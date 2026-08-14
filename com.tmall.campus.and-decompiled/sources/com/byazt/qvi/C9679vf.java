package com.byazt.qvi;

import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8075y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p814zk.C11079i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.qvi.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, 16})
public class C9679vf implements InterfaceC9677i {

    /* JADX INFO: renamed from: vf */
    public int f43403vf;

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: a */
    public void mo46217a(C7762a c7762a, List<C7088k> list) {
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46221vf(C7088k c7088k) {
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46223vf(C7762a c7762a, C7088k c7088k, Object obj, boolean z) {
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46224vf(C7762a c7762a, List<C7088k> list) {
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public boolean mo46226vf(String str) {
        return true;
    }

    public C9679vf(int i) {
        this.f43403vf = i;
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46222vf(final C7762a c7762a, final C7088k c7088k) {
        if (c7088k.m28411ty() <= 0) {
            c7088k.m28237i((System.currentTimeMillis() + 10500000) / 1000);
        }
        C8075y.m36202i(new AbstractRunnableC10183mj("PreloadStrategyLoadDelete-onNetworkResponse") { // from class: com.byazt.qvi.vf.1
            @Override // java.lang.Runnable
            public void run() {
                C11079i.m54043vf(C9679vf.this.f43403vf).m54052vf(c7762a, c7088k, false);
            }
        });
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: a */
    public void mo46218a(String str) {
        C11079i.m54043vf(this.f43403vf).m54045a(str);
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public C7088k mo46219vf(String str, long j) {
        C7088k c7088kM54049vf = C11079i.m54043vf(this.f43403vf).m54049vf(str, false, j);
        if (c7088kM54049vf != null) {
            C11079i.m54043vf(this.f43403vf).m54054vf(str, c7088kM54049vf.m28420uz());
        }
        return c7088kM54049vf;
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public List<C7088k> mo46220vf(String str, long j, int i, double d) {
        List<C7088k> listM54050vf = C11079i.m54043vf(this.f43403vf).m54050vf(str, false, j, i, d);
        Iterator<C7088k> it = listM54050vf.iterator();
        while (it.hasNext()) {
            C11079i.m54043vf(this.f43403vf).m54054vf(str, it.next().m28420uz());
        }
        listM54050vf.size();
        return listM54050vf;
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46225vf(String str, C7088k c7088k) {
        C11079i.m54043vf(this.f43403vf).m54054vf(str, c7088k.m28420uz());
    }
}
