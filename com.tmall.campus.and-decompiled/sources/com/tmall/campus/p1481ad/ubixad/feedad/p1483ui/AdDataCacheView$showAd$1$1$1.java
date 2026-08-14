package com.tmall.campus.p1481ad.ubixad.feedad.p1483ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AdDataCacheView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
final class AdDataCacheView$showAd$1$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AdDataCacheView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdDataCacheView$showAd$1$1$1(AdDataCacheView adDataCacheView) {
        super(0);
        this.this$0 = adDataCacheView;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Function1 function1 = this.this$0.onAdCloseListener;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }
}
