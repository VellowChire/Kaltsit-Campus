package com.byazt.evl;

import android.annotation.TargetApi;
import android.util.SparseArray;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.Bridge;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.evl.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 299, 15})
public class C7714t {

    /* JADX INFO: renamed from: a */
    public static final Bridge f32898a;

    /* JADX INFO: renamed from: t */
    public static final Function<SparseArray<Object>, Object> f32899t;

    /* JADX INFO: renamed from: vf */
    public static final ValueSet f32900vf = m33659vf(0).m33661a();

    /* JADX INFO: renamed from: dt */
    public final SparseArray<Object> f32901dt;

    /* JADX INFO: renamed from: i */
    public ValueSet f32902i;

    static {
        f32898a = new vf();
        f32899t = new a();
    }

    private C7714t(SparseArray<Object> sparseArray) {
        this.f32901dt = sparseArray == null ? new SparseArray<>() : sparseArray;
    }

    /* JADX INFO: renamed from: vf */
    public static final C7714t m33658vf() {
        return new C7714t(new SparseArray());
    }

    /* JADX INFO: renamed from: vf */
    public static final C7714t m33659vf(int i) {
        return new C7714t(new SparseArray(i));
    }

    /* JADX INFO: renamed from: vf */
    public static final C7714t m33660vf(SparseArray<Object> sparseArray) {
        return new C7714t(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public C7714t m33666vf(int i, Object obj) {
        this.f32901dt.put(i, obj);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7714t m33667vf(int i, String str) {
        this.f32901dt.put(i, str);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7714t m33664vf(int i, int i2) {
        this.f32901dt.put(i, Integer.valueOf(i2));
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7714t m33662vf(int i, double d) {
        this.f32901dt.put(i, Double.valueOf(d));
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7714t m33668vf(int i, boolean z) {
        this.f32901dt.put(i, Boolean.valueOf(z));
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7714t m33665vf(int i, long j) {
        this.f32901dt.put(i, Long.valueOf(j));
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7714t m33663vf(int i, float f) {
        this.f32901dt.put(i, Float.valueOf(f));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public ValueSet m33661a() {
        return new t(this.f32901dt, this.f32902i);
    }

    /* JADX INFO: renamed from: com.byazt.evl.t$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 299, 300})
    public static final class t implements ValueSet {

        /* JADX INFO: renamed from: a */
        public ValueSet f32903a;

        /* JADX INFO: renamed from: t */
        public int f32904t;

        /* JADX INFO: renamed from: vf */
        public final SparseArray<Object> f32905vf;

        private t(SparseArray<Object> sparseArray, ValueSet valueSet) {
            this.f32904t = -1;
            this.f32905vf = sparseArray;
            this.f32903a = valueSet;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public <T> T[] arrayValue(int i, Class<T> cls) {
            Object obj = this.f32905vf.get(i);
            if (obj == null) {
                ValueSet valueSet = this.f32903a;
                if (valueSet != null) {
                    return (T[]) valueSet.arrayValue(i, cls);
                }
                return null;
            }
            Class<?> cls2 = obj.getClass();
            if (cls2.isArray() && cls.isAssignableFrom(cls2.getComponentType())) {
                return (T[]) ((Object[]) obj);
            }
            return null;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public <T> T objectValue(int i, Class<T> cls) {
            Supplier supplier = (T) this.f32905vf.get(i);
            if (supplier == null) {
                ValueSet valueSet = this.f32903a;
                if (valueSet != null) {
                    return (T) valueSet.objectValue(i, cls);
                }
                return null;
            }
            if (supplier instanceof Supplier) {
                supplier = (T) supplier.get();
            }
            if (cls.isInstance(supplier)) {
                return (T) supplier;
            }
            return null;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public String stringValue(int i) {
            return stringValue(i, null);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public int intValue(int i) {
            return intValue(i, 0);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public boolean booleanValue(int i) {
            return booleanValue(i, false);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public long longValue(int i) {
            return longValue(i, 0L);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public float floatValue(int i) {
            return floatValue(i, 0.0f);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public double doubleValue(int i) {
            ValueSet valueSet;
            Object obj = this.f32905vf.get(i);
            if (obj == null && (valueSet = this.f32903a) != null) {
                return valueSet.doubleValue(i);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            if (obj instanceof Double) {
                return ((Double) obj).doubleValue();
            }
            return 0.0d;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public String stringValue(int i, String str) {
            ValueSet valueSet;
            Object obj = this.f32905vf.get(i);
            if (obj == null && (valueSet = this.f32903a) != null) {
                return valueSet.stringValue(i, str);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof String ? obj.toString() : str;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public int intValue(int i, int i2) {
            ValueSet valueSet;
            Object obj = this.f32905vf.get(i);
            if (obj == null && (valueSet = this.f32903a) != null) {
                return valueSet.intValue(i, i2);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Integer ? ((Integer) obj).intValue() : i2;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public boolean booleanValue(int i, boolean z) {
            ValueSet valueSet;
            Object obj = this.f32905vf.get(i);
            if (obj == null && (valueSet = this.f32903a) != null) {
                return valueSet.booleanValue(i, z);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public long longValue(int i, long j) {
            ValueSet valueSet;
            Object obj = this.f32905vf.get(i);
            if (obj == null && (valueSet = this.f32903a) != null) {
                return valueSet.longValue(i, j);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Long ? ((Long) obj).longValue() : j;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public float floatValue(int i, float f) {
            ValueSet valueSet;
            Object obj = this.f32905vf.get(i);
            if (obj == null && (valueSet = this.f32903a) != null) {
                return valueSet.floatValue(i, f);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Float ? ((Float) obj).floatValue() : f;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public boolean containsKey(int i) {
            ValueSet valueSet;
            int iIndexOfKey = this.f32905vf.indexOfKey(i);
            if (iIndexOfKey >= 0 || (valueSet = this.f32903a) == null) {
                return iIndexOfKey >= 0;
            }
            return valueSet.containsKey(i);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public Set<Integer> keys() {
            int size = this.f32905vf.size();
            HashSet hashSet = new HashSet();
            for (int i = 0; i < size; i++) {
                hashSet.add(Integer.valueOf(this.f32905vf.keyAt(i)));
            }
            ValueSet valueSet = this.f32903a;
            if (valueSet != null) {
                hashSet.addAll(valueSet.keys());
            }
            this.f32904t = hashSet.size();
            return hashSet;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public boolean isEmpty() {
            return size() <= 0;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public int size() {
            if (this.f32904t < 0) {
                keys();
            }
            return this.f32904t;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public SparseArray<Object> sparseArray() {
            SparseArray<Object> sparseArray;
            SparseArray<Object> sparseArray2 = new SparseArray<>();
            ValueSet valueSet = this.f32903a;
            if (valueSet != null && (sparseArray = valueSet.sparseArray()) != null && sparseArray.size() > 0) {
                for (int i = 0; i < sparseArray.size(); i++) {
                    sparseArray2.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
                }
            }
            SparseArray<Object> sparseArray3 = this.f32905vf;
            if (sparseArray3 != null && sparseArray3.size() > 0) {
                for (int i2 = 0; i2 < this.f32905vf.size(); i2++) {
                    sparseArray2.put(this.f32905vf.keyAt(i2), this.f32905vf.valueAt(i2));
                }
            }
            return sparseArray2;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.ValueSet
        public void remove(int i) {
            this.f32905vf.remove(i);
        }
    }

    /* JADX INFO: renamed from: com.byazt.evl.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 299, 77})
    public static final class vf implements Bridge {
        private vf() {
        }

        @Override // com.bykv.p828vk.openvk.api.proto.Bridge
        public ValueSet values() {
            return C7714t.f32900vf;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.Caller
        public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
            if (cls == Boolean.class || cls == Boolean.TYPE) {
                return (T) Boolean.FALSE;
            }
            if (cls == Integer.TYPE || cls == Integer.class) {
                return (T) 0;
            }
            if (cls == Long.TYPE || cls == Long.class) {
                return (T) 0L;
            }
            if (cls == Double.TYPE || cls == Double.class) {
                return (T) Double.valueOf(0.0d);
            }
            if (cls == Float.TYPE || cls == Float.class) {
                return (T) Float.valueOf(0.0f);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.evl.t$a */
    @TargetApi(24)
    @InterfaceC10114vf(m49241vf = {0, 1, 299, 228})
    public static final class a<T, R> implements Function<T, R> {
        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.function.Function
        public R apply(T t) {
            if (!(t instanceof SparseArray)) {
                return null;
            }
            Class cls = (Class) ((SparseArray) t).get(-99999985);
            if (cls == Boolean.class || cls == Boolean.TYPE) {
                return (R) Boolean.FALSE;
            }
            if (cls == Integer.TYPE || cls == Integer.class) {
                return (R) 0;
            }
            if (cls == Long.TYPE || cls == Long.class) {
                return (R) 0L;
            }
            if (cls == Double.TYPE || cls == Double.class) {
                return (R) Double.valueOf(0.0d);
            }
            if (cls == Float.TYPE || cls == Float.class) {
                return (R) Float.valueOf(0.0f);
            }
            return null;
        }
    }
}
