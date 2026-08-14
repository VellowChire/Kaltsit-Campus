package com.byazt.p649se;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.se.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 16})
public abstract class AbstractC9906vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44665vf;

    public abstract int getCode();

    public abstract String getMsg();

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44665vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47884vf = m47884vf();
        this.f44665vf = pluginValueSetM47884vf;
        return pluginValueSetM47884vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47884vf() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(263001, C11189dt.m54925vf(new Supplier<Object>() { // from class: com.byazt.se.vf.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9906vf.this.getCode());
            }
        }));
        c7715vfM33669vf.m33677vf(263002, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.vf.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9906vf.this.getMsg();
            }
        }));
        return c7715vfM33669vf.m33673a();
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        pluginValueSetM33673a.objectValue(-99999985, Class.class);
        if (iIntValue != -99999986) {
            return null;
        }
        return values().sparseArray();
    }
}
