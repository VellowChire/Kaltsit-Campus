package com.byazt.p448iu;

import com.byazt.p302ci.C7360y;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p527mr.C8971jq;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.iu.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C8430cz implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final int f37069a;

    /* JADX INFO: renamed from: dt */
    public final boolean f37070dt;

    /* JADX INFO: renamed from: t */
    public final C7360y f37071t;

    /* JADX INFO: renamed from: vf */
    public final String f37072vf;

    public C8430cz(String str, int i, C7360y c7360y, boolean z) {
        this.f37072vf = str;
        this.f37069a = i;
        this.f37071t = c7360y;
        this.f37070dt = z;
    }

    /* JADX INFO: renamed from: vf */
    public String m38523vf() {
        return this.f37072vf;
    }

    /* JADX INFO: renamed from: a */
    public C7360y m38521a() {
        return this.f37071t;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8971jq(c8318y, abstractC7487t, this);
    }

    /* JADX INFO: renamed from: t */
    public boolean m38522t() {
        return this.f37070dt;
    }

    public String toString() {
        return "ShapePath{name=" + this.f37072vf + ", index=" + this.f37069a + DinamicTokenizer.TokenRBR;
    }
}
