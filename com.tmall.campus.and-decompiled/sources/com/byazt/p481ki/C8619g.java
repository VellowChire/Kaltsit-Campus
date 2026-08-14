package com.byazt.p481ki;

import android.util.SparseArray;
import com.byazt.p562oh.C9288a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ki.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8619g {

    /* JADX INFO: renamed from: a */
    public C9288a f38234a;

    /* JADX INFO: renamed from: t */
    public SparseArray<Object> f38235t;

    /* JADX INFO: renamed from: vf */
    public int f38236vf;

    public C8619g(SparseArray<Object> sparseArray, int i) {
        this.f38236vf = i;
        this.f38235t = sparseArray != null ? sparseArray : new SparseArray<>();
        this.f38234a = new C9288a(sparseArray);
    }

    public int getType() {
        return this.f38236vf;
    }

    /* JADX INFO: renamed from: t */
    public C9288a m39945t() {
        return this.f38234a;
    }

    /* JADX INFO: renamed from: dt */
    public SparseArray<Object> m39944dt() {
        return this.f38235t;
    }

    public void setResult(SparseArray<Object> sparseArray) {
        this.f38234a = new C9288a(sparseArray);
    }
}
