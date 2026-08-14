package com.byazt.p772xn;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.xj */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, 1282})
public class C10809xj implements InterfaceC10802s, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10802s f49287a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49288vf;

    public C10809xj(InterfaceC10802s interfaceC10802s) {
        this.f49287a = interfaceC10802s;
    }

    public C10809xj(Function function) {
        this.f49288vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == 1) {
            Object obj2 = sparseArray.get(1);
            Object c10790ju = sparseArray.get(2);
            if (c10790ju != null) {
                c10790ju = new C10790ju((Function) c10790ju);
            }
            this.f49287a.onStepStart((String) obj2, (InterfaceC10791l) c10790ju);
            return null;
        }
        if (iIntValue != 2) {
            return null;
        }
        Object obj3 = sparseArray.get(1);
        Object c10790ju2 = sparseArray.get(2);
        if (c10790ju2 != null) {
            c10790ju2 = new C10790ju((Function) c10790ju2);
        }
        this.f49287a.onStepEnd((String) obj3, (InterfaceC10791l) c10790ju2);
        return null;
    }

    @Override // com.byazt.p772xn.InterfaceC10802s
    public void onStepEnd(String str, InterfaceC10791l interfaceC10791l) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        if (interfaceC10791l != null) {
            interfaceC10791l = new C10790ju(interfaceC10791l);
        }
        sparseArray.put(2, interfaceC10791l);
        this.f49288vf.apply(sparseArray);
    }

    @Override // com.byazt.p772xn.InterfaceC10802s
    public void onStepStart(String str, InterfaceC10791l interfaceC10791l) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        if (interfaceC10791l != null) {
            interfaceC10791l = new C10790ju(interfaceC10791l);
        }
        sparseArray.put(2, interfaceC10791l);
        this.f49288vf.apply(sparseArray);
    }
}
