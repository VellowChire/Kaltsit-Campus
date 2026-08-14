package com.byazt.p732vy;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.vy.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2371, 16})
public abstract class AbstractC10381vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f47127vf;

    public abstract String getVideoUrl();

    public abstract void reportVideoAutoStart();

    public abstract void reportVideoBreak(long j);

    public abstract void reportVideoContinue(long j);

    public abstract void reportVideoError(long j, int i, int i2);

    public abstract void reportVideoFinish();

    public abstract void reportVideoPause(long j);

    public abstract void reportVideoStart();

    public abstract void reportVideoStartError(int i, int i2);

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f47127vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM50633vf = m50633vf();
        this.f47127vf = pluginValueSetM50633vf;
        return pluginValueSetM50633vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m50633vf() {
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
                case 162101:
                    return getVideoUrl();
                case 162102:
                    reportVideoStart();
                    return null;
                case 162103:
                    reportVideoPause(pluginValueSetM33673a.longValue(0));
                    return null;
                case 162104:
                    reportVideoContinue(pluginValueSetM33673a.longValue(0));
                    return null;
                case 162105:
                    reportVideoFinish();
                    return null;
                case 162106:
                    reportVideoBreak(pluginValueSetM33673a.longValue(0));
                    return null;
                case 162107:
                    reportVideoAutoStart();
                    return null;
                case 162108:
                    reportVideoStartError(pluginValueSetM33673a.intValue(0), pluginValueSetM33673a.intValue(1));
                    return null;
                case 162109:
                    reportVideoError(pluginValueSetM33673a.longValue(0), pluginValueSetM33673a.intValue(1), pluginValueSetM33673a.intValue(2));
                    return null;
                default:
                    return null;
            }
        }
        return values().sparseArray();
    }
}
