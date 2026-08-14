package com.byazt.szf;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p649se.AbstractC9895a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.szf.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS, 63})
public class C10078a {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f45513vf;

    public C10078a(Function<SparseArray<Object>, Object> function) {
        this.f45513vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo39222vf(AbstractC9895a abstractC9895a) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC9895a);
        sparseArray.put(-99999987, 121201);
        sparseArray.put(-99999985, Void.class);
        this.f45513vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo39221vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 112102);
        sparseArray.put(-99999985, Void.class);
        this.f45513vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void mo39220a() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 112103);
        sparseArray.put(-99999985, Void.class);
        this.f45513vf.apply(sparseArray);
    }
}
