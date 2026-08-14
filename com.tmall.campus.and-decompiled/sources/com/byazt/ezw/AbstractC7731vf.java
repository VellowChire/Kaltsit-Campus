package com.byazt.ezw;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.LongSupplier;

/* JADX INFO: renamed from: com.byazt.ezw.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 738, 16})
public abstract class AbstractC7731vf extends AbstractC7729dt implements LongSupplier {
    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    public abstract void onAppBackground();

    public abstract void onAppForeground();

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 0) {
            onAppBackground();
            return null;
        }
        if (i != 1) {
            return null;
        }
        onAppForeground();
        return null;
    }
}
