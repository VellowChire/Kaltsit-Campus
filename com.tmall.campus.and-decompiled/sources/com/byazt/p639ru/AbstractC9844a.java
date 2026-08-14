package com.byazt.p639ru;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.ru.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 779, 63})
public abstract class AbstractC9844a implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44207vf;

    public abstract int getCallToActionId();

    public abstract int getDecriptionTextId();

    public abstract Map<String, Integer> getExtras();

    public abstract int getGroupImage1Id();

    public abstract int getGroupImage2Id();

    public abstract int getGroupImage3Id();

    public abstract int getIconImageId();

    public abstract int getLayoutId();

    public abstract int getLogoLayoutId();

    public abstract int getMainImageId();

    public abstract int getMediaViewId();

    public abstract int getShakeViewContainerId();

    public abstract int getSourceId();

    public abstract int getTitleId();

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47320vf() {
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
        if (iIntValue != -99999986) {
            switch (iIntValue) {
            }
            return null;
        }
        PluginValueSet pluginValueSet = this.f44207vf;
        if (pluginValueSet != null) {
            return pluginValueSet.sparseArray();
        }
        PluginValueSet pluginValueSetM47320vf = m47320vf();
        this.f44207vf = pluginValueSetM47320vf;
        return pluginValueSetM47320vf.sparseArray();
    }
}
