package com.byazt.p627rh;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;

/* JADX INFO: renamed from: com.byazt.rh.dt */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1182, 71})
public abstract class AbstractC9757dt extends AbstractC9760t {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f43878vf;

    public abstract void destroy();

    @Override // com.byazt.p627rh.AbstractC9760t
    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f43878vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47011vf = m47011vf();
        this.f43878vf = pluginValueSetM47011vf;
        return pluginValueSetM47011vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47011vf() {
        return C7715vf.m33672vf(super.values()).m33673a();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.byazt.p627rh.AbstractC9760t, java.util.function.Function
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
        if (iIntValue == 270007) {
            destroy();
            return null;
        }
        return super.apply(sparseArray);
    }
}
