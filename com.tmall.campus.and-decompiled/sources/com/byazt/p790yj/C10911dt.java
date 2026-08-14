package com.byazt.p790yj;

import android.graphics.Bitmap;
import com.byazt.p333ds.InterfaceC7550a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10795n;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.yj.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUX_NONBLOCK_READ, 71})
public class C10911dt implements InterfaceC10795n {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7550a f49514a;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC10795n f49515vf;

    public C10911dt(InterfaceC10795n interfaceC10795n) {
        this(interfaceC10795n, null);
    }

    public C10911dt(InterfaceC10795n interfaceC10795n, InterfaceC7550a interfaceC7550a) {
        this.f49515vf = interfaceC10795n;
        this.f49514a = interfaceC7550a;
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo41684vf(String str, Bitmap bitmap) {
        return this.f49515vf.mo41684vf(str, bitmap);
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Bitmap mo41681vf(String str) {
        return this.f49515vf.mo41681vf(str);
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf */
    public void mo41682vf() {
        this.f49515vf.mo41682vf();
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo41678a(String str) {
        return this.f49515vf.mo41678a(str);
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf */
    public void mo41683vf(double d) {
        this.f49515vf.mo41683vf(d);
    }
}
