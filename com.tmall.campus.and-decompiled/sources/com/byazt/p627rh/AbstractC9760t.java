package com.byazt.p627rh;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rh.t */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1182, 15})
public abstract class AbstractC9760t implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f43883vf;

    public abstract List<AbstractC9756a> getAdLoadInfo();

    public abstract AbstractC9761vf getBestEcpm();

    public abstract List<AbstractC9761vf> getCacheList();

    public abstract List<AbstractC9761vf> getMultiBiddingEcpm();

    public abstract AbstractC9761vf getShowEcpm();

    public abstract boolean isReady();

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f43883vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47016vf = m47016vf();
        this.f43883vf = pluginValueSetM47016vf;
        return pluginValueSetM47016vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47016vf() {
        return C7715vf.m33669vf().m33673a();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        pluginValueSetM33673a.objectValue(-99999985, Class.class);
        if (iIntValue == -99999986) {
            return values().sparseArray();
        }
        switch (iIntValue) {
        }
        return null;
    }
}
