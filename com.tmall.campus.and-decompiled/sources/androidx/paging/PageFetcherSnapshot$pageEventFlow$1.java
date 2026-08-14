package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.PageFetcherSnapshotState;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [Value] */
/* JADX INFO: compiled from: PageFetcherSnapshot.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u00060\u0005H\u008a@"}, m86443d2 = {"<anonymous>", "", "Key", "", "Value", "Landroidx/paging/SimpleProducerScope;", "Landroidx/paging/PageEvent;"}, m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
@DebugMetadata(m86452c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1", m86453f = "PageFetcherSnapshot.kt", m86454i = {0, 0, 0, 0, 1, 2, 2, 2}, m86455l = {608, 163, MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_SUBID}, m86456m = "invokeSuspend", m86457n = {"$this$cancelableChannelFlow", AdvanceSetting.NETWORK_TYPE, "this_$iv", "$this$withLock_u24default$iv$iv", "$this$cancelableChannelFlow", "$this$cancelableChannelFlow", "this_$iv", "$this$withLock_u24default$iv$iv"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$0", "L$1", "L$2"})
public final class PageFetcherSnapshot$pageEventFlow$1<Value> extends SuspendLambda implements Function2<SimpleProducerScope<PageEvent<Value>>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ PageFetcherSnapshot<Key, Value> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFetcherSnapshot$pageEventFlow$1(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, Continuation<? super PageFetcherSnapshot$pageEventFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = pageFetcherSnapshot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PageFetcherSnapshot$pageEventFlow$1 pageFetcherSnapshot$pageEventFlow$1 = new PageFetcherSnapshot$pageEventFlow$1(this.this$0, continuation);
        pageFetcherSnapshot$pageEventFlow$1.L$0 = obj;
        return pageFetcherSnapshot$pageEventFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull SimpleProducerScope<PageEvent<Value>> simpleProducerScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PageFetcherSnapshot$pageEventFlow$1) create(simpleProducerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0101 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0119  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        SimpleProducerScope simpleProducerScope;
        RemoteMediatorConnection remoteMediatorConnection;
        PagingState pagingState;
        PageFetcherSnapshotState.Holder holder;
        Mutex mutex;
        SimpleProducerScope simpleProducerScope2;
        PageFetcherSnapshot<Key, Value> pageFetcherSnapshot;
        Mutex mutex2;
        PageFetcherSnapshotState.Holder holder2;
        Mutex mutex3;
        SimpleProducerScope simpleProducerScope3;
        LoadState loadState;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                simpleProducerScope = (SimpleProducerScope) this.L$0;
                if (((PageFetcherSnapshot) this.this$0).pageEventChCollected.compareAndSet(false, true)) {
                    BuildersKt__Builders_commonKt.launch$default(simpleProducerScope, null, null, new C07922(this.this$0, simpleProducerScope, null), 3, null);
                    Channel channelChannel$default = ChannelKt.Channel$default(0, null, null, 6, null);
                    BuildersKt__Builders_commonKt.launch$default(simpleProducerScope, null, null, new C07943(this.this$0, channelChannel$default, null), 3, null);
                    BuildersKt__Builders_commonKt.launch$default(simpleProducerScope, null, null, new C07964(channelChannel$default, this.this$0, null), 3, null);
                    if (((PageFetcherSnapshot) this.this$0).triggerRemoteRefresh && (remoteMediatorConnection = this.this$0.getRemoteMediatorConnection()) != null) {
                        PageFetcherSnapshot<Key, Value> pageFetcherSnapshot2 = this.this$0;
                        pagingState = ((PageFetcherSnapshot) pageFetcherSnapshot2).previousPagingState;
                        if (pagingState == null) {
                            PageFetcherSnapshotState.Holder holder3 = ((PageFetcherSnapshot) pageFetcherSnapshot2).stateHolder;
                            Mutex mutex4 = holder3.lock;
                            this.L$0 = simpleProducerScope;
                            this.L$1 = remoteMediatorConnection;
                            this.L$2 = holder3;
                            this.L$3 = mutex4;
                            this.label = 1;
                            if (mutex4.lock(null, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            holder = holder3;
                            mutex = mutex4;
                            simpleProducerScope2 = simpleProducerScope;
                        }
                        remoteMediatorConnection.requestLoad(LoadType.REFRESH, pagingState);
                    }
                    pageFetcherSnapshot = this.this$0;
                    this.L$0 = simpleProducerScope;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 2;
                    if (pageFetcherSnapshot.doInitialLoad(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    holder2 = ((PageFetcherSnapshot) this.this$0).stateHolder;
                    mutex3 = holder2.lock;
                    this.L$0 = simpleProducerScope;
                    this.L$1 = holder2;
                    this.L$2 = mutex3;
                    this.label = 3;
                    if (mutex3.lock(null, this) == coroutine_suspended) {
                    }
                } else {
                    throw new IllegalStateException("Attempt to collect twice from pageEventFlow, which is an illegal operation. Did you forget to call Flow<PagingData<*>>.cachedIn(coroutineScope)?".toString());
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            mutex2 = (Mutex) this.L$2;
                            holder2 = (PageFetcherSnapshotState.Holder) this.L$1;
                            simpleProducerScope3 = (SimpleProducerScope) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            try {
                                loadState = holder2.state.getSourceLoadStates().get(LoadType.REFRESH);
                                mutex2.unlock(null);
                                if (!(loadState instanceof LoadState.Error)) {
                                    this.this$0.startConsumingHints(simpleProducerScope3);
                                }
                                return Unit.INSTANCE;
                            } finally {
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    SimpleProducerScope simpleProducerScope4 = (SimpleProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    simpleProducerScope = simpleProducerScope4;
                    holder2 = ((PageFetcherSnapshot) this.this$0).stateHolder;
                    mutex3 = holder2.lock;
                    this.L$0 = simpleProducerScope;
                    this.L$1 = holder2;
                    this.L$2 = mutex3;
                    this.label = 3;
                    if (mutex3.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    simpleProducerScope3 = simpleProducerScope;
                    mutex2 = mutex3;
                    loadState = holder2.state.getSourceLoadStates().get(LoadType.REFRESH);
                    mutex2.unlock(null);
                    if (!(loadState instanceof LoadState.Error)) {
                    }
                    return Unit.INSTANCE;
                }
                mutex = (Mutex) this.L$3;
                holder = (PageFetcherSnapshotState.Holder) this.L$2;
                remoteMediatorConnection = (RemoteMediatorConnection) this.L$1;
                simpleProducerScope2 = (SimpleProducerScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            PagingState pagingStateCurrentPagingState$paging_common = holder.state.currentPagingState$paging_common(null);
            mutex2.unlock(null);
            SimpleProducerScope simpleProducerScope5 = simpleProducerScope2;
            pagingState = pagingStateCurrentPagingState$paging_common;
            simpleProducerScope = simpleProducerScope5;
            remoteMediatorConnection.requestLoad(LoadType.REFRESH, pagingState);
            pageFetcherSnapshot = this.this$0;
            this.L$0 = simpleProducerScope;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 2;
            if (pageFetcherSnapshot.doInitialLoad(this) == coroutine_suspended) {
            }
            holder2 = ((PageFetcherSnapshot) this.this$0).stateHolder;
            mutex3 = holder2.lock;
            this.L$0 = simpleProducerScope;
            this.L$1 = holder2;
            this.L$2 = mutex3;
            this.label = 3;
            if (mutex3.lock(null, this) == coroutine_suspended) {
            }
        } finally {
        }
    }

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2 */
    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00020\u0005H\u008a@"}, m86443d2 = {"<anonymous>", "", "Key", "", "Value", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2", m86453f = "PageFetcherSnapshot.kt", m86454i = {}, m86455l = {602}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C07922 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SimpleProducerScope<PageEvent<Value>> $$this$cancelableChannelFlow;
        int label;
        final /* synthetic */ PageFetcherSnapshot<Key, Value> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07922(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, SimpleProducerScope<PageEvent<Value>> simpleProducerScope, Continuation<? super C07922> continuation) {
            super(2, continuation);
            this.this$0 = pageFetcherSnapshot;
            this.$$this$cancelableChannelFlow = simpleProducerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07922(this.this$0, this.$$this$cancelableChannelFlow, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07922) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowConsumeAsFlow = FlowKt.consumeAsFlow(((PageFetcherSnapshot) this.this$0).pageEventCh);
                C0793x5e48bbd2 c0793x5e48bbd2 = new C0793x5e48bbd2(this.$$this$cancelableChannelFlow);
                this.label = 1;
                if (flowConsumeAsFlow.collect(c0793x5e48bbd2, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3 */
    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00020\u0005H\u008a@"}, m86443d2 = {"<anonymous>", "", "Key", "", "Value", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3", m86453f = "PageFetcherSnapshot.kt", m86454i = {}, m86455l = {602}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C07943 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Channel<Unit> $retryChannel;
        int label;
        final /* synthetic */ PageFetcherSnapshot<Key, Value> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07943(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, Channel<Unit> channel, Continuation<? super C07943> continuation) {
            super(2, continuation);
            this.this$0 = pageFetcherSnapshot;
            this.$retryChannel = channel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07943(this.this$0, this.$retryChannel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07943) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = ((PageFetcherSnapshot) this.this$0).retryFlow;
                final Channel<Unit> channel = this.$retryChannel;
                FlowCollector<Unit> flowCollector = new FlowCollector<Unit>() { // from class: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3$invokeSuspend$$inlined$collect$1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    @Nullable
                    public Object emit(Unit unit, @NotNull Continuation<? super Unit> continuation) {
                        Object objMo86893trySendJP2dKIU = channel.mo86893trySendJP2dKIU(unit);
                        return objMo86893trySendJP2dKIU == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo86893trySendJP2dKIU : Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4 */
    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00020\u0005H\u008a@"}, m86443d2 = {"<anonymous>", "", "Key", "", "Value", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4", m86453f = "PageFetcherSnapshot.kt", m86454i = {}, m86455l = {602}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C07964 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Channel<Unit> $retryChannel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PageFetcherSnapshot<Key, Value> this$0;

        /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4$WhenMappings */
        /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LoadType.values().length];
                iArr[LoadType.REFRESH.ordinal()] = 1;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07964(Channel<Unit> channel, PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, Continuation<? super C07964> continuation) {
            super(2, continuation);
            this.$retryChannel = channel;
            this.this$0 = pageFetcherSnapshot;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07964 c07964 = new C07964(this.$retryChannel, this.this$0, continuation);
            c07964.L$0 = obj;
            return c07964;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07964) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow flowConsumeAsFlow = FlowKt.consumeAsFlow(this.$retryChannel);
                C0797xd8884410 c0797xd8884410 = new C0797xd8884410(this.this$0, coroutineScope);
                this.label = 1;
                if (flowConsumeAsFlow.collect(c0797xd8884410, this) == coroutine_suspended) {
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
}
