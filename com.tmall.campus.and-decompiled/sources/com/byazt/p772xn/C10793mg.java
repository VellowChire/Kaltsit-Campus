package com.byazt.p772xn;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.mg */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, 1719})
public class C10793mg implements InterfaceC10811yz, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10811yz f49273a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49274vf;

    public C10793mg(InterfaceC10811yz interfaceC10811yz) {
        this.f49273a = interfaceC10811yz;
    }

    public C10793mg(Function function) {
        this.f49274vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        int iIntValue = ((Integer) ((SparseArray) obj).get(0)).intValue();
        if (iIntValue == 1) {
            return this.f49273a.getCacheDir();
        }
        if (iIntValue == 2) {
            return this.f49273a.getName();
        }
        if (iIntValue == 3) {
            return Integer.valueOf(this.f49273a.getMemoryCacheSize());
        }
        if (iIntValue == 4) {
            return Integer.valueOf(this.f49273a.getRawCacheSize());
        }
        if (iIntValue != 5) {
            return null;
        }
        return this.f49273a.extra();
    }

    @Override // com.byazt.p772xn.InterfaceC10811yz
    public SparseArray extra() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (SparseArray) this.f49274vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10811yz
    public String getCacheDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (String) this.f49274vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10811yz
    public int getMemoryCacheSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.f49274vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10811yz
    public String getName() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.f49274vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10811yz
    public int getRawCacheSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return ((Integer) this.f49274vf.apply(sparseArray)).intValue();
    }
}
