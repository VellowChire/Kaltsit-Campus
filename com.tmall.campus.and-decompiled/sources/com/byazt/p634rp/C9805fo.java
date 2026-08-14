package com.byazt.p634rp;

import android.os.Bundle;
import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.fo */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 88})
public class C9805fo implements InterfaceC9806g, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9806g f44080a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44081vf;

    public C9805fo(InterfaceC9806g interfaceC9806g) {
        this.f44080a = interfaceC9806g;
    }

    public C9805fo(Function function) {
        this.f44081vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44080a != null ? this.f44080a : this.f44081vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44080a = null;
            this.f44081vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9806g
    public Object getInitialInstance(Bundle bundle) {
        if (this.f44080a != null) {
            return this.f44080a.getInitialInstance(bundle);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, bundle);
        return this.f44081vf.apply(sparseArray);
    }
}
