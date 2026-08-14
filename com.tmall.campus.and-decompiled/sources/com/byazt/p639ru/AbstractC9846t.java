package com.byazt.p639ru;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.fim.C7777vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.ru.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 779, 15})
public abstract class AbstractC9846t implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44209vf;

    public abstract void setDislikeCallback(C7777vf c7777vf);

    public abstract void showDislikeDialog();

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44209vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47322vf = m47322vf();
        this.f44209vf = pluginValueSetM47322vf;
        return pluginValueSetM47322vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47322vf() {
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
        switch (iIntValue) {
            case -99999986:
                return values().sparseArray();
            case 270032:
                showDislikeDialog();
                return null;
            case 270033:
                setDislikeCallback(new C7777vf((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                return null;
            default:
                return null;
        }
    }
}
