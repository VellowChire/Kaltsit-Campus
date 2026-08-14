package com.byazt.p285bo;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.DownloadMarketInterceptor;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.LongSupplier;

/* JADX INFO: renamed from: com.byazt.bo.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY, 15})
public abstract class AbstractC7260t extends AbstractC7729dt implements DownloadMarketInterceptor, LongSupplier {
    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (pluginValueSet != null && i == 223901) {
            if (!C11189dt.m54926vf(C9414td.f41929dt)) {
                pluginValueSet = C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-99999979, SparseArray.class)).m33673a();
            }
            if (pluginValueSet != null) {
                return (T) C9289dt.m43885vf().m43889vf(223902, interceptObmMarket((Map) C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-999902, SparseArray.class)).m33673a().objectValue(223902, Map.class))).m43887a();
            }
        }
        return null;
    }
}
