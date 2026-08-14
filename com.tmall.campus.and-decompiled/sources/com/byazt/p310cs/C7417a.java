package com.byazt.p310cs;

import android.os.Bundle;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ygc.C10905vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.cs.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SUB_FIRST_LOAD_TIME, 63})
public class C7417a extends C10905vf {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f31199vf;

    public C7417a(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.f31199vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m31232vf(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 131106);
        sparseArray.put(-99999985, Void.class);
        this.f31199vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: i */
    public void m31230i() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 131107);
        sparseArray.put(-99999985, Void.class);
        this.f31199vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: w */
    public void m31233w() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 131108);
        sparseArray.put(-99999985, Void.class);
        this.f31199vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: mj */
    public void m31231mj() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 131109);
        sparseArray.put(-99999985, Void.class);
        this.f31199vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void m31229a(Bundle bundle) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, bundle);
        sparseArray.put(-99999987, 131110);
        sparseArray.put(-99999985, Void.class);
        this.f31199vf.apply(sparseArray);
    }
}
