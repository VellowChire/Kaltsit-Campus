package com.tmall.campus.baseapi.eventbus;

import androidx.lifecycle.Observer;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EventLiveData.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m86443d2 = {"<anonymous>", "", "T", AdvanceSetting.NETWORK_TYPE, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Object;)V"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 176)
@SourceDebugExtension({"SMAP\nEventLiveData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLiveData.kt\ncom/tmall/campus/baseapi/eventbus/EventLiveData$observeForeverNonNull$1\n*L\n1#1,349:1\n*E\n"})
public final class EventLiveData$observeForeverNonNull$1<T> implements Observer {
    public final /* synthetic */ Function1<T, Unit> $block;
    public final /* synthetic */ EventLiveData<T> this$0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t) {
        if (!Intrinsics.areEqual(this.this$0.getLastIsCall(), Boolean.FALSE)) {
            throw new IllegalArgumentException("observeNonNull unSupport observe Call, use observe".toString());
        }
        Function1<T, Unit> function1 = this.$block;
        if (t == null) {
            return;
        }
        function1.invoke(t);
    }
}
