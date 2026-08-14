package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.xj */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 1282})
public class C9830xj implements InterfaceC9823s, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9823s f44102a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44103vf;

    public C9830xj(InterfaceC9823s interfaceC9823s) {
        this.f44102a = interfaceC9823s;
    }

    public C9830xj(Function function) {
        this.f44103vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44102a != null ? this.f44102a : this.f44103vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44102a = null;
            this.f44103vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public String get(String str) {
        if (this.f44102a != null) {
            return this.f44102a.get(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        return (String) this.f44103vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public boolean getBoolean(String str) {
        if (this.f44102a != null) {
            return this.f44102a.getBoolean(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, str);
        return ((Boolean) this.f44103vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public int getInt(String str) {
        if (this.f44102a != null) {
            return this.f44102a.getInt(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        return ((Integer) this.f44103vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public long getLong(String str) {
        if (this.f44102a != null) {
            return this.f44102a.getLong(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, str);
        return ((Long) this.f44103vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public void set(String str, String str2) {
        if (this.f44102a != null) {
            this.f44102a.set(str, str2);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        this.f44103vf.apply(sparseArray);
    }
}
