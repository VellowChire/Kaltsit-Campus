package com.byazt.p744wk;

import android.os.Looper;
import android.util.SparseArray;
import com.byazt.p575oy.C9400jq;
import com.byazt.p649se.AbstractC9903lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qrv.C9658mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wk.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_AUDIO_WINDOW_SIZE, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10461g extends C9658mj implements InterfaceC10459a {

    /* JADX INFO: renamed from: vf */
    public long f47602vf;

    public C10461g(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.f47602vf = System.currentTimeMillis();
    }

    @Override // com.byazt.qrv.C9658mj
    /* JADX INFO: renamed from: vf */
    public void mo36139vf(final int i, final String str) {
        if (str == null) {
            str = "未知异常";
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo36139vf(i, str);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.g.1
                @Override // java.lang.Runnable
                public void run() {
                    C10461g.super.mo36139vf(i, str);
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9658mj
    /* JADX INFO: renamed from: vf */
    public void mo36140vf(final AbstractC9903lg abstractC9903lg) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo36140vf(abstractC9903lg);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.g.2
                @Override // java.lang.Runnable
                public void run() {
                    C10461g.super.mo36140vf(abstractC9903lg);
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9658mj
    /* JADX INFO: renamed from: vf */
    public void mo36138vf() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo36138vf();
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.g.3
                @Override // java.lang.Runnable
                public void run() {
                    C10461g.super.mo36138vf();
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9658mj
    /* JADX INFO: renamed from: a */
    public void mo36137a(final AbstractC9903lg abstractC9903lg) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo36137a(abstractC9903lg);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.g.4
                @Override // java.lang.Runnable
                public void run() {
                    C10461g.super.mo36137a(abstractC9903lg);
                }
            });
        }
    }

    @Override // com.byazt.p744wk.InterfaceC10459a
    /* JADX INFO: renamed from: a */
    public long mo51053a() {
        return this.f47602vf;
    }
}
