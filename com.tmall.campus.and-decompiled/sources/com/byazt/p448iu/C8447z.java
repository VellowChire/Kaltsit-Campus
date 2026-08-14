package com.byazt.p448iu;

import android.graphics.PointF;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.InterfaceC7354ju;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p527mr.C8974lg;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.iu.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C8447z implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7354ju<PointF, PointF> f37183a;

    /* JADX INFO: renamed from: dt */
    public final C7348a f37184dt;

    /* JADX INFO: renamed from: i */
    public final boolean f37185i;

    /* JADX INFO: renamed from: t */
    public final InterfaceC7354ju<PointF, PointF> f37186t;

    /* JADX INFO: renamed from: vf */
    public final String f37187vf;

    public C8447z(String str, InterfaceC7354ju<PointF, PointF> interfaceC7354ju, InterfaceC7354ju<PointF, PointF> interfaceC7354ju2, C7348a c7348a, boolean z) {
        this.f37187vf = str;
        this.f37183a = interfaceC7354ju;
        this.f37186t = interfaceC7354ju2;
        this.f37184dt = c7348a;
        this.f37185i = z;
    }

    /* JADX INFO: renamed from: vf */
    public String m38614vf() {
        return this.f37187vf;
    }

    /* JADX INFO: renamed from: a */
    public C7348a m38610a() {
        return this.f37184dt;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC7354ju<PointF, PointF> m38613t() {
        return this.f37186t;
    }

    /* JADX INFO: renamed from: dt */
    public InterfaceC7354ju<PointF, PointF> m38611dt() {
        return this.f37183a;
    }

    /* JADX INFO: renamed from: i */
    public boolean m38612i() {
        return this.f37185i;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8974lg(c8318y, abstractC7487t, this);
    }

    public String toString() {
        return "RectangleShape{position=" + this.f37183a + ", size=" + this.f37186t + DinamicTokenizer.TokenRBR;
    }
}
