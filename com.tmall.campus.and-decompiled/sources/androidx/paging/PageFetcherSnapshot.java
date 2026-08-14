package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.PageEvent;
import androidx.paging.PageFetcherSnapshotState;
import androidx.paging.PagingSource;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PageFetcherSnapshot.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002B\u0083\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000f\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0011\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0002\u0010\u0014J\u000e\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\u000bJ\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010/J\u0011\u00100\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010/J!\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0082@ø\u0001\u0000¢\u0006\u0002\u00106J%\u00107\u001a\b\u0012\u0004\u0012\u00028\u0000082\u0006\u00102\u001a\u0002032\b\u00109\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0002\u0010:J\b\u0010;\u001a\u00020\u000bH\u0002J#\u0010<\u001a\u00020\u000b2\u0006\u00102\u001a\u0002032\b\u0010+\u001a\u0004\u0018\u00010,H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010=J#\u0010>\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020?0\n2\u0006\u00102\u001a\u000203H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010@J7\u0010A\u001a\u0004\u0018\u00018\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010B2\u0006\u00102\u001a\u0002032\u0006\u0010C\u001a\u00020?2\u0006\u0010D\u001a\u00020?H\u0002¢\u0006\u0002\u0010EJ1\u0010F\u001a\u00020\u000b*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010B2\u0006\u00102\u001a\u0002032\u0006\u0010G\u001a\u00020HH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010IJ)\u0010J\u001a\u00020\u000b*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010B2\u0006\u00102\u001a\u000203H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010KJ\f\u0010L\u001a\u00020\u000b*\u00020MH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\u0004\u0018\u00018\u0000X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001c0\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001c\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006N"}, m86443d2 = {"Landroidx/paging/PageFetcherSnapshot;", "Key", "", "Value", "initialKey", "pagingSource", "Landroidx/paging/PagingSource;", WeexContainerFragment.KEY_CONFIG, "Landroidx/paging/PagingConfig;", "retryFlow", "Lkotlinx/coroutines/flow/Flow;", "", "triggerRemoteRefresh", "", "remoteMediatorConnection", "Landroidx/paging/RemoteMediatorConnection;", "previousPagingState", "Landroidx/paging/PagingState;", "invalidate", "Lkotlin/Function0;", "(Ljava/lang/Object;Landroidx/paging/PagingSource;Landroidx/paging/PagingConfig;Lkotlinx/coroutines/flow/Flow;ZLandroidx/paging/RemoteMediatorConnection;Landroidx/paging/PagingState;Lkotlin/jvm/functions/Function0;)V", "hintHandler", "Landroidx/paging/HintHandler;", "getInitialKey$paging_common", "()Ljava/lang/Object;", "Ljava/lang/Object;", "pageEventCh", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/paging/PageEvent;", "pageEventChCollected", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pageEventChannelFlowJob", "Lkotlinx/coroutines/CompletableJob;", "pageEventFlow", "getPageEventFlow", "()Lkotlinx/coroutines/flow/Flow;", "getPagingSource$paging_common", "()Landroidx/paging/PagingSource;", "getRemoteMediatorConnection", "()Landroidx/paging/RemoteMediatorConnection;", "stateHolder", "Landroidx/paging/PageFetcherSnapshotState$Holder;", "accessHint", "viewportHint", "Landroidx/paging/ViewportHint;", "close", "currentPagingState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doInitialLoad", "doLoad", "loadType", "Landroidx/paging/LoadType;", "generationalHint", "Landroidx/paging/GenerationalViewportHint;", "(Landroidx/paging/LoadType;Landroidx/paging/GenerationalViewportHint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadParams", "Landroidx/paging/PagingSource$LoadParams;", "key", "(Landroidx/paging/LoadType;Ljava/lang/Object;)Landroidx/paging/PagingSource$LoadParams;", "onInvalidLoad", "retryLoadError", "(Landroidx/paging/LoadType;Landroidx/paging/ViewportHint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectAsGenerationalViewportHints", "", "(Lkotlinx/coroutines/flow/Flow;Landroidx/paging/LoadType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextLoadKeyOrNull", "Landroidx/paging/PageFetcherSnapshotState;", "generationId", "presentedItemsBeyondAnchor", "(Landroidx/paging/PageFetcherSnapshotState;Landroidx/paging/LoadType;II)Ljava/lang/Object;", "setError", "error", "Landroidx/paging/LoadState$Error;", "(Landroidx/paging/PageFetcherSnapshotState;Landroidx/paging/LoadType;Landroidx/paging/LoadState$Error;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setLoading", "(Landroidx/paging/PageFetcherSnapshotState;Landroidx/paging/LoadType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startConsumingHints", "Lkotlinx/coroutines/CoroutineScope;", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
public final class PageFetcherSnapshot<Key, Value> {

    @NotNull
    private final PagingConfig config;

    @NotNull
    private final HintHandler hintHandler;

    @Nullable
    private final Key initialKey;

    @NotNull
    private final Function0<Unit> invalidate;

    @NotNull
    private final Channel<PageEvent<Value>> pageEventCh;

    @NotNull
    private final AtomicBoolean pageEventChCollected;

    @NotNull
    private final CompletableJob pageEventChannelFlowJob;

    @NotNull
    private final Flow<PageEvent<Value>> pageEventFlow;

    @NotNull
    private final PagingSource<Key, Value> pagingSource;

    @Nullable
    private final PagingState<Key, Value> previousPagingState;

    @Nullable
    private final RemoteMediatorConnection<Key, Value> remoteMediatorConnection;

    @NotNull
    private final Flow<Unit> retryFlow;

    @NotNull
    private final PageFetcherSnapshotState.Holder<Key, Value> stateHolder;
    private final boolean triggerRemoteRefresh;

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.REFRESH.ordinal()] = 1;
            iArr[LoadType.PREPEND.ordinal()] = 2;
            iArr[LoadType.APPEND.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$currentPagingState$1 */
    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.PageFetcherSnapshot", m86453f = "PageFetcherSnapshot.kt", m86454i = {0, 0, 0}, m86455l = {608}, m86456m = "currentPagingState", m86457n = {"this", "this_$iv", "$this$withLock_u24default$iv$iv"}, m86458s = {"L$0", "L$1", "L$2"})
    public static final class C07891 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ PageFetcherSnapshot<Key, Value> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07891(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, Continuation<? super C07891> continuation) {
            super(continuation);
            this.this$0 = pageFetcherSnapshot;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.currentPagingState(this);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$doInitialLoad$1 */
    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.PageFetcherSnapshot", m86453f = "PageFetcherSnapshot.kt", m86454i = {0, 0, 0, 1, 1, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 8}, m86455l = {608, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, MediaPlayer.MEDIA_PLAYER_OPTION_GET_CUR_UI_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_SUBID, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME, 317, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PREVENT_DTS_BACK, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_POS}, m86456m = "doInitialLoad", m86457n = {"this", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "$this$withLock_u24default$iv$iv", "this", "this", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "result", "$this$withLock_u24default$iv$iv", "this", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "$this$withLock_u24default$iv$iv"}, m86458s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0"})
    public static final class C07901 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ PageFetcherSnapshot<Key, Value> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07901(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, Continuation<? super C07901> continuation) {
            super(continuation);
            this.this$0 = pageFetcherSnapshot;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.doInitialLoad(this);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$doLoad$1 */
    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.PageFetcherSnapshot", m86453f = "PageFetcherSnapshot.kt", m86454i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10}, m86455l = {609, MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_CREATE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND, 406, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_START_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_MPD_REFRESH, 448, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_FIND_UNNECESSARY_STREAM, 470, 496, 664}, m86456m = "doLoad", m86457n = {"this", "loadType", "generationalHint", "itemsLoaded", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "$this$withLock_u24default$iv$iv", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "loadType", "generationalHint", "result", "this_$iv", "$this$withLock_u24default$iv$iv", "loadType", "generationalHint", "$this$withLock_u24default$iv$iv", "state", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "result", "dropType", "this_$iv", "$this$withLock_u24default$iv$iv", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "result", "$this$withLock_u24default$iv$iv", "state", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "params", "result", "$this$withLock_u24default$iv$iv", "this", "loadType", "generationalHint", "itemsLoaded", "loadKey", "endOfPaginationReached", "this_$iv", "$this$withLock_u24default$iv$iv", "endsPrepend", "endsAppend"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1"})
    public static final class C07911 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ PageFetcherSnapshot<Key, Value> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07911(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, Continuation<? super C07911> continuation) {
            super(continuation);
            this.this$0 = pageFetcherSnapshot;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.doLoad(null, null, this);
        }
    }

    public PageFetcherSnapshot(@Nullable Key key, @NotNull PagingSource<Key, Value> pagingSource, @NotNull PagingConfig config, @NotNull Flow<Unit> retryFlow, boolean z, @Nullable RemoteMediatorConnection<Key, Value> remoteMediatorConnection, @Nullable PagingState<Key, Value> pagingState, @NotNull Function0<Unit> invalidate) {
        Intrinsics.checkNotNullParameter(pagingSource, "pagingSource");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(retryFlow, "retryFlow");
        Intrinsics.checkNotNullParameter(invalidate, "invalidate");
        this.initialKey = key;
        this.pagingSource = pagingSource;
        this.config = config;
        this.retryFlow = retryFlow;
        this.triggerRemoteRefresh = z;
        this.remoteMediatorConnection = remoteMediatorConnection;
        this.previousPagingState = pagingState;
        this.invalidate = invalidate;
        if (!(config.jumpThreshold == Integer.MIN_VALUE || pagingSource.getJumpingSupported())) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.".toString());
        }
        this.hintHandler = new HintHandler();
        this.pageEventChCollected = new AtomicBoolean(false);
        this.pageEventCh = ChannelKt.Channel$default(-2, null, null, 6, null);
        this.stateHolder = new PageFetcherSnapshotState.Holder<>(config);
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default(null, 1, null);
        this.pageEventChannelFlowJob = completableJobJob$default;
        this.pageEventFlow = FlowKt.onStart(CancelableChannelFlowKt.cancelableChannelFlow(completableJobJob$default, new PageFetcherSnapshot$pageEventFlow$1(this, null)), new PageFetcherSnapshot$pageEventFlow$2(this, null));
    }

    @Nullable
    public final Key getInitialKey$paging_common() {
        return this.initialKey;
    }

    @NotNull
    public final PagingSource<Key, Value> getPagingSource$paging_common() {
        return this.pagingSource;
    }

    @Nullable
    public final RemoteMediatorConnection<Key, Value> getRemoteMediatorConnection() {
        return this.remoteMediatorConnection;
    }

    public /* synthetic */ PageFetcherSnapshot(Object obj, PagingSource pagingSource, PagingConfig pagingConfig, Flow flow, boolean z, RemoteMediatorConnection remoteMediatorConnection, PagingState pagingState, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, pagingSource, pagingConfig, flow, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : remoteMediatorConnection, (i & 64) != 0 ? null : pagingState, (i & 128) != 0 ? new Function0<Unit>() { // from class: androidx.paging.PageFetcherSnapshot.1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        } : function0);
    }

    @NotNull
    public final Flow<PageEvent<Value>> getPageEventFlow() {
        return this.pageEventFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object collectAsGenerationalViewportHints(Flow<Integer> flow, final LoadType loadType, Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.conflate(FlowExtKt.simpleRunningReduce(FlowExtKt.simpleTransformLatest(flow, new C0786xe29ec4fd(null, this, loadType)), new C07873(loadType, null))).collect(new FlowCollector<GenerationalViewportHint>() { // from class: androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$collect$1
            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            public Object emit(GenerationalViewportHint generationalViewportHint, @NotNull Continuation<? super Unit> continuation2) throws Throwable {
                Object objDoLoad = this.this$0.doLoad(loadType, generationalViewportHint, continuation2);
                return objDoLoad == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDoLoad : Unit.INSTANCE;
            }
        }, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object retryLoadError(LoadType loadType, ViewportHint viewportHint, Continuation<? super Unit> continuation) throws Throwable {
        if (WhenMappings.$EnumSwitchMapping$0[loadType.ordinal()] == 1) {
            Object objDoInitialLoad = doInitialLoad(continuation);
            return objDoInitialLoad == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDoInitialLoad : Unit.INSTANCE;
        }
        if (!(viewportHint != null)) {
            throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint".toString());
        }
        this.hintHandler.forceSetHint(loadType, viewportHint);
        return Unit.INSTANCE;
    }

    public final void accessHint(@NotNull ViewportHint viewportHint) {
        Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        this.hintHandler.processHint(viewportHint);
    }

    public final void close() {
        Job.DefaultImpls.cancel$default(this.pageEventChannelFlowJob, null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object currentPagingState(@NotNull Continuation<? super PagingState<Key, Value>> continuation) {
        C07891 c07891;
        PageFetcherSnapshotState.Holder<Key, Value> holder;
        PageFetcherSnapshot<Key, Value> pageFetcherSnapshot;
        Mutex mutex;
        if (continuation instanceof C07891) {
            c07891 = (C07891) continuation;
            int i = c07891.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c07891.label = i - Integer.MIN_VALUE;
            } else {
                c07891 = new C07891(this, continuation);
            }
        }
        Object obj = c07891.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07891.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            holder = this.stateHolder;
            Mutex mutex2 = ((PageFetcherSnapshotState.Holder) holder).lock;
            c07891.L$0 = this;
            c07891.L$1 = holder;
            c07891.L$2 = mutex2;
            c07891.label = 1;
            if (mutex2.lock(null, c07891) == coroutine_suspended) {
                return coroutine_suspended;
            }
            pageFetcherSnapshot = this;
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) c07891.L$2;
            holder = (PageFetcherSnapshotState.Holder) c07891.L$1;
            pageFetcherSnapshot = (PageFetcherSnapshot) c07891.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            return ((PageFetcherSnapshotState.Holder) holder).state.currentPagingState$paging_common(pageFetcherSnapshot.hintHandler.getLastAccessHint());
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startConsumingHints(CoroutineScope coroutineScope) {
        if (this.config.jumpThreshold != Integer.MIN_VALUE) {
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new LoadType[]{LoadType.APPEND, LoadType.PREPEND}).iterator();
            while (it.hasNext()) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PageFetcherSnapshot$startConsumingHints$1$1(this, (LoadType) it.next(), null), 3, null);
            }
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C08002(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C08013(this, null), 3, null);
    }

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$startConsumingHints$2 */
    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00020\u0005H\u008a@"}, m86443d2 = {"<anonymous>", "", "Key", "", "Value", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$2", m86453f = "PageFetcherSnapshot.kt", m86454i = {0, 0}, m86455l = {608, 229}, m86456m = "invokeSuspend", m86457n = {"this_$iv", "$this$withLock_u24default$iv$iv"}, m86458s = {"L$0", "L$1"})
    public static final class C08002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ PageFetcherSnapshot<Key, Value> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08002(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, Continuation<? super C08002> continuation) {
            super(2, continuation);
            this.this$0 = pageFetcherSnapshot;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C08002(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            PageFetcherSnapshot<Key, Value> pageFetcherSnapshot;
            PageFetcherSnapshotState.Holder holder;
            Mutex mutex;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    pageFetcherSnapshot = this.this$0;
                    holder = ((PageFetcherSnapshot) pageFetcherSnapshot).stateHolder;
                    Mutex mutex2 = holder.lock;
                    this.L$0 = holder;
                    this.L$1 = mutex2;
                    this.L$2 = pageFetcherSnapshot;
                    this.label = 1;
                    if (mutex2.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex = mutex2;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pageFetcherSnapshot = (PageFetcherSnapshot) this.L$2;
                    mutex = (Mutex) this.L$1;
                    holder = (PageFetcherSnapshotState.Holder) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                Flow<Integer> flowConsumePrependGenerationIdAsFlow = holder.state.consumePrependGenerationIdAsFlow();
                mutex.unlock(null);
                LoadType loadType = LoadType.PREPEND;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                if (pageFetcherSnapshot.collectAsGenerationalViewportHints(flowConsumePrependGenerationIdAsFlow, loadType, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$startConsumingHints$3 */
    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00020\u0005H\u008a@"}, m86443d2 = {"<anonymous>", "", "Key", "", "Value", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$3", m86453f = "PageFetcherSnapshot.kt", m86454i = {0, 0}, m86455l = {608, 234}, m86456m = "invokeSuspend", m86457n = {"this_$iv", "$this$withLock_u24default$iv$iv"}, m86458s = {"L$0", "L$1"})
    public static final class C08013 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ PageFetcherSnapshot<Key, Value> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08013(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, Continuation<? super C08013> continuation) {
            super(2, continuation);
            this.this$0 = pageFetcherSnapshot;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C08013(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08013) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            PageFetcherSnapshot<Key, Value> pageFetcherSnapshot;
            PageFetcherSnapshotState.Holder holder;
            Mutex mutex;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    pageFetcherSnapshot = this.this$0;
                    holder = ((PageFetcherSnapshot) pageFetcherSnapshot).stateHolder;
                    Mutex mutex2 = holder.lock;
                    this.L$0 = holder;
                    this.L$1 = mutex2;
                    this.L$2 = pageFetcherSnapshot;
                    this.label = 1;
                    if (mutex2.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex = mutex2;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pageFetcherSnapshot = (PageFetcherSnapshot) this.L$2;
                    mutex = (Mutex) this.L$1;
                    holder = (PageFetcherSnapshotState.Holder) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                Flow<Integer> flowConsumeAppendGenerationIdAsFlow = holder.state.consumeAppendGenerationIdAsFlow();
                mutex.unlock(null);
                LoadType loadType = LoadType.APPEND;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                if (pageFetcherSnapshot.collectAsGenerationalViewportHints(flowConsumeAppendGenerationIdAsFlow, loadType, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$3 */
    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u008a@"}, m86443d2 = {"<anonymous>", "Landroidx/paging/GenerationalViewportHint;", "Key", "", "Value", "previous", "next"}, m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$3", m86453f = "PageFetcherSnapshot.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C07873 extends SuspendLambda implements Function3<GenerationalViewportHint, GenerationalViewportHint, Continuation<? super GenerationalViewportHint>, Object> {
        final /* synthetic */ LoadType $loadType;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07873(LoadType loadType, Continuation<? super C07873> continuation) {
            super(3, continuation);
            this.$loadType = loadType;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull GenerationalViewportHint generationalViewportHint, @NotNull GenerationalViewportHint generationalViewportHint2, @Nullable Continuation<? super GenerationalViewportHint> continuation) {
            C07873 c07873 = new C07873(this.$loadType, continuation);
            c07873.L$0 = generationalViewportHint;
            c07873.L$1 = generationalViewportHint2;
            return c07873.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GenerationalViewportHint generationalViewportHint = (GenerationalViewportHint) this.L$0;
            GenerationalViewportHint generationalViewportHint2 = (GenerationalViewportHint) this.L$1;
            return PageFetcherSnapshotKt.shouldPrioritizeOver(generationalViewportHint2, generationalViewportHint, this.$loadType) ? generationalViewportHint2 : generationalViewportHint;
        }
    }

    private final PagingSource.LoadParams<Key> loadParams(LoadType loadType, Key key) {
        return PagingSource.LoadParams.INSTANCE.create(loadType, key, loadType == LoadType.REFRESH ? this.config.initialLoadSize : this.config.pageSize, this.config.enablePlaceholders);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x027f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0161 A[Catch: all -> 0x016f, TryCatch #5 {all -> 0x016f, blocks: (B:51:0x013d, B:53:0x0161, B:56:0x0172, B:58:0x017b), top: B:128:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017b A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #5 {all -> 0x016f, blocks: (B:51:0x013d, B:53:0x0161, B:56:0x0172, B:58:0x017b), top: B:128:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x023f  */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.paging.PageFetcherSnapshot] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v30, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v15, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11, types: [androidx.paging.PageFetcherSnapshot] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInitialLoad(Continuation<? super Unit> continuation) throws Throwable {
        C07901 c07901;
        PageFetcherSnapshotState.Holder<Key, Value> holder;
        PageFetcherSnapshot pageFetcherSnapshot;
        Mutex mutex;
        PageFetcherSnapshotState<Key, Value> pageFetcherSnapshotState;
        LoadType loadType;
        ?? r4;
        ?? r6;
        PagingSource.LoadResult loadResult;
        PageFetcherSnapshotState.Holder<Key, Value> holder2;
        Mutex mutex2;
        PageFetcherSnapshotState.Holder<Key, Value> holder3;
        Mutex mutex3;
        ?? r62;
        boolean zInsert;
        PagingSource.LoadResult loadResult2;
        ?? r5;
        PageFetcherSnapshotState.Holder<Key, Value> holder4;
        Mutex mutex4;
        ?? r63;
        Channel<PageEvent<Value>> channel;
        PageEvent<Value> pageEvent$paging_common;
        ?? r52;
        PageFetcherSnapshotState.Holder<Key, Value> holder5;
        Mutex mutex5;
        ?? r0;
        PagingSource.LoadResult.Page page;
        ?? r64;
        Mutex mutex6;
        Throwable th;
        PageFetcherSnapshotState pageFetcherSnapshotState2;
        LoadState.Error error;
        LoadType loadType2;
        if (continuation instanceof C07901) {
            c07901 = (C07901) continuation;
            int i = c07901.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c07901.label = i - Integer.MIN_VALUE;
            } else {
                c07901 = new C07901(this, continuation);
            }
        }
        Object objLoad = c07901.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = c07901.label;
        try {
            try {
                switch (r2) {
                    case 0:
                        ResultKt.throwOnFailure(objLoad);
                        holder = this.stateHolder;
                        Mutex mutex7 = ((PageFetcherSnapshotState.Holder) holder).lock;
                        c07901.L$0 = this;
                        c07901.L$1 = holder;
                        c07901.L$2 = mutex7;
                        c07901.label = 1;
                        if (mutex7.lock(null, c07901) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pageFetcherSnapshot = this;
                        mutex = mutex7;
                        pageFetcherSnapshotState = ((PageFetcherSnapshotState.Holder) holder).state;
                        loadType = LoadType.REFRESH;
                        c07901.L$0 = pageFetcherSnapshot;
                        c07901.L$1 = mutex;
                        c07901.L$2 = null;
                        c07901.label = 2;
                        if (pageFetcherSnapshot.setLoading(pageFetcherSnapshotState, loadType, c07901) != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r4 = pageFetcherSnapshot;
                        r2 = mutex;
                        Unit unit = Unit.INSTANCE;
                        r2.unlock(null);
                        PagingSource.LoadParams<Key> loadParams = r4.loadParams(LoadType.REFRESH, r4.getInitialKey$paging_common());
                        PagingSource pagingSource$paging_common = r4.getPagingSource$paging_common();
                        c07901.L$0 = r4;
                        c07901.L$1 = null;
                        c07901.label = 3;
                        objLoad = pagingSource$paging_common.load(loadParams, c07901);
                        if (objLoad != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r6 = r4;
                        loadResult = (PagingSource.LoadResult) objLoad;
                        if (loadResult instanceof PagingSource.LoadResult.Page) {
                            if (!(loadResult instanceof PagingSource.LoadResult.Error)) {
                                if (loadResult instanceof PagingSource.LoadResult.Invalid) {
                                    r6.onInvalidLoad();
                                }
                                return Unit.INSTANCE;
                            }
                            holder2 = r6.stateHolder;
                            mutex2 = ((PageFetcherSnapshotState.Holder) holder2).lock;
                            c07901.L$0 = r6;
                            c07901.L$1 = loadResult;
                            c07901.L$2 = holder2;
                            c07901.L$3 = mutex2;
                            c07901.label = 8;
                            r64 = r6;
                            if (mutex2.lock(null, c07901) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            try {
                                pageFetcherSnapshotState2 = ((PageFetcherSnapshotState.Holder) holder2).state;
                                error = new LoadState.Error(((PagingSource.LoadResult.Error) loadResult).getThrowable());
                                loadType2 = LoadType.REFRESH;
                                c07901.L$0 = mutex2;
                                c07901.L$1 = null;
                                c07901.L$2 = null;
                                c07901.L$3 = null;
                                c07901.label = 9;
                                if (r64.setError(pageFetcherSnapshotState2, loadType2, error, c07901) != coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutex6 = mutex2;
                                Unit unit2 = Unit.INSTANCE;
                                mutex6.unlock(null);
                                return Unit.INSTANCE;
                            } catch (Throwable th2) {
                                mutex6 = mutex2;
                                th = th2;
                                throw th;
                            }
                        }
                        holder3 = r6.stateHolder;
                        mutex3 = ((PageFetcherSnapshotState.Holder) holder3).lock;
                        c07901.L$0 = r6;
                        c07901.L$1 = loadResult;
                        c07901.L$2 = holder3;
                        c07901.L$3 = mutex3;
                        c07901.label = 4;
                        r62 = r6;
                        if (mutex3.lock(null, c07901) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        try {
                            PageFetcherSnapshotState pageFetcherSnapshotState3 = ((PageFetcherSnapshotState.Holder) holder3).state;
                            LoadType loadType3 = LoadType.REFRESH;
                            zInsert = pageFetcherSnapshotState3.insert(0, loadType3, (PagingSource.LoadResult.Page) loadResult);
                            MutableLoadStateCollection sourceLoadStates = pageFetcherSnapshotState3.getSourceLoadStates();
                            LoadState.NotLoading.Companion companion = LoadState.NotLoading.INSTANCE;
                            sourceLoadStates.set(loadType3, companion.getIncomplete$paging_common());
                            if (((PagingSource.LoadResult.Page) loadResult).getPrevKey() == null) {
                                pageFetcherSnapshotState3.getSourceLoadStates().set(LoadType.PREPEND, companion.getComplete$paging_common());
                            }
                            if (((PagingSource.LoadResult.Page) loadResult).getNextKey() == null) {
                                pageFetcherSnapshotState3.getSourceLoadStates().set(LoadType.APPEND, companion.getComplete$paging_common());
                                break;
                            }
                            if (zInsert) {
                                loadResult2 = loadResult;
                                r5 = r62;
                                if (r5.getRemoteMediatorConnection() != null) {
                                }
                                return Unit.INSTANCE;
                            }
                            holder4 = r62.stateHolder;
                            Mutex mutex8 = ((PageFetcherSnapshotState.Holder) holder4).lock;
                            c07901.L$0 = r62;
                            c07901.L$1 = loadResult;
                            c07901.L$2 = holder4;
                            c07901.L$3 = mutex8;
                            c07901.label = 5;
                            if (mutex8.lock(null, c07901) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutex4 = mutex8;
                            r63 = r62;
                            PageFetcherSnapshotState pageFetcherSnapshotState4 = ((PageFetcherSnapshotState.Holder) holder4).state;
                            channel = r63.pageEventCh;
                            pageEvent$paging_common = pageFetcherSnapshotState4.toPageEvent$paging_common((PagingSource.LoadResult.Page) loadResult, LoadType.REFRESH);
                            c07901.L$0 = r63;
                            c07901.L$1 = loadResult;
                            c07901.L$2 = mutex4;
                            c07901.L$3 = null;
                            c07901.label = 6;
                            if (channel.send(pageEvent$paging_common, c07901) != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            loadResult2 = loadResult;
                            r52 = r63;
                            r2 = mutex4;
                            Unit unit3 = Unit.INSTANCE;
                            if (r5.getRemoteMediatorConnection() != null) {
                                PagingSource.LoadResult.Page page2 = (PagingSource.LoadResult.Page) loadResult2;
                                if (page2.getPrevKey() == null || page2.getNextKey() == null) {
                                    holder5 = r5.stateHolder;
                                    Mutex mutex9 = ((PageFetcherSnapshotState.Holder) holder5).lock;
                                    c07901.L$0 = r5;
                                    c07901.L$1 = loadResult2;
                                    c07901.L$2 = holder5;
                                    c07901.L$3 = mutex9;
                                    c07901.label = 7;
                                    if (mutex9.lock(null, c07901) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutex5 = mutex9;
                                    r0 = r5;
                                    try {
                                        PagingState<Key, Value> pagingStateCurrentPagingState$paging_common = ((PageFetcherSnapshotState.Holder) holder5).state.currentPagingState$paging_common(r0.hintHandler.getLastAccessHint());
                                        mutex5.unlock(null);
                                        page = (PagingSource.LoadResult.Page) loadResult2;
                                        if (page.getPrevKey() == null) {
                                            r0.getRemoteMediatorConnection().requestLoad(LoadType.PREPEND, pagingStateCurrentPagingState$paging_common);
                                        }
                                        if (page.getNextKey() == null) {
                                            r0.getRemoteMediatorConnection().requestLoad(LoadType.APPEND, pagingStateCurrentPagingState$paging_common);
                                        }
                                    } finally {
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    case 1:
                        Mutex mutex10 = (Mutex) c07901.L$2;
                        holder = (PageFetcherSnapshotState.Holder) c07901.L$1;
                        pageFetcherSnapshot = (PageFetcherSnapshot) c07901.L$0;
                        ResultKt.throwOnFailure(objLoad);
                        mutex = mutex10;
                        pageFetcherSnapshotState = ((PageFetcherSnapshotState.Holder) holder).state;
                        loadType = LoadType.REFRESH;
                        c07901.L$0 = pageFetcherSnapshot;
                        c07901.L$1 = mutex;
                        c07901.L$2 = null;
                        c07901.label = 2;
                        if (pageFetcherSnapshot.setLoading(pageFetcherSnapshotState, loadType, c07901) != coroutine_suspended) {
                        }
                        break;
                    case 2:
                        Mutex mutex11 = (Mutex) c07901.L$1;
                        PageFetcherSnapshot pageFetcherSnapshot2 = (PageFetcherSnapshot) c07901.L$0;
                        ResultKt.throwOnFailure(objLoad);
                        r2 = mutex11;
                        r4 = pageFetcherSnapshot2;
                        Unit unit4 = Unit.INSTANCE;
                        r2.unlock(null);
                        PagingSource.LoadParams<Key> loadParams2 = r4.loadParams(LoadType.REFRESH, r4.getInitialKey$paging_common());
                        PagingSource pagingSource$paging_common2 = r4.getPagingSource$paging_common();
                        c07901.L$0 = r4;
                        c07901.L$1 = null;
                        c07901.label = 3;
                        objLoad = pagingSource$paging_common2.load(loadParams2, c07901);
                        if (objLoad != coroutine_suspended) {
                        }
                        break;
                    case 3:
                        PageFetcherSnapshot pageFetcherSnapshot3 = (PageFetcherSnapshot) c07901.L$0;
                        ResultKt.throwOnFailure(objLoad);
                        r6 = pageFetcherSnapshot3;
                        loadResult = (PagingSource.LoadResult) objLoad;
                        if (loadResult instanceof PagingSource.LoadResult.Page) {
                        }
                        break;
                    case 4:
                        mutex3 = (Mutex) c07901.L$3;
                        holder3 = (PageFetcherSnapshotState.Holder) c07901.L$2;
                        loadResult = (PagingSource.LoadResult) c07901.L$1;
                        PageFetcherSnapshot pageFetcherSnapshot4 = (PageFetcherSnapshot) c07901.L$0;
                        ResultKt.throwOnFailure(objLoad);
                        r62 = pageFetcherSnapshot4;
                        PageFetcherSnapshotState pageFetcherSnapshotState32 = ((PageFetcherSnapshotState.Holder) holder3).state;
                        LoadType loadType32 = LoadType.REFRESH;
                        zInsert = pageFetcherSnapshotState32.insert(0, loadType32, (PagingSource.LoadResult.Page) loadResult);
                        MutableLoadStateCollection sourceLoadStates2 = pageFetcherSnapshotState32.getSourceLoadStates();
                        LoadState.NotLoading.Companion companion2 = LoadState.NotLoading.INSTANCE;
                        sourceLoadStates2.set(loadType32, companion2.getIncomplete$paging_common());
                        if (((PagingSource.LoadResult.Page) loadResult).getPrevKey() == null) {
                        }
                        if (((PagingSource.LoadResult.Page) loadResult).getNextKey() == null) {
                        }
                        if (zInsert) {
                        }
                        break;
                    case 5:
                        Mutex mutex12 = (Mutex) c07901.L$3;
                        holder4 = (PageFetcherSnapshotState.Holder) c07901.L$2;
                        loadResult = (PagingSource.LoadResult) c07901.L$1;
                        PageFetcherSnapshot pageFetcherSnapshot5 = (PageFetcherSnapshot) c07901.L$0;
                        ResultKt.throwOnFailure(objLoad);
                        mutex4 = mutex12;
                        r63 = pageFetcherSnapshot5;
                        PageFetcherSnapshotState pageFetcherSnapshotState42 = ((PageFetcherSnapshotState.Holder) holder4).state;
                        channel = r63.pageEventCh;
                        pageEvent$paging_common = pageFetcherSnapshotState42.toPageEvent$paging_common((PagingSource.LoadResult.Page) loadResult, LoadType.REFRESH);
                        c07901.L$0 = r63;
                        c07901.L$1 = loadResult;
                        c07901.L$2 = mutex4;
                        c07901.L$3 = null;
                        c07901.label = 6;
                        if (channel.send(pageEvent$paging_common, c07901) != coroutine_suspended) {
                        }
                        break;
                    case 6:
                        Mutex mutex13 = (Mutex) c07901.L$2;
                        loadResult2 = (PagingSource.LoadResult) c07901.L$1;
                        PageFetcherSnapshot pageFetcherSnapshot6 = (PageFetcherSnapshot) c07901.L$0;
                        ResultKt.throwOnFailure(objLoad);
                        r2 = mutex13;
                        r52 = pageFetcherSnapshot6;
                        Unit unit32 = Unit.INSTANCE;
                        if (r5.getRemoteMediatorConnection() != null) {
                        }
                        return Unit.INSTANCE;
                    case 7:
                        mutex5 = (Mutex) c07901.L$3;
                        holder5 = (PageFetcherSnapshotState.Holder) c07901.L$2;
                        loadResult2 = (PagingSource.LoadResult) c07901.L$1;
                        PageFetcherSnapshot pageFetcherSnapshot7 = (PageFetcherSnapshot) c07901.L$0;
                        ResultKt.throwOnFailure(objLoad);
                        r0 = pageFetcherSnapshot7;
                        PagingState<Key, Value> pagingStateCurrentPagingState$paging_common2 = ((PageFetcherSnapshotState.Holder) holder5).state.currentPagingState$paging_common(r0.hintHandler.getLastAccessHint());
                        mutex5.unlock(null);
                        page = (PagingSource.LoadResult.Page) loadResult2;
                        if (page.getPrevKey() == null) {
                        }
                        if (page.getNextKey() == null) {
                        }
                        return Unit.INSTANCE;
                    case 8:
                        Mutex mutex14 = (Mutex) c07901.L$3;
                        holder2 = (PageFetcherSnapshotState.Holder) c07901.L$2;
                        loadResult = (PagingSource.LoadResult) c07901.L$1;
                        PageFetcherSnapshot pageFetcherSnapshot8 = (PageFetcherSnapshot) c07901.L$0;
                        ResultKt.throwOnFailure(objLoad);
                        mutex2 = mutex14;
                        r64 = pageFetcherSnapshot8;
                        pageFetcherSnapshotState2 = ((PageFetcherSnapshotState.Holder) holder2).state;
                        error = new LoadState.Error(((PagingSource.LoadResult.Error) loadResult).getThrowable());
                        loadType2 = LoadType.REFRESH;
                        c07901.L$0 = mutex2;
                        c07901.L$1 = null;
                        c07901.L$2 = null;
                        c07901.L$3 = null;
                        c07901.label = 9;
                        if (r64.setError(pageFetcherSnapshotState2, loadType2, error, c07901) != coroutine_suspended) {
                        }
                        break;
                    case 9:
                        mutex6 = (Mutex) c07901.L$0;
                        try {
                            ResultKt.throwOnFailure(objLoad);
                            Unit unit22 = Unit.INSTANCE;
                            mutex6.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th4) {
                            th = th4;
                            throw th;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } finally {
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0355, code lost:
    
        r0 = r8;
        r8 = r12;
        r12 = r14;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:197:0x05fc, B:200:0x0607], limit reached: 255 */
    /* JADX WARN: Path cross not found for [B:203:0x060c, B:206:0x0616], limit reached: 255 */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04c9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x052c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x054a A[Catch: all -> 0x0689, TRY_LEAVE, TryCatch #6 {all -> 0x0689, blocks: (B:173:0x0538, B:176:0x054a), top: B:253:0x0538 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0599 A[Catch: all -> 0x008f, TryCatch #8 {all -> 0x008f, blocks: (B:181:0x0582, B:183:0x0599, B:185:0x05a5, B:187:0x05ad, B:189:0x05ba, B:188:0x05b4, B:190:0x05bd, B:194:0x05f2, B:180:0x057a, B:14:0x0086, B:19:0x00bb), top: B:257:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x05ad A[Catch: all -> 0x008f, TryCatch #8 {all -> 0x008f, blocks: (B:181:0x0582, B:183:0x0599, B:185:0x05a5, B:187:0x05ad, B:189:0x05ba, B:188:0x05b4, B:190:0x05bd, B:194:0x05f2, B:180:0x057a, B:14:0x0086, B:19:0x00bb), top: B:257:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05b4 A[Catch: all -> 0x008f, TryCatch #8 {all -> 0x008f, blocks: (B:181:0x0582, B:183:0x0599, B:185:0x05a5, B:187:0x05ad, B:189:0x05ba, B:188:0x05b4, B:190:0x05bd, B:194:0x05f2, B:180:0x057a, B:14:0x0086, B:19:0x00bb), top: B:257:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x05e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x069c A[Catch: all -> 0x0255, TRY_ENTER, TryCatch #2 {all -> 0x0255, blocks: (B:47:0x0221, B:74:0x02d6, B:54:0x0238, B:56:0x0248, B:59:0x0259, B:61:0x0263, B:65:0x0281, B:67:0x029a, B:70:0x02b8, B:236:0x069c, B:237:0x06a1), top: B:246:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0329 A[Catch: all -> 0x0694, TRY_LEAVE, TryCatch #1 {all -> 0x0694, blocks: (B:79:0x030d, B:83:0x0329), top: B:244:0x030d }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x038c  */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v23, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v25, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v46, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v48, types: [androidx.paging.PageFetcherSnapshot] */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v54 */
    /* JADX WARN: Type inference failed for: r12v55 */
    /* JADX WARN: Type inference failed for: r14v22, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r1v18, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [T] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r5v39, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r5v43, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v75 */
    /* JADX WARN: Type inference failed for: r5v76 */
    /* JADX WARN: Type inference failed for: r5v77 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v44, types: [androidx.paging.PageFetcherSnapshot] */
    /* JADX WARN: Type inference failed for: r9v51, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v55, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v58 */
    /* JADX WARN: Type inference failed for: r9v62 */
    /* JADX WARN: Type inference failed for: r9v63 */
    /* JADX WARN: Type inference failed for: r9v64 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:214:0x0649 -> B:255:0x064f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doLoad(LoadType loadType, GenerationalViewportHint generationalViewportHint, Continuation<? super Unit> continuation) throws Throwable {
        C07911 c07911;
        Ref.IntRef intRef;
        PageFetcherSnapshotState.Holder<Key, Value> holder;
        Mutex mutex;
        GenerationalViewportHint generationalViewportHint2;
        PageFetcherSnapshot<Key, Value> pageFetcherSnapshot;
        int i;
        LoadType loadType2;
        Ref.ObjectRef objectRef;
        PageFetcherSnapshot pageFetcherSnapshot2;
        GenerationalViewportHint generationalViewportHint3;
        Ref.ObjectRef objectRef2;
        PageFetcherSnapshotState.Holder<Key, Value> holder2;
        Mutex mutex2;
        Ref.IntRef intRef2;
        Mutex mutex3;
        Object objNextLoadKeyOrNull;
        Object obj;
        ?? r2;
        ?? r12;
        Ref.BooleanRef booleanRef;
        PageFetcherSnapshot pageFetcherSnapshot3;
        GenerationalViewportHint generationalViewportHint4;
        LoadType loadType3;
        ?? r9;
        Ref.ObjectRef objectRef3;
        Ref.IntRef intRef3;
        PagingSource.LoadParams<Key> loadParams;
        PageFetcherSnapshotState.Holder<Key, Value> holder3;
        PagingSource.LoadResult loadResult;
        Ref.BooleanRef booleanRef2;
        ?? r16;
        Mutex mutex4;
        PageFetcherSnapshotState.Holder<Key, Value> holder4;
        Mutex mutex5;
        C07911 c079112;
        LoadType loadType4;
        PageFetcherSnapshotState pageFetcherSnapshotState;
        Mutex mutex6;
        GenerationalViewportHint generationalViewportHint5;
        PageFetcherSnapshotState.Holder<Key, Value> holder5;
        LoadType loadType5;
        PagingSource.LoadResult loadResult2;
        PagingSource.LoadParams<Key> loadParams2;
        Ref.BooleanRef booleanRef3;
        Ref.ObjectRef objectRef4;
        Ref.IntRef intRef4;
        GenerationalViewportHint generationalViewportHint6;
        LoadType loadType6;
        Mutex mutex7;
        PageFetcherSnapshotState pageFetcherSnapshotState2;
        PagingSource.LoadResult loadResult3;
        PagingSource.LoadParams<Key> loadParams3;
        Ref.BooleanRef booleanRef4;
        Ref.ObjectRef objectRef5;
        Ref.IntRef intRef5;
        GenerationalViewportHint generationalViewportHint7;
        LoadType loadType7;
        PagingSource.LoadResult loadResult4;
        PagingSource.LoadParams<Key> loadParams4;
        Ref.BooleanRef booleanRef5;
        Throwable th;
        ?? r92;
        PageFetcherSnapshotState pageFetcherSnapshotState3;
        LoadState.Error error;
        ?? r15;
        Mutex mutex8;
        ?? r10;
        ?? r14;
        ?? r5;
        int i2;
        int i3;
        PageFetcherSnapshotState.Holder<Key, Value> holder6;
        Mutex mutex9;
        Ref.BooleanRef booleanRef6;
        ?? NextLoadKeyOrNull;
        PageEvent<Value> pageEvent$paging_common;
        Channel<PageEvent<Value>> channel;
        ?? r102;
        PageEvent.Drop<Value> dropDropEventOrNull;
        ?? r93;
        ?? r0;
        Object prevKey;
        Object obj2;
        LoadType loadType8 = loadType;
        if (continuation instanceof C07911) {
            c07911 = (C07911) continuation;
            int i4 = c07911.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c07911.label = i4 - Integer.MIN_VALUE;
            } else {
                c07911 = new C07911(this, continuation);
            }
        }
        Object obj3 = c07911.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r52 = c07911.label;
        try {
            switch (r52) {
                case 0:
                    ResultKt.throwOnFailure(obj3);
                    if (!(loadType8 != LoadType.REFRESH)) {
                        throw new IllegalArgumentException("Use doInitialLoad for LoadType == REFRESH".toString());
                    }
                    intRef = new Ref.IntRef();
                    holder = this.stateHolder;
                    mutex = ((PageFetcherSnapshotState.Holder) holder).lock;
                    c07911.L$0 = this;
                    c07911.L$1 = loadType8;
                    generationalViewportHint2 = generationalViewportHint;
                    c07911.L$2 = generationalViewportHint2;
                    c07911.L$3 = intRef;
                    c07911.L$4 = holder;
                    c07911.L$5 = mutex;
                    c07911.label = 1;
                    if (mutex.lock(null, c07911) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pageFetcherSnapshot = this;
                    try {
                        PageFetcherSnapshotState pageFetcherSnapshotState4 = ((PageFetcherSnapshotState.Holder) holder).state;
                        i = WhenMappings.$EnumSwitchMapping$0[loadType8.ordinal()];
                        if (i != 1) {
                            throw new IllegalStateException("Use doInitialLoad for LoadType == REFRESH");
                        }
                        if (i == 2) {
                            int initialPageIndex = (pageFetcherSnapshotState4.getInitialPageIndex() + generationalViewportHint2.getHint().getOriginalPageOffsetFirst()) - 1;
                            if (initialPageIndex > CollectionsKt__CollectionsKt.getLastIndex(pageFetcherSnapshotState4.getPages$paging_common())) {
                                intRef.element += pageFetcherSnapshot.config.pageSize * (initialPageIndex - CollectionsKt__CollectionsKt.getLastIndex(pageFetcherSnapshotState4.getPages$paging_common()));
                                initialPageIndex = CollectionsKt__CollectionsKt.getLastIndex(pageFetcherSnapshotState4.getPages$paging_common());
                            }
                            if (initialPageIndex >= 0) {
                                int i5 = 0;
                                while (true) {
                                    int i6 = i5 + 1;
                                    intRef.element += pageFetcherSnapshotState4.getPages$paging_common().get(i5).getData().size();
                                    if (i5 != initialPageIndex) {
                                        i5 = i6;
                                    }
                                }
                            }
                        } else if (i == 3) {
                            int initialPageIndex2 = pageFetcherSnapshotState4.getInitialPageIndex() + generationalViewportHint2.getHint().getOriginalPageOffsetLast() + 1;
                            if (initialPageIndex2 < 0) {
                                intRef.element += pageFetcherSnapshot.config.pageSize * (-initialPageIndex2);
                                initialPageIndex2 = 0;
                            }
                            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(pageFetcherSnapshotState4.getPages$paging_common());
                            if (initialPageIndex2 <= lastIndex) {
                                while (true) {
                                    int i7 = initialPageIndex2 + 1;
                                    intRef.element += pageFetcherSnapshotState4.getPages$paging_common().get(initialPageIndex2).getData().size();
                                    if (initialPageIndex2 != lastIndex) {
                                        initialPageIndex2 = i7;
                                    }
                                }
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        mutex.unlock(null);
                        Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                        PageFetcherSnapshotState.Holder<Key, Value> holder7 = pageFetcherSnapshot.stateHolder;
                        Mutex mutex10 = ((PageFetcherSnapshotState.Holder) holder7).lock;
                        c07911.L$0 = pageFetcherSnapshot;
                        c07911.L$1 = loadType8;
                        c07911.L$2 = generationalViewportHint2;
                        c07911.L$3 = intRef;
                        c07911.L$4 = objectRef6;
                        c07911.L$5 = holder7;
                        c07911.L$6 = mutex10;
                        c07911.L$7 = objectRef6;
                        c07911.label = 2;
                        if (mutex10.lock(null, c07911) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        loadType2 = loadType8;
                        objectRef = objectRef6;
                        pageFetcherSnapshot2 = pageFetcherSnapshot;
                        generationalViewportHint3 = generationalViewportHint2;
                        objectRef2 = objectRef;
                        Ref.IntRef intRef6 = intRef;
                        holder2 = holder7;
                        mutex2 = mutex10;
                        intRef2 = intRef6;
                        try {
                            PageFetcherSnapshotState<Key, Value> pageFetcherSnapshotState5 = ((PageFetcherSnapshotState.Holder) holder2).state;
                            objNextLoadKeyOrNull = pageFetcherSnapshot2.nextLoadKeyOrNull(pageFetcherSnapshotState5, loadType2, generationalViewportHint3.getGenerationId(), generationalViewportHint3.getHint().presentedItemsBeyondAnchor$paging_common(loadType2) + intRef2.element);
                            if (objNextLoadKeyOrNull == null) {
                                c07911.L$0 = pageFetcherSnapshot2;
                                c07911.L$1 = loadType2;
                                c07911.L$2 = generationalViewportHint3;
                                c07911.L$3 = intRef2;
                                c07911.L$4 = objectRef2;
                                c07911.L$5 = mutex2;
                                c07911.L$6 = objNextLoadKeyOrNull;
                                c07911.L$7 = objectRef;
                                c07911.label = 3;
                                if (pageFetcherSnapshot2.setLoading(pageFetcherSnapshotState5, loadType2, c07911) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutex3 = mutex2;
                                obj = objNextLoadKeyOrNull;
                                pageFetcherSnapshot3 = pageFetcherSnapshot2;
                                r2 = obj;
                                mutex2 = mutex3;
                                r12 = pageFetcherSnapshot3;
                                mutex2.unlock(null);
                                objectRef.element = r2;
                                booleanRef = new Ref.BooleanRef();
                                obj2 = objectRef2.element;
                                if (obj2 != null) {
                                }
                                return Unit.INSTANCE;
                            }
                            r2 = 0;
                            r12 = pageFetcherSnapshot2;
                            mutex2.unlock(null);
                            objectRef.element = r2;
                            booleanRef = new Ref.BooleanRef();
                            obj2 = objectRef2.element;
                            if (obj2 != null) {
                                PagingSource.LoadParams<Key> loadParams5 = r12.loadParams(loadType2, obj2);
                                PagingSource pagingSource$paging_common = r12.getPagingSource$paging_common();
                                c07911.L$0 = r12;
                                c07911.L$1 = loadType2;
                                c07911.L$2 = generationalViewportHint3;
                                c07911.L$3 = intRef2;
                                c07911.L$4 = objectRef2;
                                c07911.L$5 = booleanRef;
                                c07911.L$6 = loadParams5;
                                c07911.L$7 = null;
                                c07911.L$8 = null;
                                c07911.label = 4;
                                Object objLoad = pagingSource$paging_common.load(loadParams5, c07911);
                                if (objLoad == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                loadType3 = loadType2;
                                intRef3 = intRef2;
                                r9 = r12;
                                generationalViewportHint4 = generationalViewportHint3;
                                objectRef3 = objectRef2;
                                loadParams = loadParams5;
                                obj3 = objLoad;
                                loadResult = (PagingSource.LoadResult) obj3;
                                if (loadResult instanceof PagingSource.LoadResult.Page) {
                                    int i8 = WhenMappings.$EnumSwitchMapping$0[loadType3.ordinal()];
                                    if (i8 == 2) {
                                        prevKey = ((PagingSource.LoadResult.Page) loadResult).getPrevKey();
                                    } else {
                                        if (i8 != 3) {
                                            throw new IllegalArgumentException("Use doInitialLoad for LoadType == REFRESH");
                                        }
                                        prevKey = ((PagingSource.LoadResult.Page) loadResult).getNextKey();
                                    }
                                    if (!(r9.getPagingSource$paging_common().getKeyReuseSupported() || !Intrinsics.areEqual(prevKey, objectRef3.element))) {
                                        throw new IllegalStateException(StringsKt__IndentKt.trimMargin$default("The same value, " + objectRef3.element + ", was passed as the " + (loadType3 == LoadType.PREPEND ? "prevKey" : "nextKey") + " in two\n                            | sequential Pages loaded from a PagingSource. Re-using load keys in\n                            | PagingSource is often an error, and must be explicitly enabled by\n                            | overriding PagingSource.keyReuseSupported.\n                            ", null, 1, null).toString());
                                    }
                                    PageFetcherSnapshotState.Holder<Key, Value> holder8 = r9.stateHolder;
                                    mutex4 = ((PageFetcherSnapshotState.Holder) holder8).lock;
                                    c07911.L$0 = r9;
                                    c07911.L$1 = loadType3;
                                    c07911.L$2 = generationalViewportHint4;
                                    c07911.L$3 = intRef3;
                                    c07911.L$4 = objectRef3;
                                    c07911.L$5 = booleanRef;
                                    c07911.L$6 = loadParams;
                                    c07911.L$7 = loadResult;
                                    c07911.L$8 = holder8;
                                    c07911.L$9 = mutex4;
                                    c07911.label = 5;
                                    if (mutex4.lock(null, c07911) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    try {
                                        holder3 = holder8;
                                        r16 = r9;
                                        booleanRef2 = booleanRef;
                                        if (((PageFetcherSnapshotState.Holder) holder3).state.insert(generationalViewportHint4.getGenerationId(), loadType3, (PagingSource.LoadResult.Page) loadResult)) {
                                            PagingSource.LoadResult.Page page = (PagingSource.LoadResult.Page) loadResult;
                                            intRef3.element += page.getData().size();
                                            if ((loadType3 == LoadType.PREPEND && page.getPrevKey() == null) || (loadType3 == LoadType.APPEND && page.getNextKey() == null)) {
                                                booleanRef2.element = true;
                                            }
                                            Ref.BooleanRef booleanRef7 = booleanRef2;
                                            r93 = r0;
                                            booleanRef = booleanRef7;
                                            if (WhenMappings.$EnumSwitchMapping$0[loadType3.ordinal()] != 2) {
                                            }
                                            PageFetcherSnapshotState.Holder<Key, Value> holder9 = r93.stateHolder;
                                            mutex7 = ((PageFetcherSnapshotState.Holder) holder9).lock;
                                            c07911.L$0 = r93;
                                            c07911.L$1 = loadType3;
                                            c07911.L$2 = generationalViewportHint4;
                                            c07911.L$3 = intRef3;
                                            c07911.L$4 = objectRef3;
                                            c07911.L$5 = booleanRef;
                                            c07911.L$6 = loadParams;
                                            c07911.L$7 = loadResult;
                                            c07911.L$8 = loadType;
                                            c07911.L$9 = holder9;
                                            c07911.L$10 = mutex7;
                                            c07911.label = 8;
                                            Ref.BooleanRef booleanRef8 = booleanRef;
                                            if (mutex7.lock(null, c07911) != coroutine_suspended) {
                                            }
                                        }
                                    } finally {
                                    }
                                    r0 = r16;
                                } else {
                                    if (loadResult instanceof PagingSource.LoadResult.Error) {
                                        holder4 = r9.stateHolder;
                                        Mutex mutex11 = ((PageFetcherSnapshotState.Holder) holder4).lock;
                                        c07911.L$0 = r9;
                                        c07911.L$1 = loadType3;
                                        c07911.L$2 = generationalViewportHint4;
                                        c07911.L$3 = loadResult;
                                        c07911.L$4 = holder4;
                                        c07911.L$5 = mutex11;
                                        c07911.L$6 = null;
                                        c07911.label = 6;
                                        if (mutex11.lock(null, c07911) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        mutex5 = mutex11;
                                        c079112 = c07911;
                                        loadType4 = loadType3;
                                        r92 = r9;
                                        try {
                                            pageFetcherSnapshotState3 = ((PageFetcherSnapshotState.Holder) holder4).state;
                                            error = new LoadState.Error(((PagingSource.LoadResult.Error) loadResult).getThrowable());
                                            c079112.L$0 = loadType4;
                                            c079112.L$1 = generationalViewportHint4;
                                            c079112.L$2 = mutex5;
                                            c079112.L$3 = pageFetcherSnapshotState3;
                                            c079112.L$4 = null;
                                            c079112.L$5 = null;
                                            c079112.label = 7;
                                            if (r92.setError(pageFetcherSnapshotState3, loadType4, error, c079112) != coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            mutex6 = mutex5;
                                            pageFetcherSnapshotState = pageFetcherSnapshotState3;
                                            generationalViewportHint5 = generationalViewportHint4;
                                            pageFetcherSnapshotState.getFailedHintsByLoadType$paging_common().put(loadType4, generationalViewportHint5.getHint());
                                            Unit unit2 = Unit.INSTANCE;
                                            mutex6.unlock(null);
                                            return Unit.INSTANCE;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            mutex6 = mutex5;
                                            mutex6.unlock(null);
                                            throw th;
                                        }
                                    }
                                    r93 = r9;
                                    if (loadResult instanceof PagingSource.LoadResult.Invalid) {
                                        r9.onInvalidLoad();
                                        return Unit.INSTANCE;
                                    }
                                    LoadType loadType9 = WhenMappings.$EnumSwitchMapping$0[loadType3.ordinal()] != 2 ? LoadType.APPEND : LoadType.PREPEND;
                                    PageFetcherSnapshotState.Holder<Key, Value> holder92 = r93.stateHolder;
                                    mutex7 = ((PageFetcherSnapshotState.Holder) holder92).lock;
                                    c07911.L$0 = r93;
                                    c07911.L$1 = loadType3;
                                    c07911.L$2 = generationalViewportHint4;
                                    c07911.L$3 = intRef3;
                                    c07911.L$4 = objectRef3;
                                    c07911.L$5 = booleanRef;
                                    c07911.L$6 = loadParams;
                                    c07911.L$7 = loadResult;
                                    c07911.L$8 = loadType9;
                                    c07911.L$9 = holder92;
                                    c07911.L$10 = mutex7;
                                    c07911.label = 8;
                                    Ref.BooleanRef booleanRef82 = booleanRef;
                                    if (mutex7.lock(null, c07911) != coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    generationalViewportHint6 = generationalViewportHint4;
                                    objectRef4 = objectRef3;
                                    r102 = r93;
                                    loadParams2 = loadParams;
                                    loadResult2 = loadResult;
                                    loadType5 = loadType9;
                                    holder5 = holder92;
                                    loadType6 = loadType3;
                                    intRef4 = intRef3;
                                    booleanRef3 = booleanRef82;
                                    try {
                                        pageFetcherSnapshotState2 = ((PageFetcherSnapshotState.Holder) holder5).state;
                                        dropDropEventOrNull = pageFetcherSnapshotState2.dropEventOrNull(loadType5, generationalViewportHint6.getHint());
                                        if (dropDropEventOrNull != null) {
                                            r52 = mutex7;
                                            loadResult3 = loadResult2;
                                            loadParams3 = loadParams2;
                                            r10 = r102;
                                            NextLoadKeyOrNull = r10.nextLoadKeyOrNull(pageFetcherSnapshotState2, loadType6, generationalViewportHint6.getGenerationId(), generationalViewportHint6.getHint().presentedItemsBeyondAnchor$paging_common(loadType6) + intRef4.element);
                                            objectRef4.element = NextLoadKeyOrNull;
                                            if (NextLoadKeyOrNull == 0 && !(pageFetcherSnapshotState2.getSourceLoadStates().get(loadType6) instanceof LoadState.Error)) {
                                                pageFetcherSnapshotState2.getSourceLoadStates().set(loadType6, !booleanRef3.element ? LoadState.NotLoading.INSTANCE.getComplete$paging_common() : LoadState.NotLoading.INSTANCE.getIncomplete$paging_common());
                                            }
                                            pageEvent$paging_common = pageFetcherSnapshotState2.toPageEvent$paging_common((PagingSource.LoadResult.Page) loadResult3, loadType6);
                                            channel = r10.pageEventCh;
                                            c07911.L$0 = r10;
                                            c07911.L$1 = loadType6;
                                            c07911.L$2 = generationalViewportHint6;
                                            c07911.L$3 = intRef4;
                                            c07911.L$4 = objectRef4;
                                            c07911.L$5 = booleanRef3;
                                            c07911.L$6 = loadParams3;
                                            c07911.L$7 = loadResult3;
                                            c07911.L$8 = r52;
                                            c07911.L$9 = null;
                                            c07911.L$10 = null;
                                            c07911.label = 10;
                                            if (channel.send(pageEvent$paging_common, c07911) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            loadResult4 = loadResult3;
                                            loadParams4 = loadParams3;
                                            booleanRef5 = booleanRef3;
                                            intRef2 = intRef4;
                                            loadType2 = loadType6;
                                            GenerationalViewportHint generationalViewportHint8 = generationalViewportHint6;
                                            r14 = r10;
                                            generationalViewportHint3 = generationalViewportHint8;
                                            r5 = r52;
                                            Unit unit3 = Unit.INSTANCE;
                                            r5.unlock(null);
                                            i2 = ((loadParams4 instanceof PagingSource.LoadParams.Prepend) || ((PagingSource.LoadResult.Page) loadResult4).getPrevKey() != null) ? 0 : 1;
                                            i3 = ((loadParams4 instanceof PagingSource.LoadParams.Append) || ((PagingSource.LoadResult.Page) loadResult4).getNextKey() != null) ? 0 : 1;
                                            if (r14.getRemoteMediatorConnection() != null || (i2 == 0 && i3 == 0)) {
                                                booleanRef = booleanRef5;
                                                objectRef2 = objectRef4;
                                                r12 = r14;
                                                obj2 = objectRef2.element;
                                                if (obj2 != null) {
                                                }
                                            } else {
                                                holder6 = r14.stateHolder;
                                                mutex9 = ((PageFetcherSnapshotState.Holder) holder6).lock;
                                                c07911.L$0 = r14;
                                                c07911.L$1 = loadType2;
                                                c07911.L$2 = generationalViewportHint3;
                                                c07911.L$3 = intRef2;
                                                c07911.L$4 = objectRef4;
                                                c07911.L$5 = booleanRef5;
                                                c07911.L$6 = holder6;
                                                c07911.L$7 = mutex9;
                                                c07911.L$8 = null;
                                                c07911.I$0 = i2;
                                                c07911.I$1 = i3;
                                                c07911.label = 11;
                                                if (mutex9.lock(null, c07911) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                ?? r162 = r14;
                                                booleanRef6 = booleanRef5;
                                                objectRef2 = objectRef4;
                                                r12 = r162;
                                                try {
                                                    PagingState<Key, Value> pagingStateCurrentPagingState$paging_common = ((PageFetcherSnapshotState.Holder) holder6).state.currentPagingState$paging_common(r12.hintHandler.getLastAccessHint());
                                                    if (i2 != 0) {
                                                        r12.getRemoteMediatorConnection().requestLoad(LoadType.PREPEND, pagingStateCurrentPagingState$paging_common);
                                                    }
                                                    if (i3 != 0) {
                                                        r12.getRemoteMediatorConnection().requestLoad(LoadType.APPEND, pagingStateCurrentPagingState$paging_common);
                                                    }
                                                    booleanRef = booleanRef6;
                                                    obj2 = objectRef2.element;
                                                    if (obj2 != null) {
                                                    }
                                                } finally {
                                                }
                                            }
                                        } else {
                                            pageFetcherSnapshotState2.drop(dropDropEventOrNull);
                                            Channel<PageEvent<Value>> channel2 = r102.pageEventCh;
                                            c07911.L$0 = r102;
                                            c07911.L$1 = loadType6;
                                            c07911.L$2 = generationalViewportHint6;
                                            c07911.L$3 = intRef4;
                                            c07911.L$4 = objectRef4;
                                            c07911.L$5 = booleanRef3;
                                            c07911.L$6 = loadParams2;
                                            c07911.L$7 = loadResult2;
                                            c07911.L$8 = mutex7;
                                            c07911.L$9 = pageFetcherSnapshotState2;
                                            c07911.L$10 = null;
                                            c07911.label = 9;
                                            if (channel2.send(dropDropEventOrNull, c07911) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            mutex8 = mutex7;
                                            loadResult3 = loadResult2;
                                            loadParams3 = loadParams2;
                                            booleanRef4 = booleanRef3;
                                            objectRef5 = objectRef4;
                                            intRef5 = intRef4;
                                            generationalViewportHint7 = generationalViewportHint6;
                                            loadType7 = loadType6;
                                            r15 = r102;
                                            Unit unit4 = Unit.INSTANCE;
                                            r10 = r15;
                                            loadType6 = loadType7;
                                            generationalViewportHint6 = generationalViewportHint7;
                                            intRef4 = intRef5;
                                            objectRef4 = objectRef5;
                                            booleanRef3 = booleanRef4;
                                            r52 = mutex8;
                                            NextLoadKeyOrNull = r10.nextLoadKeyOrNull(pageFetcherSnapshotState2, loadType6, generationalViewportHint6.getGenerationId(), generationalViewportHint6.getHint().presentedItemsBeyondAnchor$paging_common(loadType6) + intRef4.element);
                                            objectRef4.element = NextLoadKeyOrNull;
                                            if (NextLoadKeyOrNull == 0) {
                                                pageFetcherSnapshotState2.getSourceLoadStates().set(loadType6, !booleanRef3.element ? LoadState.NotLoading.INSTANCE.getComplete$paging_common() : LoadState.NotLoading.INSTANCE.getIncomplete$paging_common());
                                            }
                                            pageEvent$paging_common = pageFetcherSnapshotState2.toPageEvent$paging_common((PagingSource.LoadResult.Page) loadResult3, loadType6);
                                            channel = r10.pageEventCh;
                                            c07911.L$0 = r10;
                                            c07911.L$1 = loadType6;
                                            c07911.L$2 = generationalViewportHint6;
                                            c07911.L$3 = intRef4;
                                            c07911.L$4 = objectRef4;
                                            c07911.L$5 = booleanRef3;
                                            c07911.L$6 = loadParams3;
                                            c07911.L$7 = loadResult3;
                                            c07911.L$8 = r52;
                                            c07911.L$9 = null;
                                            c07911.L$10 = null;
                                            c07911.label = 10;
                                            if (channel.send(pageEvent$paging_common, c07911) == coroutine_suspended) {
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r52 = mutex7;
                                        r52.unlock(null);
                                        throw th;
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th4) {
                            th = th4;
                            mutex3 = mutex2;
                            mutex3.unlock(null);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        mutex.unlock(null);
                        throw th5;
                    }
                case 1:
                    Mutex mutex12 = (Mutex) c07911.L$5;
                    holder = (PageFetcherSnapshotState.Holder) c07911.L$4;
                    intRef = (Ref.IntRef) c07911.L$3;
                    generationalViewportHint2 = (GenerationalViewportHint) c07911.L$2;
                    LoadType loadType10 = (LoadType) c07911.L$1;
                    pageFetcherSnapshot = (PageFetcherSnapshot) c07911.L$0;
                    ResultKt.throwOnFailure(obj3);
                    mutex = mutex12;
                    loadType8 = loadType10;
                    PageFetcherSnapshotState pageFetcherSnapshotState42 = ((PageFetcherSnapshotState.Holder) holder).state;
                    i = WhenMappings.$EnumSwitchMapping$0[loadType8.ordinal()];
                    if (i != 1) {
                    }
                    break;
                case 2:
                    objectRef = (Ref.ObjectRef) c07911.L$7;
                    mutex2 = (Mutex) c07911.L$6;
                    holder2 = (PageFetcherSnapshotState.Holder) c07911.L$5;
                    objectRef2 = (Ref.ObjectRef) c07911.L$4;
                    intRef2 = (Ref.IntRef) c07911.L$3;
                    generationalViewportHint3 = (GenerationalViewportHint) c07911.L$2;
                    loadType2 = (LoadType) c07911.L$1;
                    PageFetcherSnapshot pageFetcherSnapshot4 = (PageFetcherSnapshot) c07911.L$0;
                    ResultKt.throwOnFailure(obj3);
                    pageFetcherSnapshot2 = pageFetcherSnapshot4;
                    PageFetcherSnapshotState<Key, Value> pageFetcherSnapshotState52 = ((PageFetcherSnapshotState.Holder) holder2).state;
                    objNextLoadKeyOrNull = pageFetcherSnapshot2.nextLoadKeyOrNull(pageFetcherSnapshotState52, loadType2, generationalViewportHint3.getGenerationId(), generationalViewportHint3.getHint().presentedItemsBeyondAnchor$paging_common(loadType2) + intRef2.element);
                    if (objNextLoadKeyOrNull == null) {
                    }
                    break;
                case 3:
                    objectRef = (Ref.ObjectRef) c07911.L$7;
                    obj = c07911.L$6;
                    mutex3 = (Mutex) c07911.L$5;
                    objectRef2 = (Ref.ObjectRef) c07911.L$4;
                    intRef2 = (Ref.IntRef) c07911.L$3;
                    generationalViewportHint3 = (GenerationalViewportHint) c07911.L$2;
                    loadType2 = (LoadType) c07911.L$1;
                    PageFetcherSnapshot pageFetcherSnapshot5 = (PageFetcherSnapshot) c07911.L$0;
                    try {
                        ResultKt.throwOnFailure(obj3);
                        pageFetcherSnapshot3 = pageFetcherSnapshot5;
                        r2 = obj;
                        mutex2 = mutex3;
                        r12 = pageFetcherSnapshot3;
                        mutex2.unlock(null);
                        objectRef.element = r2;
                        booleanRef = new Ref.BooleanRef();
                        obj2 = objectRef2.element;
                        if (obj2 != null) {
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th6) {
                        th = th6;
                        mutex3.unlock(null);
                        throw th;
                    }
                case 4:
                    PagingSource.LoadParams<Key> loadParams6 = (PagingSource.LoadParams) c07911.L$6;
                    Ref.BooleanRef booleanRef9 = (Ref.BooleanRef) c07911.L$5;
                    Ref.ObjectRef objectRef7 = (Ref.ObjectRef) c07911.L$4;
                    Ref.IntRef intRef7 = (Ref.IntRef) c07911.L$3;
                    GenerationalViewportHint generationalViewportHint9 = (GenerationalViewportHint) c07911.L$2;
                    LoadType loadType11 = (LoadType) c07911.L$1;
                    PageFetcherSnapshot pageFetcherSnapshot6 = (PageFetcherSnapshot) c07911.L$0;
                    ResultKt.throwOnFailure(obj3);
                    generationalViewportHint4 = generationalViewportHint9;
                    loadType3 = loadType11;
                    r9 = pageFetcherSnapshot6;
                    objectRef3 = objectRef7;
                    intRef3 = intRef7;
                    loadParams = loadParams6;
                    booleanRef = booleanRef9;
                    loadResult = (PagingSource.LoadResult) obj3;
                    if (loadResult instanceof PagingSource.LoadResult.Page) {
                    }
                    break;
                case 5:
                    Mutex mutex13 = (Mutex) c07911.L$9;
                    holder3 = (PageFetcherSnapshotState.Holder) c07911.L$8;
                    loadResult = (PagingSource.LoadResult) c07911.L$7;
                    loadParams = (PagingSource.LoadParams) c07911.L$6;
                    booleanRef2 = (Ref.BooleanRef) c07911.L$5;
                    objectRef3 = (Ref.ObjectRef) c07911.L$4;
                    intRef3 = (Ref.IntRef) c07911.L$3;
                    generationalViewportHint4 = (GenerationalViewportHint) c07911.L$2;
                    loadType3 = (LoadType) c07911.L$1;
                    PageFetcherSnapshot pageFetcherSnapshot7 = (PageFetcherSnapshot) c07911.L$0;
                    ResultKt.throwOnFailure(obj3);
                    r16 = pageFetcherSnapshot7;
                    mutex4 = mutex13;
                    r0 = r16;
                    if (((PageFetcherSnapshotState.Holder) holder3).state.insert(generationalViewportHint4.getGenerationId(), loadType3, (PagingSource.LoadResult.Page) loadResult)) {
                    }
                    return Unit.INSTANCE;
                case 6:
                    Mutex mutex14 = (Mutex) c07911.L$5;
                    holder4 = (PageFetcherSnapshotState.Holder) c07911.L$4;
                    loadResult = (PagingSource.LoadResult) c07911.L$3;
                    GenerationalViewportHint generationalViewportHint10 = (GenerationalViewportHint) c07911.L$2;
                    LoadType loadType12 = (LoadType) c07911.L$1;
                    PageFetcherSnapshot pageFetcherSnapshot8 = (PageFetcherSnapshot) c07911.L$0;
                    ResultKt.throwOnFailure(obj3);
                    mutex5 = mutex14;
                    c079112 = c07911;
                    generationalViewportHint4 = generationalViewportHint10;
                    loadType4 = loadType12;
                    r92 = pageFetcherSnapshot8;
                    pageFetcherSnapshotState3 = ((PageFetcherSnapshotState.Holder) holder4).state;
                    error = new LoadState.Error(((PagingSource.LoadResult.Error) loadResult).getThrowable());
                    c079112.L$0 = loadType4;
                    c079112.L$1 = generationalViewportHint4;
                    c079112.L$2 = mutex5;
                    c079112.L$3 = pageFetcherSnapshotState3;
                    c079112.L$4 = null;
                    c079112.L$5 = null;
                    c079112.label = 7;
                    if (r92.setError(pageFetcherSnapshotState3, loadType4, error, c079112) != coroutine_suspended) {
                    }
                    break;
                case 7:
                    pageFetcherSnapshotState = (PageFetcherSnapshotState) c07911.L$3;
                    mutex6 = (Mutex) c07911.L$2;
                    generationalViewportHint5 = (GenerationalViewportHint) c07911.L$1;
                    loadType4 = (LoadType) c07911.L$0;
                    try {
                        ResultKt.throwOnFailure(obj3);
                        pageFetcherSnapshotState.getFailedHintsByLoadType$paging_common().put(loadType4, generationalViewportHint5.getHint());
                        Unit unit22 = Unit.INSTANCE;
                        mutex6.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th7) {
                        th = th7;
                        mutex6.unlock(null);
                        throw th;
                    }
                case 8:
                    Mutex mutex15 = (Mutex) c07911.L$10;
                    holder5 = (PageFetcherSnapshotState.Holder) c07911.L$9;
                    loadType5 = (LoadType) c07911.L$8;
                    loadResult2 = (PagingSource.LoadResult) c07911.L$7;
                    loadParams2 = (PagingSource.LoadParams) c07911.L$6;
                    booleanRef3 = (Ref.BooleanRef) c07911.L$5;
                    objectRef4 = (Ref.ObjectRef) c07911.L$4;
                    intRef4 = (Ref.IntRef) c07911.L$3;
                    generationalViewportHint6 = (GenerationalViewportHint) c07911.L$2;
                    loadType6 = (LoadType) c07911.L$1;
                    PageFetcherSnapshot pageFetcherSnapshot9 = (PageFetcherSnapshot) c07911.L$0;
                    ResultKt.throwOnFailure(obj3);
                    mutex7 = mutex15;
                    r102 = pageFetcherSnapshot9;
                    pageFetcherSnapshotState2 = ((PageFetcherSnapshotState.Holder) holder5).state;
                    dropDropEventOrNull = pageFetcherSnapshotState2.dropEventOrNull(loadType5, generationalViewportHint6.getHint());
                    if (dropDropEventOrNull != null) {
                    }
                    break;
                case 9:
                    pageFetcherSnapshotState2 = (PageFetcherSnapshotState) c07911.L$9;
                    Mutex mutex16 = (Mutex) c07911.L$8;
                    loadResult3 = (PagingSource.LoadResult) c07911.L$7;
                    loadParams3 = (PagingSource.LoadParams) c07911.L$6;
                    booleanRef4 = (Ref.BooleanRef) c07911.L$5;
                    objectRef5 = (Ref.ObjectRef) c07911.L$4;
                    intRef5 = (Ref.IntRef) c07911.L$3;
                    generationalViewportHint7 = (GenerationalViewportHint) c07911.L$2;
                    loadType7 = (LoadType) c07911.L$1;
                    PageFetcherSnapshot pageFetcherSnapshot10 = (PageFetcherSnapshot) c07911.L$0;
                    ResultKt.throwOnFailure(obj3);
                    mutex8 = mutex16;
                    r15 = pageFetcherSnapshot10;
                    Unit unit42 = Unit.INSTANCE;
                    r10 = r15;
                    loadType6 = loadType7;
                    generationalViewportHint6 = generationalViewportHint7;
                    intRef4 = intRef5;
                    objectRef4 = objectRef5;
                    booleanRef3 = booleanRef4;
                    r52 = mutex8;
                    NextLoadKeyOrNull = r10.nextLoadKeyOrNull(pageFetcherSnapshotState2, loadType6, generationalViewportHint6.getGenerationId(), generationalViewportHint6.getHint().presentedItemsBeyondAnchor$paging_common(loadType6) + intRef4.element);
                    objectRef4.element = NextLoadKeyOrNull;
                    if (NextLoadKeyOrNull == 0) {
                    }
                    pageEvent$paging_common = pageFetcherSnapshotState2.toPageEvent$paging_common((PagingSource.LoadResult.Page) loadResult3, loadType6);
                    channel = r10.pageEventCh;
                    c07911.L$0 = r10;
                    c07911.L$1 = loadType6;
                    c07911.L$2 = generationalViewportHint6;
                    c07911.L$3 = intRef4;
                    c07911.L$4 = objectRef4;
                    c07911.L$5 = booleanRef3;
                    c07911.L$6 = loadParams3;
                    c07911.L$7 = loadResult3;
                    c07911.L$8 = r52;
                    c07911.L$9 = null;
                    c07911.L$10 = null;
                    c07911.label = 10;
                    if (channel.send(pageEvent$paging_common, c07911) == coroutine_suspended) {
                    }
                    break;
                case 10:
                    Mutex mutex17 = (Mutex) c07911.L$8;
                    loadResult4 = (PagingSource.LoadResult) c07911.L$7;
                    loadParams4 = (PagingSource.LoadParams) c07911.L$6;
                    booleanRef5 = (Ref.BooleanRef) c07911.L$5;
                    Ref.ObjectRef objectRef8 = (Ref.ObjectRef) c07911.L$4;
                    Ref.IntRef intRef8 = (Ref.IntRef) c07911.L$3;
                    GenerationalViewportHint generationalViewportHint11 = (GenerationalViewportHint) c07911.L$2;
                    LoadType loadType13 = (LoadType) c07911.L$1;
                    PageFetcherSnapshot pageFetcherSnapshot11 = (PageFetcherSnapshot) c07911.L$0;
                    ResultKt.throwOnFailure(obj3);
                    generationalViewportHint3 = generationalViewportHint11;
                    objectRef4 = objectRef8;
                    intRef2 = intRef8;
                    loadType2 = loadType13;
                    r5 = mutex17;
                    r14 = pageFetcherSnapshot11;
                    Unit unit32 = Unit.INSTANCE;
                    r5.unlock(null);
                    if (loadParams4 instanceof PagingSource.LoadParams.Prepend) {
                        break;
                    }
                    if (loadParams4 instanceof PagingSource.LoadParams.Append) {
                        break;
                    }
                    if (r14.getRemoteMediatorConnection() != null) {
                        booleanRef = booleanRef5;
                        objectRef2 = objectRef4;
                        r12 = r14;
                    }
                    obj2 = objectRef2.element;
                    if (obj2 != null) {
                    }
                    return Unit.INSTANCE;
                case 11:
                    i3 = c07911.I$1;
                    i2 = c07911.I$0;
                    Mutex mutex18 = (Mutex) c07911.L$7;
                    holder6 = (PageFetcherSnapshotState.Holder) c07911.L$6;
                    booleanRef6 = (Ref.BooleanRef) c07911.L$5;
                    Ref.ObjectRef objectRef9 = (Ref.ObjectRef) c07911.L$4;
                    intRef2 = (Ref.IntRef) c07911.L$3;
                    GenerationalViewportHint generationalViewportHint12 = (GenerationalViewportHint) c07911.L$2;
                    LoadType loadType14 = (LoadType) c07911.L$1;
                    PageFetcherSnapshot pageFetcherSnapshot12 = (PageFetcherSnapshot) c07911.L$0;
                    ResultKt.throwOnFailure(obj3);
                    generationalViewportHint3 = generationalViewportHint12;
                    mutex9 = mutex18;
                    r12 = pageFetcherSnapshot12;
                    loadType2 = loadType14;
                    objectRef2 = objectRef9;
                    PagingState<Key, Value> pagingStateCurrentPagingState$paging_common2 = ((PageFetcherSnapshotState.Holder) holder6).state.currentPagingState$paging_common(r12.hintHandler.getLastAccessHint());
                    if (i2 != 0) {
                    }
                    if (i3 != 0) {
                    }
                    booleanRef = booleanRef6;
                    obj2 = objectRef2.element;
                    if (obj2 != null) {
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setLoading(PageFetcherSnapshotState<Key, Value> pageFetcherSnapshotState, LoadType loadType, Continuation<? super Unit> continuation) {
        LoadState loadState = pageFetcherSnapshotState.getSourceLoadStates().get(loadType);
        LoadState.Loading loading = LoadState.Loading.INSTANCE;
        if (!Intrinsics.areEqual(loadState, loading)) {
            pageFetcherSnapshotState.getSourceLoadStates().set(loadType, loading);
            Object objSend = this.pageEventCh.send(new PageEvent.LoadStateUpdate(pageFetcherSnapshotState.getSourceLoadStates().snapshot(), null), continuation);
            return objSend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setError(PageFetcherSnapshotState<Key, Value> pageFetcherSnapshotState, LoadType loadType, LoadState.Error error, Continuation<? super Unit> continuation) {
        if (!Intrinsics.areEqual(pageFetcherSnapshotState.getSourceLoadStates().get(loadType), error)) {
            pageFetcherSnapshotState.getSourceLoadStates().set(loadType, error);
            Object objSend = this.pageEventCh.send(new PageEvent.LoadStateUpdate(pageFetcherSnapshotState.getSourceLoadStates().snapshot(), null), continuation);
            return objSend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final Key nextLoadKeyOrNull(PageFetcherSnapshotState<Key, Value> pageFetcherSnapshotState, LoadType loadType, int i, int i2) {
        if (i != pageFetcherSnapshotState.generationId$paging_common(loadType) || (pageFetcherSnapshotState.getSourceLoadStates().get(loadType) instanceof LoadState.Error) || i2 >= this.config.prefetchDistance) {
            return null;
        }
        if (loadType == LoadType.PREPEND) {
            return (Key) ((PagingSource.LoadResult.Page) CollectionsKt___CollectionsKt.first((List) pageFetcherSnapshotState.getPages$paging_common())).getPrevKey();
        }
        return (Key) ((PagingSource.LoadResult.Page) CollectionsKt___CollectionsKt.last((List) pageFetcherSnapshotState.getPages$paging_common())).getNextKey();
    }

    private final void onInvalidLoad() {
        close();
        this.pagingSource.invalidate();
    }
}
