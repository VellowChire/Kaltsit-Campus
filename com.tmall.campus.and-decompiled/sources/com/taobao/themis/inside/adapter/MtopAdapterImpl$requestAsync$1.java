package com.taobao.themis.inside.adapter;

import com.taobao.themis.kernel.network.IMtopInnerAdapter$RequestListener;
import com.taobao.themis.kernel.network.IMtopInnerAdapter$Response;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MtopAdapterImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m86443d2 = {"<no name provided>", "", "response", "Lcom/taobao/themis/kernel/network/IMtopInnerAdapter$Response;", "invoke"}, m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
final class MtopAdapterImpl$requestAsync$1 extends Lambda implements Function1<IMtopInnerAdapter$Response, Unit> {
    final /* synthetic */ IMtopInnerAdapter$RequestListener $listener;

    public MtopAdapterImpl$requestAsync$1(IMtopInnerAdapter$RequestListener iMtopInnerAdapter$RequestListener) {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IMtopInnerAdapter$Response iMtopInnerAdapter$Response) {
        invoke2(iMtopInnerAdapter$Response);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull IMtopInnerAdapter$Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getSuccess()) {
            throw null;
        }
        throw null;
    }
}
