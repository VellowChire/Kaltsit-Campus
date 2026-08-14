package com.byazt.p649se;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.se.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 73})
public abstract class AbstractC9900i implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44624vf;

    public abstract void cancelDownload();

    public abstract void changeDownloadStatus();

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44624vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47843vf = m47843vf();
        this.f44624vf = pluginValueSetM47843vf;
        return pluginValueSetM47843vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47843vf() {
        return C7715vf.m33669vf().m33673a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        pluginValueSetM33673a.objectValue(-99999985, Class.class);
        switch (iIntValue) {
            case -99999986:
                return values().sparseArray();
            case 222101:
                changeDownloadStatus();
                return null;
            case 222102:
                cancelDownload();
                return null;
            default:
                return null;
        }
    }
}
