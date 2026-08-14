package com.byazt.evl;

import android.util.SparseArray;
import com.byazt.odb.C9276vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p745wl.C10472vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.evl.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 299, 16})
public class C7715vf {

    /* JADX INFO: renamed from: dt */
    public PluginValueSet f32908dt;

    /* JADX INFO: renamed from: t */
    public final SparseArray<Object> f32909t;

    /* JADX INFO: renamed from: vf */
    public static final PluginValueSet f32907vf = m33670vf(0).m33673a();

    /* JADX INFO: renamed from: a */
    public static final Function<SparseArray<Object>, Object> f32906a = new vf();

    private C7715vf(SparseArray<Object> sparseArray, PluginValueSet pluginValueSet) {
        this.f32909t = sparseArray;
        this.f32908dt = pluginValueSet;
    }

    private C7715vf(SparseArray<Object> sparseArray) {
        this.f32909t = sparseArray == null ? new SparseArray<>() : sparseArray;
    }

    /* JADX INFO: renamed from: vf */
    public static final C7715vf m33669vf() {
        return new C7715vf(new SparseArray());
    }

    /* JADX INFO: renamed from: vf */
    public static final C7715vf m33670vf(int i) {
        return new C7715vf(new SparseArray(i));
    }

    /* JADX INFO: renamed from: vf */
    public static final C7715vf m33671vf(SparseArray<Object> sparseArray) {
        return new C7715vf(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public static final C7715vf m33672vf(PluginValueSet pluginValueSet) {
        return new C7715vf(new SparseArray(), pluginValueSet);
    }

    /* JADX INFO: renamed from: vf */
    public C7715vf m33677vf(int i, Object obj) {
        this.f32909t.put(i, obj);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7715vf m33678vf(int i, String str) {
        this.f32909t.put(i, str);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7715vf m33676vf(int i, int i2) {
        this.f32909t.put(i, Integer.valueOf(i2));
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7715vf m33674vf(int i, double d) {
        this.f32909t.put(i, Double.valueOf(d));
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7715vf m33679vf(int i, boolean z) {
        this.f32909t.put(i, Boolean.valueOf(z));
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7715vf m33675vf(int i, float f) {
        this.f32909t.put(i, Float.valueOf(f));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public PluginValueSet m33673a() {
        return new a(this.f32909t, this.f32908dt);
    }

    /* JADX INFO: renamed from: com.byazt.evl.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 299, 303})
    public static final class vf<T, R> implements Function<T, R> {
        private vf() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.function.Function
        public R apply(T t) {
            if (!(t instanceof SparseArray)) {
                return null;
            }
            Class cls = (Class) ((SparseArray) t).get(-99999985);
            if (cls != Boolean.class && cls != Boolean.TYPE) {
                if (cls != Integer.TYPE && cls != Integer.class) {
                    if (cls != Long.TYPE && cls != Long.class) {
                        if (cls != Double.TYPE && cls != Double.class) {
                            if (cls == Float.TYPE || cls == Float.class) {
                                return (R) Float.valueOf(0.0f);
                            }
                            return null;
                        }
                        return (R) Double.valueOf(0.0d);
                    }
                    return (R) 0L;
                }
                return (R) 0;
            }
            return (R) Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: com.byazt.evl.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 299, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static final class a implements PluginValueSet {

        /* JADX INFO: renamed from: a */
        public PluginValueSet f32910a;

        /* JADX INFO: renamed from: t */
        public int f32911t;

        /* JADX INFO: renamed from: vf */
        public final SparseArray<Object> f32912vf;

        private a(SparseArray<Object> sparseArray, PluginValueSet pluginValueSet) {
            this.f32911t = -1;
            this.f32912vf = sparseArray;
            this.f32910a = pluginValueSet;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public <T> T[] arrayValue(int i, Class<T> cls) {
            Object obj = this.f32912vf.get(i);
            if (obj == null) {
                PluginValueSet pluginValueSet = this.f32910a;
                if (pluginValueSet != null) {
                    return (T[]) pluginValueSet.arrayValue(i, cls);
                }
                return null;
            }
            Class<?> cls2 = obj.getClass();
            if (cls2.isArray() && cls.isAssignableFrom(cls2.getComponentType())) {
                return (T[]) ((Object[]) obj);
            }
            return null;
        }

        /* JADX INFO: renamed from: vf */
        private boolean m33681vf() {
            return C9276vf.m43836vf().m43837a() >= 6803 && C9276vf.m43836vf().m43837a() < 7000;
        }

        /* JADX INFO: renamed from: vf */
        private boolean m33682vf(Object obj) {
            return m33681vf() ? (!(obj instanceof Supplier) || (obj instanceof Function) || (obj instanceof ValueSet)) ? false : true : (obj instanceof Supplier) && !(obj instanceof Function);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public <T> T objectValue(int i, Class<T> cls) {
            Supplier supplier = (T) this.f32912vf.get(i);
            if (supplier == null) {
                PluginValueSet pluginValueSet = this.f32910a;
                if (pluginValueSet != null) {
                    return (T) pluginValueSet.objectValue(i, cls);
                }
                return null;
            }
            if (m33682vf(supplier)) {
                supplier = (T) supplier.get();
            }
            if (cls.isInstance(supplier)) {
                return (T) supplier;
            }
            return null;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public String stringValue(int i) {
            return stringValue(i, null);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public int intValue(int i) {
            return intValue(i, 0);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public boolean booleanValue(int i) {
            return booleanValue(i, false);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public long longValue(int i) {
            return longValue(i, 0L);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public float floatValue(int i) {
            return floatValue(i, 0.0f);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public double doubleValue(int i) {
            PluginValueSet pluginValueSet;
            Object obj = this.f32912vf.get(i);
            if (obj == null && (pluginValueSet = this.f32910a) != null) {
                return pluginValueSet.doubleValue(i);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            if (obj instanceof Double) {
                return ((Double) obj).doubleValue();
            }
            return 0.0d;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public String stringValue(int i, String str) {
            PluginValueSet pluginValueSet;
            Object obj = this.f32912vf.get(i);
            if (obj == null && (pluginValueSet = this.f32910a) != null) {
                return pluginValueSet.stringValue(i, str);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof String ? obj.toString() : str;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public int intValue(int i, int i2) {
            PluginValueSet pluginValueSet;
            Object obj = this.f32912vf.get(i);
            if (obj == null && (pluginValueSet = this.f32910a) != null) {
                return pluginValueSet.intValue(i, i2);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Integer ? ((Integer) obj).intValue() : i2;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public boolean booleanValue(int i, boolean z) {
            PluginValueSet pluginValueSet;
            Object obj = this.f32912vf.get(i);
            if (obj == null && (pluginValueSet = this.f32910a) != null) {
                return pluginValueSet.booleanValue(i, z);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public long longValue(int i, long j) {
            PluginValueSet pluginValueSet;
            Object obj = this.f32912vf.get(i);
            if (obj == null && (pluginValueSet = this.f32910a) != null) {
                return pluginValueSet.longValue(i, j);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Long ? ((Long) obj).longValue() : j;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public float floatValue(int i, float f) {
            PluginValueSet pluginValueSet;
            Object obj = this.f32912vf.get(i);
            if (obj == null && (pluginValueSet = this.f32910a) != null) {
                return pluginValueSet.floatValue(i, f);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Float ? ((Float) obj).floatValue() : f;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public boolean containsKey(int i) {
            PluginValueSet pluginValueSet;
            int iIndexOfKey = this.f32912vf.indexOfKey(i);
            if (iIndexOfKey >= 0 || (pluginValueSet = this.f32910a) == null) {
                return iIndexOfKey >= 0;
            }
            return pluginValueSet.containsKey(i);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public Set<Integer> keys() {
            int size = this.f32912vf.size();
            HashSet hashSet = new HashSet();
            for (int i = 0; i < size; i++) {
                hashSet.add(Integer.valueOf(this.f32912vf.keyAt(i)));
            }
            PluginValueSet pluginValueSet = this.f32910a;
            if (pluginValueSet != null) {
                hashSet.addAll(pluginValueSet.keys());
            }
            this.f32911t = hashSet.size();
            return hashSet;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public boolean isEmpty() {
            return size() <= 0;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public int size() {
            if (this.f32911t < 0) {
                keys();
            }
            return this.f32911t;
        }

        /* JADX INFO: renamed from: a */
        private boolean m33680a() {
            if (this.f32912vf instanceof C10472vf) {
                return true;
            }
            PluginValueSet pluginValueSet = this.f32910a;
            return pluginValueSet != null && (pluginValueSet.sparseArray() instanceof C10472vf);
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public SparseArray<Object> sparseArray() {
            SparseArray<Object> sparseArray;
            if (C9276vf.m43836vf().m43837a() < 6803 && m33680a()) {
                return new C10472vf(this);
            }
            SparseArray<Object> sparseArray2 = new SparseArray<>();
            PluginValueSet pluginValueSet = this.f32910a;
            if (pluginValueSet != null && (sparseArray = pluginValueSet.sparseArray()) != null && sparseArray.size() > 0) {
                for (int i = 0; i < sparseArray.size(); i++) {
                    sparseArray2.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
                }
            }
            SparseArray<Object> sparseArray3 = this.f32912vf;
            if (sparseArray3 != null && sparseArray3.size() > 0) {
                for (int i2 = 0; i2 < this.f32912vf.size(); i2++) {
                    sparseArray2.put(this.f32912vf.keyAt(i2), this.f32912vf.valueAt(i2));
                }
            }
            return sparseArray2;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.PluginValueSet
        public void remove(int i) {
            this.f32912vf.remove(i);
        }
    }
}
