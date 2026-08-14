package com.byazt.p285bo;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.IDownloadButtonClickListener;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.LongSupplier;

/* JADX INFO: renamed from: com.byazt.bo.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY, 16})
public abstract class AbstractC7261vf extends AbstractC7729dt implements IDownloadButtonClickListener, LongSupplier {
    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (pluginValueSet == null) {
            return null;
        }
        if (i == 223100) {
            if (!C11189dt.m54926vf(C9414td.f41929dt)) {
                pluginValueSet = C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-99999979, SparseArray.class)).m33673a();
            }
            handleComplianceDialog(C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-999902, SparseArray.class)).m33673a().booleanValue(223101));
        } else if (i == 223110) {
            handleMarketFailedComplianceDialog();
        }
        return null;
    }
}
