package com.byazt.p412hj;

import android.util.SparseArray;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.hj.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, 63})
public abstract class AbstractC8134a implements Function<SparseArray<Object>, Object> {
    /* JADX INFO: renamed from: vf */
    public abstract void mo36630vf(Object obj);

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null || ((Integer) sparseArray.get(-99999987)).intValue() != 1) {
            return null;
        }
        mo36630vf(sparseArray.get(0, Object.class));
        return null;
    }
}
