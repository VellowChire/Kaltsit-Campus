package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.cp */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 193})
public class C9800cp implements InterfaceC9817ot, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9817ot f44074a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44075vf;

    public C9800cp(InterfaceC9817ot interfaceC9817ot) {
        this.f44074a = interfaceC9817ot;
    }

    public C9800cp(Function function) {
        this.f44075vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44074a != null ? this.f44074a : this.f44075vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44074a = null;
            this.f44075vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9817ot
    public int getEventBatchSize() {
        if (this.f44074a != null) {
            return this.f44074a.getEventBatchSize();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.f44075vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9817ot
    public String getMediationAppLogUrl() {
        if (this.f44074a != null) {
            return this.f44074a.getMediationAppLogUrl();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (String) this.f44075vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9817ot
    public boolean isAppLogV2() {
        if (this.f44074a != null) {
            return this.f44074a.isAppLogV2();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Boolean) this.f44075vf.apply(sparseArray)).booleanValue();
    }
}
