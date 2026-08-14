package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.PageEvent;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Separators.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u0002H\u00012\u00020\u0002B^\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012L\u0010\u0006\u001aH\b\u0001\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000;2\f\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00010;J%\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000>2\f\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00010>H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010?J%\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000A2\f\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00010AH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010BJ%\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000>2\f\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00010DH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010EJ&\u0010F\u001a\b\u0012\u0004\u0012\u0002H\u00030%\"\b\b\u0002\u0010\u0003*\u00020\u00022\f\u0010G\u001a\b\u0012\u0004\u0012\u0002H\u00030%H\u0002J\u0016\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00000A*\b\u0012\u0004\u0012\u00028\u00010AJ\"\u0010I\u001a\u00020\u000f\"\b\b\u0002\u0010\u0003*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00030A2\u0006\u0010\u0004\u001a\u00020\u0005J\"\u0010J\u001a\u00020\u000f\"\b\b\u0002\u0010\u0003*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00030A2\u0006\u0010\u0004\u001a\u00020\u0005R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\\\u0010\u0006\u001aH\b\u0001\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010%0$¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\u0011\u00101\u001a\u000202¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001a\u00105\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0011\"\u0004\b7\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u00109\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006K"}, m86443d2 = {"Landroidx/paging/SeparatorState;", "R", "", "T", "terminalSeparatorType", "Landroidx/paging/TerminalSeparatorType;", "generator", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "before", "after", "Lkotlin/coroutines/Continuation;", "(Landroidx/paging/TerminalSeparatorType;Lkotlin/jvm/functions/Function3;)V", "endTerminalSeparatorDeferred", "", "getEndTerminalSeparatorDeferred", "()Z", "setEndTerminalSeparatorDeferred", "(Z)V", "footerAdded", "getFooterAdded", "setFooterAdded", "getGenerator", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function3;", "headerAdded", "getHeaderAdded", "setHeaderAdded", "mediatorStates", "Landroidx/paging/LoadStates;", "getMediatorStates", "()Landroidx/paging/LoadStates;", "setMediatorStates", "(Landroidx/paging/LoadStates;)V", "pageStash", "", "Landroidx/paging/TransformablePage;", "getPageStash", "()Ljava/util/List;", "placeholdersAfter", "", "getPlaceholdersAfter", "()I", "setPlaceholdersAfter", "(I)V", "placeholdersBefore", "getPlaceholdersBefore", "setPlaceholdersBefore", "sourceStates", "Landroidx/paging/MutableLoadStateCollection;", "getSourceStates", "()Landroidx/paging/MutableLoadStateCollection;", "startTerminalSeparatorDeferred", "getStartTerminalSeparatorDeferred", "setStartTerminalSeparatorDeferred", "getTerminalSeparatorType", "()Landroidx/paging/TerminalSeparatorType;", "onDrop", "Landroidx/paging/PageEvent$Drop;", "event", "onEvent", "Landroidx/paging/PageEvent;", "(Landroidx/paging/PageEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onInsert", "Landroidx/paging/PageEvent$Insert;", "(Landroidx/paging/PageEvent$Insert;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onLoadStateUpdate", "Landroidx/paging/PageEvent$LoadStateUpdate;", "(Landroidx/paging/PageEvent$LoadStateUpdate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transformablePageToStash", "originalPage", "asRType", "terminatesEnd", "terminatesStart", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
final class SeparatorState<R, T extends R> {
    private boolean endTerminalSeparatorDeferred;
    private boolean footerAdded;

    @NotNull
    private final Function3<T, T, Continuation<? super R>, Object> generator;
    private boolean headerAdded;

    @Nullable
    private LoadStates mediatorStates;

    @NotNull
    private final List<TransformablePage<T>> pageStash;
    private int placeholdersAfter;
    private int placeholdersBefore;

    @NotNull
    private final MutableLoadStateCollection sourceStates;
    private boolean startTerminalSeparatorDeferred;

    @NotNull
    private final TerminalSeparatorType terminalSeparatorType;

    /* JADX INFO: compiled from: Separators.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TerminalSeparatorType.values().length];
            iArr[TerminalSeparatorType.FULLY_COMPLETE.ordinal()] = 1;
            iArr[TerminalSeparatorType.SOURCE_COMPLETE.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.SeparatorState$onEvent$1 */
    /* JADX INFO: compiled from: Separators.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.SeparatorState", m86453f = "Separators.kt", m86454i = {0, 1}, m86455l = {213, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY}, m86456m = "onEvent", m86457n = {"this", "this"}, m86458s = {"L$0", "L$0"})
    public static final class C08461 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ SeparatorState<R, T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08461(SeparatorState<R, T> separatorState, Continuation<? super C08461> continuation) {
            super(continuation);
            this.this$0 = separatorState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.onEvent(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.SeparatorState$onInsert$1 */
    /* JADX INFO: compiled from: Separators.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.SeparatorState", m86453f = "Separators.kt", m86454i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9}, m86455l = {305, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PTS_SYNCED_SEI_NOTIFICATION, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_STALL_COUNTER, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND, 407, 429, 438, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_PACKET_RECV_TIME, 462}, m86456m = "onInsert", m86457n = {"this", "event", "this", "event", "outList", "stashOutList", "firstNonEmptyPage", "firstNonEmptyPageIndex", "lastNonEmptyPage", "lastNonEmptyPageIndex", "pageAfter", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "firstNonEmptyPage", "firstNonEmptyPageIndex", "lastNonEmptyPage", "lastNonEmptyPageIndex", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "firstNonEmptyPage", "firstNonEmptyPageIndex", "lastNonEmptyPage", "lastNonEmptyPageIndex", "lastStash", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "firstNonEmptyPageIndex", "lastNonEmptyPage", "lastNonEmptyPageIndex", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "lastNonEmptyPage", "lastNonEmptyPageIndex", "iterator$iv", UTDataCollectorNodeColumn.PAGE, "pageBefore", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "lastNonEmptyPage", "lastNonEmptyPageIndex", "iterator$iv", UTDataCollectorNodeColumn.PAGE, "pageBefore", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "lastNonEmptyPage", "lastNonEmptyPageIndex", "pageAfter", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "lastNonEmptyPage", "eventTerminatesEnd", "eventEmpty", "pageIndex", "this", "event", "outList", "stashOutList", "pageBefore"}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class C08471 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ SeparatorState<R, T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08471(SeparatorState<R, T> separatorState, Continuation<? super C08471> continuation) {
            super(continuation);
            this.this$0 = separatorState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.onInsert(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final PageEvent.Insert<R> asRType(@NotNull PageEvent.Insert<T> insert) {
        Intrinsics.checkNotNullParameter(insert, "<this>");
        return insert;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SeparatorState(@NotNull TerminalSeparatorType terminalSeparatorType, @NotNull Function3<? super T, ? super T, ? super Continuation<? super R>, ? extends Object> generator) {
        Intrinsics.checkNotNullParameter(terminalSeparatorType, "terminalSeparatorType");
        Intrinsics.checkNotNullParameter(generator, "generator");
        this.terminalSeparatorType = terminalSeparatorType;
        this.generator = generator;
        this.pageStash = new ArrayList();
        this.sourceStates = new MutableLoadStateCollection();
    }

    @NotNull
    public final TerminalSeparatorType getTerminalSeparatorType() {
        return this.terminalSeparatorType;
    }

    @NotNull
    public final Function3<T, T, Continuation<? super R>, Object> getGenerator() {
        return this.generator;
    }

    @NotNull
    public final List<TransformablePage<T>> getPageStash() {
        return this.pageStash;
    }

    public final boolean getEndTerminalSeparatorDeferred() {
        return this.endTerminalSeparatorDeferred;
    }

    public final void setEndTerminalSeparatorDeferred(boolean z) {
        this.endTerminalSeparatorDeferred = z;
    }

    public final boolean getStartTerminalSeparatorDeferred() {
        return this.startTerminalSeparatorDeferred;
    }

    public final void setStartTerminalSeparatorDeferred(boolean z) {
        this.startTerminalSeparatorDeferred = z;
    }

    @NotNull
    public final MutableLoadStateCollection getSourceStates() {
        return this.sourceStates;
    }

    @Nullable
    public final LoadStates getMediatorStates() {
        return this.mediatorStates;
    }

    public final void setMediatorStates(@Nullable LoadStates loadStates) {
        this.mediatorStates = loadStates;
    }

    public final int getPlaceholdersBefore() {
        return this.placeholdersBefore;
    }

    public final void setPlaceholdersBefore(int i) {
        this.placeholdersBefore = i;
    }

    public final int getPlaceholdersAfter() {
        return this.placeholdersAfter;
    }

    public final void setPlaceholdersAfter(int i) {
        this.placeholdersAfter = i;
    }

    public final boolean getFooterAdded() {
        return this.footerAdded;
    }

    public final void setFooterAdded(boolean z) {
        this.footerAdded = z;
    }

    public final boolean getHeaderAdded() {
        return this.headerAdded;
    }

    public final void setHeaderAdded(boolean z) {
        this.headerAdded = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.paging.SeparatorState, androidx.paging.SeparatorState<R, T extends R>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.paging.SeparatorState] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onEvent(@NotNull PageEvent<T> pageEvent, @NotNull Continuation<? super PageEvent<R>> continuation) {
        C08461 c08461;
        ?? r6;
        Object objOnDrop;
        ?? r62;
        ?? r63;
        if (continuation instanceof C08461) {
            c08461 = (C08461) continuation;
            int i = c08461.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c08461.label = i - Integer.MIN_VALUE;
            } else {
                c08461 = new C08461(this, continuation);
            }
        }
        Object objOnLoadStateUpdate = c08461.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c08461.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objOnLoadStateUpdate);
            if (pageEvent instanceof PageEvent.Insert) {
                c08461.L$0 = this;
                c08461.label = 1;
                objOnLoadStateUpdate = onInsert((PageEvent.Insert) pageEvent, c08461);
                if (objOnLoadStateUpdate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r63 = this;
                objOnDrop = (PageEvent) objOnLoadStateUpdate;
                r62 = r63;
            } else if (pageEvent instanceof PageEvent.Drop) {
                objOnDrop = onDrop((PageEvent.Drop) pageEvent);
                r62 = this;
            } else {
                if (!(pageEvent instanceof PageEvent.LoadStateUpdate)) {
                    throw new NoWhenBranchMatchedException();
                }
                c08461.L$0 = this;
                c08461.label = 2;
                objOnLoadStateUpdate = onLoadStateUpdate((PageEvent.LoadStateUpdate) pageEvent, c08461);
                if (objOnLoadStateUpdate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r6 = this;
                objOnDrop = (PageEvent) objOnLoadStateUpdate;
                r62 = r6;
            }
        } else if (i2 == 1) {
            SeparatorState separatorState = (SeparatorState) c08461.L$0;
            ResultKt.throwOnFailure(objOnLoadStateUpdate);
            r63 = separatorState;
            objOnDrop = (PageEvent) objOnLoadStateUpdate;
            r62 = r63;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            SeparatorState separatorState2 = (SeparatorState) c08461.L$0;
            ResultKt.throwOnFailure(objOnLoadStateUpdate);
            r6 = separatorState2;
            objOnDrop = (PageEvent) objOnLoadStateUpdate;
            r62 = r6;
        }
        if (r62.getEndTerminalSeparatorDeferred() && !r62.getPageStash().isEmpty()) {
            throw new IllegalStateException("deferred endTerm, page stash should be empty".toString());
        }
        if (!r62.getStartTerminalSeparatorDeferred() || r62.getPageStash().isEmpty()) {
            return objOnDrop;
        }
        throw new IllegalStateException("deferred startTerm, page stash should be empty".toString());
    }

    public final <T> boolean terminatesStart(@NotNull PageEvent.Insert<T> insert, @NotNull TerminalSeparatorType terminalSeparatorType) {
        LoadStates mediatorLoadStates;
        LoadState prepend;
        Intrinsics.checkNotNullParameter(insert, "<this>");
        Intrinsics.checkNotNullParameter(terminalSeparatorType, "terminalSeparatorType");
        if (insert.getLoadType() == LoadType.APPEND) {
            return this.startTerminalSeparatorDeferred;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[terminalSeparatorType.ordinal()];
        if (i == 1) {
            return insert.getSourceLoadStates().getPrepend().getEndOfPaginationReached() && ((mediatorLoadStates = insert.getMediatorLoadStates()) == null || (prepend = mediatorLoadStates.getPrepend()) == null || prepend.getEndOfPaginationReached());
        }
        if (i == 2) {
            return insert.getSourceLoadStates().getPrepend().getEndOfPaginationReached();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final <T> boolean terminatesEnd(@NotNull PageEvent.Insert<T> insert, @NotNull TerminalSeparatorType terminalSeparatorType) {
        LoadStates mediatorLoadStates;
        LoadState append;
        Intrinsics.checkNotNullParameter(insert, "<this>");
        Intrinsics.checkNotNullParameter(terminalSeparatorType, "terminalSeparatorType");
        if (insert.getLoadType() == LoadType.PREPEND) {
            return this.endTerminalSeparatorDeferred;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[terminalSeparatorType.ordinal()];
        if (i == 1) {
            return insert.getSourceLoadStates().getAppend().getEndOfPaginationReached() && ((mediatorLoadStates = insert.getMediatorLoadStates()) == null || (append = mediatorLoadStates.getAppend()) == null || append.getEndOfPaginationReached());
        }
        if (i == 2) {
            return insert.getSourceLoadStates().getAppend().getEndOfPaginationReached();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:125:0x0437, B:126:0x0439], limit reached: 281 */
    /* JADX WARN: Path cross not found for [B:155:0x054c, B:156:0x054e], limit reached: 281 */
    /* JADX WARN: Path cross not found for [B:28:0x0233, B:27:0x0231], limit reached: 281 */
    /* JADX WARN: Path cross not found for [B:36:0x0254, B:41:0x0261], limit reached: 281 */
    /* JADX WARN: Removed duplicated region for block: B:133:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x05a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x06de A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x076e  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x07e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x07ff  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0807  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0308  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:139:0x04aa -> B:140:0x04b3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:207:0x06df -> B:208:0x06e2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:237:0x07e7 -> B:238:0x07e8). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onInsert(@NotNull PageEvent.Insert<T> insert, @NotNull Continuation<? super PageEvent.Insert<R>> continuation) {
        C08471 c08471;
        boolean zTerminatesEnd;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        TransformablePage<T> transformablePage;
        Integer numBoxInt;
        TransformablePage<T> transformablePage2;
        Integer numBoxInt2;
        SeparatorState<R, T> separatorState;
        PageEvent.Insert<T> insert2;
        TransformablePage<T> transformablePage3;
        int i2;
        ArrayList arrayList3;
        TransformablePage<T> transformablePage4;
        ArrayList arrayList4;
        Object obj;
        TransformablePage<T> transformablePage5;
        boolean z;
        List list;
        Integer num;
        TransformablePage<T> transformablePage6;
        boolean z2;
        boolean z3;
        SeparatorState<R, T> separatorState2;
        int i3;
        C08471 c084712;
        ArrayList arrayList5;
        PageEvent.Insert<T> insert3;
        SeparatorState<R, T> separatorState3;
        ArrayList arrayList6;
        int i4;
        PageEvent.Insert<T> insert4;
        SeparatorState<R, T> separatorState4;
        ArrayList arrayList7;
        Integer num2;
        ArrayList arrayList8;
        TransformablePage<T> transformablePage7;
        TransformablePage<T> transformablePage8;
        ArrayList arrayList9;
        PageEvent.Insert<T> insert5;
        SeparatorState<R, T> separatorState5;
        TransformablePage<T> transformablePage9;
        ArrayList arrayList10;
        boolean z4;
        int i5;
        Integer num3;
        Integer num4;
        Integer num5;
        ArrayList arrayList11;
        int i6;
        ArrayList arrayList12;
        PageEvent.Insert<T> insert6;
        TransformablePage<T> transformablePage10;
        ArrayList arrayList13;
        Object obj2;
        boolean z5;
        Integer num6;
        ArrayList arrayList14;
        PageEvent.Insert<T> insert7;
        SeparatorState<R, T> separatorState6;
        TransformablePage transformablePage11;
        Integer num7;
        ArrayList arrayList15;
        TransformablePage<T> transformablePage12;
        ArrayList arrayList16;
        SeparatorState<R, T> separatorState7;
        Integer num8;
        Iterator it;
        Object next;
        TransformablePage<T> transformablePage13;
        Iterator it2;
        TransformablePage transformablePage14;
        boolean z6;
        ArrayList arrayList17;
        ArrayList arrayList18;
        PageEvent.Insert<T> insert8;
        SeparatorState<R, T> separatorState8;
        TransformablePage<T> transformablePage15;
        Iterator it3;
        Integer num9;
        TransformablePage<T> transformablePage16;
        PageEvent.Insert<T> insert9;
        ArrayList arrayList19;
        TransformablePage<T> transformablePage17;
        Integer num10;
        Iterator it4;
        TransformablePage<T> transformablePage18;
        TransformablePage transformablePage19;
        SeparatorState<R, T> separatorState9;
        ArrayList arrayList20;
        SeparatorState<R, T> separatorState10;
        LoadType loadType;
        LoadType loadType2;
        int hintOriginalPageOffset;
        Integer num11;
        int iIntValue;
        int i7;
        boolean z7;
        TransformablePage transformablePage20;
        PageEvent.Insert<T> insert10;
        SeparatorState<R, T> separatorState11;
        Object obj3;
        Integer num12;
        ArrayList arrayList21;
        ArrayList arrayList22;
        TransformablePage<T> transformablePage21;
        int iIntValue2;
        int lastIndex;
        SeparatorState<R, T> separatorState12;
        int i8;
        TransformablePage<T> transformablePage22;
        PageEvent.Insert<T> insert11;
        ArrayList arrayList23;
        boolean z8;
        int i9;
        int i10;
        Integer num13;
        int iIntValue3;
        int i11;
        ArrayList arrayList24;
        ArrayList arrayList25;
        TransformablePage<T> transformablePage23;
        Integer num14;
        Object obj4;
        List list2;
        TransformablePage<T> transformablePage24;
        ArrayList arrayList26;
        Integer num15;
        int iIntValue4;
        PageEvent.Insert<T> insert12 = insert;
        if (continuation instanceof C08471) {
            c08471 = (C08471) continuation;
            int i12 = c08471.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c08471.label = i12 - Integer.MIN_VALUE;
            } else {
                c08471 = new C08471(this, continuation);
            }
        }
        Object objInvoke = c08471.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08471.label) {
            case 0:
                ResultKt.throwOnFailure(objInvoke);
                boolean zTerminatesStart = terminatesStart(insert12, getTerminalSeparatorType());
                zTerminatesEnd = terminatesEnd(insert12, getTerminalSeparatorType());
                List<TransformablePage<T>> pages = insert.getPages();
                if (!(pages instanceof Collection) || !pages.isEmpty()) {
                    Iterator<T> it5 = pages.iterator();
                    while (it5.hasNext()) {
                        if (!((TransformablePage) it5.next()).getData().isEmpty()) {
                            i = 0;
                            if ((!getHeaderAdded() && insert.getLoadType() == LoadType.PREPEND && i == 0) ? false : true) {
                                throw new IllegalArgumentException("Additional prepend event after prepend state is done".toString());
                            }
                            if (!((getFooterAdded() && insert.getLoadType() == LoadType.APPEND && i == 0) ? false : true)) {
                                throw new IllegalArgumentException("Additional append event after append state is done".toString());
                            }
                            getSourceStates().set(insert.getSourceLoadStates());
                            setMediatorStates(insert.getMediatorLoadStates());
                            if (insert.getLoadType() != LoadType.APPEND) {
                                setPlaceholdersBefore(insert.getPlaceholdersBefore());
                            }
                            if (insert.getLoadType() != LoadType.PREPEND) {
                                setPlaceholdersAfter(insert.getPlaceholdersAfter());
                            }
                            if (i != 0) {
                                if (!zTerminatesStart && !zTerminatesEnd) {
                                    return asRType(insert);
                                }
                                if (getHeaderAdded() && getFooterAdded()) {
                                    return asRType(insert);
                                }
                                if (getPageStash().isEmpty()) {
                                    if (zTerminatesStart && zTerminatesEnd && !getHeaderAdded() && !getFooterAdded()) {
                                        Function3<T, T, Continuation<? super R>, Object> generator = getGenerator();
                                        c08471.L$0 = this;
                                        c08471.L$1 = insert12;
                                        z3 = true;
                                        c08471.label = 1;
                                        objInvoke = generator.invoke(null, null, c08471);
                                        if (objInvoke == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        separatorState2 = this;
                                        i3 = 0;
                                        separatorState2.setEndTerminalSeparatorDeferred(i3);
                                        separatorState2.setStartTerminalSeparatorDeferred(i3);
                                        separatorState2.setHeaderAdded(z3);
                                        separatorState2.setFooterAdded(z3);
                                        if (objInvoke == null) {
                                            LoadType loadType3 = insert12.getLoadType();
                                            insert12.getPages();
                                            return new PageEvent.Insert(loadType3, CollectionsKt__CollectionsJVMKt.listOf(SeparatorsKt.separatorPage(objInvoke, new int[]{i3}, i3, i3)), insert12.getPlaceholdersBefore(), insert12.getPlaceholdersAfter(), insert12.getSourceLoadStates(), insert12.getMediatorLoadStates(), null);
                                        }
                                        return separatorState2.asRType(insert12);
                                    }
                                    if (!zTerminatesEnd || getFooterAdded()) {
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                        setEndTerminalSeparatorDeferred(true);
                                    }
                                    if (zTerminatesStart && !getHeaderAdded()) {
                                        setStartTerminalSeparatorDeferred(z2);
                                    }
                                    return asRType(insert);
                                }
                            }
                            arrayList = new ArrayList(insert.getPages().size());
                            arrayList2 = new ArrayList(insert.getPages().size());
                            if (i == 0) {
                                int i13 = 0;
                                while (i13 < CollectionsKt__CollectionsKt.getLastIndex(insert.getPages()) && insert.getPages().get(i13).getData().isEmpty()) {
                                    i13++;
                                }
                                numBoxInt = Boxing.boxInt(i13);
                                transformablePage = insert.getPages().get(i13);
                                int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(insert.getPages());
                                while (lastIndex2 > 0 && insert.getPages().get(lastIndex2).getData().isEmpty()) {
                                    lastIndex2--;
                                }
                                numBoxInt2 = Boxing.boxInt(lastIndex2);
                                transformablePage2 = insert.getPages().get(lastIndex2);
                            } else {
                                transformablePage = null;
                                numBoxInt = null;
                                transformablePage2 = null;
                                numBoxInt2 = null;
                            }
                            if (!zTerminatesStart || getHeaderAdded()) {
                                separatorState = this;
                                insert2 = insert12;
                                if (i != 0) {
                                    Intrinsics.checkNotNull(numBoxInt);
                                    int iIntValue5 = numBoxInt.intValue();
                                    if (iIntValue5 > 0) {
                                        int i14 = iIntValue5;
                                        arrayList9 = arrayList2;
                                        insert5 = insert2;
                                        separatorState5 = separatorState;
                                        transformablePage9 = transformablePage;
                                        arrayList10 = arrayList;
                                        z4 = zTerminatesEnd;
                                        i5 = 0;
                                        Integer num16 = numBoxInt2;
                                        num3 = numBoxInt;
                                        num4 = num16;
                                        int i15 = i5 + 1;
                                        TransformablePage<T> transformablePage25 = insert5.getPages().get(i5);
                                        Function3<T, T, Continuation<? super R>, Object> generator2 = separatorState5.getGenerator();
                                        c08471.L$0 = separatorState5;
                                        c08471.L$1 = insert5;
                                        c08471.L$2 = arrayList10;
                                        c08471.L$3 = arrayList9;
                                        c08471.L$4 = transformablePage9;
                                        c08471.L$5 = num3;
                                        c08471.L$6 = transformablePage2;
                                        c08471.L$7 = num4;
                                        c08471.L$8 = arrayList10;
                                        SeparatorState<R, T> separatorState13 = separatorState5;
                                        c08471.L$9 = null;
                                        c08471.Z$0 = z4;
                                        c08471.I$0 = i;
                                        c08471.I$1 = i15;
                                        c08471.I$2 = i14;
                                        c08471.label = 3;
                                        Object objInsertInternalSeparators = SeparatorsKt.insertInternalSeparators(transformablePage25, generator2, c08471);
                                        if (objInsertInternalSeparators != coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        separatorState5 = separatorState13;
                                        i5 = i15;
                                        arrayList11 = arrayList10;
                                        int i16 = i14;
                                        objInvoke = objInsertInternalSeparators;
                                        i6 = i16;
                                        arrayList10.add(objInvoke);
                                        if (i5 >= i6) {
                                            i14 = i6;
                                            arrayList10 = arrayList11;
                                            int i152 = i5 + 1;
                                            TransformablePage<T> transformablePage252 = insert5.getPages().get(i5);
                                            Function3<T, T, Continuation<? super R>, Object> generator22 = separatorState5.getGenerator();
                                            c08471.L$0 = separatorState5;
                                            c08471.L$1 = insert5;
                                            c08471.L$2 = arrayList10;
                                            c08471.L$3 = arrayList9;
                                            c08471.L$4 = transformablePage9;
                                            c08471.L$5 = num3;
                                            c08471.L$6 = transformablePage2;
                                            c08471.L$7 = num4;
                                            c08471.L$8 = arrayList10;
                                            SeparatorState<R, T> separatorState132 = separatorState5;
                                            c08471.L$9 = null;
                                            c08471.Z$0 = z4;
                                            c08471.I$0 = i;
                                            c08471.I$1 = i152;
                                            c08471.I$2 = i14;
                                            c08471.label = 3;
                                            Object objInsertInternalSeparators2 = SeparatorsKt.insertInternalSeparators(transformablePage252, generator22, c08471);
                                            if (objInsertInternalSeparators2 != coroutine_suspended) {
                                            }
                                        } else {
                                            zTerminatesEnd = z4;
                                            num2 = num4;
                                            transformablePage8 = transformablePage2;
                                            numBoxInt = num3;
                                            transformablePage7 = transformablePage9;
                                            arrayList8 = arrayList9;
                                            arrayList7 = arrayList11;
                                            insert4 = insert5;
                                            separatorState4 = separatorState5;
                                            i4 = i;
                                            if (insert4.getLoadType() != LoadType.APPEND && (!separatorState4.getPageStash().isEmpty())) {
                                                TransformablePage transformablePage26 = (TransformablePage) CollectionsKt___CollectionsKt.last((List) separatorState4.getPageStash());
                                                Function3<T, T, Continuation<? super R>, Object> generator3 = separatorState4.getGenerator();
                                                Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) transformablePage26.getData());
                                                Intrinsics.checkNotNull(transformablePage7);
                                                Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) transformablePage7.getData());
                                                c08471.L$0 = separatorState4;
                                                c08471.L$1 = insert4;
                                                c08471.L$2 = arrayList7;
                                                c08471.L$3 = arrayList8;
                                                c08471.L$4 = transformablePage7;
                                                c08471.L$5 = numBoxInt;
                                                c08471.L$6 = transformablePage8;
                                                c08471.L$7 = num2;
                                                c08471.L$8 = transformablePage26;
                                                c08471.L$9 = null;
                                                c08471.Z$0 = zTerminatesEnd;
                                                c08471.I$0 = i4;
                                                c08471.label = 4;
                                                Object objInvoke2 = generator3.invoke(objLast, objFirst, c08471);
                                                if (objInvoke2 == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                obj2 = objInvoke2;
                                                z5 = zTerminatesEnd;
                                                num6 = num2;
                                                arrayList14 = arrayList7;
                                                insert7 = insert4;
                                                separatorState6 = separatorState4;
                                                transformablePage11 = transformablePage26;
                                                num7 = numBoxInt;
                                                transformablePage10 = transformablePage7;
                                                arrayList15 = arrayList8;
                                                transformablePage12 = transformablePage8;
                                                int hintOriginalPageOffset2 = transformablePage10.getHintOriginalPageOffset();
                                                List<Integer> hintOriginalIndices = transformablePage10.getHintOriginalIndices();
                                                SeparatorsKt.addSeparatorPage(arrayList14, obj2, transformablePage11, transformablePage10, hintOriginalPageOffset2, (hintOriginalIndices == null || (num8 = (Integer) CollectionsKt___CollectionsKt.first((List) hintOriginalIndices)) == null) ? 0 : num8.intValue());
                                                zTerminatesEnd = z5;
                                                num2 = num6;
                                                transformablePage8 = transformablePage12;
                                                numBoxInt = num7;
                                                arrayList13 = arrayList15;
                                                arrayList12 = arrayList14;
                                                insert6 = insert7;
                                                separatorState4 = separatorState6;
                                                Intrinsics.checkNotNull(transformablePage10);
                                                arrayList13.add(separatorState4.transformablePageToStash(transformablePage10));
                                                Function3<T, T, Continuation<? super R>, Object> generator4 = separatorState4.getGenerator();
                                                c08471.L$0 = separatorState4;
                                                c08471.L$1 = insert6;
                                                c08471.L$2 = arrayList12;
                                                c08471.L$3 = arrayList13;
                                                c08471.L$4 = numBoxInt;
                                                c08471.L$5 = transformablePage8;
                                                c08471.L$6 = num2;
                                                c08471.L$7 = arrayList12;
                                                c08471.L$8 = null;
                                                c08471.L$9 = null;
                                                c08471.Z$0 = zTerminatesEnd;
                                                c08471.I$0 = i4;
                                                c08471.label = 5;
                                                objInvoke = SeparatorsKt.insertInternalSeparators(transformablePage10, generator4, c08471);
                                                if (objInvoke == coroutine_suspended) {
                                                }
                                            } else {
                                                arrayList12 = arrayList7;
                                                insert6 = insert4;
                                                transformablePage10 = transformablePage7;
                                                arrayList13 = arrayList8;
                                                Intrinsics.checkNotNull(transformablePage10);
                                                arrayList13.add(separatorState4.transformablePageToStash(transformablePage10));
                                                Function3<T, T, Continuation<? super R>, Object> generator42 = separatorState4.getGenerator();
                                                c08471.L$0 = separatorState4;
                                                c08471.L$1 = insert6;
                                                c08471.L$2 = arrayList12;
                                                c08471.L$3 = arrayList13;
                                                c08471.L$4 = numBoxInt;
                                                c08471.L$5 = transformablePage8;
                                                c08471.L$6 = num2;
                                                c08471.L$7 = arrayList12;
                                                c08471.L$8 = null;
                                                c08471.L$9 = null;
                                                c08471.Z$0 = zTerminatesEnd;
                                                c08471.I$0 = i4;
                                                c08471.label = 5;
                                                objInvoke = SeparatorsKt.insertInternalSeparators(transformablePage10, generator42, c08471);
                                                if (objInvoke == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                arrayList16 = arrayList12;
                                                separatorState7 = separatorState4;
                                                arrayList12.add(objInvoke);
                                                List<TransformablePage<T>> pages2 = insert6.getPages();
                                                int iIntValue6 = numBoxInt.intValue();
                                                Intrinsics.checkNotNull(num2);
                                                it = pages2.subList(iIntValue6, num2.intValue() + 1).iterator();
                                                if (it.hasNext()) {
                                                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                                                }
                                                next = it.next();
                                                transformablePage13 = transformablePage8;
                                                it2 = it;
                                                if (it2.hasNext()) {
                                                    TransformablePage<T> transformablePage27 = (TransformablePage) it2.next();
                                                    transformablePage14 = (TransformablePage) next;
                                                    if (!transformablePage27.getData().isEmpty()) {
                                                        Function3<T, T, Continuation<? super R>, Object> generator5 = separatorState7.getGenerator();
                                                        Object objLast2 = CollectionsKt___CollectionsKt.last((List<? extends Object>) transformablePage14.getData());
                                                        Object objFirst2 = CollectionsKt___CollectionsKt.first((List<? extends Object>) transformablePage27.getData());
                                                        c08471.L$0 = separatorState7;
                                                        c08471.L$1 = insert6;
                                                        c08471.L$2 = arrayList16;
                                                        c08471.L$3 = arrayList13;
                                                        c08471.L$4 = transformablePage13;
                                                        c08471.L$5 = num2;
                                                        c08471.L$6 = it2;
                                                        c08471.L$7 = transformablePage27;
                                                        c08471.L$8 = transformablePage14;
                                                        c08471.L$9 = null;
                                                        c08471.Z$0 = zTerminatesEnd;
                                                        c08471.I$0 = i4;
                                                        c08471.label = 6;
                                                        objInvoke = generator5.invoke(objLast2, objFirst2, c08471);
                                                        if (objInvoke == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        z6 = zTerminatesEnd;
                                                        transformablePage16 = transformablePage13;
                                                        arrayList17 = arrayList13;
                                                        arrayList18 = arrayList16;
                                                        insert8 = insert6;
                                                        separatorState8 = separatorState7;
                                                        transformablePage15 = transformablePage27;
                                                        num9 = num2;
                                                        it3 = it2;
                                                        TransformablePage transformablePage28 = transformablePage14;
                                                        Object obj5 = objInvoke;
                                                        loadType = insert8.getLoadType();
                                                        loadType2 = LoadType.PREPEND;
                                                        if (loadType != loadType2) {
                                                            hintOriginalPageOffset = transformablePage28.getHintOriginalPageOffset();
                                                        } else {
                                                            hintOriginalPageOffset = transformablePage15.getHintOriginalPageOffset();
                                                        }
                                                        int i17 = hintOriginalPageOffset;
                                                        if (insert8.getLoadType() == loadType2) {
                                                            List<Integer> hintOriginalIndices2 = transformablePage28.getHintOriginalIndices();
                                                            Integer num17 = hintOriginalIndices2 == null ? null : (Integer) CollectionsKt___CollectionsKt.last((List) hintOriginalIndices2);
                                                            iIntValue = num17 == null ? CollectionsKt__CollectionsKt.getLastIndex(transformablePage28.getData()) : num17.intValue();
                                                        } else {
                                                            List<Integer> hintOriginalIndices3 = transformablePage15.getHintOriginalIndices();
                                                            if (hintOriginalIndices3 == null || (num11 = (Integer) CollectionsKt___CollectionsKt.first((List) hintOriginalIndices3)) == null) {
                                                                i7 = 0;
                                                                SeparatorsKt.addSeparatorPage(arrayList18, obj5, transformablePage28, transformablePage15, i17, i7);
                                                                zTerminatesEnd = z6;
                                                                transformablePage19 = transformablePage28;
                                                                transformablePage18 = transformablePage15;
                                                                it4 = it3;
                                                                num10 = num9;
                                                                transformablePage17 = transformablePage16;
                                                                arrayList19 = arrayList17;
                                                                arrayList20 = arrayList18;
                                                                insert9 = insert8;
                                                                separatorState9 = separatorState8;
                                                                if (!transformablePage18.getData().isEmpty()) {
                                                                    arrayList19.add(separatorState9.transformablePageToStash(transformablePage18));
                                                                }
                                                                Function3<T, T, Continuation<? super R>, Object> generator6 = separatorState9.getGenerator();
                                                                c08471.L$0 = separatorState9;
                                                                c08471.L$1 = insert9;
                                                                c08471.L$2 = arrayList20;
                                                                c08471.L$3 = arrayList19;
                                                                c08471.L$4 = transformablePage17;
                                                                c08471.L$5 = num10;
                                                                c08471.L$6 = it4;
                                                                c08471.L$7 = transformablePage18;
                                                                c08471.L$8 = transformablePage19;
                                                                c08471.L$9 = arrayList20;
                                                                c08471.Z$0 = zTerminatesEnd;
                                                                c08471.I$0 = i4;
                                                                c08471.label = 7;
                                                                objInvoke = SeparatorsKt.insertInternalSeparators(transformablePage18, generator6, c08471);
                                                                if (objInvoke != coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                                separatorState10 = separatorState9;
                                                                num2 = num10;
                                                                arrayList16 = arrayList20;
                                                                arrayList20.add(objInvoke);
                                                                next = !(transformablePage18.getData().isEmpty() ^ true) ? transformablePage18 : transformablePage19;
                                                                it2 = it4;
                                                                transformablePage13 = transformablePage17;
                                                                arrayList13 = arrayList19;
                                                                insert6 = insert9;
                                                                separatorState7 = separatorState10;
                                                                if (it2.hasNext()) {
                                                                    if (insert6.getLoadType() == LoadType.PREPEND && (!separatorState7.getPageStash().isEmpty())) {
                                                                        TransformablePage transformablePage29 = (TransformablePage) CollectionsKt___CollectionsKt.first((List) separatorState7.getPageStash());
                                                                        Function3<T, T, Continuation<? super R>, Object> generator7 = separatorState7.getGenerator();
                                                                        Intrinsics.checkNotNull(transformablePage13);
                                                                        Object objLast3 = CollectionsKt___CollectionsKt.last((List<? extends Object>) transformablePage13.getData());
                                                                        Object objFirst3 = CollectionsKt___CollectionsKt.first((List<? extends Object>) transformablePage29.getData());
                                                                        c08471.L$0 = separatorState7;
                                                                        c08471.L$1 = insert6;
                                                                        c08471.L$2 = arrayList16;
                                                                        c08471.L$3 = arrayList13;
                                                                        c08471.L$4 = transformablePage13;
                                                                        c08471.L$5 = num2;
                                                                        c08471.L$6 = transformablePage29;
                                                                        c08471.L$7 = null;
                                                                        c08471.L$8 = null;
                                                                        c08471.L$9 = null;
                                                                        c08471.Z$0 = zTerminatesEnd;
                                                                        c08471.I$0 = i4;
                                                                        c08471.label = 8;
                                                                        Object objInvoke3 = generator7.invoke(objLast3, objFirst3, c08471);
                                                                        if (objInvoke3 == coroutine_suspended) {
                                                                            return coroutine_suspended;
                                                                        }
                                                                        z7 = zTerminatesEnd;
                                                                        transformablePage20 = transformablePage29;
                                                                        insert10 = insert6;
                                                                        separatorState11 = separatorState7;
                                                                        obj3 = objInvoke3;
                                                                        num12 = num2;
                                                                        arrayList21 = arrayList13;
                                                                        arrayList22 = arrayList16;
                                                                        transformablePage21 = transformablePage13;
                                                                        int hintOriginalPageOffset3 = transformablePage21.getHintOriginalPageOffset();
                                                                        List<Integer> hintOriginalIndices4 = transformablePage21.getHintOriginalIndices();
                                                                        num13 = hintOriginalIndices4 != null ? null : (Integer) CollectionsKt___CollectionsKt.last((List) hintOriginalIndices4);
                                                                        if (num13 == null) {
                                                                            iIntValue3 = num13.intValue();
                                                                        } else {
                                                                            iIntValue3 = CollectionsKt__CollectionsKt.getLastIndex(transformablePage21.getData());
                                                                        }
                                                                        SeparatorsKt.addSeparatorPage(arrayList22, obj3, transformablePage21, transformablePage20, hintOriginalPageOffset3, iIntValue3);
                                                                        zTerminatesEnd = z7;
                                                                        i = i4;
                                                                        num2 = num12;
                                                                        transformablePage13 = transformablePage21;
                                                                        arrayList13 = arrayList21;
                                                                        arrayList16 = arrayList22;
                                                                        insert6 = insert10;
                                                                        separatorState7 = separatorState11;
                                                                        iIntValue2 = num2.intValue() + 1;
                                                                        lastIndex = CollectionsKt__CollectionsKt.getLastIndex(insert6.getPages());
                                                                        if (iIntValue2 <= lastIndex) {
                                                                        }
                                                                    } else {
                                                                        i = i4;
                                                                        iIntValue2 = num2.intValue() + 1;
                                                                        lastIndex = CollectionsKt__CollectionsKt.getLastIndex(insert6.getPages());
                                                                        if (iIntValue2 <= lastIndex) {
                                                                            arrayList6 = arrayList13;
                                                                            separatorState12 = separatorState7;
                                                                            i8 = i;
                                                                            transformablePage22 = transformablePage13;
                                                                            insert11 = insert6;
                                                                            arrayList23 = arrayList16;
                                                                            z8 = zTerminatesEnd;
                                                                            i9 = lastIndex;
                                                                            i10 = iIntValue2;
                                                                            i11 = i10 + 1;
                                                                            TransformablePage<T> transformablePage30 = insert11.getPages().get(i10);
                                                                            Function3<T, T, Continuation<? super R>, Object> generator8 = separatorState12.getGenerator();
                                                                            c08471.L$0 = separatorState12;
                                                                            c08471.L$1 = insert11;
                                                                            c08471.L$2 = arrayList23;
                                                                            c08471.L$3 = arrayList6;
                                                                            c08471.L$4 = transformablePage22;
                                                                            c08471.L$5 = arrayList23;
                                                                            c08471.L$6 = null;
                                                                            c08471.L$7 = null;
                                                                            c08471.L$8 = null;
                                                                            c08471.L$9 = null;
                                                                            c08471.Z$0 = z8;
                                                                            c08471.I$0 = i8;
                                                                            c08471.I$1 = i11;
                                                                            c08471.I$2 = i9;
                                                                            c08471.I$3 = i10;
                                                                            c08471.label = 9;
                                                                            objInvoke = SeparatorsKt.insertInternalSeparators(transformablePage30, generator8, c08471);
                                                                            if (objInvoke != coroutine_suspended) {
                                                                                return coroutine_suspended;
                                                                            }
                                                                            arrayList24 = arrayList23;
                                                                            arrayList23.add(objInvoke);
                                                                            if (i10 == i9) {
                                                                                i10 = i11;
                                                                                arrayList23 = arrayList24;
                                                                                i11 = i10 + 1;
                                                                                TransformablePage<T> transformablePage302 = insert11.getPages().get(i10);
                                                                                Function3<T, T, Continuation<? super R>, Object> generator82 = separatorState12.getGenerator();
                                                                                c08471.L$0 = separatorState12;
                                                                                c08471.L$1 = insert11;
                                                                                c08471.L$2 = arrayList23;
                                                                                c08471.L$3 = arrayList6;
                                                                                c08471.L$4 = transformablePage22;
                                                                                c08471.L$5 = arrayList23;
                                                                                c08471.L$6 = null;
                                                                                c08471.L$7 = null;
                                                                                c08471.L$8 = null;
                                                                                c08471.L$9 = null;
                                                                                c08471.Z$0 = z8;
                                                                                c08471.I$0 = i8;
                                                                                c08471.I$1 = i11;
                                                                                c08471.I$2 = i9;
                                                                                c08471.I$3 = i10;
                                                                                c08471.label = 9;
                                                                                objInvoke = SeparatorsKt.insertInternalSeparators(transformablePage302, generator82, c08471);
                                                                                if (objInvoke != coroutine_suspended) {
                                                                                }
                                                                            } else {
                                                                                c084712 = c08471;
                                                                                insert3 = insert11;
                                                                                separatorState3 = separatorState12;
                                                                                i = i8;
                                                                                zTerminatesEnd = z8;
                                                                                transformablePage2 = transformablePage22;
                                                                                arrayList5 = arrayList24;
                                                                                if (!zTerminatesEnd && !separatorState3.getFooterAdded()) {
                                                                                    separatorState3.setFooterAdded(true);
                                                                                    if (i != 0) {
                                                                                        transformablePage23 = (TransformablePage) CollectionsKt___CollectionsKt.last((List) separatorState3.getPageStash());
                                                                                    } else {
                                                                                        Intrinsics.checkNotNull(transformablePage2);
                                                                                        transformablePage23 = transformablePage2;
                                                                                    }
                                                                                    Function3<T, T, Continuation<? super R>, Object> generator9 = separatorState3.getGenerator();
                                                                                    Object objLast4 = CollectionsKt___CollectionsKt.last((List<? extends Object>) transformablePage23.getData());
                                                                                    c084712.L$0 = separatorState3;
                                                                                    c084712.L$1 = insert3;
                                                                                    c084712.L$2 = arrayList5;
                                                                                    c084712.L$3 = arrayList6;
                                                                                    c084712.L$4 = transformablePage23;
                                                                                    c084712.L$5 = arrayList5;
                                                                                    num14 = null;
                                                                                    c084712.L$6 = null;
                                                                                    c084712.L$7 = null;
                                                                                    c084712.L$8 = null;
                                                                                    c084712.L$9 = null;
                                                                                    c084712.label = 10;
                                                                                    Object objInvoke4 = generator9.invoke(objLast4, null, c084712);
                                                                                    if (objInvoke4 == coroutine_suspended) {
                                                                                        return coroutine_suspended;
                                                                                    }
                                                                                    obj4 = objInvoke4;
                                                                                    list2 = arrayList5;
                                                                                    transformablePage24 = transformablePage23;
                                                                                    arrayList26 = arrayList6;
                                                                                    int hintOriginalPageOffset4 = transformablePage24.getHintOriginalPageOffset();
                                                                                    List<Integer> hintOriginalIndices5 = transformablePage24.getHintOriginalIndices();
                                                                                    num15 = hintOriginalIndices5 != null ? num14 : (Integer) CollectionsKt___CollectionsKt.last((List) hintOriginalIndices5);
                                                                                    if (num15 == null) {
                                                                                        iIntValue4 = num15.intValue();
                                                                                    } else {
                                                                                        iIntValue4 = CollectionsKt__CollectionsKt.getLastIndex(transformablePage24.getData());
                                                                                    }
                                                                                    SeparatorsKt.addSeparatorPage(list2, obj4, transformablePage24, null, hintOriginalPageOffset4, iIntValue4);
                                                                                    arrayList25 = arrayList5;
                                                                                    arrayList6 = arrayList26;
                                                                                    separatorState3.setEndTerminalSeparatorDeferred(false);
                                                                                    separatorState3.setStartTerminalSeparatorDeferred(false);
                                                                                    if (insert3.getLoadType() == LoadType.APPEND) {
                                                                                    }
                                                                                    LoadType loadType4 = insert3.getLoadType();
                                                                                    insert3.getPages();
                                                                                    return new PageEvent.Insert(loadType4, arrayList25, insert3.getPlaceholdersBefore(), insert3.getPlaceholdersAfter(), insert3.getSourceLoadStates(), insert3.getMediatorLoadStates(), null);
                                                                                }
                                                                                arrayList25 = arrayList5;
                                                                                separatorState3.setEndTerminalSeparatorDeferred(false);
                                                                                separatorState3.setStartTerminalSeparatorDeferred(false);
                                                                                if (insert3.getLoadType() == LoadType.APPEND) {
                                                                                    separatorState3.getPageStash().addAll(arrayList6);
                                                                                } else {
                                                                                    separatorState3.getPageStash().addAll(0, arrayList6);
                                                                                }
                                                                                LoadType loadType42 = insert3.getLoadType();
                                                                                insert3.getPages();
                                                                                return new PageEvent.Insert(loadType42, arrayList25, insert3.getPlaceholdersBefore(), insert3.getPlaceholdersAfter(), insert3.getSourceLoadStates(), insert3.getMediatorLoadStates(), null);
                                                                            }
                                                                        } else {
                                                                            c084712 = c08471;
                                                                            arrayList6 = arrayList13;
                                                                            arrayList5 = arrayList16;
                                                                            separatorState3 = separatorState7;
                                                                            transformablePage2 = transformablePage13;
                                                                            insert3 = insert6;
                                                                            if (!zTerminatesEnd) {
                                                                            }
                                                                            arrayList25 = arrayList5;
                                                                            separatorState3.setEndTerminalSeparatorDeferred(false);
                                                                            separatorState3.setStartTerminalSeparatorDeferred(false);
                                                                            if (insert3.getLoadType() == LoadType.APPEND) {
                                                                            }
                                                                            LoadType loadType422 = insert3.getLoadType();
                                                                            insert3.getPages();
                                                                            return new PageEvent.Insert(loadType422, arrayList25, insert3.getPlaceholdersBefore(), insert3.getPlaceholdersAfter(), insert3.getSourceLoadStates(), insert3.getMediatorLoadStates(), null);
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                iIntValue = num11.intValue();
                                                            }
                                                        }
                                                        i7 = iIntValue;
                                                        SeparatorsKt.addSeparatorPage(arrayList18, obj5, transformablePage28, transformablePage15, i17, i7);
                                                        zTerminatesEnd = z6;
                                                        transformablePage19 = transformablePage28;
                                                        transformablePage18 = transformablePage15;
                                                        it4 = it3;
                                                        num10 = num9;
                                                        transformablePage17 = transformablePage16;
                                                        arrayList19 = arrayList17;
                                                        arrayList20 = arrayList18;
                                                        insert9 = insert8;
                                                        separatorState9 = separatorState8;
                                                        if (!transformablePage18.getData().isEmpty()) {
                                                        }
                                                        Function3<T, T, Continuation<? super R>, Object> generator62 = separatorState9.getGenerator();
                                                        c08471.L$0 = separatorState9;
                                                        c08471.L$1 = insert9;
                                                        c08471.L$2 = arrayList20;
                                                        c08471.L$3 = arrayList19;
                                                        c08471.L$4 = transformablePage17;
                                                        c08471.L$5 = num10;
                                                        c08471.L$6 = it4;
                                                        c08471.L$7 = transformablePage18;
                                                        c08471.L$8 = transformablePage19;
                                                        c08471.L$9 = arrayList20;
                                                        c08471.Z$0 = zTerminatesEnd;
                                                        c08471.I$0 = i4;
                                                        c08471.label = 7;
                                                        objInvoke = SeparatorsKt.insertInternalSeparators(transformablePage18, generator62, c08471);
                                                        if (objInvoke != coroutine_suspended) {
                                                        }
                                                    } else {
                                                        insert9 = insert6;
                                                        transformablePage17 = transformablePage13;
                                                        transformablePage18 = transformablePage27;
                                                        Iterator it6 = it2;
                                                        transformablePage19 = transformablePage14;
                                                        arrayList20 = arrayList16;
                                                        num10 = num2;
                                                        separatorState9 = separatorState7;
                                                        arrayList19 = arrayList13;
                                                        it4 = it6;
                                                        if (!transformablePage18.getData().isEmpty()) {
                                                        }
                                                        Function3<T, T, Continuation<? super R>, Object> generator622 = separatorState9.getGenerator();
                                                        c08471.L$0 = separatorState9;
                                                        c08471.L$1 = insert9;
                                                        c08471.L$2 = arrayList20;
                                                        c08471.L$3 = arrayList19;
                                                        c08471.L$4 = transformablePage17;
                                                        c08471.L$5 = num10;
                                                        c08471.L$6 = it4;
                                                        c08471.L$7 = transformablePage18;
                                                        c08471.L$8 = transformablePage19;
                                                        c08471.L$9 = arrayList20;
                                                        c08471.Z$0 = zTerminatesEnd;
                                                        c08471.I$0 = i4;
                                                        c08471.label = 7;
                                                        objInvoke = SeparatorsKt.insertInternalSeparators(transformablePage18, generator622, c08471);
                                                        if (objInvoke != coroutine_suspended) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        i4 = i;
                                        insert4 = insert2;
                                        separatorState4 = separatorState;
                                        ArrayList arrayList27 = arrayList2;
                                        arrayList7 = arrayList;
                                        num2 = numBoxInt2;
                                        arrayList8 = arrayList27;
                                        TransformablePage<T> transformablePage31 = transformablePage2;
                                        transformablePage7 = transformablePage;
                                        transformablePage8 = transformablePage31;
                                        if (insert4.getLoadType() != LoadType.APPEND) {
                                        }
                                        arrayList12 = arrayList7;
                                        insert6 = insert4;
                                        transformablePage10 = transformablePage7;
                                        arrayList13 = arrayList8;
                                        Intrinsics.checkNotNull(transformablePage10);
                                        arrayList13.add(separatorState4.transformablePageToStash(transformablePage10));
                                        Function3<T, T, Continuation<? super R>, Object> generator422 = separatorState4.getGenerator();
                                        c08471.L$0 = separatorState4;
                                        c08471.L$1 = insert6;
                                        c08471.L$2 = arrayList12;
                                        c08471.L$3 = arrayList13;
                                        c08471.L$4 = numBoxInt;
                                        c08471.L$5 = transformablePage8;
                                        c08471.L$6 = num2;
                                        c08471.L$7 = arrayList12;
                                        c08471.L$8 = null;
                                        c08471.L$9 = null;
                                        c08471.Z$0 = zTerminatesEnd;
                                        c08471.I$0 = i4;
                                        c08471.label = 5;
                                        objInvoke = SeparatorsKt.insertInternalSeparators(transformablePage10, generator422, c08471);
                                        if (objInvoke == coroutine_suspended) {
                                        }
                                    }
                                } else {
                                    c084712 = c08471;
                                    arrayList5 = arrayList;
                                    insert3 = insert2;
                                    separatorState3 = separatorState;
                                    arrayList6 = arrayList2;
                                    if (!zTerminatesEnd) {
                                    }
                                    arrayList25 = arrayList5;
                                    separatorState3.setEndTerminalSeparatorDeferred(false);
                                    separatorState3.setStartTerminalSeparatorDeferred(false);
                                    if (insert3.getLoadType() == LoadType.APPEND) {
                                    }
                                    LoadType loadType4222 = insert3.getLoadType();
                                    insert3.getPages();
                                    return new PageEvent.Insert(loadType4222, arrayList25, insert3.getPlaceholdersBefore(), insert3.getPlaceholdersAfter(), insert3.getSourceLoadStates(), insert3.getMediatorLoadStates(), null);
                                }
                            } else {
                                setHeaderAdded(true);
                                if (i != 0) {
                                    transformablePage3 = (TransformablePage) CollectionsKt___CollectionsKt.first((List) getPageStash());
                                } else {
                                    Intrinsics.checkNotNull(transformablePage);
                                    transformablePage3 = transformablePage;
                                }
                                Function3<T, T, Continuation<? super R>, Object> generator10 = getGenerator();
                                Object objFirst4 = CollectionsKt___CollectionsKt.first((List<? extends Object>) transformablePage3.getData());
                                c08471.L$0 = this;
                                c08471.L$1 = insert12;
                                c08471.L$2 = arrayList;
                                c08471.L$3 = arrayList2;
                                c08471.L$4 = transformablePage;
                                c08471.L$5 = numBoxInt;
                                c08471.L$6 = transformablePage2;
                                c08471.L$7 = numBoxInt2;
                                c08471.L$8 = transformablePage3;
                                c08471.L$9 = arrayList;
                                c08471.Z$0 = zTerminatesEnd;
                                c08471.I$0 = i;
                                c08471.label = 2;
                                Object objInvoke5 = generator10.invoke(null, objFirst4, c08471);
                                if (objInvoke5 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                separatorState = this;
                                insert2 = insert12;
                                i2 = i;
                                arrayList3 = arrayList;
                                transformablePage4 = transformablePage;
                                arrayList4 = arrayList2;
                                obj = objInvoke5;
                                transformablePage5 = transformablePage3;
                                z = zTerminatesEnd;
                                list = arrayList3;
                                num = numBoxInt;
                                transformablePage6 = transformablePage2;
                                int hintOriginalPageOffset5 = transformablePage5.getHintOriginalPageOffset();
                                List<Integer> hintOriginalIndices6 = transformablePage5.getHintOriginalIndices();
                                SeparatorsKt.addSeparatorPage(list, obj, null, transformablePage5, hintOriginalPageOffset5, (hintOriginalIndices6 == null || (num5 = (Integer) CollectionsKt___CollectionsKt.first((List) hintOriginalIndices6)) == null) ? 0 : num5.intValue());
                                i = i2;
                                zTerminatesEnd = z;
                                transformablePage2 = transformablePage6;
                                numBoxInt = num;
                                transformablePage = transformablePage4;
                                arrayList2 = arrayList4;
                                arrayList = arrayList3;
                                if (i != 0) {
                                }
                            }
                        }
                    }
                }
                i = 1;
                if ((!getHeaderAdded() && insert.getLoadType() == LoadType.PREPEND && i == 0) ? false : true) {
                }
                break;
            case 1:
                insert12 = (PageEvent.Insert) c08471.L$1;
                separatorState2 = (SeparatorState) c08471.L$0;
                ResultKt.throwOnFailure(objInvoke);
                i3 = 0;
                z3 = true;
                separatorState2.setEndTerminalSeparatorDeferred(i3);
                separatorState2.setStartTerminalSeparatorDeferred(i3);
                separatorState2.setHeaderAdded(z3);
                separatorState2.setFooterAdded(z3);
                if (objInvoke == null) {
                }
                break;
            case 2:
                i2 = c08471.I$0;
                boolean z9 = c08471.Z$0;
                List list3 = (List) c08471.L$9;
                TransformablePage<T> transformablePage32 = (TransformablePage) c08471.L$8;
                Integer num18 = (Integer) c08471.L$7;
                TransformablePage<T> transformablePage33 = (TransformablePage) c08471.L$6;
                Integer num19 = (Integer) c08471.L$5;
                TransformablePage<T> transformablePage34 = (TransformablePage) c08471.L$4;
                ArrayList arrayList28 = (ArrayList) c08471.L$3;
                ArrayList arrayList29 = (ArrayList) c08471.L$2;
                insert2 = (PageEvent.Insert) c08471.L$1;
                SeparatorState<R, T> separatorState14 = (SeparatorState) c08471.L$0;
                ResultKt.throwOnFailure(objInvoke);
                arrayList4 = arrayList28;
                arrayList3 = arrayList29;
                separatorState = separatorState14;
                transformablePage6 = transformablePage33;
                num = num19;
                transformablePage4 = transformablePage34;
                numBoxInt2 = num18;
                transformablePage5 = transformablePage32;
                obj = objInvoke;
                z = z9;
                list = list3;
                int hintOriginalPageOffset52 = transformablePage5.getHintOriginalPageOffset();
                List<Integer> hintOriginalIndices62 = transformablePage5.getHintOriginalIndices();
                if (hintOriginalIndices62 == null) {
                    SeparatorsKt.addSeparatorPage(list, obj, null, transformablePage5, hintOriginalPageOffset52, (hintOriginalIndices62 == null || (num5 = (Integer) CollectionsKt___CollectionsKt.first((List) hintOriginalIndices62)) == null) ? 0 : num5.intValue());
                    i = i2;
                    zTerminatesEnd = z;
                    transformablePage2 = transformablePage6;
                    numBoxInt = num;
                    transformablePage = transformablePage4;
                    arrayList2 = arrayList4;
                    arrayList = arrayList3;
                    if (i != 0) {
                    }
                }
                SeparatorsKt.addSeparatorPage(list, obj, null, transformablePage5, hintOriginalPageOffset52, (hintOriginalIndices62 == null || (num5 = (Integer) CollectionsKt___CollectionsKt.first((List) hintOriginalIndices62)) == null) ? 0 : num5.intValue());
                i = i2;
                zTerminatesEnd = z;
                transformablePage2 = transformablePage6;
                numBoxInt = num;
                transformablePage = transformablePage4;
                arrayList2 = arrayList4;
                arrayList = arrayList3;
                if (i != 0) {
                }
                break;
            case 3:
                int i18 = c08471.I$2;
                i5 = c08471.I$1;
                i = c08471.I$0;
                z4 = c08471.Z$0;
                arrayList10 = (ArrayList) c08471.L$8;
                num4 = (Integer) c08471.L$7;
                transformablePage2 = (TransformablePage) c08471.L$6;
                num3 = (Integer) c08471.L$5;
                transformablePage9 = (TransformablePage) c08471.L$4;
                arrayList9 = (ArrayList) c08471.L$3;
                arrayList11 = (ArrayList) c08471.L$2;
                insert5 = (PageEvent.Insert) c08471.L$1;
                separatorState5 = (SeparatorState) c08471.L$0;
                ResultKt.throwOnFailure(objInvoke);
                i6 = i18;
                arrayList10.add(objInvoke);
                if (i5 >= i6) {
                }
                break;
            case 4:
                i4 = c08471.I$0;
                boolean z10 = c08471.Z$0;
                TransformablePage transformablePage35 = (TransformablePage) c08471.L$8;
                Integer num20 = (Integer) c08471.L$7;
                TransformablePage<T> transformablePage36 = (TransformablePage) c08471.L$6;
                Integer num21 = (Integer) c08471.L$5;
                TransformablePage<T> transformablePage37 = (TransformablePage) c08471.L$4;
                ArrayList arrayList30 = (ArrayList) c08471.L$3;
                ArrayList arrayList31 = (ArrayList) c08471.L$2;
                PageEvent.Insert<T> insert13 = (PageEvent.Insert) c08471.L$1;
                SeparatorState<R, T> separatorState15 = (SeparatorState) c08471.L$0;
                ResultKt.throwOnFailure(objInvoke);
                z5 = z10;
                arrayList14 = arrayList31;
                insert7 = insert13;
                separatorState6 = separatorState15;
                num7 = num21;
                transformablePage10 = transformablePage37;
                arrayList15 = arrayList30;
                transformablePage12 = transformablePage36;
                obj2 = objInvoke;
                num6 = num20;
                transformablePage11 = transformablePage35;
                int hintOriginalPageOffset22 = transformablePage10.getHintOriginalPageOffset();
                List<Integer> hintOriginalIndices7 = transformablePage10.getHintOriginalIndices();
                if (hintOriginalIndices7 == null) {
                    SeparatorsKt.addSeparatorPage(arrayList14, obj2, transformablePage11, transformablePage10, hintOriginalPageOffset22, (hintOriginalIndices7 == null || (num8 = (Integer) CollectionsKt___CollectionsKt.first((List) hintOriginalIndices7)) == null) ? 0 : num8.intValue());
                    zTerminatesEnd = z5;
                    num2 = num6;
                    transformablePage8 = transformablePage12;
                    numBoxInt = num7;
                    arrayList13 = arrayList15;
                    arrayList12 = arrayList14;
                    insert6 = insert7;
                    separatorState4 = separatorState6;
                    Intrinsics.checkNotNull(transformablePage10);
                    arrayList13.add(separatorState4.transformablePageToStash(transformablePage10));
                    Function3<T, T, Continuation<? super R>, Object> generator4222 = separatorState4.getGenerator();
                    c08471.L$0 = separatorState4;
                    c08471.L$1 = insert6;
                    c08471.L$2 = arrayList12;
                    c08471.L$3 = arrayList13;
                    c08471.L$4 = numBoxInt;
                    c08471.L$5 = transformablePage8;
                    c08471.L$6 = num2;
                    c08471.L$7 = arrayList12;
                    c08471.L$8 = null;
                    c08471.L$9 = null;
                    c08471.Z$0 = zTerminatesEnd;
                    c08471.I$0 = i4;
                    c08471.label = 5;
                    objInvoke = SeparatorsKt.insertInternalSeparators(transformablePage10, generator4222, c08471);
                    if (objInvoke == coroutine_suspended) {
                    }
                }
                SeparatorsKt.addSeparatorPage(arrayList14, obj2, transformablePage11, transformablePage10, hintOriginalPageOffset22, (hintOriginalIndices7 == null || (num8 = (Integer) CollectionsKt___CollectionsKt.first((List) hintOriginalIndices7)) == null) ? 0 : num8.intValue());
                zTerminatesEnd = z5;
                num2 = num6;
                transformablePage8 = transformablePage12;
                numBoxInt = num7;
                arrayList13 = arrayList15;
                arrayList12 = arrayList14;
                insert6 = insert7;
                separatorState4 = separatorState6;
                Intrinsics.checkNotNull(transformablePage10);
                arrayList13.add(separatorState4.transformablePageToStash(transformablePage10));
                Function3<T, T, Continuation<? super R>, Object> generator42222 = separatorState4.getGenerator();
                c08471.L$0 = separatorState4;
                c08471.L$1 = insert6;
                c08471.L$2 = arrayList12;
                c08471.L$3 = arrayList13;
                c08471.L$4 = numBoxInt;
                c08471.L$5 = transformablePage8;
                c08471.L$6 = num2;
                c08471.L$7 = arrayList12;
                c08471.L$8 = null;
                c08471.L$9 = null;
                c08471.Z$0 = zTerminatesEnd;
                c08471.I$0 = i4;
                c08471.label = 5;
                objInvoke = SeparatorsKt.insertInternalSeparators(transformablePage10, generator42222, c08471);
                if (objInvoke == coroutine_suspended) {
                }
                break;
            case 5:
                i4 = c08471.I$0;
                zTerminatesEnd = c08471.Z$0;
                arrayList12 = (ArrayList) c08471.L$7;
                num2 = (Integer) c08471.L$6;
                transformablePage8 = (TransformablePage) c08471.L$5;
                numBoxInt = (Integer) c08471.L$4;
                arrayList13 = (ArrayList) c08471.L$3;
                arrayList16 = (ArrayList) c08471.L$2;
                insert6 = (PageEvent.Insert) c08471.L$1;
                separatorState7 = (SeparatorState) c08471.L$0;
                ResultKt.throwOnFailure(objInvoke);
                arrayList12.add(objInvoke);
                List<TransformablePage<T>> pages22 = insert6.getPages();
                int iIntValue62 = numBoxInt.intValue();
                Intrinsics.checkNotNull(num2);
                it = pages22.subList(iIntValue62, num2.intValue() + 1).iterator();
                if (it.hasNext()) {
                }
                break;
            case 6:
                i4 = c08471.I$0;
                boolean z11 = c08471.Z$0;
                transformablePage14 = (TransformablePage) c08471.L$8;
                TransformablePage<T> transformablePage38 = (TransformablePage) c08471.L$7;
                Iterator it7 = (Iterator) c08471.L$6;
                Integer num22 = (Integer) c08471.L$5;
                TransformablePage<T> transformablePage39 = (TransformablePage) c08471.L$4;
                ArrayList arrayList32 = (ArrayList) c08471.L$3;
                ArrayList arrayList33 = (ArrayList) c08471.L$2;
                PageEvent.Insert<T> insert14 = (PageEvent.Insert) c08471.L$1;
                SeparatorState<R, T> separatorState16 = (SeparatorState) c08471.L$0;
                ResultKt.throwOnFailure(objInvoke);
                z6 = z11;
                arrayList17 = arrayList32;
                arrayList18 = arrayList33;
                insert8 = insert14;
                separatorState8 = separatorState16;
                transformablePage15 = transformablePage38;
                it3 = it7;
                num9 = num22;
                transformablePage16 = transformablePage39;
                TransformablePage transformablePage282 = transformablePage14;
                Object obj52 = objInvoke;
                loadType = insert8.getLoadType();
                loadType2 = LoadType.PREPEND;
                if (loadType != loadType2) {
                }
                int i172 = hintOriginalPageOffset;
                if (insert8.getLoadType() == loadType2) {
                }
                i7 = iIntValue;
                SeparatorsKt.addSeparatorPage(arrayList18, obj52, transformablePage282, transformablePage15, i172, i7);
                zTerminatesEnd = z6;
                transformablePage19 = transformablePage282;
                transformablePage18 = transformablePage15;
                it4 = it3;
                num10 = num9;
                transformablePage17 = transformablePage16;
                arrayList19 = arrayList17;
                arrayList20 = arrayList18;
                insert9 = insert8;
                separatorState9 = separatorState8;
                if (!transformablePage18.getData().isEmpty()) {
                }
                Function3<T, T, Continuation<? super R>, Object> generator6222 = separatorState9.getGenerator();
                c08471.L$0 = separatorState9;
                c08471.L$1 = insert9;
                c08471.L$2 = arrayList20;
                c08471.L$3 = arrayList19;
                c08471.L$4 = transformablePage17;
                c08471.L$5 = num10;
                c08471.L$6 = it4;
                c08471.L$7 = transformablePage18;
                c08471.L$8 = transformablePage19;
                c08471.L$9 = arrayList20;
                c08471.Z$0 = zTerminatesEnd;
                c08471.I$0 = i4;
                c08471.label = 7;
                objInvoke = SeparatorsKt.insertInternalSeparators(transformablePage18, generator6222, c08471);
                if (objInvoke != coroutine_suspended) {
                }
                break;
            case 7:
                i4 = c08471.I$0;
                zTerminatesEnd = c08471.Z$0;
                arrayList20 = (ArrayList) c08471.L$9;
                transformablePage19 = (TransformablePage) c08471.L$8;
                transformablePage18 = (TransformablePage) c08471.L$7;
                it4 = (Iterator) c08471.L$6;
                Integer num23 = (Integer) c08471.L$5;
                transformablePage17 = (TransformablePage) c08471.L$4;
                arrayList19 = (ArrayList) c08471.L$3;
                ArrayList arrayList34 = (ArrayList) c08471.L$2;
                insert9 = (PageEvent.Insert) c08471.L$1;
                SeparatorState<R, T> separatorState17 = (SeparatorState) c08471.L$0;
                ResultKt.throwOnFailure(objInvoke);
                separatorState10 = separatorState17;
                num2 = num23;
                arrayList16 = arrayList34;
                arrayList20.add(objInvoke);
                if (!(transformablePage18.getData().isEmpty() ^ true)) {
                }
                it2 = it4;
                transformablePage13 = transformablePage17;
                arrayList13 = arrayList19;
                insert6 = insert9;
                separatorState7 = separatorState10;
                if (it2.hasNext()) {
                }
                break;
            case 8:
                i4 = c08471.I$0;
                boolean z12 = c08471.Z$0;
                TransformablePage transformablePage40 = (TransformablePage) c08471.L$6;
                Integer num24 = (Integer) c08471.L$5;
                TransformablePage<T> transformablePage41 = (TransformablePage) c08471.L$4;
                ArrayList arrayList35 = (ArrayList) c08471.L$3;
                ArrayList arrayList36 = (ArrayList) c08471.L$2;
                PageEvent.Insert<T> insert15 = (PageEvent.Insert) c08471.L$1;
                SeparatorState<R, T> separatorState18 = (SeparatorState) c08471.L$0;
                ResultKt.throwOnFailure(objInvoke);
                z7 = z12;
                insert10 = insert15;
                separatorState11 = separatorState18;
                arrayList21 = arrayList35;
                arrayList22 = arrayList36;
                transformablePage21 = transformablePage41;
                obj3 = objInvoke;
                num12 = num24;
                transformablePage20 = transformablePage40;
                int hintOriginalPageOffset32 = transformablePage21.getHintOriginalPageOffset();
                List<Integer> hintOriginalIndices42 = transformablePage21.getHintOriginalIndices();
                if (hintOriginalIndices42 != null) {
                }
                if (num13 == null) {
                }
                SeparatorsKt.addSeparatorPage(arrayList22, obj3, transformablePage21, transformablePage20, hintOriginalPageOffset32, iIntValue3);
                zTerminatesEnd = z7;
                i = i4;
                num2 = num12;
                transformablePage13 = transformablePage21;
                arrayList13 = arrayList21;
                arrayList16 = arrayList22;
                insert6 = insert10;
                separatorState7 = separatorState11;
                iIntValue2 = num2.intValue() + 1;
                lastIndex = CollectionsKt__CollectionsKt.getLastIndex(insert6.getPages());
                if (iIntValue2 <= lastIndex) {
                }
                break;
            case 9:
                i10 = c08471.I$3;
                i9 = c08471.I$2;
                i11 = c08471.I$1;
                i8 = c08471.I$0;
                z8 = c08471.Z$0;
                arrayList23 = (ArrayList) c08471.L$5;
                transformablePage22 = (TransformablePage) c08471.L$4;
                arrayList6 = (ArrayList) c08471.L$3;
                arrayList24 = (ArrayList) c08471.L$2;
                insert11 = (PageEvent.Insert) c08471.L$1;
                separatorState12 = (SeparatorState) c08471.L$0;
                ResultKt.throwOnFailure(objInvoke);
                arrayList23.add(objInvoke);
                if (i10 == i9) {
                }
                break;
            case 10:
                List list4 = (List) c08471.L$5;
                TransformablePage<T> transformablePage42 = (TransformablePage) c08471.L$4;
                arrayList26 = (ArrayList) c08471.L$3;
                ArrayList arrayList37 = (ArrayList) c08471.L$2;
                insert3 = (PageEvent.Insert) c08471.L$1;
                separatorState3 = (SeparatorState) c08471.L$0;
                ResultKt.throwOnFailure(objInvoke);
                list2 = list4;
                obj4 = objInvoke;
                transformablePage24 = transformablePage42;
                arrayList5 = arrayList37;
                num14 = null;
                int hintOriginalPageOffset42 = transformablePage24.getHintOriginalPageOffset();
                List<Integer> hintOriginalIndices52 = transformablePage24.getHintOriginalIndices();
                if (hintOriginalIndices52 != null) {
                }
                if (num15 == null) {
                }
                SeparatorsKt.addSeparatorPage(list2, obj4, transformablePage24, null, hintOriginalPageOffset42, iIntValue4);
                arrayList25 = arrayList5;
                arrayList6 = arrayList26;
                separatorState3.setEndTerminalSeparatorDeferred(false);
                separatorState3.setStartTerminalSeparatorDeferred(false);
                if (insert3.getLoadType() == LoadType.APPEND) {
                }
                LoadType loadType42222 = insert3.getLoadType();
                insert3.getPages();
                return new PageEvent.Insert(loadType42222, arrayList25, insert3.getPlaceholdersBefore(), insert3.getPlaceholdersAfter(), insert3.getSourceLoadStates(), insert3.getMediatorLoadStates(), null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final PageEvent.Drop<R> onDrop(@NotNull PageEvent.Drop<T> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.sourceStates.set(event.getLoadType(), LoadState.NotLoading.INSTANCE.getIncomplete$paging_common());
        LoadType loadType = event.getLoadType();
        LoadType loadType2 = LoadType.PREPEND;
        if (loadType == loadType2) {
            this.placeholdersBefore = event.getPlaceholdersRemaining();
            this.headerAdded = false;
        } else if (event.getLoadType() == LoadType.APPEND) {
            this.placeholdersAfter = event.getPlaceholdersRemaining();
            this.footerAdded = false;
        }
        if (this.pageStash.isEmpty()) {
            if (event.getLoadType() == loadType2) {
                this.startTerminalSeparatorDeferred = false;
            } else {
                this.endTerminalSeparatorDeferred = false;
            }
        }
        final IntRange intRange = new IntRange(event.getMinPageOffset(), event.getMaxPageOffset());
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.pageStash, (Function1) new Function1<TransformablePage<T>, Boolean>() { // from class: androidx.paging.SeparatorState.onDrop.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull TransformablePage<T> stash) {
                Intrinsics.checkNotNullParameter(stash, "stash");
                int[] originalPageOffsets = stash.getOriginalPageOffsets();
                IntRange intRange2 = intRange;
                int length = originalPageOffsets.length;
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (intRange2.contains(originalPageOffsets[i])) {
                        z = true;
                        break;
                    }
                    i++;
                }
                return Boolean.valueOf(z);
            }
        });
        return event;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Object onLoadStateUpdate(@NotNull PageEvent.LoadStateUpdate<T> loadStateUpdate, @NotNull Continuation<? super PageEvent<R>> continuation) {
        LoadStates mediatorStates = getMediatorStates();
        if (Intrinsics.areEqual(getSourceStates().snapshot(), loadStateUpdate.getSource()) && Intrinsics.areEqual(mediatorStates, loadStateUpdate.getMediator())) {
            return loadStateUpdate;
        }
        getSourceStates().set(loadStateUpdate.getSource());
        setMediatorStates(loadStateUpdate.getMediator());
        if (loadStateUpdate.getMediator() != null && loadStateUpdate.getMediator().getPrepend().getEndOfPaginationReached()) {
            if (!Intrinsics.areEqual(mediatorStates == null ? null : mediatorStates.getPrepend(), loadStateUpdate.getMediator().getPrepend())) {
                return onInsert(PageEvent.Insert.INSTANCE.Prepend(CollectionsKt__CollectionsKt.emptyList(), getPlaceholdersBefore(), loadStateUpdate.getSource(), loadStateUpdate.getMediator()), continuation);
            }
        }
        if (loadStateUpdate.getMediator() == null || !loadStateUpdate.getMediator().getAppend().getEndOfPaginationReached()) {
            return loadStateUpdate;
        }
        return !Intrinsics.areEqual(mediatorStates != null ? mediatorStates.getAppend() : null, loadStateUpdate.getMediator().getAppend()) ? onInsert(PageEvent.Insert.INSTANCE.Append(CollectionsKt__CollectionsKt.emptyList(), getPlaceholdersAfter(), loadStateUpdate.getSource(), loadStateUpdate.getMediator()), continuation) : loadStateUpdate;
    }

    private final <T> TransformablePage<T> transformablePageToStash(TransformablePage<T> originalPage) {
        Integer num;
        int[] originalPageOffsets = originalPage.getOriginalPageOffsets();
        List listListOf = CollectionsKt__CollectionsKt.listOf(CollectionsKt___CollectionsKt.first((List) originalPage.getData()), CollectionsKt___CollectionsKt.last((List) originalPage.getData()));
        int hintOriginalPageOffset = originalPage.getHintOriginalPageOffset();
        Integer[] numArr = new Integer[2];
        List<Integer> hintOriginalIndices = originalPage.getHintOriginalIndices();
        numArr[0] = Integer.valueOf((hintOriginalIndices == null || (num = (Integer) CollectionsKt___CollectionsKt.first((List) hintOriginalIndices)) == null) ? 0 : num.intValue());
        List<Integer> hintOriginalIndices2 = originalPage.getHintOriginalIndices();
        Integer num2 = hintOriginalIndices2 == null ? null : (Integer) CollectionsKt___CollectionsKt.last((List) hintOriginalIndices2);
        numArr[1] = Integer.valueOf(num2 == null ? CollectionsKt__CollectionsKt.getLastIndex(originalPage.getData()) : num2.intValue());
        return new TransformablePage<>(originalPageOffsets, listListOf, hintOriginalPageOffset, CollectionsKt__CollectionsKt.listOf((Object[]) numArr));
    }
}
