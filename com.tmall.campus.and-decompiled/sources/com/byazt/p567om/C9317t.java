package com.byazt.p567om;

import android.util.SparseArray;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.om.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD, 15})
public class C9317t {

    /* JADX INFO: renamed from: vf */
    public final PluginValueSet f41278vf;

    /* JADX INFO: renamed from: vf */
    public static C9317t m44016vf(PluginValueSet pluginValueSet) {
        return new C9317t(pluginValueSet);
    }

    private C9317t(PluginValueSet pluginValueSet) {
        this.f41278vf = pluginValueSet;
    }

    /* JADX INFO: renamed from: vf */
    public Function<SparseArray<Object>, Object> m44017vf() {
        if (m44015a()) {
            return (Function) this.f41278vf.objectValue(8301, Function.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private boolean m44015a() {
        PluginValueSet pluginValueSet = this.f41278vf;
        return (pluginValueSet == null || pluginValueSet.isEmpty()) ? false : true;
    }
}
