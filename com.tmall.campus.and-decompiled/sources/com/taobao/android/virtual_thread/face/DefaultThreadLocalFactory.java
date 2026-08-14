package com.taobao.android.virtual_thread.face;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.virtual_thread.face.ThreadLocalFactory;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultThreadLocalFactory implements ThreadLocalFactory {
    @Override // com.taobao.android.virtual_thread.face.ThreadLocalFactory
    @NonNull
    public <T> ThreadLocal<T> newThreadLocalWithInitial(@Nullable ThreadLocalFactory.Supplier<? extends T> supplier) {
        if (supplier == null) {
            return new ThreadLocal<>();
        }
        return new SupplierThreadLocal(supplier);
    }

    public static class SupplierThreadLocal<T> extends ThreadLocal<T> {
        private final ThreadLocalFactory.Supplier<? extends T> supplier;

        public SupplierThreadLocal(ThreadLocalFactory.Supplier<? extends T> supplier) {
            Objects.requireNonNull(supplier);
            this.supplier = supplier;
        }

        @Override // java.lang.ThreadLocal
        @Nullable
        public T initialValue() {
            return this.supplier.get();
        }
    }
}
