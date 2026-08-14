package com.byazt.p772xn;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xn.z */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_OPTIMIZE, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C10812z implements InterfaceC10784fo, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10784fo f49289a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f49290vf;

    public C10812z(InterfaceC10784fo interfaceC10784fo) {
        this.f49289a = interfaceC10784fo;
    }

    public C10812z(Function function) {
        this.f49290vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        return this.f49289a.coverterTo((Bitmap) sparseArray.get(1));
    }

    @Override // com.byazt.p772xn.InterfaceC10784fo
    public Bitmap coverterTo(Bitmap bitmap) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, bitmap);
        return (Bitmap) this.f49290vf.apply(sparseArray);
    }
}
