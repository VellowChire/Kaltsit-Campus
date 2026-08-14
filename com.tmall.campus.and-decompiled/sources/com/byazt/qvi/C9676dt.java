package com.byazt.qvi;

import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8075y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p814zk.C11079i;
import com.byazt.p817zn.C11136po;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.qvi.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, 71})
public class C9676dt implements InterfaceC9677i {

    /* JADX INFO: renamed from: vf */
    public final int f43374vf;

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: a */
    public void mo46217a(C7762a c7762a, List<C7088k> list) {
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

    public C9676dt(int i) {
        this.f43374vf = i;
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46222vf(final C7762a c7762a, final C7088k c7088k) {
        if (c7088k.m28411ty() <= 0) {
            c7088k.m28237i((System.currentTimeMillis() + 10500000) / 1000);
        }
        C8075y.m36202i(new AbstractRunnableC10183mj("PreloadStrategyShowDelete-onNetworkResponse") { // from class: com.byazt.qvi.dt.1
            @Override // java.lang.Runnable
            public void run() {
                C11079i.m54043vf(C9676dt.this.f43374vf).m54052vf(c7762a, c7088k, false);
            }
        });
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: a */
    public void mo46218a(String str) {
        C11079i.m54043vf(this.f43374vf).m54045a(str);
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public C7088k mo46219vf(String str, long j) {
        return C11079i.m54043vf(this.f43374vf).m54049vf(str, false, j);
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public List<C7088k> mo46220vf(String str, long j, int i, double d) {
        List<C7088k> listM54050vf = C11079i.m54043vf(this.f43374vf).m54050vf(str, false, j, i, d);
        listM54050vf.size();
        return listM54050vf;
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46225vf(String str, C7088k c7088k) {
        C11079i.m54043vf(this.f43374vf).m54054vf(str, c7088k.m28420uz());
    }

    @Override // com.byazt.qvi.InterfaceC9677i
    /* JADX INFO: renamed from: vf */
    public void mo46221vf(final C7088k c7088k) {
        final int iM54514l = C11136po.m54514l(c7088k);
        C8075y.m36204vf(new AbstractRunnableC10183mj("PreloadStrategyShowDelete-onShow") { // from class: com.byazt.qvi.dt.2
            @Override // java.lang.Runnable
            public void run() {
                C11079i c11079iM54043vf = C11079i.m54043vf(C9676dt.this.f43374vf);
                StringBuilder sb = new StringBuilder();
                sb.append(iM54514l);
                c11079iM54043vf.m54054vf(sb.toString(), c7088k.m28420uz());
            }
        });
    }
}
