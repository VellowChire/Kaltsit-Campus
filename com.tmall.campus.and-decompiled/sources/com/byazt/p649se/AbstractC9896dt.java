package com.byazt.p649se;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.se.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 71})
public abstract class AbstractC9896dt implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44610vf;

    public abstract List<C9907w> getFilterWords();

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44610vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47829vf = m47829vf();
        this.f44610vf = pluginValueSetM47829vf;
        return pluginValueSetM47829vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47829vf() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(243001, C11189dt.m54925vf(new Supplier<List<C9907w>>() { // from class: com.byazt.se.dt.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public List<C9907w> get() {
                return AbstractC9896dt.this.getFilterWords();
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
