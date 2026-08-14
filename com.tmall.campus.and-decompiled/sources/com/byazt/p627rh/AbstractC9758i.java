package com.byazt.p627rh;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.fim.C7778w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.rh.i */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1182, 73})
public abstract class AbstractC9758i extends AbstractC9760t {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f43879vf;

    public abstract boolean hasDislike();

    public abstract boolean isExpress();

    public abstract void onPause();

    public abstract void onResume();

    public abstract void setShakeViewListener(C7778w c7778w);

    public abstract void setUseCustomVideo(boolean z);

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47012vf() {
        C7715vf c7715vfM33672vf = C7715vf.m33672vf(super.values());
        c7715vfM33672vf.m33677vf(270008, C11189dt.m54925vf(new Supplier<Boolean>() { // from class: com.byazt.rh.i.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(AbstractC9758i.this.hasDislike());
            }
        }));
        c7715vfM33672vf.m33677vf(270011, C11189dt.m54925vf(new Supplier<Boolean>() { // from class: com.byazt.rh.i.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(AbstractC9758i.this.isExpress());
            }
        }));
        return c7715vfM33672vf.m33673a();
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
        switch (iIntValue) {
            case -99999986:
                PluginValueSet pluginValueSet = this.f43879vf;
                if (pluginValueSet != null) {
                    return pluginValueSet.sparseArray();
                }
                PluginValueSet pluginValueSetM47012vf = m47012vf();
                this.f43879vf = pluginValueSetM47012vf;
                return pluginValueSetM47012vf.sparseArray();
            case 270009:
                setUseCustomVideo(pluginValueSetM33673a.booleanValue(0));
                return null;
            case 270010:
                setShakeViewListener(new C7778w((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                return null;
            case 271048:
                onResume();
                return null;
            case 271049:
                onPause();
                return null;
            default:
                return super.apply(sparseArray);
        }
    }
}
