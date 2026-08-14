package com.byazt.p772xn;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.g */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10785g implements InterfaceC10810y, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10810y f49267a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49268vf;

    public C10785g(InterfaceC10810y interfaceC10810y) {
        this.f49267a = interfaceC10810y;
    }

    public C10785g(Function function) {
        this.f49268vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        int iIntValue = ((Integer) ((SparseArray) obj).get(0)).intValue();
        if (iIntValue == 1) {
            return Long.valueOf(this.f49267a.getStartRequestTime());
        }
        if (iIntValue == 2) {
            return Long.valueOf(this.f49267a.getFirstFrameTime());
        }
        if (iIntValue != 3) {
            return null;
        }
        return Long.valueOf(this.f49267a.getEndRequestTime());
    }

    @Override // com.byazt.p772xn.InterfaceC10810y
    public long getEndRequestTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Long) this.f49268vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10810y
    public long getFirstFrameTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Long) this.f49268vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p772xn.InterfaceC10810y
    public long getStartRequestTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Long) this.f49268vf.apply(sparseArray)).longValue();
    }
}
