package com.byazt.p649se;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.fim.C7775i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p821zr.C11179t;
import com.byazt.swg.C10068vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.se.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public abstract class AbstractC9898g extends AbstractC9897fo {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44617vf;

    public abstract void setCanInterruptVideoPlay(boolean z);

    public abstract void setDrawVideoListener(C10068vf c10068vf);

    public abstract void setPauseIcon(Bitmap bitmap, int i);

    @Override // com.byazt.p649se.AbstractC9897fo, com.byazt.p649se.AbstractC9901ju
    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44617vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47836vf = m47836vf();
        this.f44617vf = pluginValueSetM47836vf;
        return pluginValueSetM47836vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47836vf() {
        return super.values();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.byazt.p649se.AbstractC9897fo, com.byazt.p649se.AbstractC9901ju, com.byazt.p649se.AbstractC9908y, java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        C11179t c11179t;
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        pluginValueSetM33673a.objectValue(-99999985, Class.class);
        if (iIntValue == -99999986) {
            return values().sparseArray();
        }
        if (iIntValue != 140111) {
            switch (iIntValue) {
                case 170101:
                    setCanInterruptVideoPlay(pluginValueSetM33673a.booleanValue(0));
                    break;
                case 170102:
                    setPauseIcon((Bitmap) pluginValueSetM33673a.objectValue(0, Bitmap.class), pluginValueSetM33673a.intValue(1));
                    break;
                case 170103:
                    setDrawVideoListener(new C10068vf((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    break;
                default:
                    return super.apply(sparseArray);
            }
        } else {
            Function function = (Function) pluginValueSetM33673a.objectValue(0, Function.class);
            if (pluginValueSetM33673a.intValue(1) == 1) {
                c11179t = new C7775i(function);
            } else {
                c11179t = new C11179t(function);
            }
            setExpressRenderListener(c11179t);
        }
        return null;
    }
}
