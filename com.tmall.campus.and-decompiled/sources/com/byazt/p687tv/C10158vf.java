package com.byazt.p687tv;

import android.util.SparseArray;
import com.byazt.p321de.C7499vf;
import com.byazt.p562oh.C9291t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.tv.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_ABR_SWITCH_COST, 16})
public class C10158vf extends C7499vf {
    public C10158vf(Function<SparseArray<Object>, Object> function) {
        PluginValueSet pluginValueSetM43897a;
        if (function == null || (pluginValueSetM43897a = C9291t.m43897a(function)) == null) {
            return;
        }
        m32069dt(pluginValueSetM43897a.stringValue(8505));
        m32073i(pluginValueSetM43897a.stringValue(8506));
        m32079vf(pluginValueSetM43897a.longValue(8507));
        m32083w(pluginValueSetM43897a.stringValue(8508));
        m32081vf((Map<String, String>) pluginValueSetM43897a.objectValue(8509, Map.class));
        m32075mj(pluginValueSetM43897a.stringValue(8510));
        m32085y(pluginValueSetM43897a.stringValue(8511));
        m32067a((Map<String, Object>) pluginValueSetM43897a.objectValue(8512, Map.class));
        m32077t(pluginValueSetM43897a.stringValue(8551));
        m32080vf(pluginValueSetM43897a.stringValue(8559));
    }
}
