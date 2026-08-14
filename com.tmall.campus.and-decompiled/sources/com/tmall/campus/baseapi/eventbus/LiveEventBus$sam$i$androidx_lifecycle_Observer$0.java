package com.tmall.campus.baseapi.eventbus;

import androidx.lifecycle.Observer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LiveEventBus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 176)
public final class LiveEventBus$sam$i$androidx_lifecycle_Observer$0 implements Observer {
    public final /* synthetic */ Function1 function;

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }
}
