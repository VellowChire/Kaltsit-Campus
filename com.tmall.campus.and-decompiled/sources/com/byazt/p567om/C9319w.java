package com.byazt.p567om;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p364fe.C7764t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.om.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD, 80})
public class C9319w extends AbstractC7729dt implements Supplier<SparseArray<Object>> {

    /* JADX INFO: renamed from: vf */
    public C7764t f41295vf;

    public C9319w(C7764t c7764t) {
        this.f41295vf = c7764t;
    }

    public PluginValueSet values() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        C7764t c7764t = this.f41295vf;
        c7715vfM33669vf.m33674vf(8481, c7764t != null ? c7764t.m34160vf() : 0.0d);
        C7764t c7764t2 = this.f41295vf;
        c7715vfM33669vf.m33674vf(8482, c7764t2 != null ? c7764t2.m34159a() : 0.0d);
        return c7715vfM33669vf.m33673a();
    }

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == -99999986) {
            return (T) values().sparseArray();
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.function.Supplier
    public SparseArray<Object> get() {
        PluginValueSet pluginValueSetValues = values();
        if (pluginValueSetValues != null) {
            return pluginValueSetValues.sparseArray();
        }
        return null;
    }
}
