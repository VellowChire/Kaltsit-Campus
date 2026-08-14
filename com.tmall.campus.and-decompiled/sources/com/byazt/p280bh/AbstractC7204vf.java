package com.byazt.p280bh;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qrv.C9655a;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.bh.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 855, 16})
public abstract class AbstractC7204vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f30032vf;

    public abstract void loadDrawAdByAdm(String str, C9655a c9655a);

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f30032vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM29519vf = m29519vf();
        this.f30032vf = pluginValueSetM29519vf;
        return pluginValueSetM29519vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m29519vf() {
        return C7715vf.m33669vf().m33673a();
    }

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
        if (iIntValue == 270031) {
            loadDrawAdByAdm((String) pluginValueSetM33673a.objectValue(0, String.class), new C9655a((Function) pluginValueSetM33673a.objectValue(1, Function.class)));
        }
        return null;
    }
}
