package androidx.paging;

import androidx.paging.PageFetcher;
import androidx.paging.PagingSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [Value] */
/* JADX INFO: compiled from: PageFetcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u00060\u0005H\u008a@"}, m86443d2 = {"<anonymous>", "", "Key", "", "Value", "Landroidx/paging/SimpleProducerScope;", "Landroidx/paging/PagingData;"}, m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
@DebugMetadata(m86452c = "androidx.paging.PageFetcher$flow$1", m86453f = "PageFetcher.kt", m86454i = {}, m86455l = {233}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class PageFetcher$flow$1<Value> extends SuspendLambda implements Function2<SimpleProducerScope<PagingData<Value>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ RemoteMediator<Key, Value> $remoteMediator;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PageFetcher<Key, Value> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFetcher$flow$1(RemoteMediator<Key, Value> remoteMediator, PageFetcher<Key, Value> pageFetcher, Continuation<? super PageFetcher$flow$1> continuation) {
        super(2, continuation);
        this.$remoteMediator = remoteMediator;
        this.this$0 = pageFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PageFetcher$flow$1 pageFetcher$flow$1 = new PageFetcher$flow$1(this.$remoteMediator, this.this$0, continuation);
        pageFetcher$flow$1.L$0 = obj;
        return pageFetcher$flow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull SimpleProducerScope<PagingData<Value>> simpleProducerScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PageFetcher$flow$1) create(simpleProducerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final SimpleProducerScope simpleProducerScope = (SimpleProducerScope) this.L$0;
            RemoteMediator<Key, Value> remoteMediator = this.$remoteMediator;
            RemoteMediatorAccessor RemoteMediatorAccessor = remoteMediator == 0 ? null : RemoteMediatorAccessorKt.RemoteMediatorAccessor(simpleProducerScope, remoteMediator);
            Flow flowSimpleTransformLatest = FlowExtKt.simpleTransformLatest(FlowKt.filterNotNull(FlowExtKt.simpleScan(FlowKt.onStart(((PageFetcher) this.this$0).refreshEvents.getFlow(), new C07761(RemoteMediatorAccessor, null)), null, new C07772(this.this$0, RemoteMediatorAccessor, null))), new PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1(null, this.this$0, RemoteMediatorAccessor));
            FlowCollector<PagingData<Value>> flowCollector = new FlowCollector<PagingData<Value>>() { // from class: androidx.paging.PageFetcher$flow$1$invokeSuspend$$inlined$collect$1
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                public Object emit(PagingData<Value> pagingData, @NotNull Continuation<? super Unit> continuation) {
                    Object objSend = simpleProducerScope.send(pagingData, continuation);
                    return objSend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowSimpleTransformLatest.collect(flowCollector, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.paging.PageFetcher$flow$1$1 */
    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00060\u0005H\u008a@"}, m86443d2 = {"<anonymous>", "", "Key", "", "Value", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.PageFetcher$flow$1$1", m86453f = "PageFetcher.kt", m86454i = {}, m86455l = {62, 62}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C07761 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ RemoteMediatorAccessor<Key, Value> $remoteMediatorAccessor;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07761(RemoteMediatorAccessor<Key, Value> remoteMediatorAccessor, Continuation<? super C07761> continuation) {
            super(2, continuation);
            this.$remoteMediatorAccessor = remoteMediatorAccessor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07761 c07761 = new C07761(this.$remoteMediatorAccessor, continuation);
            c07761.L$0 = obj;
            return c07761;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull FlowCollector<? super Boolean> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C07761) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to androidx.paging.PageFetcher$flow$1$1 for r6v1 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L23
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r7)
                goto L53
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L3c
            L23:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                r1 = r7
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                androidx.paging.RemoteMediatorAccessor<Key, Value> r7 = r6.$remoteMediatorAccessor
                if (r7 != 0) goto L31
                r7 = r2
                goto L3e
            L31:
                r6.L$0 = r1
                r6.label = r4
                java.lang.Object r7 = r7.initialize(r6)
                if (r7 != r0) goto L3c
                return r0
            L3c:
                androidx.paging.RemoteMediator$InitializeAction r7 = (androidx.paging.RemoteMediator.InitializeAction) r7
            L3e:
                androidx.paging.RemoteMediator$InitializeAction r5 = androidx.paging.RemoteMediator.InitializeAction.LAUNCH_INITIAL_REFRESH
                if (r7 != r5) goto L43
                goto L44
            L43:
                r4 = 0
            L44:
                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
                r6.L$0 = r2
                r6.label = r3
                java.lang.Object r7 = r1.emit(r7, r6)
                if (r7 != r0) goto L53
                return r0
            L53:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcher$flow$1.C07761.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [Key] */
    /* JADX INFO: renamed from: androidx.paging.PageFetcher$flow$1$2 */
    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0004\"\b\b\u0001\u0010\u0003*\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, m86443d2 = {"<anonymous>", "Landroidx/paging/PageFetcher$GenerationInfo;", "Key", "Value", "", "previousGeneration", "triggerRemoteRefresh", ""}, m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.PageFetcher$flow$1$2", m86453f = "PageFetcher.kt", m86454i = {0, 0, 1, 1, 1}, m86455l = {66, 70}, m86456m = "invokeSuspend", m86457n = {"previousGeneration", "triggerRemoteRefresh", "previousGeneration", "pagingSource", "triggerRemoteRefresh"}, m86458s = {"L$0", "Z$0", "L$0", "L$1", "Z$0"})
    public static final class C07772<Key> extends SuspendLambda implements Function3<PageFetcher.GenerationInfo<Key, Value>, Boolean, Continuation<? super PageFetcher.GenerationInfo<Key, Value>>, Object> {
        final /* synthetic */ RemoteMediatorAccessor<Key, Value> $remoteMediatorAccessor;
        /* synthetic */ Object L$0;
        Object L$1;
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ PageFetcher<Key, Value> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07772(PageFetcher<Key, Value> pageFetcher, RemoteMediatorAccessor<Key, Value> remoteMediatorAccessor, Continuation<? super C07772> continuation) {
            super(3, continuation);
            this.this$0 = pageFetcher;
            this.$remoteMediatorAccessor = remoteMediatorAccessor;
        }

        @Nullable
        public final Object invoke(@Nullable PageFetcher.GenerationInfo<Key, Value> generationInfo, boolean z, @Nullable Continuation<? super PageFetcher.GenerationInfo<Key, Value>> continuation) {
            C07772 c07772 = new C07772(this.this$0, this.$remoteMediatorAccessor, continuation);
            c07772.L$0 = generationInfo;
            c07772.Z$0 = z;
            return c07772.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Boolean bool, Object obj2) {
            return invoke((PageFetcher.GenerationInfo) obj, bool.booleanValue(), (Continuation) obj2);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0092 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00d1  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00d3  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x00d9  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00e3  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x00ed  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objGenerateNewPagingSource;
            PageFetcher.GenerationInfo generationInfo;
            boolean z;
            Object objCurrentPagingState;
            boolean z2;
            PagingSource pagingSource;
            boolean z3;
            PagingState<Key, Value> state;
            PagingSource pagingSource2;
            List<PagingSource.LoadResult.Page<Key, Value>> pages;
            PagingState<Key, Value> state2;
            List<PagingSource.LoadResult.Page<Key, Value>> pages2;
            Object refreshKey;
            PagingState<Key, Value> state3;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PageFetcher.GenerationInfo generationInfo2 = (PageFetcher.GenerationInfo) this.L$0;
                boolean z4 = this.Z$0;
                PageFetcher<Key, Value> pageFetcher = this.this$0;
                PagingSource<Key, Value> pagingSource$paging_common = generationInfo2 == null ? null : generationInfo2.getSnapshot().getPagingSource$paging_common();
                this.L$0 = generationInfo2;
                this.Z$0 = z4;
                this.label = 1;
                objGenerateNewPagingSource = pageFetcher.generateNewPagingSource(pagingSource$paging_common, this);
                if (objGenerateNewPagingSource == coroutine_suspended) {
                    return coroutine_suspended;
                }
                generationInfo = generationInfo2;
                z = z4;
            } else {
                if (i != 1) {
                    if (i == 2) {
                        z2 = this.Z$0;
                        pagingSource = (PagingSource) this.L$1;
                        PageFetcher.GenerationInfo generationInfo3 = (PageFetcher.GenerationInfo) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        generationInfo = generationInfo3;
                        objCurrentPagingState = obj;
                        state = (PagingState) objCurrentPagingState;
                        z3 = z2;
                        pagingSource2 = pagingSource;
                        pages = state == null ? null : state.getPages();
                        if ((pages == null || pages.isEmpty()) && generationInfo != null && (state2 = generationInfo.getState()) != null && (pages2 = state2.getPages()) != null && (!pages2.isEmpty())) {
                        }
                        if ((state == null ? null : state.getAnchorPosition()) == null) {
                            if (((generationInfo == null || (state3 = generationInfo.getState()) == null) ? null : state3.getAnchorPosition()) != null) {
                                state = generationInfo.getState();
                            }
                        }
                        refreshKey = state == null ? null : pagingSource2.getRefreshKey(state);
                        if (refreshKey == null) {
                            refreshKey = ((PageFetcher) this.this$0).initialKey;
                        }
                        Object obj2 = refreshKey;
                        if (generationInfo != null) {
                            generationInfo.getSnapshot().close();
                        }
                        if (generationInfo != null) {
                            Job.DefaultImpls.cancel$default(generationInfo.getJob(), null, 1, null);
                        }
                        return new PageFetcher.GenerationInfo(new PageFetcherSnapshot(obj2, pagingSource2, ((PageFetcher) this.this$0).config, ((PageFetcher) this.this$0).retryEvents.getFlow(), z3, this.$remoteMediatorAccessor, state, new AnonymousClass1(this.this$0)), state, JobKt__JobKt.Job$default(null, 1, null));
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = this.Z$0;
                generationInfo = (PageFetcher.GenerationInfo) this.L$0;
                ResultKt.throwOnFailure(obj);
                objGenerateNewPagingSource = obj;
            }
            PagingSource pagingSource3 = (PagingSource) objGenerateNewPagingSource;
            if (generationInfo != null) {
                PageFetcherSnapshot<Key, Value> snapshot = generationInfo.getSnapshot();
                this.L$0 = generationInfo;
                this.L$1 = pagingSource3;
                this.Z$0 = z;
                this.label = 2;
                objCurrentPagingState = snapshot.currentPagingState(this);
                if (objCurrentPagingState == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z2 = z;
                pagingSource = pagingSource3;
                state = (PagingState) objCurrentPagingState;
                z3 = z2;
                pagingSource2 = pagingSource;
                pages = state == null ? null : state.getPages();
                if (pages == null) {
                }
                if ((state == null ? null : state.getAnchorPosition()) == null) {
                }
                if (state == null) {
                }
                if (refreshKey == null) {
                }
                Object obj22 = refreshKey;
                if (generationInfo != null) {
                }
                if (generationInfo != null) {
                }
                return new PageFetcher.GenerationInfo(new PageFetcherSnapshot(obj22, pagingSource2, ((PageFetcher) this.this$0).config, ((PageFetcher) this.this$0).retryEvents.getFlow(), z3, this.$remoteMediatorAccessor, state, new AnonymousClass1(this.this$0)), state, JobKt__JobKt.Job$default(null, 1, null));
            }
            z3 = z;
            state = null;
            pagingSource2 = pagingSource3;
            pages = state == null ? null : state.getPages();
            state = pages == null ? generationInfo.getState() : generationInfo.getState();
            if ((state == null ? null : state.getAnchorPosition()) == null) {
            }
            if (state == null) {
            }
            if (refreshKey == null) {
            }
            Object obj222 = refreshKey;
            if (generationInfo != null) {
            }
            if (generationInfo != null) {
            }
            return new PageFetcher.GenerationInfo(new PageFetcherSnapshot(obj222, pagingSource2, ((PageFetcher) this.this$0).config, ((PageFetcher) this.this$0).retryEvents.getFlow(), z3, this.$remoteMediatorAccessor, state, new AnonymousClass1(this.this$0)), state, JobKt__JobKt.Job$default(null, 1, null));
        }

        /* JADX INFO: renamed from: androidx.paging.PageFetcher$flow$1$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
        public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
            public AnonymousClass1(Object obj) {
                super(0, obj, PageFetcher.class, "refresh", "refresh()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((PageFetcher) this.receiver).refresh();
            }
        }
    }
}
