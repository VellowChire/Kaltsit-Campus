package com.byazt.p285bo;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadEventConfig;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.OnItemClickListener;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.LongSupplier;

/* JADX INFO: renamed from: com.byazt.bo.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY, 71})
public abstract class AbstractC7258dt extends AbstractC7729dt implements OnItemClickListener, LongSupplier {
    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    public abstract void onItemClick();

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (pluginValueSet == null) {
            return null;
        }
        if (!C11189dt.m54926vf(C9414td.f41929dt)) {
            pluginValueSet = C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-99999979, SparseArray.class)).m33673a();
        }
        if (i == 223200 && pluginValueSet != null) {
            PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-999902, SparseArray.class)).m33673a();
            onItemClick((Function<SparseArray<Object>, Object>) pluginValueSetM33673a.objectValue(223201, Function.class), (Function<SparseArray<Object>, Object>) pluginValueSetM33673a.objectValue(223202, Function.class), (Function<SparseArray<Object>, Object>) pluginValueSetM33673a.objectValue(223203, Function.class));
        }
        return null;
    }

    private void onItemClick(Function<SparseArray<Object>, Object> function, Function<SparseArray<Object>, Object> function2, Function<SparseArray<Object>, Object> function3) {
        onItemClick();
    }

    @Override // com.byazt.p756ww.OnItemClickListener
    public void onItemClick(DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        onItemClick();
    }
}
