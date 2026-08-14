package com.byazt.p772xn;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.ot */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, 5})
public class C10796ot implements InterfaceC10778c, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10778c f49275a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49276vf;

    public C10796ot(InterfaceC10778c interfaceC10778c) {
        this.f49275a = interfaceC10778c;
    }

    public C10796ot(Function function) {
        this.f49276vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        Object obj2 = sparseArray.get(1);
        this.f49275a.onStep(((Integer) obj2).intValue(), sparseArray.get(2));
        return null;
    }

    @Override // com.byazt.p772xn.InterfaceC10778c
    public void onStep(int i, Object obj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, obj);
        this.f49276vf.apply(sparseArray);
    }
}
