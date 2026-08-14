package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p657sn.C9949a;
import com.byazt.p657sn.InterfaceC9953vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.e */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU})
public class C9803e implements InterfaceC9818p, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9818p f44078a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44079vf;

    public C9803e(InterfaceC9818p interfaceC9818p) {
        this.f44078a = interfaceC9818p;
    }

    public C9803e(Function function) {
        this.f44079vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44078a != null ? this.f44078a : this.f44079vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44078a = null;
            this.f44079vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9818p
    public Object getData(int i) {
        if (this.f44078a != null) {
            return this.f44078a.getData(i);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, Integer.valueOf(i));
        return this.f44079vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9818p
    public Object getData(int i, InterfaceC9953vf interfaceC9953vf) {
        if (this.f44078a != null) {
            return this.f44078a.getData(i, interfaceC9953vf);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, Integer.valueOf(i));
        if (interfaceC9953vf != null) {
            interfaceC9953vf = new C9949a(interfaceC9953vf);
        }
        sparseArray.put(2, interfaceC9953vf);
        return this.f44079vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9818p
    public void setData(int i, Object obj) {
        if (this.f44078a != null) {
            this.f44078a.setData(i, obj);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, obj);
        this.f44079vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9818p
    public void setData(int i, Object obj, InterfaceC9953vf interfaceC9953vf) {
        if (this.f44078a != null) {
            this.f44078a.setData(i, obj, interfaceC9953vf);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, obj);
        if (interfaceC9953vf != null) {
            interfaceC9953vf = new C9949a(interfaceC9953vf);
        }
        sparseArray.put(3, interfaceC9953vf);
        this.f44079vf.apply(sparseArray);
    }
}
