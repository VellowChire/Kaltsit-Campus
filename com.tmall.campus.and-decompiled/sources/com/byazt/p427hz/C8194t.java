package com.byazt.p427hz;

import com.byazt.p611qp.InterfaceC9642t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.hz.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_TIMEOUT, 15})
public class C8194t implements InterfaceC9642t {

    /* JADX INFO: renamed from: a */
    public int f35782a;

    /* JADX INFO: renamed from: t */
    public String f35783t;

    /* JADX INFO: renamed from: vf */
    public int f35784vf;

    public C8194t(int i, int i2) {
        this.f35784vf = i;
        this.f35782a = i2;
    }

    public C8194t(int i, int i2, String str) {
        this.f35784vf = i;
        this.f35782a = i2;
        this.f35783t = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9642t
    public int getCode() {
        return this.f35784vf;
    }

    @Override // com.byazt.p611qp.InterfaceC9642t
    public void setCode(int i) {
        this.f35784vf = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9642t
    public int getExtraCode() {
        return this.f35782a;
    }

    @Override // com.byazt.p611qp.InterfaceC9642t
    public void setExtraCode(int i) {
        this.f35782a = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9642t
    public String getMsg() {
        return this.f35783t;
    }

    @Override // com.byazt.p611qp.InterfaceC9642t
    public void setMsg(String str) {
        this.f35783t = str;
    }
}
