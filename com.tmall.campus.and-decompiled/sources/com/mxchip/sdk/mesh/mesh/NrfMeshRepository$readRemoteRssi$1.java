package com.mxchip.sdk.mesh.mesh;

import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NrfMeshRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0006"}, m86443d2 = {"<anonymous>", "", AdvanceSetting.NETWORK_TYPE, "Lkotlin/Pair;", "", "", "invoke"}, m86444k = 3, m86445mv = {1, 8, 0}, m86447xi = 48)
final class NrfMeshRepository$readRemoteRssi$1 extends Lambda implements Function1<Pair<? extends String, ? extends Integer>, Unit> {
    final /* synthetic */ Function1<Pair<String, Integer>, Unit> $resultPair;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NrfMeshRepository$readRemoteRssi$1(Function1<? super Pair<String, Integer>, Unit> function1) {
        super(1);
        this.$resultPair = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends Integer> pair) {
        invoke2((Pair<String, Integer>) pair);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable Pair<String, Integer> pair) {
        this.$resultPair.invoke(pair);
    }
}
