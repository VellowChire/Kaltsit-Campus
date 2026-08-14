package com.tmall.campus.home.commodity.manager;

import androidx.paging.PagingData;
import androidx.paging.PagingDataTransforms;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import com.tmall.campus.home.commodity.adapter.CommodityAdapter;
import com.tmall.campus.home.commodity.bean.CommodityInfo;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PagingManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00100\bH\u0086@¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/manager/PagingManager;", "", "()V", "removeItemFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "removedItemsFlow", "Lkotlinx/coroutines/flow/Flow;", "getRemovedItemsFlow", "()Lkotlinx/coroutines/flow/Flow;", "bindPaging", "", "adapter", "Lcom/tmall/campus/home/commodity/adapter/CommodityAdapter;", "pagingDataFlow", "Landroidx/paging/PagingData;", "(Lcom/tmall/campus/home/commodity/adapter/CommodityAdapter;Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", EngineStorageAbility.API_REMOVE, "item", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PagingManager {

    @NotNull
    public static final PagingManager INSTANCE = new PagingManager();

    @NotNull
    public static final MutableStateFlow<List<CommodityInfo>> removeItemFlow = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());

    public final Flow<List<CommodityInfo>> getRemovedItemsFlow() {
        return removeItemFlow;
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.commodity.manager.PagingManager$bindPaging$2 */
    /* JADX INFO: compiled from: PagingManager.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u008a@"}, m86443d2 = {"<anonymous>", "Landroidx/paging/PagingData;", "Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "pagingData", "removed", ""}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.commodity.manager.PagingManager$bindPaging$2", m86453f = "PagingManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222482 extends SuspendLambda implements Function3<PagingData<CommodityInfo>, List<? extends CommodityInfo>, Continuation<? super PagingData<CommodityInfo>>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C222482(Continuation<? super C222482> continuation) {
            super(3, continuation);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull PagingData<CommodityInfo> pagingData, @NotNull List<CommodityInfo> list, @Nullable Continuation<? super PagingData<CommodityInfo>> continuation) {
            C222482 c222482 = new C222482(continuation);
            c222482.L$0 = pagingData;
            c222482.L$1 = list;
            return c222482.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(PagingData<CommodityInfo> pagingData, List<? extends CommodityInfo> list, Continuation<? super PagingData<CommodityInfo>> continuation) {
            return invoke2(pagingData, (List<CommodityInfo>) list, continuation);
        }

        /* JADX INFO: renamed from: com.tmall.campus.home.commodity.manager.PagingManager$bindPaging$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PagingManager.kt */
        @Metadata(m86442d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", AdvanceSetting.NETWORK_TYPE, "Lcom/tmall/campus/home/commodity/bean/CommodityInfo;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.home.commodity.manager.PagingManager$bindPaging$2$1", m86453f = "PagingManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CommodityInfo, Continuation<? super Boolean>, Object> {
            final /* synthetic */ List<CommodityInfo> $removed;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(List<CommodityInfo> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$removed = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$removed, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CommodityInfo commodityInfo, @Nullable Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(commodityInfo, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!this.$removed.contains((CommodityInfo) this.L$0));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return PagingDataTransforms.filter((PagingData) this.L$0, new AnonymousClass1((List) this.L$1, null));
        }
    }

    @Nullable
    public final Object bindPaging(@NotNull CommodityAdapter commodityAdapter, @NotNull Flow<PagingData<CommodityInfo>> flow, @NotNull Continuation<? super Unit> continuation) {
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.flowCombine(flow, getRemovedItemsFlow(), new C222482(null)), new C222493(commodityAdapter, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.commodity.manager.PagingManager$bindPaging$3 */
    /* JADX INFO: compiled from: PagingManager.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", AdvanceSetting.NETWORK_TYPE, "Landroidx/paging/PagingData;", "Lcom/tmall/campus/home/commodity/bean/CommodityInfo;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.commodity.manager.PagingManager$bindPaging$3", m86453f = "PagingManager.kt", m86454i = {}, m86455l = {24}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222493 extends SuspendLambda implements Function2<PagingData<CommodityInfo>, Continuation<? super Unit>, Object> {
        final /* synthetic */ CommodityAdapter $adapter;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222493(CommodityAdapter commodityAdapter, Continuation<? super C222493> continuation) {
            super(2, continuation);
            this.$adapter = commodityAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C222493 c222493 = new C222493(this.$adapter, continuation);
            c222493.L$0 = obj;
            return c222493;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull PagingData<CommodityInfo> pagingData, @Nullable Continuation<? super Unit> continuation) {
            return ((C222493) create(pagingData, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PagingData pagingData = (PagingData) this.L$0;
                CommodityAdapter commodityAdapter = this.$adapter;
                this.label = 1;
                if (commodityAdapter.submitData(pagingData, this) == coroutine_suspended) {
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

    public final void remove(@Nullable CommodityInfo item) {
        if (item != null) {
            MutableStateFlow<List<CommodityInfo>> mutableStateFlow = removeItemFlow;
            List<CommodityInfo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableStateFlow.getValue());
            if (mutableList.contains(item)) {
                return;
            }
            mutableList.add(item);
            mutableStateFlow.setValue(mutableList);
        }
    }
}
