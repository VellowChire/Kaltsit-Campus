package com.byazt.p310cs;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p280bh.AbstractC7204vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.cs.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SUB_FIRST_LOAD_TIME, 16})
public class C7420vf {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f31202vf;

    public C7420vf(Function<SparseArray<Object>, Object> function) {
        this.f31202vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m31238vf(String str, AbstractC7204vf abstractC7204vf) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, str);
        sparseArray.put(1, abstractC7204vf);
        sparseArray.put(-99999987, 270029);
        sparseArray.put(-99999985, Void.class);
        this.f31202vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void m31237vf(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 270030);
        sparseArray.put(-99999985, Void.class);
        this.f31202vf.apply(sparseArray);
    }
}
