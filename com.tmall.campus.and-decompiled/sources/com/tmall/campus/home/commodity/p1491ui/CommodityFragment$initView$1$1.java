package com.tmall.campus.home.commodity.p1491ui;

import androidx.paging.CombinedLoadStates;
import androidx.paging.LoadState;
import com.tmall.campus.home.commodity.adapter.CommodityAdapter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommodityFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.home.commodity.ui.CommodityFragment$initView$1$1", m86453f = "CommodityFragment.kt", m86454i = {}, m86455l = {67}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class CommodityFragment$initView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CommodityFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommodityFragment$initView$1$1(CommodityFragment commodityFragment, Continuation<? super CommodityFragment$initView$1$1> continuation) {
        super(2, continuation);
        this.this$0 = commodityFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CommodityFragment$initView$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((CommodityFragment$initView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.commodity.ui.CommodityFragment$initView$1$1$1 */
    /* JADX INFO: compiled from: CommodityFragment.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", "loadStates", "Landroidx/paging/CombinedLoadStates;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.commodity.ui.CommodityFragment$initView$1$1$1", m86453f = "CommodityFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222541 extends SuspendLambda implements Function2<CombinedLoadStates, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ CommodityFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222541(CommodityFragment commodityFragment, Continuation<? super C222541> continuation) {
            super(2, continuation);
            this.this$0 = commodityFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C222541 c222541 = new C222541(this.this$0, continuation);
            c222541.L$0 = obj;
            return c222541;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CombinedLoadStates combinedLoadStates, @Nullable Continuation<? super Unit> continuation) {
            return ((C222541) create(combinedLoadStates, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((CombinedLoadStates) this.L$0).getRefresh() instanceof LoadState.NotLoading) {
                CommodityFragment commodityFragment = this.this$0;
                CommodityAdapter commodityAdapter = commodityFragment.commodityAdapter;
                commodityFragment.totalItems = commodityAdapter != null ? commodityAdapter.getItemCount() : 0;
                this.this$0.getViewModel().setTotalItems(this.this$0.totalItems);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Flow<CombinedLoadStates> loadStateFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CommodityAdapter commodityAdapter = this.this$0.commodityAdapter;
            if (commodityAdapter != null && (loadStateFlow = commodityAdapter.getLoadStateFlow()) != null) {
                C222541 c222541 = new C222541(this.this$0, null);
                this.label = 1;
                if (FlowKt.collectLatest(loadStateFlow, c222541, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
