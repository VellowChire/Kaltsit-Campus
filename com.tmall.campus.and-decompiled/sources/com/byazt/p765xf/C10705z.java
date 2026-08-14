package com.byazt.p765xf;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xf.z */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1773, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C10705z implements InterfaceC10697fo, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10697fo f49002a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49003vf;

    public C10705z(InterfaceC10697fo interfaceC10697fo) {
        this.f49002a = interfaceC10697fo;
    }

    public C10705z(Function function) {
        this.f49003vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        int iIntValue = ((Integer) ((SparseArray) obj).get(0)).intValue();
        if (iIntValue == 1) {
            return this.f49002a.getCustomAppList();
        }
        if (iIntValue == 2) {
            return this.f49002a.getCustomDevImeis();
        }
        if (iIntValue == 3) {
            return Boolean.valueOf(this.f49002a.isCanUseOaid());
        }
        if (iIntValue == 4) {
            return Boolean.valueOf(this.f49002a.isLimitPersonalAds());
        }
        if (iIntValue != 5) {
            return null;
        }
        return Boolean.valueOf(this.f49002a.isProgrammaticRecommend());
    }

    @Override // com.byazt.p765xf.InterfaceC10697fo
    public List getCustomAppList() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (List) this.f49003vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10697fo
    public List getCustomDevImeis() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (List) this.f49003vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10697fo
    public boolean isCanUseOaid() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Boolean) this.f49003vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10697fo
    public boolean isLimitPersonalAds() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return ((Boolean) this.f49003vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10697fo
    public boolean isProgrammaticRecommend() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return ((Boolean) this.f49003vf.apply(sparseArray)).booleanValue();
    }
}
