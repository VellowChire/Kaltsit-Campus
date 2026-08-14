package com.byazt.szf;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p649se.AbstractC9895a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.szf.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS, 16})
public class C10079vf {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f45514vf;

    public C10079vf(Function<SparseArray<Object>, Object> function) {
        this.f45514vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo39218vf(AbstractC9895a abstractC9895a) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC9895a);
        sparseArray.put(-99999987, 111101);
        sparseArray.put(-99999985, Void.class);
        this.f45514vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void mo39217a(AbstractC9895a abstractC9895a) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC9895a);
        sparseArray.put(-99999987, 111102);
        sparseArray.put(-99999985, Void.class);
        this.f45514vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo39219vf(AbstractC9895a abstractC9895a, int i) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, abstractC9895a);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(-99999987, 111103);
        sparseArray.put(-99999985, Void.class);
        this.f45514vf.apply(sparseArray);
    }
}
