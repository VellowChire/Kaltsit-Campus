package com.taobao.android.virtual_thread.stub;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.virtual_thread.VirtualThreadLocal;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@com.taobao.android.virtual_thread.stub.annotation.Exchange({ThreadLocal.class, VirtualThreadLocal.class})
public class StubThreadLocal<T> extends ThreadLocal<T> {
    private final boolean isVirtual = true;
    private final VirtualThreadLocal<T> virtualThreadLocal = new VirtualThreadLocal<T>() { // from class: com.taobao.android.virtual_thread.stub.StubThreadLocal.1
        @Override // com.taobao.android.virtual_thread.VirtualThreadLocal
        public T initialValue() {
            return (T) StubThreadLocal.this.initialValue();
        }
    };

    @Override // java.lang.ThreadLocal
    @Nullable
    public T initialValue() {
        return (T) super.initialValue();
    }

    @Override // java.lang.ThreadLocal
    @Nullable
    public T get() {
        return this.virtualThreadLocal.get();
    }

    @Override // java.lang.ThreadLocal
    public void set(@NonNull T t) {
        this.virtualThreadLocal.set(t);
    }

    @Override // java.lang.ThreadLocal
    public void remove() {
        this.virtualThreadLocal.remove();
    }
}
