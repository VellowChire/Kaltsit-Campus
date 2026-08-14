package com.tmall.campus.utils.extensions;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LiveDataExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m86443d2 = {"com/tmall/campus/utils/extensions/LiveDataExtensionsKt$observeOnce$1", "Landroidx/lifecycle/Observer;", "t", "", "onChanged", "(Ljava/lang/Object;)V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class LiveDataExtensionsKt$observeOnce$1 implements Observer<Object> {
    public final /* synthetic */ Observer<Object> $observer;
    public final /* synthetic */ LiveData<Object> $this_observeOnce;

    @Override // androidx.lifecycle.Observer
    public void onChanged(@Nullable Object t) {
        this.$observer.onChanged(t);
        this.$this_observeOnce.removeObserver(this);
    }
}
