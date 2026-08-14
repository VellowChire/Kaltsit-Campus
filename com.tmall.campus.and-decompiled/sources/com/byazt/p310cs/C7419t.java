package com.byazt.p310cs;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p280bh.AbstractC7203a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.cs.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SUB_FIRST_LOAD_TIME, 15})
public class C7419t {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f31201vf;

    public C7419t(Function<SparseArray<Object>, Object> function) {
        this.f31201vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m31236vf(String str, AbstractC7203a abstractC7203a) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, str);
        sparseArray.put(1, abstractC7203a);
        sparseArray.put(-99999987, 270026);
        sparseArray.put(-99999985, Void.class);
        this.f31201vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void m31235vf(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 270027);
        sparseArray.put(-99999985, Void.class);
        this.f31201vf.apply(sparseArray);
    }
}
