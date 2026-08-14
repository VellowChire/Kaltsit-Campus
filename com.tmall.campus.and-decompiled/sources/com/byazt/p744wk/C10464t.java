package com.byazt.p744wk;

import android.os.Looper;
import android.util.SparseArray;
import com.byazt.bhf.C7231w;
import com.byazt.p399gv.C8075y;
import com.byazt.p575oy.C9400jq;
import com.byazt.p649se.AbstractC9895a;
import com.byazt.p649se.AbstractC9906vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qrv.C9660vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wk.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_AUDIO_WINDOW_SIZE, 15})
public class C10464t extends C9660vf implements InterfaceC10459a {

    /* JADX INFO: renamed from: vf */
    public long f47623vf;

    public C10464t(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.f47623vf = System.currentTimeMillis();
    }

    @Override // com.byazt.qrv.C9660vf
    /* JADX INFO: renamed from: vf */
    public void mo39208vf(final AbstractC9895a abstractC9895a) {
        if (C7231w.m29741t()) {
            super.mo39208vf(abstractC9895a);
        } else {
            C8075y.m36205vf(new Runnable() { // from class: com.byazt.wk.t.1
                @Override // java.lang.Runnable
                public void run() {
                    C10464t.super.mo39208vf(abstractC9895a);
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9660vf
    /* JADX INFO: renamed from: vf */
    public void mo39210vf(final AbstractC9906vf abstractC9906vf) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39210vf(abstractC9906vf);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.t.2
                @Override // java.lang.Runnable
                public void run() {
                    C10464t.super.mo39210vf(abstractC9906vf);
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9660vf
    /* JADX INFO: renamed from: a */
    public void mo39207a(final AbstractC9895a abstractC9895a) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39207a(abstractC9895a);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.t.3
                @Override // java.lang.Runnable
                public void run() {
                    C10464t.super.mo39207a(abstractC9895a);
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9660vf
    /* JADX INFO: renamed from: vf */
    public void mo39209vf(final AbstractC9895a abstractC9895a, final AbstractC9906vf abstractC9906vf) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39209vf(abstractC9895a, abstractC9906vf);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.t.4
                @Override // java.lang.Runnable
                public void run() {
                    C10464t.super.mo39209vf(abstractC9895a, abstractC9906vf);
                }
            });
        }
    }

    @Override // com.byazt.p744wk.InterfaceC10459a
    /* JADX INFO: renamed from: a */
    public long mo51053a() {
        return this.f47623vf;
    }
}
