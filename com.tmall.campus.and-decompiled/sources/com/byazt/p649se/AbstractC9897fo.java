package com.byazt.p649se;

import android.util.SparseArray;
import com.byazt.dku.C7522a;
import com.byazt.dku.C7523vf;
import com.byazt.evl.C7715vf;
import com.byazt.fim.C7775i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p732vy.AbstractC10381vf;
import com.byazt.p821zr.C11179t;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.se.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 88})
public abstract class AbstractC9897fo extends AbstractC9901ju {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44612vf;

    public abstract int getAdViewHeight();

    public abstract int getAdViewWidth();

    public abstract AbstractC10381vf getCustomVideo();

    public abstract double getVideoDuration();

    public abstract void setVideoAdListener(C7523vf c7523vf);

    public abstract void setVideoRewardListener(C7522a c7522a);

    @Override // com.byazt.p649se.AbstractC9901ju
    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44612vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47831vf = m47831vf();
        this.f44612vf = pluginValueSetM47831vf;
        return pluginValueSetM47831vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47831vf() {
        C7715vf c7715vfM33672vf = C7715vf.m33672vf(super.values());
        c7715vfM33672vf.m33677vf(160001, C11189dt.m54925vf(new Supplier<Double>() { // from class: com.byazt.se.fo.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Double get() {
                return Double.valueOf(AbstractC9897fo.this.getVideoDuration());
            }
        }));
        c7715vfM33672vf.m33677vf(160002, C11189dt.m54925vf(new Supplier<AbstractC10381vf>() { // from class: com.byazt.se.fo.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public AbstractC10381vf get() {
                return AbstractC9897fo.this.getCustomVideo();
            }
        }));
        c7715vfM33672vf.m33677vf(160003, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.fo.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9897fo.this.getAdViewWidth());
            }
        }));
        c7715vfM33672vf.m33677vf(160004, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.fo.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9897fo.this.getAdViewHeight());
            }
        }));
        return c7715vfM33672vf.m33673a();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.byazt.p649se.AbstractC9901ju, com.byazt.p649se.AbstractC9908y, java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        C11179t c11179t;
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        pluginValueSetM33673a.objectValue(-99999985, Class.class);
        switch (iIntValue) {
            case -99999986:
                return values().sparseArray();
            case 140111:
                Function function = (Function) pluginValueSetM33673a.objectValue(0, Function.class);
                if (pluginValueSetM33673a.intValue(1) == 1) {
                    c11179t = new C7775i(function);
                } else {
                    c11179t = new C11179t(function);
                }
                setExpressRenderListener(c11179t);
                return null;
            case 160101:
                setVideoAdListener(new C7523vf((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                return null;
            case 160102:
                setVideoRewardListener(new C7522a((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                return null;
            default:
                return super.apply(sparseArray);
        }
    }
}
