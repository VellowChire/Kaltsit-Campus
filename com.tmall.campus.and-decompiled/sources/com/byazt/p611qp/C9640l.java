package com.byazt.p611qp;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p611qp.InterfaceC9635fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qp.l */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1059, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C9640l implements InterfaceC9635fo, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9635fo f43279a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f43280vf;

    public C9640l(InterfaceC9635fo interfaceC9635fo) {
        this.f43279a = interfaceC9635fo;
    }

    public C9640l(Function function) {
        this.f43280vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        Object obj2 = sparseArray.get(1);
        Object c9637h = sparseArray.get(2);
        Object c9646z = sparseArray.get(3);
        if (c9637h != null) {
            c9637h = new C9637h((Function) c9637h);
        }
        if (c9646z != null) {
            c9646z = new C9646z((Function) c9646z);
        }
        this.f43279a.execVideoPreload((Context) obj2, (InterfaceC9639ju) c9637h, (InterfaceC9635fo.vf) c9646z);
        return null;
    }

    @Override // com.byazt.p611qp.InterfaceC9635fo
    public void execVideoPreload(Context context, InterfaceC9639ju interfaceC9639ju, InterfaceC9635fo.vf vfVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, context);
        if (interfaceC9639ju != null) {
            interfaceC9639ju = new C9637h(interfaceC9639ju);
        }
        sparseArray.put(2, interfaceC9639ju);
        if (vfVar != null) {
            vfVar = new C9646z(vfVar);
        }
        sparseArray.put(3, vfVar);
        this.f43280vf.apply(sparseArray);
    }
}
