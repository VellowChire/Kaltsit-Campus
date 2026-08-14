package com.byazt.p611qp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p611qp.InterfaceC9635fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qp.z */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1059, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C9646z implements InterfaceC9635fo.vf, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9635fo.vf f43285a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f43286vf;

    public C9646z(InterfaceC9635fo.vf vfVar) {
        this.f43285a = vfVar;
    }

    public C9646z(Function function) {
        this.f43286vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == 1) {
            Object c9637h = sparseArray.get(1);
            Object obj2 = sparseArray.get(2);
            if (c9637h != null) {
                c9637h = new C9637h((Function) c9637h);
            }
            this.f43285a.onVideoPreloadSuccess((InterfaceC9639ju) c9637h, ((Integer) obj2).intValue());
            return null;
        }
        if (iIntValue == 2) {
            Object c9637h2 = sparseArray.get(1);
            Object obj3 = sparseArray.get(2);
            Object obj4 = sparseArray.get(3);
            if (c9637h2 != null) {
                c9637h2 = new C9637h((Function) c9637h2);
            }
            this.f43285a.onVideoPreloadFail((InterfaceC9639ju) c9637h2, ((Integer) obj3).intValue(), (String) obj4);
            return null;
        }
        if (iIntValue != 3) {
            return null;
        }
        Object c9637h3 = sparseArray.get(1);
        Object obj5 = sparseArray.get(2);
        if (c9637h3 != null) {
            c9637h3 = new C9637h((Function) c9637h3);
        }
        this.f43285a.cancel((InterfaceC9639ju) c9637h3, ((Integer) obj5).intValue());
        return null;
    }

    @Override // com.byazt.p611qp.InterfaceC9635fo.vf
    public void cancel(InterfaceC9639ju interfaceC9639ju, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        if (interfaceC9639ju != null) {
            interfaceC9639ju = new C9637h(interfaceC9639ju);
        }
        sparseArray.put(1, interfaceC9639ju);
        sparseArray.put(2, Integer.valueOf(i));
        this.f43286vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9635fo.vf
    public void onVideoPreloadFail(InterfaceC9639ju interfaceC9639ju, int i, String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        if (interfaceC9639ju != null) {
            interfaceC9639ju = new C9637h(interfaceC9639ju);
        }
        sparseArray.put(1, interfaceC9639ju);
        sparseArray.put(2, Integer.valueOf(i));
        sparseArray.put(3, str);
        this.f43286vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9635fo.vf
    public void onVideoPreloadSuccess(InterfaceC9639ju interfaceC9639ju, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        if (interfaceC9639ju != null) {
            interfaceC9639ju = new C9637h(interfaceC9639ju);
        }
        sparseArray.put(1, interfaceC9639ju);
        sparseArray.put(2, Integer.valueOf(i));
        this.f43286vf.apply(sparseArray);
    }
}
