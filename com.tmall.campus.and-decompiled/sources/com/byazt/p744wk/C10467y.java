package com.byazt.p744wk;

import android.os.Looper;
import android.util.SparseArray;
import com.byazt.p575oy.C9400jq;
import com.byazt.p649se.AbstractC9899h;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qrv.C9661w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wk.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_AUDIO_WINDOW_SIZE, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10467y extends C9661w implements InterfaceC10459a {

    /* JADX INFO: renamed from: vf */
    public long f47647vf;

    public C10467y(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.f47647vf = System.currentTimeMillis();
    }

    @Override // com.byazt.qrv.C9661w
    /* JADX INFO: renamed from: vf */
    public void mo39118vf(final int i, final String str) {
        if (str == null) {
            str = "未知异常";
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39118vf(i, str);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.y.1
                @Override // java.lang.Runnable
                public void run() {
                    C10467y.super.mo39118vf(i, str);
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9661w
    /* JADX INFO: renamed from: vf */
    public void mo39119vf(final List<AbstractC9899h> list) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39119vf(list);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.y.2
                @Override // java.lang.Runnable
                public void run() {
                    C10467y.super.mo39119vf(list);
                }
            });
        }
    }

    @Override // com.byazt.p744wk.InterfaceC10459a
    /* JADX INFO: renamed from: a */
    public long mo51053a() {
        return this.f47647vf;
    }
}
