package com.byazt.p497lc;

import android.util.SparseArray;
import com.byazt.evl.C7713a;
import com.byazt.evl.C7714t;
import com.byazt.p562oh.C9292vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p745wl.C10468a;
import com.byazt.p745wl.C10469dt;
import com.byazt.p745wl.C10470i;
import com.byazt.p745wl.C10471t;
import com.byazt.p745wl.C10472vf;
import com.bykv.p828vk.openvk.api.proto.Bridge;
import com.bykv.p828vk.openvk.api.proto.EventListener;
import com.bykv.p828vk.openvk.api.proto.Result;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.lc.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 661, 16})
public class C8781vf {
    /* JADX INFO: renamed from: vf */
    public static Result m40775vf(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        return C7713a.m33652vf().m33654vf(valueSetM33661a.intValue(-999900)).m33656vf(valueSetM33661a.stringValue(-999901)).m33657vf(valueSetM33661a.booleanValue(-999903)).m33655vf(m40769a((SparseArray<Object>) valueSetM33661a.objectValue(-999902, SparseArray.class))).m33653a();
    }

    /* JADX INFO: renamed from: a */
    public static ValueSet m40769a(SparseArray<Object> sparseArray) {
        SparseArray<Object> sparseArrayM43900vf;
        if (sparseArray == null) {
            return null;
        }
        C7714t c7714tM33658vf = C7714t.m33658vf();
        for (int i = 0; i < sparseArray.size(); i++) {
            int iKeyAt = sparseArray.keyAt(i);
            m40777vf(c7714tM33658vf, iKeyAt, sparseArray.get(iKeyAt));
        }
        if ((sparseArray instanceof C9292vf) && (sparseArrayM43900vf = ((C9292vf) sparseArray).m43900vf()) != null && sparseArrayM43900vf.size() > 0) {
            for (int i2 = 0; i2 < sparseArrayM43900vf.size(); i2++) {
                int iKeyAt2 = sparseArrayM43900vf.keyAt(i2);
                m40777vf(c7714tM33658vf, iKeyAt2, sparseArrayM43900vf.get(iKeyAt2));
            }
        }
        return c7714tM33658vf.m33661a();
    }

    /* JADX INFO: renamed from: vf */
    private static void m40777vf(C7714t c7714t, int i, final Object obj) {
        boolean z = obj instanceof Function;
        if (z) {
            if ((obj instanceof LongSupplier) && ((LongSupplier) obj).getAsLong() == -99999981) {
                c7714t.m33666vf(i, new C10470i((Function) obj));
                return;
            } else {
                c7714t.m33666vf(i, new C10468a((Function) obj));
                return;
            }
        }
        if (obj instanceof SparseArray) {
            if (i == -99999979) {
                c7714t.m33666vf(i, m40775vf((SparseArray<Object>) obj));
                return;
            } else {
                c7714t.m33666vf(i, m40769a((SparseArray<Object>) obj));
                return;
            }
        }
        if ((obj instanceof Supplier) && !z && !(obj instanceof ValueSet)) {
            c7714t.m33666vf(i, new Supplier<Object>() { // from class: com.byazt.lc.vf.1
                @Override // java.util.function.Supplier
                public Object get() {
                    return C8781vf.m40770a(((Supplier) obj).get());
                }
            });
            return;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (!list.isEmpty() && (list.get(0) instanceof Function)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C10468a((Function) it.next()));
                }
                c7714t.m33666vf(i, arrayList);
                return;
            }
            c7714t.m33666vf(i, obj);
            return;
        }
        if (obj instanceof Map) {
            c7714t.m33666vf(i, m40772t(obj));
        } else {
            c7714t.m33666vf(i, obj);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static SparseArray<Object> m40774vf(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return new SparseArray<>();
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -99999986);
        sparseArray.put(-99999985, SparseArray.class);
        Object objApply = function.apply(sparseArray);
        if (objApply instanceof SparseArray) {
            return (SparseArray) objApply;
        }
        return new SparseArray<>();
    }

    /* JADX INFO: renamed from: vf */
    public static Object m40776vf(Object obj) {
        if (obj instanceof Bridge) {
            return new C10471t((Bridge) obj);
        }
        if (obj instanceof ValueSet) {
            return new C10472vf((ValueSet) obj);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.isEmpty() || !(list.get(0) instanceof Bridge)) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C10471t((Bridge) it.next()));
            }
            return arrayList;
        }
        if (obj instanceof Map) {
            return m40771dt(obj);
        }
        if (obj == Bridge.class) {
            return Function.class;
        }
        return obj == ValueSet.class ? SparseArray.class : obj;
    }

    /* JADX INFO: renamed from: a */
    public static Object m40770a(Object obj) {
        if (obj instanceof Function) {
            return new C10468a((Function) obj);
        }
        if (obj instanceof SparseArray) {
            return m40769a((SparseArray<Object>) obj);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.isEmpty() || !(list.get(0) instanceof Function)) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C10468a((Function) it.next()));
            }
            return arrayList;
        }
        if (obj instanceof Map) {
            return m40772t(obj);
        }
        if (obj == Function.class) {
            return Bridge.class;
        }
        return obj == SparseArray.class ? ValueSet.class : obj;
    }

    /* JADX INFO: renamed from: t */
    public static Object m40772t(Object obj) {
        final HashMap map = new HashMap();
        ((Map) obj).forEach(new BiConsumer<Object, Object>() { // from class: com.byazt.lc.vf.2
            @Override // java.util.function.BiConsumer
            public void accept(Object obj2, Object obj3) {
                if (obj3 instanceof Function) {
                    if ((obj3 instanceof LongSupplier) && ((LongSupplier) obj3).getAsLong() == -99999981) {
                        map.put(obj2, new C10470i((Function) obj3));
                        return;
                    } else {
                        map.put(obj2, new C10468a((Function) obj3));
                        return;
                    }
                }
                if (obj3 instanceof SparseArray) {
                    map.put(obj2, C8781vf.m40769a((SparseArray<Object>) obj3));
                    return;
                }
                if (obj3 == Function.class) {
                    map.put(obj2, Bridge.class);
                } else if (obj3 == SparseArray.class) {
                    map.put(obj2, ValueSet.class);
                } else {
                    map.put(obj2, obj3);
                }
            }
        });
        return map;
    }

    /* JADX INFO: renamed from: dt */
    public static Object m40771dt(Object obj) {
        final HashMap map = new HashMap();
        ((Map) obj).forEach(new BiConsumer<Object, Object>() { // from class: com.byazt.lc.vf.3
            @Override // java.util.function.BiConsumer
            public void accept(Object obj2, Object obj3) {
                if (obj3 instanceof Bridge) {
                    map.put(obj2, new C10471t((Bridge) obj3));
                    return;
                }
                if (obj3 instanceof ValueSet) {
                    map.put(obj2, new C10472vf((ValueSet) obj3));
                    return;
                }
                if (obj3 instanceof EventListener) {
                    map.put(obj2, new C10469dt((EventListener) obj3));
                    return;
                }
                if (obj3 == Bridge.class) {
                    map.put(obj2, Function.class);
                } else if (obj3 == ValueSet.class) {
                    map.put(obj2, SparseArray.class);
                } else {
                    map.put(obj2, obj3);
                }
            }
        });
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public static SparseArray<Object> m40773vf(Result result) {
        if (result == null) {
            return null;
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-999900, Integer.valueOf(result.code()));
        sparseArray.put(-999901, result.message());
        sparseArray.put(-999903, Boolean.valueOf(result.isSuccess()));
        sparseArray.put(-999902, new C10472vf(result.values()));
        return sparseArray;
    }
}
