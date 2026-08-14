package com.byazt.p790yj;

import com.byazt.p333ds.C7551t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10801r;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.yj.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUX_NONBLOCK_READ, 15})
public class C10913t implements InterfaceC10801r {

    /* JADX INFO: renamed from: a */
    public int f49516a;

    /* JADX INFO: renamed from: t */
    public C7551t<String, byte[]> f49517t;

    /* JADX INFO: renamed from: vf */
    public int f49518vf;

    public C10913t(int i, int i2) {
        this.f49516a = i;
        this.f49518vf = i2;
        this.f49517t = new C7551t<String, byte[]>(i) { // from class: com.byazt.yj.t.1
            @Override // com.byazt.p333ds.C7551t
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int mo32235a(String str, byte[] bArr) {
                if (bArr == null) {
                    return 0;
                }
                return bArr.length;
            }
        };
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo41684vf(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return false;
        }
        this.f49517t.m32238vf(str, bArr);
        return true;
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] mo41681vf(String str) {
        return this.f49517t.m32237vf(str);
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf */
    public void mo41682vf() {
        mo41683vf(0.0d);
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo41678a(String str) {
        return this.f49517t.m32237vf(str) != null;
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf */
    public void mo41683vf(double d) {
        this.f49517t.m32240vf((int) (((double) this.f49516a) * d));
    }
}
