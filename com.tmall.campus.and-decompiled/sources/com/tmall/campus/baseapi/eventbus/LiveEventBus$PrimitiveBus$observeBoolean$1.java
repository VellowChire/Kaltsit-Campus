package com.tmall.campus.baseapi.eventbus;

import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LiveEventBus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m86443d2 = {"<anonymous>", "", AdvanceSetting.NETWORK_TYPE, "Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveBooleanEvent;", "kotlin.jvm.PlatformType", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 176)
@SourceDebugExtension({"SMAP\nLiveEventBus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveEventBus.kt\ncom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveBus$observeBoolean$1\n*L\n1#1,556:1\n*E\n"})
public final class LiveEventBus$PrimitiveBus$observeBoolean$1 extends Lambda implements Function1<LiveEventBus.PrimitiveBooleanEvent, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $block;
    final /* synthetic */ LiveEventBus.PrimitiveBus this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LiveEventBus$PrimitiveBus$observeBoolean$1(LiveEventBus.PrimitiveBus primitiveBus, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.this$0 = primitiveBus;
        this.$block = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(LiveEventBus.PrimitiveBooleanEvent primitiveBooleanEvent) {
        invoke2(primitiveBooleanEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(LiveEventBus.PrimitiveBooleanEvent primitiveBooleanEvent) {
        if (Intrinsics.areEqual(primitiveBooleanEvent.getEventKey(), this.this$0.getEventKey())) {
            this.$block.invoke(Boolean.valueOf(primitiveBooleanEvent.getBooleanValue()));
        }
    }
}
