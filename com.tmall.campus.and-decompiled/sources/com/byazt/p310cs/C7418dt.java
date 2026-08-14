package com.byazt.p310cs;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.cs.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SUB_FIRST_LOAD_TIME, 71})
public class C7418dt {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f31200vf;

    public C7418dt(Function<SparseArray<Object>, Object> function) {
        this.f31200vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m31234vf(int i) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(-99999987, 270025);
        sparseArray.put(-99999985, Void.class);
        this.f31200vf.apply(sparseArray);
    }
}
