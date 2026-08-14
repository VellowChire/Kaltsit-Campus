package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.PageFetcherSnapshot$pageEventFlow$1;
import androidx.paging.PageFetcherSnapshotState;
import com.alibaba.fastjson.asm.Opcodes;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4$invokeSuspend$$inlined$collect$1 */
/* JADX INFO: compiled from: Collect.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, m86443d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
public final class C0797xd8884410 implements FlowCollector<Unit> {
    final /* synthetic */ CoroutineScope $$this$launch$inlined;
    final /* synthetic */ PageFetcherSnapshot this$0;

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4$invokeSuspend$$inlined$collect$1$1, reason: invalid class name */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4$invokeSuspend$$inlined$collect$1", m86453f = "PageFetcherSnapshot.kt", m86454i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 8, 9, 9, 9, 10, 10, 10, 10, 11, 11, 11, 11, 12, 12, 12, 13, 13, 13, 13, 14, 14, 15, 15, 15}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, 157, 181, Opcodes.RET, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, 213, 157, 224, Opcodes.RET, 235, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_LOOPER_TIMEOUT, 157, 258, Opcodes.RET, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_PACKET_TIME}, m86456m = "emit", m86457n = {"this", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "this_$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "this_$iv", "loadType", "$this$withLock_u24default$iv$iv", "this", "this_$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "this_$iv", "loadType", "this", "this_$iv", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "this_$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "this_$iv", "loadType", "$this$withLock_u24default$iv$iv", "this", "this_$iv", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "this_$iv", "loadType", "this", "this_$iv", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "loadType", "$this$withLock_u24default$iv$iv", "this", "loadType", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "loadType", "this", "this_$iv", "$this$withLock_u24default$iv$iv"}, m86458s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return C0797xd8884410.this.emit(null, this);
        }
    }

    public C0797xd8884410(PageFetcherSnapshot pageFetcherSnapshot, CoroutineScope coroutineScope) {
        this.this$0 = pageFetcherSnapshot;
        this.$$this$launch$inlined = coroutineScope;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x038f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x041c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0489 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0289 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x031c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x031d  */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r12v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v100 */
    /* JADX WARN: Type inference failed for: r12v101 */
    /* JADX WARN: Type inference failed for: r12v103 */
    /* JADX WARN: Type inference failed for: r12v104 */
    /* JADX WARN: Type inference failed for: r12v16, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v43, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v74, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v96 */
    /* JADX WARN: Type inference failed for: r12v97 */
    @Override // kotlinx.coroutines.flow.FlowCollector
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object emit(Unit unit, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        PageFetcherSnapshotState.Holder holder;
        Mutex mutex;
        C0797xd8884410 c0797xd8884410;
        LoadStates loadStates;
        RemoteMediatorConnection remoteMediatorConnection;
        LoadStates loadStates2;
        LoadType loadType;
        C0797xd8884410 c0797xd88844102;
        LoadStates loadStates3;
        C0797xd8884410 c0797xd88844103;
        PageFetcherSnapshot pageFetcherSnapshot;
        PageFetcherSnapshotState.Holder holder2;
        Mutex mutex2;
        LoadType loadType2;
        PageFetcherSnapshot pageFetcherSnapshot2;
        LoadType loadType3;
        LoadType loadType4;
        ViewportHint viewportHint;
        LoadStates loadStates4;
        C0797xd8884410 c0797xd88844104;
        PageFetcherSnapshotState.Holder holder3;
        Mutex mutex3;
        LoadType loadType5;
        LoadStates loadStates5;
        LoadType loadType6;
        C0797xd8884410 c0797xd88844105;
        PageFetcherSnapshotState.Holder holder4;
        LoadStates loadStates6;
        Mutex mutex4;
        C0797xd8884410 c0797xd88844106;
        LoadState loadState;
        PageFetcherSnapshotState pageFetcherSnapshotState;
        PageFetcherSnapshot pageFetcherSnapshot3;
        PageFetcherSnapshot pageFetcherSnapshot4;
        PageFetcherSnapshotState.Holder holder5;
        Mutex mutex5;
        LoadType loadType7;
        PageFetcherSnapshot pageFetcherSnapshot5;
        LoadType loadType8;
        LoadType loadType9;
        ViewportHint viewportHint2;
        LoadStates loadStates7;
        C0797xd8884410 c0797xd88844107;
        PageFetcherSnapshotState.Holder holder6;
        Mutex mutex6;
        LoadType loadType10;
        LoadType loadType11;
        PageFetcherSnapshotState.Holder holder7;
        LoadState loadState2;
        Mutex mutex7;
        PageFetcherSnapshotState pageFetcherSnapshotState2;
        PageFetcherSnapshot pageFetcherSnapshot6;
        C0797xd8884410 c0797xd88844108;
        PageFetcherSnapshot pageFetcherSnapshot7;
        PageFetcherSnapshotState.Holder holder8;
        Mutex mutex8;
        LoadType loadType12;
        PageFetcherSnapshot pageFetcherSnapshot8;
        LoadType loadType13;
        LoadType loadType14;
        ViewportHint viewportHint3;
        C0797xd8884410 c0797xd88844109;
        PageFetcherSnapshotState.Holder holder9;
        Mutex mutex9;
        C0797xd8884410 c0797xd888441010;
        LoadState loadState3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            holder = this.this$0.stateHolder;
                            mutex = holder.lock;
                            anonymousClass1.L$0 = this;
                            anonymousClass1.L$1 = holder;
                            anonymousClass1.L$2 = mutex;
                            anonymousClass1.label = 1;
                            if (mutex.lock(null, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            c0797xd8884410 = this;
                            try {
                                PageFetcherSnapshotState pageFetcherSnapshotState3 = holder.state;
                                Pair pairM86450to = TuplesKt.m86450to(pageFetcherSnapshotState3.getSourceLoadStates().snapshot(), pageFetcherSnapshotState3.currentPagingState$paging_common(c0797xd8884410.this$0.hintHandler.getLastAccessHint()));
                                mutex.unlock(null);
                                loadStates = (LoadStates) pairM86450to.component1();
                                PagingState pagingState = (PagingState) pairM86450to.component2();
                                remoteMediatorConnection = c0797xd8884410.this$0.getRemoteMediatorConnection();
                                if (remoteMediatorConnection != null) {
                                    remoteMediatorConnection.retryFailed(pagingState);
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                LoadType loadType15 = LoadType.REFRESH;
                                if (loadStates.getRefresh() instanceof LoadState.Error) {
                                    loadStates2 = loadStates;
                                    loadType = loadType15;
                                    c0797xd88844102 = c0797xd8884410;
                                    pageFetcherSnapshot = c0797xd88844102.this$0;
                                    if (PageFetcherSnapshot$pageEventFlow$1.C07964.WhenMappings.$EnumSwitchMapping$0[loadType.ordinal()] == 1) {
                                        pageFetcherSnapshot2 = pageFetcherSnapshot;
                                        loadType3 = loadType;
                                        loadType4 = loadType3;
                                        viewportHint = null;
                                        anonymousClass1.L$0 = c0797xd88844102;
                                        anonymousClass1.L$1 = loadStates2;
                                        anonymousClass1.L$2 = loadType3;
                                        anonymousClass1.L$3 = null;
                                        anonymousClass1.L$4 = null;
                                        anonymousClass1.L$5 = null;
                                        anonymousClass1.L$6 = null;
                                        anonymousClass1.label = 5;
                                        if (pageFetcherSnapshot2.retryLoadError(loadType4, viewportHint, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        loadStates4 = loadStates2;
                                        c0797xd88844104 = c0797xd88844102;
                                        if (loadType3 == LoadType.REFRESH) {
                                            holder3 = c0797xd88844104.this$0.stateHolder;
                                            mutex3 = holder3.lock;
                                            anonymousClass1.L$0 = c0797xd88844104;
                                            anonymousClass1.L$1 = loadStates4;
                                            anonymousClass1.L$2 = holder3;
                                            anonymousClass1.L$3 = mutex3;
                                            anonymousClass1.label = 6;
                                            if (mutex3.lock(null, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            try {
                                                loadState = holder3.state.getSourceLoadStates().get(LoadType.REFRESH);
                                                mutex3.unlock(null);
                                                if (!(loadState instanceof LoadState.Error)) {
                                                    c0797xd88844104.this$0.startConsumingHints(c0797xd88844104.$$this$launch$inlined);
                                                }
                                            } finally {
                                            }
                                        }
                                        loadStates = loadStates4;
                                        c0797xd8884410 = c0797xd88844104;
                                    } else {
                                        holder2 = c0797xd88844102.this$0.stateHolder;
                                        mutex2 = holder2.lock;
                                        anonymousClass1.L$0 = c0797xd88844102;
                                        anonymousClass1.L$1 = loadStates2;
                                        anonymousClass1.L$2 = loadType;
                                        anonymousClass1.L$3 = holder2;
                                        anonymousClass1.L$4 = mutex2;
                                        anonymousClass1.L$5 = loadType;
                                        anonymousClass1.L$6 = pageFetcherSnapshot;
                                        anonymousClass1.label = 4;
                                        if (mutex2.lock(null, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        loadType2 = loadType;
                                        try {
                                            ViewportHint viewportHint4 = holder2.state.getFailedHintsByLoadType$paging_common().get(loadType2);
                                            mutex2.unlock(null);
                                            loadType4 = loadType;
                                            viewportHint = viewportHint4;
                                            pageFetcherSnapshot2 = pageFetcherSnapshot;
                                            loadType3 = loadType2;
                                            anonymousClass1.L$0 = c0797xd88844102;
                                            anonymousClass1.L$1 = loadStates2;
                                            anonymousClass1.L$2 = loadType3;
                                            anonymousClass1.L$3 = null;
                                            anonymousClass1.L$4 = null;
                                            anonymousClass1.L$5 = null;
                                            anonymousClass1.L$6 = null;
                                            anonymousClass1.label = 5;
                                            if (pageFetcherSnapshot2.retryLoadError(loadType4, viewportHint, anonymousClass1) == coroutine_suspended) {
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                loadType5 = LoadType.PREPEND;
                                if (loadStates.getPrepend() instanceof LoadState.Error) {
                                    if (loadType5 != LoadType.REFRESH) {
                                        holder4 = c0797xd8884410.this$0.stateHolder;
                                        Mutex mutex10 = holder4.lock;
                                        anonymousClass1.L$0 = c0797xd8884410;
                                        anonymousClass1.L$1 = loadStates;
                                        anonymousClass1.L$2 = loadType5;
                                        anonymousClass1.L$3 = holder4;
                                        anonymousClass1.L$4 = mutex10;
                                        anonymousClass1.label = 7;
                                        if (mutex10.lock(null, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        C0797xd8884410 c0797xd888441011 = c0797xd8884410;
                                        loadStates6 = loadStates;
                                        mutex4 = mutex10;
                                        c0797xd88844106 = c0797xd888441011;
                                        pageFetcherSnapshotState = holder4.state;
                                        pageFetcherSnapshot3 = c0797xd88844106.this$0;
                                        anonymousClass1.L$0 = c0797xd88844106;
                                        anonymousClass1.L$1 = loadStates6;
                                        anonymousClass1.L$2 = loadType5;
                                        anonymousClass1.L$3 = mutex4;
                                        anonymousClass1.L$4 = null;
                                        anonymousClass1.label = 8;
                                        if (pageFetcherSnapshot3.setLoading(pageFetcherSnapshotState, loadType5, anonymousClass1) != coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        loadType6 = loadType5;
                                        unit = mutex4;
                                        Unit unit3 = Unit.INSTANCE;
                                        unit.unlock(null);
                                        loadStates5 = loadStates6;
                                        c0797xd88844105 = c0797xd88844106;
                                        pageFetcherSnapshot4 = c0797xd88844105.this$0;
                                        if (PageFetcherSnapshot$pageEventFlow$1.C07964.WhenMappings.$EnumSwitchMapping$0[loadType6.ordinal()] == 1) {
                                            pageFetcherSnapshot5 = pageFetcherSnapshot4;
                                            loadType8 = loadType6;
                                            loadType9 = loadType8;
                                            viewportHint2 = null;
                                            anonymousClass1.L$0 = c0797xd88844105;
                                            anonymousClass1.L$1 = loadStates5;
                                            anonymousClass1.L$2 = loadType8;
                                            anonymousClass1.L$3 = null;
                                            anonymousClass1.L$4 = null;
                                            anonymousClass1.L$5 = null;
                                            anonymousClass1.L$6 = null;
                                            anonymousClass1.label = 10;
                                            if (pageFetcherSnapshot5.retryLoadError(loadType9, viewportHint2, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            loadStates7 = loadStates5;
                                            c0797xd88844107 = c0797xd88844105;
                                            if (loadType8 == LoadType.REFRESH) {
                                                holder6 = c0797xd88844107.this$0.stateHolder;
                                                mutex6 = holder6.lock;
                                                anonymousClass1.L$0 = c0797xd88844107;
                                                anonymousClass1.L$1 = loadStates7;
                                                anonymousClass1.L$2 = holder6;
                                                anonymousClass1.L$3 = mutex6;
                                                anonymousClass1.label = 11;
                                                if (mutex6.lock(null, anonymousClass1) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                try {
                                                    loadState2 = holder6.state.getSourceLoadStates().get(LoadType.REFRESH);
                                                    mutex6.unlock(null);
                                                    if (!(loadState2 instanceof LoadState.Error)) {
                                                        c0797xd88844107.this$0.startConsumingHints(c0797xd88844107.$$this$launch$inlined);
                                                    }
                                                } finally {
                                                }
                                            }
                                            loadStates = loadStates7;
                                            c0797xd8884410 = c0797xd88844107;
                                        } else {
                                            holder5 = c0797xd88844105.this$0.stateHolder;
                                            mutex5 = holder5.lock;
                                            anonymousClass1.L$0 = c0797xd88844105;
                                            anonymousClass1.L$1 = loadStates5;
                                            anonymousClass1.L$2 = loadType6;
                                            anonymousClass1.L$3 = holder5;
                                            anonymousClass1.L$4 = mutex5;
                                            anonymousClass1.L$5 = loadType6;
                                            anonymousClass1.L$6 = pageFetcherSnapshot4;
                                            anonymousClass1.label = 9;
                                            if (mutex5.lock(null, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            loadType7 = loadType6;
                                            try {
                                                ViewportHint viewportHint5 = holder5.state.getFailedHintsByLoadType$paging_common().get(loadType7);
                                                mutex5.unlock(null);
                                                loadType9 = loadType6;
                                                viewportHint2 = viewportHint5;
                                                pageFetcherSnapshot5 = pageFetcherSnapshot4;
                                                loadType8 = loadType7;
                                                anonymousClass1.L$0 = c0797xd88844105;
                                                anonymousClass1.L$1 = loadStates5;
                                                anonymousClass1.L$2 = loadType8;
                                                anonymousClass1.L$3 = null;
                                                anonymousClass1.L$4 = null;
                                                anonymousClass1.L$5 = null;
                                                anonymousClass1.L$6 = null;
                                                anonymousClass1.label = 10;
                                                if (pageFetcherSnapshot5.retryLoadError(loadType9, viewportHint2, anonymousClass1) == coroutine_suspended) {
                                                }
                                            } finally {
                                            }
                                        }
                                    } else {
                                        loadStates5 = loadStates;
                                        loadType6 = loadType5;
                                        c0797xd88844105 = c0797xd8884410;
                                        pageFetcherSnapshot4 = c0797xd88844105.this$0;
                                        if (PageFetcherSnapshot$pageEventFlow$1.C07964.WhenMappings.$EnumSwitchMapping$0[loadType6.ordinal()] == 1) {
                                        }
                                    }
                                }
                                loadType10 = LoadType.APPEND;
                                if (loadStates.getAppend() instanceof LoadState.Error) {
                                    if (loadType10 != LoadType.REFRESH) {
                                        holder7 = c0797xd8884410.this$0.stateHolder;
                                        Mutex mutex11 = holder7.lock;
                                        anonymousClass1.L$0 = c0797xd8884410;
                                        anonymousClass1.L$1 = loadType10;
                                        anonymousClass1.L$2 = holder7;
                                        anonymousClass1.L$3 = mutex11;
                                        anonymousClass1.label = 12;
                                        Object objLock = mutex11.lock(null, anonymousClass1);
                                        mutex7 = mutex11;
                                        if (objLock == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        pageFetcherSnapshotState2 = holder7.state;
                                        pageFetcherSnapshot6 = c0797xd8884410.this$0;
                                        anonymousClass1.L$0 = c0797xd8884410;
                                        anonymousClass1.L$1 = loadType10;
                                        anonymousClass1.L$2 = mutex7;
                                        anonymousClass1.L$3 = null;
                                        anonymousClass1.label = 13;
                                        if (pageFetcherSnapshot6.setLoading(pageFetcherSnapshotState2, loadType10, anonymousClass1) != coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        loadType11 = loadType10;
                                        unit = mutex7;
                                        Unit unit4 = Unit.INSTANCE;
                                        c0797xd88844108 = c0797xd8884410;
                                        pageFetcherSnapshot7 = c0797xd88844108.this$0;
                                        if (PageFetcherSnapshot$pageEventFlow$1.C07964.WhenMappings.$EnumSwitchMapping$0[loadType11.ordinal()] == 1) {
                                            pageFetcherSnapshot8 = pageFetcherSnapshot7;
                                            loadType13 = loadType11;
                                            loadType14 = loadType13;
                                            viewportHint3 = null;
                                            anonymousClass1.L$0 = c0797xd88844108;
                                            anonymousClass1.L$1 = loadType13;
                                            anonymousClass1.L$2 = null;
                                            anonymousClass1.L$3 = null;
                                            anonymousClass1.L$4 = null;
                                            anonymousClass1.L$5 = null;
                                            anonymousClass1.label = 15;
                                            if (pageFetcherSnapshot8.retryLoadError(loadType14, viewportHint3, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            c0797xd88844109 = c0797xd88844108;
                                            if (loadType13 == LoadType.REFRESH) {
                                                PageFetcherSnapshotState.Holder holder10 = c0797xd88844109.this$0.stateHolder;
                                                Mutex mutex12 = holder10.lock;
                                                anonymousClass1.L$0 = c0797xd88844109;
                                                anonymousClass1.L$1 = holder10;
                                                anonymousClass1.L$2 = mutex12;
                                                anonymousClass1.label = 16;
                                                if (mutex12.lock(null, anonymousClass1) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                holder9 = holder10;
                                                mutex9 = mutex12;
                                                c0797xd888441010 = c0797xd88844109;
                                                try {
                                                    loadState3 = holder9.state.getSourceLoadStates().get(LoadType.REFRESH);
                                                    mutex9.unlock(null);
                                                    if (!(loadState3 instanceof LoadState.Error)) {
                                                        c0797xd888441010.this$0.startConsumingHints(c0797xd888441010.$$this$launch$inlined);
                                                    }
                                                } finally {
                                                }
                                            }
                                        } else {
                                            holder8 = c0797xd88844108.this$0.stateHolder;
                                            mutex8 = holder8.lock;
                                            anonymousClass1.L$0 = c0797xd88844108;
                                            anonymousClass1.L$1 = loadType11;
                                            anonymousClass1.L$2 = holder8;
                                            anonymousClass1.L$3 = mutex8;
                                            anonymousClass1.L$4 = loadType11;
                                            anonymousClass1.L$5 = pageFetcherSnapshot7;
                                            anonymousClass1.label = 14;
                                            if (mutex8.lock(null, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            loadType12 = loadType11;
                                            try {
                                                ViewportHint viewportHint6 = holder8.state.getFailedHintsByLoadType$paging_common().get(loadType12);
                                                mutex8.unlock(null);
                                                loadType14 = loadType11;
                                                viewportHint3 = viewportHint6;
                                                pageFetcherSnapshot8 = pageFetcherSnapshot7;
                                                loadType13 = loadType12;
                                                anonymousClass1.L$0 = c0797xd88844108;
                                                anonymousClass1.L$1 = loadType13;
                                                anonymousClass1.L$2 = null;
                                                anonymousClass1.L$3 = null;
                                                anonymousClass1.L$4 = null;
                                                anonymousClass1.L$5 = null;
                                                anonymousClass1.label = 15;
                                                if (pageFetcherSnapshot8.retryLoadError(loadType14, viewportHint3, anonymousClass1) == coroutine_suspended) {
                                                }
                                            } finally {
                                            }
                                        }
                                    } else {
                                        loadType11 = loadType10;
                                        c0797xd88844108 = c0797xd8884410;
                                        pageFetcherSnapshot7 = c0797xd88844108.this$0;
                                        if (PageFetcherSnapshot$pageEventFlow$1.C07964.WhenMappings.$EnumSwitchMapping$0[loadType11.ordinal()] == 1) {
                                        }
                                    }
                                }
                                return Unit.INSTANCE;
                            } finally {
                            }
                        case 1:
                            mutex = (Mutex) anonymousClass1.L$2;
                            holder = (PageFetcherSnapshotState.Holder) anonymousClass1.L$1;
                            c0797xd8884410 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            PageFetcherSnapshotState pageFetcherSnapshotState32 = holder.state;
                            Pair pairM86450to2 = TuplesKt.m86450to(pageFetcherSnapshotState32.getSourceLoadStates().snapshot(), pageFetcherSnapshotState32.currentPagingState$paging_common(c0797xd8884410.this$0.hintHandler.getLastAccessHint()));
                            mutex.unlock(null);
                            loadStates = (LoadStates) pairM86450to2.component1();
                            PagingState pagingState2 = (PagingState) pairM86450to2.component2();
                            remoteMediatorConnection = c0797xd8884410.this$0.getRemoteMediatorConnection();
                            if (remoteMediatorConnection != null) {
                            }
                            LoadType loadType152 = LoadType.REFRESH;
                            if (loadStates.getRefresh() instanceof LoadState.Error) {
                            }
                            loadType5 = LoadType.PREPEND;
                            if (loadStates.getPrepend() instanceof LoadState.Error) {
                            }
                            loadType10 = LoadType.APPEND;
                            if (loadStates.getAppend() instanceof LoadState.Error) {
                            }
                            return Unit.INSTANCE;
                        case 2:
                            Mutex mutex13 = (Mutex) anonymousClass1.L$4;
                            PageFetcherSnapshotState.Holder holder11 = (PageFetcherSnapshotState.Holder) anonymousClass1.L$3;
                            LoadType loadType16 = (LoadType) anonymousClass1.L$2;
                            LoadStates loadStates8 = (LoadStates) anonymousClass1.L$1;
                            C0797xd8884410 c0797xd888441012 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            PageFetcherSnapshotState pageFetcherSnapshotState4 = holder11.state;
                            PageFetcherSnapshot pageFetcherSnapshot9 = c0797xd888441012.this$0;
                            anonymousClass1.L$0 = c0797xd888441012;
                            anonymousClass1.L$1 = loadStates8;
                            anonymousClass1.L$2 = loadType16;
                            anonymousClass1.L$3 = mutex13;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.label = 3;
                            if (pageFetcherSnapshot9.setLoading(pageFetcherSnapshotState4, loadType16, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            loadType = loadType16;
                            loadStates3 = loadStates8;
                            c0797xd88844103 = c0797xd888441012;
                            unit = mutex13;
                            Unit unit5 = Unit.INSTANCE;
                            unit.unlock(null);
                            loadStates2 = loadStates3;
                            c0797xd88844102 = c0797xd88844103;
                            pageFetcherSnapshot = c0797xd88844102.this$0;
                            if (PageFetcherSnapshot$pageEventFlow$1.C07964.WhenMappings.$EnumSwitchMapping$0[loadType.ordinal()] == 1) {
                            }
                            break;
                        case 3:
                            Mutex mutex14 = (Mutex) anonymousClass1.L$3;
                            loadType = (LoadType) anonymousClass1.L$2;
                            loadStates3 = (LoadStates) anonymousClass1.L$1;
                            c0797xd88844103 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            unit = mutex14;
                            Unit unit52 = Unit.INSTANCE;
                            unit.unlock(null);
                            loadStates2 = loadStates3;
                            c0797xd88844102 = c0797xd88844103;
                            pageFetcherSnapshot = c0797xd88844102.this$0;
                            if (PageFetcherSnapshot$pageEventFlow$1.C07964.WhenMappings.$EnumSwitchMapping$0[loadType.ordinal()] == 1) {
                            }
                            break;
                        case 4:
                            pageFetcherSnapshot = (PageFetcherSnapshot) anonymousClass1.L$6;
                            loadType = (LoadType) anonymousClass1.L$5;
                            mutex2 = (Mutex) anonymousClass1.L$4;
                            holder2 = (PageFetcherSnapshotState.Holder) anonymousClass1.L$3;
                            loadType2 = (LoadType) anonymousClass1.L$2;
                            loadStates2 = (LoadStates) anonymousClass1.L$1;
                            c0797xd88844102 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            ViewportHint viewportHint42 = holder2.state.getFailedHintsByLoadType$paging_common().get(loadType2);
                            mutex2.unlock(null);
                            loadType4 = loadType;
                            viewportHint = viewportHint42;
                            pageFetcherSnapshot2 = pageFetcherSnapshot;
                            loadType3 = loadType2;
                            anonymousClass1.L$0 = c0797xd88844102;
                            anonymousClass1.L$1 = loadStates2;
                            anonymousClass1.L$2 = loadType3;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.L$6 = null;
                            anonymousClass1.label = 5;
                            if (pageFetcherSnapshot2.retryLoadError(loadType4, viewportHint, anonymousClass1) == coroutine_suspended) {
                            }
                            break;
                        case 5:
                            loadType3 = (LoadType) anonymousClass1.L$2;
                            LoadStates loadStates9 = (LoadStates) anonymousClass1.L$1;
                            C0797xd8884410 c0797xd888441013 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            c0797xd88844104 = c0797xd888441013;
                            loadStates4 = loadStates9;
                            if (loadType3 == LoadType.REFRESH) {
                            }
                            loadStates = loadStates4;
                            c0797xd8884410 = c0797xd88844104;
                            loadType5 = LoadType.PREPEND;
                            if (loadStates.getPrepend() instanceof LoadState.Error) {
                            }
                            loadType10 = LoadType.APPEND;
                            if (loadStates.getAppend() instanceof LoadState.Error) {
                            }
                            return Unit.INSTANCE;
                        case 6:
                            mutex3 = (Mutex) anonymousClass1.L$3;
                            holder3 = (PageFetcherSnapshotState.Holder) anonymousClass1.L$2;
                            loadStates4 = (LoadStates) anonymousClass1.L$1;
                            c0797xd88844104 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            loadState = holder3.state.getSourceLoadStates().get(LoadType.REFRESH);
                            mutex3.unlock(null);
                            if (!(loadState instanceof LoadState.Error)) {
                            }
                            loadStates = loadStates4;
                            c0797xd8884410 = c0797xd88844104;
                            loadType5 = LoadType.PREPEND;
                            if (loadStates.getPrepend() instanceof LoadState.Error) {
                            }
                            loadType10 = LoadType.APPEND;
                            if (loadStates.getAppend() instanceof LoadState.Error) {
                            }
                            return Unit.INSTANCE;
                        case 7:
                            Mutex mutex15 = (Mutex) anonymousClass1.L$4;
                            holder4 = (PageFetcherSnapshotState.Holder) anonymousClass1.L$3;
                            LoadType loadType17 = (LoadType) anonymousClass1.L$2;
                            LoadStates loadStates10 = (LoadStates) anonymousClass1.L$1;
                            C0797xd8884410 c0797xd888441014 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            loadType5 = loadType17;
                            loadStates6 = loadStates10;
                            c0797xd88844106 = c0797xd888441014;
                            mutex4 = mutex15;
                            pageFetcherSnapshotState = holder4.state;
                            pageFetcherSnapshot3 = c0797xd88844106.this$0;
                            anonymousClass1.L$0 = c0797xd88844106;
                            anonymousClass1.L$1 = loadStates6;
                            anonymousClass1.L$2 = loadType5;
                            anonymousClass1.L$3 = mutex4;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.label = 8;
                            if (pageFetcherSnapshot3.setLoading(pageFetcherSnapshotState, loadType5, anonymousClass1) != coroutine_suspended) {
                            }
                            break;
                        case 8:
                            Mutex mutex16 = (Mutex) anonymousClass1.L$3;
                            loadType6 = (LoadType) anonymousClass1.L$2;
                            loadStates6 = (LoadStates) anonymousClass1.L$1;
                            c0797xd88844106 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            unit = mutex16;
                            Unit unit32 = Unit.INSTANCE;
                            unit.unlock(null);
                            loadStates5 = loadStates6;
                            c0797xd88844105 = c0797xd88844106;
                            pageFetcherSnapshot4 = c0797xd88844105.this$0;
                            if (PageFetcherSnapshot$pageEventFlow$1.C07964.WhenMappings.$EnumSwitchMapping$0[loadType6.ordinal()] == 1) {
                            }
                            break;
                        case 9:
                            pageFetcherSnapshot4 = (PageFetcherSnapshot) anonymousClass1.L$6;
                            loadType6 = (LoadType) anonymousClass1.L$5;
                            mutex5 = (Mutex) anonymousClass1.L$4;
                            holder5 = (PageFetcherSnapshotState.Holder) anonymousClass1.L$3;
                            loadType7 = (LoadType) anonymousClass1.L$2;
                            loadStates5 = (LoadStates) anonymousClass1.L$1;
                            c0797xd88844105 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            ViewportHint viewportHint52 = holder5.state.getFailedHintsByLoadType$paging_common().get(loadType7);
                            mutex5.unlock(null);
                            loadType9 = loadType6;
                            viewportHint2 = viewportHint52;
                            pageFetcherSnapshot5 = pageFetcherSnapshot4;
                            loadType8 = loadType7;
                            anonymousClass1.L$0 = c0797xd88844105;
                            anonymousClass1.L$1 = loadStates5;
                            anonymousClass1.L$2 = loadType8;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.L$6 = null;
                            anonymousClass1.label = 10;
                            if (pageFetcherSnapshot5.retryLoadError(loadType9, viewportHint2, anonymousClass1) == coroutine_suspended) {
                            }
                            break;
                        case 10:
                            loadType8 = (LoadType) anonymousClass1.L$2;
                            LoadStates loadStates11 = (LoadStates) anonymousClass1.L$1;
                            C0797xd8884410 c0797xd888441015 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            c0797xd88844107 = c0797xd888441015;
                            loadStates7 = loadStates11;
                            if (loadType8 == LoadType.REFRESH) {
                            }
                            loadStates = loadStates7;
                            c0797xd8884410 = c0797xd88844107;
                            loadType10 = LoadType.APPEND;
                            if (loadStates.getAppend() instanceof LoadState.Error) {
                            }
                            return Unit.INSTANCE;
                        case 11:
                            mutex6 = (Mutex) anonymousClass1.L$3;
                            holder6 = (PageFetcherSnapshotState.Holder) anonymousClass1.L$2;
                            loadStates7 = (LoadStates) anonymousClass1.L$1;
                            c0797xd88844107 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            loadState2 = holder6.state.getSourceLoadStates().get(LoadType.REFRESH);
                            mutex6.unlock(null);
                            if (!(loadState2 instanceof LoadState.Error)) {
                            }
                            loadStates = loadStates7;
                            c0797xd8884410 = c0797xd88844107;
                            loadType10 = LoadType.APPEND;
                            if (loadStates.getAppend() instanceof LoadState.Error) {
                            }
                            return Unit.INSTANCE;
                        case 12:
                            Mutex mutex17 = (Mutex) anonymousClass1.L$3;
                            holder7 = (PageFetcherSnapshotState.Holder) anonymousClass1.L$2;
                            LoadType loadType18 = (LoadType) anonymousClass1.L$1;
                            C0797xd8884410 c0797xd888441016 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            loadType10 = loadType18;
                            c0797xd8884410 = c0797xd888441016;
                            mutex7 = mutex17;
                            pageFetcherSnapshotState2 = holder7.state;
                            pageFetcherSnapshot6 = c0797xd8884410.this$0;
                            anonymousClass1.L$0 = c0797xd8884410;
                            anonymousClass1.L$1 = loadType10;
                            anonymousClass1.L$2 = mutex7;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 13;
                            if (pageFetcherSnapshot6.setLoading(pageFetcherSnapshotState2, loadType10, anonymousClass1) != coroutine_suspended) {
                            }
                            break;
                        case 13:
                            Mutex mutex18 = (Mutex) anonymousClass1.L$2;
                            loadType11 = (LoadType) anonymousClass1.L$1;
                            c0797xd8884410 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            unit = mutex18;
                            Unit unit42 = Unit.INSTANCE;
                            c0797xd88844108 = c0797xd8884410;
                            pageFetcherSnapshot7 = c0797xd88844108.this$0;
                            if (PageFetcherSnapshot$pageEventFlow$1.C07964.WhenMappings.$EnumSwitchMapping$0[loadType11.ordinal()] == 1) {
                            }
                            break;
                        case 14:
                            pageFetcherSnapshot7 = (PageFetcherSnapshot) anonymousClass1.L$5;
                            loadType11 = (LoadType) anonymousClass1.L$4;
                            mutex8 = (Mutex) anonymousClass1.L$3;
                            holder8 = (PageFetcherSnapshotState.Holder) anonymousClass1.L$2;
                            loadType12 = (LoadType) anonymousClass1.L$1;
                            c0797xd88844108 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            ViewportHint viewportHint62 = holder8.state.getFailedHintsByLoadType$paging_common().get(loadType12);
                            mutex8.unlock(null);
                            loadType14 = loadType11;
                            viewportHint3 = viewportHint62;
                            pageFetcherSnapshot8 = pageFetcherSnapshot7;
                            loadType13 = loadType12;
                            anonymousClass1.L$0 = c0797xd88844108;
                            anonymousClass1.L$1 = loadType13;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.label = 15;
                            if (pageFetcherSnapshot8.retryLoadError(loadType14, viewportHint3, anonymousClass1) == coroutine_suspended) {
                            }
                            break;
                        case 15:
                            loadType13 = (LoadType) anonymousClass1.L$1;
                            c0797xd88844109 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            if (loadType13 == LoadType.REFRESH) {
                            }
                            return Unit.INSTANCE;
                        case 16:
                            mutex9 = (Mutex) anonymousClass1.L$2;
                            holder9 = (PageFetcherSnapshotState.Holder) anonymousClass1.L$1;
                            c0797xd888441010 = (C0797xd8884410) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj);
                            loadState3 = holder9.state.getSourceLoadStates().get(LoadType.REFRESH);
                            mutex9.unlock(null);
                            if (!(loadState3 instanceof LoadState.Error)) {
                            }
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }
}
