package com.byazt.p744wk;

import android.os.Looper;
import android.util.SparseArray;
import com.byazt.p575oy.C9400jq;
import com.byazt.p649se.AbstractC9897fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qrv.C9659t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wk.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_AUDIO_WINDOW_SIZE, 73})
public class C10462i extends C9659t implements InterfaceC10459a {

    /* JADX INFO: renamed from: vf */
    public long f47611vf;

    public C10462i(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.f47611vf = System.currentTimeMillis();
    }

    @Override // com.byazt.qrv.C9659t
    /* JADX INFO: renamed from: vf */
    public void mo39254vf(final int i, final String str) {
        if (str == null) {
            str = "未知异常";
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39254vf(i, str);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.i.1
                @Override // java.lang.Runnable
                public void run() {
                    C10462i.super.mo39254vf(i, str);
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9659t
    /* JADX INFO: renamed from: vf */
    public void mo39255vf(final List<AbstractC9897fo> list) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39255vf(list);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.i.2
                @Override // java.lang.Runnable
                public void run() {
                    C10462i.super.mo39255vf(list);
                }
            });
        }
    }

    @Override // com.byazt.p744wk.InterfaceC10459a
    /* JADX INFO: renamed from: a */
    public long mo51053a() {
        return this.f47611vf;
    }
}
