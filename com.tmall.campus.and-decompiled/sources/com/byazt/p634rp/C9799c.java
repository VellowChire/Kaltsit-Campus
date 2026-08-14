package com.byazt.p634rp;

import android.os.Bundle;
import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.c */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 527})
public class C9799c implements InterfaceC9826tn, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9826tn f44072a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44073vf;

    public C9799c(InterfaceC9826tn interfaceC9826tn) {
        this.f44072a = interfaceC9826tn;
    }

    public C9799c(Function function) {
        this.f44073vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44072a != null ? this.f44072a : this.f44073vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44072a = null;
            this.f44073vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9826tn
    public Object getDispatchAdSdkInitializer(Bundle bundle, Object obj) {
        if (this.f44072a != null) {
            return this.f44072a.getDispatchAdSdkInitializer(bundle, obj);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, bundle);
        sparseArray.put(2, obj);
        return this.f44073vf.apply(sparseArray);
    }
}
