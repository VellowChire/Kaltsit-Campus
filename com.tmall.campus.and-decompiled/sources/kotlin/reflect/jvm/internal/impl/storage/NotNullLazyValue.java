package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: storage.kt */
/* JADX INFO: loaded from: classes8.dex */
public interface NotNullLazyValue<T> extends Function0<T> {
    boolean isComputed();
}
