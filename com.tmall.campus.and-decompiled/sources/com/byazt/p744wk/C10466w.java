package com.byazt.p744wk;

import android.os.Looper;
import android.util.SparseArray;
import com.byazt.p575oy.C9400jq;
import com.byazt.p649se.AbstractC9909z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qrv.C9656dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wk.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_AUDIO_WINDOW_SIZE, 80})
public class C10466w extends C9656dt implements InterfaceC10459a {

    /* JADX INFO: renamed from: vf */
    public long f47638vf;

    public C10466w(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.f47638vf = System.currentTimeMillis();
    }

    @Override // com.byazt.qrv.C9656dt
    /* JADX INFO: renamed from: vf */
    public void mo39309vf(final int i, final String str) {
        if (str == null) {
            str = "未知异常";
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39309vf(i, str);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.w.1
                @Override // java.lang.Runnable
                public void run() {
                    C10466w.super.mo39309vf(i, str);
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9656dt
    /* JADX INFO: renamed from: vf */
    public void mo39310vf(final AbstractC9909z abstractC9909z) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39310vf(abstractC9909z);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.w.2
                @Override // java.lang.Runnable
                public void run() {
                    C10466w.super.mo39310vf(abstractC9909z);
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9656dt
    /* JADX INFO: renamed from: vf */
    public void mo39308vf() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39308vf();
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.w.3
                @Override // java.lang.Runnable
                public void run() {
                    C10466w.super.mo39308vf();
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9656dt
    /* JADX INFO: renamed from: a */
    public void mo39307a(final AbstractC9909z abstractC9909z) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39307a(abstractC9909z);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.w.4
                @Override // java.lang.Runnable
                public void run() {
                    C10466w.super.mo39307a(abstractC9909z);
                }
            });
        }
    }

    @Override // com.byazt.p744wk.InterfaceC10459a
    /* JADX INFO: renamed from: a */
    public long mo51053a() {
        return this.f47638vf;
    }
}
