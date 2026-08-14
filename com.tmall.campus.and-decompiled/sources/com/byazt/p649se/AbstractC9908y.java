package com.byazt.p649se;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zjs.C11074a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.se.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public abstract class AbstractC9908y implements Function<SparseArray<Object>, Object> {
    public abstract void loss(Double d, String str, String str2);

    public abstract void setAdInteractionListener(C11074a c11074a);

    public abstract void setPrice(Double d);

    public abstract void win(Double d);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        pluginValueSetM33673a.objectValue(-99999985, Class.class);
        if (iIntValue != -99999986) {
            switch (iIntValue) {
                case 210101:
                    win(Double.valueOf(pluginValueSetM33673a.doubleValue(0)));
                    return null;
                case 210102:
                    loss(Double.valueOf(pluginValueSetM33673a.doubleValue(0)), (String) pluginValueSetM33673a.objectValue(1, String.class), (String) pluginValueSetM33673a.objectValue(2, String.class));
                    return null;
                case 210103:
                    setPrice(Double.valueOf(pluginValueSetM33673a.doubleValue(0)));
                    return null;
                case 210104:
                    setAdInteractionListener(new C11074a((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                default:
                    return null;
            }
        }
        return new SparseArray();
    }
}
