package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.dt */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 71})
public class C9802dt implements InterfaceC9824t, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9824t f44076a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44077vf;

    public C9802dt(InterfaceC9824t interfaceC9824t) {
        this.f44076a = interfaceC9824t;
    }

    public C9802dt(Function function) {
        this.f44077vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44076a != null ? this.f44076a : this.f44077vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44076a = null;
            this.f44077vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9824t
    public byte[] encrypt(byte[] bArr, int i) {
        if (this.f44076a != null) {
            return this.f44076a.encrypt(bArr, i);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, bArr);
        sparseArray.put(2, Integer.valueOf(i));
        return (byte[]) this.f44077vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9824t
    public String getDid() {
        if (this.f44076a != null) {
            return this.f44076a.getDid();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (String) this.f44077vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9824t
    public String getOAID(boolean z) {
        if (this.f44076a != null) {
            return this.f44076a.getOAID(z);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Boolean.valueOf(z));
        return (String) this.f44077vf.apply(sparseArray);
    }
}
