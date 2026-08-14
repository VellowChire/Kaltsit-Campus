package com.byazt.p786yd;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.yd.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1375, 15})
public abstract class AbstractC10884t implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f49482vf;

    public abstract void onCancel();

    public abstract void onSelected(int i, String str);

    public abstract void onShow();

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f49482vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM53100vf = m53100vf();
        this.f49482vf = pluginValueSetM53100vf;
        return pluginValueSetM53100vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m53100vf() {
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
        if (iIntValue != -99999986) {
            switch (iIntValue) {
                case 268013:
                    onSelected(pluginValueSetM33673a.intValue(0), (String) pluginValueSetM33673a.objectValue(1, String.class));
                    return null;
                case 268014:
                    onCancel();
                    return null;
                case 268015:
                    onShow();
                    return null;
                default:
                    return null;
            }
        }
        return values().sparseArray();
    }
}
