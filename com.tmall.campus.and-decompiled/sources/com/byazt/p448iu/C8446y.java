package com.byazt.p448iu;

import com.byazt.p302ci.C7349dt;
import com.byazt.p302ci.C7360y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.iu.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8446y {

    /* JADX INFO: renamed from: a */
    public final C7360y f37174a;

    /* JADX INFO: renamed from: dt */
    public final boolean f37175dt;

    /* JADX INFO: renamed from: t */
    public final C7349dt f37176t;

    /* JADX INFO: renamed from: vf */
    public final vf f37177vf;

    /* JADX INFO: renamed from: com.byazt.iu.y$vf */
    public enum vf {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public C8446y(vf vfVar, C7360y c7360y, C7349dt c7349dt, boolean z) {
        this.f37177vf = vfVar;
        this.f37174a = c7360y;
        this.f37176t = c7349dt;
        this.f37175dt = z;
    }

    /* JADX INFO: renamed from: vf */
    public vf m38609vf() {
        return this.f37177vf;
    }

    /* JADX INFO: renamed from: a */
    public C7360y m38606a() {
        return this.f37174a;
    }

    /* JADX INFO: renamed from: t */
    public C7349dt m38608t() {
        return this.f37176t;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m38607dt() {
        return this.f37175dt;
    }
}
