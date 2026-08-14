package com.byazt.p639ru;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.ru.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 779, 71})
public abstract class AbstractC9845dt implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44208vf;

    public abstract Map<String, Object> getAppInfoExtra();

    public abstract String getAppName();

    public abstract String getAuthorName();

    public abstract String getFunctionDescUrl();

    public abstract long getPackageSizeBytes();

    public abstract Map<String, String> getPermissionsMap();

    public abstract String getPermissionsUrl();

    public abstract String getPrivacyAgreement();

    public abstract String getRegUrl();

    public abstract String getVersionName();

    /* JADX INFO: renamed from: vf */
    public PluginValueSet m47321vf() {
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
            if (iIntValue == 271047) {
                return getFunctionDescUrl();
            }
            if (iIntValue == 271051) {
                return getRegUrl();
            }
            switch (iIntValue) {
            }
            return null;
        }
        PluginValueSet pluginValueSet = this.f44208vf;
        if (pluginValueSet != null) {
            return pluginValueSet.sparseArray();
        }
        PluginValueSet pluginValueSetM47321vf = m47321vf();
        this.f44208vf = pluginValueSetM47321vf;
        return pluginValueSetM47321vf.sparseArray();
    }
}
