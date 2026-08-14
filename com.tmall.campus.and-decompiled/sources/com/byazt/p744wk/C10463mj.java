package com.byazt.p744wk;

import android.os.Looper;
import android.util.SparseArray;
import com.byazt.p575oy.C9400jq;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qrv.C9657i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wk.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_AUDIO_WINDOW_SIZE, 120})
public class C10463mj extends C9657i implements InterfaceC10459a {

    /* JADX INFO: renamed from: vf */
    public long f47617vf;

    public C10463mj(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.f47617vf = System.currentTimeMillis();
    }

    @Override // com.byazt.qrv.C9657i
    /* JADX INFO: renamed from: vf */
    public void mo46175vf(final int i, final String str) {
        if (str == null) {
            str = "未知异常";
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo46175vf(i, str);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.mj.1
                @Override // java.lang.Runnable
                public void run() {
                    C10463mj.super.mo46175vf(i, str);
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9657i
    /* JADX INFO: renamed from: vf */
    public void mo46176vf(final List<AbstractC9901ju> list) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo46176vf(list);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.mj.2
                @Override // java.lang.Runnable
                public void run() {
                    C10463mj.super.mo46176vf(list);
                }
            });
        }
    }

    @Override // com.byazt.p744wk.InterfaceC10459a
    /* JADX INFO: renamed from: a */
    public long mo51053a() {
        return this.f47617vf;
    }
}
