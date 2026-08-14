package com.byazt.p280bh;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qrv.C9659t;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.bh.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 855, 63})
public abstract class AbstractC7203a implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f30031vf;

    public abstract void loadNativeAdByAdm(String str, C9659t c9659t);

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f30031vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM29518vf = m29518vf();
        this.f30031vf = pluginValueSetM29518vf;
        return pluginValueSetM29518vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m29518vf() {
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
        if (iIntValue == 270028) {
            loadNativeAdByAdm((String) pluginValueSetM33673a.objectValue(0, String.class), new C9659t((Function) pluginValueSetM33673a.objectValue(1, Function.class)));
        }
        return null;
    }
}
