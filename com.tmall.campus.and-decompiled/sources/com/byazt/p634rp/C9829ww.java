package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.ww */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 30})
public class C9829ww implements InterfaceC9820pw, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9820pw f44100a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44101vf;

    public C9829ww(InterfaceC9820pw interfaceC9820pw) {
        this.f44100a = interfaceC9820pw;
    }

    public C9829ww(Function function) {
        this.f44101vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44100a != null ? this.f44100a : this.f44101vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44100a = null;
            this.f44101vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9820pw
    public boolean assertAndSetState(int i, int i2, boolean z) {
        if (this.f44100a != null) {
            return this.f44100a.assertAndSetState(i, i2, z);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, Integer.valueOf(i2));
        sparseArray.put(3, Boolean.valueOf(z));
        return ((Boolean) this.f44101vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9820pw
    public int getState(int i, int i2) {
        if (this.f44100a != null) {
            return this.f44100a.getState(i, i2);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, Integer.valueOf(i2));
        return ((Integer) this.f44101vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9820pw
    public void resetSize(int i) {
        if (this.f44100a != null) {
            this.f44100a.resetSize(i);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Integer.valueOf(i));
        this.f44101vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9820pw
    public void setState(int i, int i2, boolean z) {
        if (this.f44100a != null) {
            this.f44100a.setState(i, i2, z);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, Integer.valueOf(i2));
        sparseArray.put(3, Boolean.valueOf(z));
        this.f44101vf.apply(sparseArray);
    }
}
