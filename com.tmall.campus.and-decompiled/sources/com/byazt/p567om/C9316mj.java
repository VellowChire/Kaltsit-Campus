package com.byazt.p567om;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p423hv.C8168a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.om.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD, 120})
public class C9316mj extends AbstractC7729dt implements Supplier<SparseArray<Object>> {

    /* JADX INFO: renamed from: vf */
    public C8168a f41277vf;

    public C9316mj(C8168a c8168a) {
        this.f41277vf = c8168a;
    }

    public PluginValueSet values() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(8476, getCustomAppList());
        c7715vfM33669vf.m33677vf(8477, getCustomDevImeis());
        c7715vfM33669vf.m33679vf(8478, isCanUseOaid());
        c7715vfM33669vf.m33679vf(8027, isLimitPersonalAds());
        c7715vfM33669vf.m33679vf(8028, isProgrammaticRecommend());
        return c7715vfM33669vf.m33673a();
    }

    public List<String> getCustomAppList() {
        C8168a c8168a = this.f41277vf;
        if (c8168a != null) {
            return c8168a.m36992vf();
        }
        return null;
    }

    public List<String> getCustomDevImeis() {
        C8168a c8168a = this.f41277vf;
        if (c8168a != null) {
            return c8168a.m36988a();
        }
        return null;
    }

    public boolean isCanUseOaid() {
        C8168a c8168a = this.f41277vf;
        if (c8168a != null) {
            return c8168a.m36991t();
        }
        return true;
    }

    public boolean isLimitPersonalAds() {
        C8168a c8168a = this.f41277vf;
        if (c8168a != null) {
            return c8168a.m36989dt();
        }
        return false;
    }

    public boolean isProgrammaticRecommend() {
        C8168a c8168a = this.f41277vf;
        if (c8168a != null) {
            return c8168a.m36990i();
        }
        return true;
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
