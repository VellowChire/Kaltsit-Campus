package android.taobao.windvane.export.adapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class WVAdapterManager {
    public static final WVAdapterManager sInstance = new WVAdapterManager();
    public final ConcurrentHashMap<Class<?>, Object> mAdapterMap = new ConcurrentHashMap<>();

    public static WVAdapterManager getInstance() {
        return sInstance;
    }

    public void registerAdapter(Class<?> cls, Object obj) {
        if (cls == null || obj == null || this.mAdapterMap.containsKey(cls)) {
            return;
        }
        this.mAdapterMap.put(cls, obj);
    }

    @Nullable
    public <T> T getAdapter(Class<T> cls) {
        T t;
        if (cls == null || (t = (T) this.mAdapterMap.get(cls)) == null || !cls.isInstance(t)) {
            return null;
        }
        return t;
    }

    @NonNull
    public <T> T getAdapterNonNull(Class<T> cls) {
        T t = (T) getAdapter(cls);
        if (t != null) {
            return t;
        }
        throw new RuntimeException("didn't find the necessary adapter for " + cls.getName());
    }
}
