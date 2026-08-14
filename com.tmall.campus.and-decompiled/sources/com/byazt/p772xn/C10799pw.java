package com.byazt.p772xn;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.pw */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, 34})
public class C10799pw implements InterfaceC10782e, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10782e f49281a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49282vf;

    public C10799pw(InterfaceC10782e interfaceC10782e) {
        this.f49281a = interfaceC10782e;
    }

    public C10799pw(Function function) {
        this.f49282vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == 1) {
            Object c10780cz = sparseArray.get(1);
            if (c10780cz != null) {
                c10780cz = new C10780cz((Function) c10780cz);
            }
            this.f49281a.onSuccess((InterfaceC10800qa) c10780cz);
            return null;
        }
        if (iIntValue != 2) {
            return null;
        }
        this.f49281a.onFailed(((Integer) sparseArray.get(1)).intValue(), (String) sparseArray.get(2), (Throwable) sparseArray.get(3));
        return null;
    }

    @Override // com.byazt.p772xn.InterfaceC10782e
    public void onFailed(int i, String str, Throwable th) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, str);
        sparseArray.put(3, th);
        this.f49282vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10782e
    public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        if (interfaceC10800qa != null) {
            interfaceC10800qa = new C10780cz(interfaceC10800qa);
        }
        sparseArray.put(1, interfaceC10800qa);
        this.f49282vf.apply(sparseArray);
    }
}
