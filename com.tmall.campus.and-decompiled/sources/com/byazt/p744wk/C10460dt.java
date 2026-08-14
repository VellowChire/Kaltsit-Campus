package com.byazt.p744wk;

import android.os.Looper;
import android.util.SparseArray;
import com.byazt.p575oy.C9400jq;
import com.byazt.p649se.AbstractC9898g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qrv.C9655a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wk.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_AUDIO_WINDOW_SIZE, 71})
public class C10460dt extends C9655a implements InterfaceC10459a {

    /* JADX INFO: renamed from: vf */
    public long f47596vf;

    public C10460dt(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.f47596vf = System.currentTimeMillis();
    }

    @Override // com.byazt.qrv.C9655a
    /* JADX INFO: renamed from: vf */
    public void mo39224vf(final int i, final String str) {
        if (str == null) {
            str = "未知异常";
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39224vf(i, str);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.dt.1
                @Override // java.lang.Runnable
                public void run() {
                    C10460dt.super.mo39224vf(i, str);
                }
            });
        }
    }

    @Override // com.byazt.qrv.C9655a
    /* JADX INFO: renamed from: vf */
    public void mo39225vf(final List<AbstractC9898g> list) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.mo39225vf(list);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wk.dt.2
                @Override // java.lang.Runnable
                public void run() {
                    C10460dt.super.mo39225vf(list);
                }
            });
        }
    }

    @Override // com.byazt.p744wk.InterfaceC10459a
    /* JADX INFO: renamed from: a */
    public long mo51053a() {
        return this.f47596vf;
    }
}
