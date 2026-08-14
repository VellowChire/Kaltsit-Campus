package com.byazt.p745wl;

import android.util.SparseArray;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.evl.C7714t;
import com.byazt.evl.C7715vf;
import com.byazt.p497lc.C8781vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.Bridge;
import com.bykv.p828vk.openvk.api.proto.EventListener;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bykv.p828vk.openvk.api.proto.Result;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wl.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_UMID_NO_NETWORK_INIT, 16})
public class C10472vf<E> extends SparseArray<E> {

    /* JADX INFO: renamed from: a */
    public final PluginValueSet f47657a;

    /* JADX INFO: renamed from: vf */
    public final ValueSet f47658vf;

    public C10472vf(ValueSet valueSet) {
        this.f47658vf = valueSet == null ? C7714t.f32900vf : valueSet;
        this.f47657a = C7715vf.f32907vf;
    }

    public C10472vf(PluginValueSet pluginValueSet) {
        this.f47657a = pluginValueSet == null ? C7715vf.f32907vf : pluginValueSet;
        this.f47658vf = C7714t.f32900vf;
    }

    @Override // android.util.SparseArray
    public boolean contains(int i) {
        return super.contains(i) || this.f47658vf.containsKey(i) || this.f47657a.containsKey(i);
    }

    @Override // android.util.SparseArray
    public E get(int i, E e) {
        E e2 = (E) super.get(i, null);
        if (e2 != null) {
            return e2;
        }
        E eM51076vf = m51076vf(i);
        return eM51076vf != null ? eM51076vf : e;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [E, java.util.ArrayList, java.util.List] */
    /* JADX INFO: renamed from: vf */
    private E m51076vf(int i) {
        List list = (E) this.f47658vf.objectValue(i, Object.class);
        if (list == null) {
            list = (E) this.f47657a.objectValue(i, Object.class);
        }
        if (list != null) {
            if (i == 9) {
                if (list == Bridge.class) {
                    return Function.class;
                }
                if (list == ValueSet.class) {
                    return SparseArray.class;
                }
            } else {
                if (list instanceof Bridge) {
                    return (E) new C10471t((Bridge) list);
                }
                if (list instanceof ValueSet) {
                    return (E) new C10472vf((ValueSet) list);
                }
                if (list instanceof EventListener) {
                    return (E) new C10469dt((EventListener) list);
                }
                if (list instanceof Result) {
                    return (E) C8781vf.m40773vf((Result) list);
                }
                if (list instanceof List) {
                    List list2 = list;
                    if (!list2.isEmpty() && (list2.get(0) instanceof Bridge)) {
                        ?? r0 = (E) new ArrayList();
                        Iterator<E> it = list2.iterator();
                        while (it.hasNext()) {
                            r0.add(new C10471t((Bridge) it.next()));
                        }
                        return r0;
                    }
                } else if (list instanceof Map) {
                    return (E) C8781vf.m40771dt(list);
                }
            }
        }
        return (E) list;
    }
}
