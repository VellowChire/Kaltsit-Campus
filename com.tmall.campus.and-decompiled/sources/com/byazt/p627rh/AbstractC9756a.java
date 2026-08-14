package com.byazt.p627rh;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.rh.a */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1182, 63})
public abstract class AbstractC9756a implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f43872vf;

    public abstract String getAdType();

    public abstract String getAdnName();

    public abstract int getErrCode();

    public abstract String getErrMsg();

    public abstract String getMediationRit();

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f43872vf;
        if (pluginValueSet != null) {
            return C7715vf.m33672vf(pluginValueSet).m33673a();
        }
        PluginValueSet pluginValueSetM47005vf = m47005vf();
        this.f43872vf = pluginValueSetM47005vf;
        return C7715vf.m33672vf(pluginValueSetM47005vf).m33673a();
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47005vf() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(271001, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.a.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9756a.this.getMediationRit();
            }
        }));
        c7715vfM33669vf.m33677vf(271002, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.a.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9756a.this.getAdnName();
            }
        }));
        c7715vfM33669vf.m33677vf(271003, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.a.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9756a.this.getAdType();
            }
        }));
        c7715vfM33669vf.m33677vf(271004, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.rh.a.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9756a.this.getErrCode());
            }
        }));
        c7715vfM33669vf.m33677vf(271005, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.a.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9756a.this.getErrMsg();
            }
        }));
        return c7715vfM33669vf.m33673a();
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
            return null;
        }
        return values().sparseArray();
    }
}
