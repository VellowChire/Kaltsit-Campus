package com.byazt.zsh;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.evl.C7715vf;
import com.byazt.odb.C9276vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.zsh.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 756, 71})
public class C11189dt {
    /* JADX INFO: renamed from: vf */
    public static boolean m54926vf(int i) {
        return i >= 6803 && i < 7000;
    }

    /* JADX INFO: renamed from: vf */
    public static <T> Object m54925vf(final Supplier<T> supplier) {
        return m54926vf(C9276vf.m43836vf().m43837a()) ? new ValueSet.ValueGetter<Object>() { // from class: com.byazt.zsh.dt.1
            /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
            @Override // com.bykv.vk.openvk.api.proto.ValueSet.ValueGetter, java.util.function.Supplier
            public T get() {
                return supplier.get();
            }
        } : supplier;
    }

    /* JADX INFO: renamed from: vf */
    public static Object m54924vf(SparseArray<Object> sparseArray) {
        return m54926vf(C9276vf.m43836vf().m43837a()) ? C7714t.m33660vf(sparseArray).m33661a() : sparseArray;
    }

    /* JADX INFO: renamed from: vf */
    public static PluginValueSet m54923vf(int i, PluginValueSet pluginValueSet) {
        if (m54926vf(C9276vf.m43836vf().m43837a())) {
            return C7715vf.m33671vf(((ValueSet) pluginValueSet.objectValue(i, ValueSet.class)).sparseArray()).m33673a();
        }
        return C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(i, SparseArray.class)).m33673a();
    }
}
