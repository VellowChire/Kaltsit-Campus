package com.tmall.campus.map.p1495ui;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MapSearchActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.map.ui.MapSearchActivity$registerEditTextChange$1$afterTextChanged$1", m86453f = "MapSearchActivity.kt", m86454i = {}, m86455l = {188}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class MapSearchActivity$registerEditTextChange$1$afterTextChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: $s */
    final /* synthetic */ String f71497$s;
    int label;
    final /* synthetic */ MapSearchActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapSearchActivity$registerEditTextChange$1$afterTextChanged$1(String str, MapSearchActivity mapSearchActivity, Continuation<? super MapSearchActivity$registerEditTextChange$1$afterTextChanged$1> continuation) {
        super(2, continuation);
        this.f71497$s = str;
        this.this$0 = mapSearchActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapSearchActivity$registerEditTextChange$1$afterTextChanged$1(this.f71497$s, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((MapSearchActivity$registerEditTextChange$1$afterTextChanged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f71497$s;
            if (str != null && str.length() > 0) {
                this.this$0.isInputSearch = Boxing.boxBoolean(true);
                SearchLocationAdapter searchLocationAdapter = this.this$0.adapter;
                if (searchLocationAdapter != null) {
                    searchLocationAdapter.setSearchType(true);
                }
                this.this$0.requestLocationListByKeyword(this.f71497$s);
            } else {
                this.this$0.isInputSearch = Boxing.boxBoolean(false);
                SearchLocationAdapter searchLocationAdapter2 = this.this$0.adapter;
                if (searchLocationAdapter2 != null) {
                    searchLocationAdapter2.setSearchType(false);
                }
                this.this$0.getLocationListNearby();
            }
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
