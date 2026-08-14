package com.byazt.p649se;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.hqs.C8151vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.se.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 120})
public abstract class AbstractC9904mj implements Function<SparseArray<Object>, Object> {
    public abstract boolean isShow();

    public abstract void resetDislikeStatus();

    public abstract void setDislikeInteractionCallback(C8151vf c8151vf);

    public abstract void setDislikeSource(String str);

    public abstract void showDislikeDialog();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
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
                case 240101:
                    showDislikeDialog();
                    return null;
                case 240102:
                    setDislikeInteractionCallback(new C8151vf((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 240103:
                    setDislikeSource((String) pluginValueSetM33673a.objectValue(0, String.class));
                    return null;
                case 240104:
                    resetDislikeStatus();
                    return null;
                case 240105:
                    return Boolean.class.cast(Boolean.valueOf(isShow()));
                default:
                    return null;
            }
        }
        return new SparseArray();
    }
}
