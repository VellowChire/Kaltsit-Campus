package androidx.paging;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CachedPageEventFlow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f0\u000bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ%\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0012R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m86443d2 = {"Landroidx/paging/FlattenedPageController;", "T", "", "()V", "list", "Landroidx/paging/FlattenedPageEventStorage;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "maxEventIndex", "", "getStateAsEvents", "", "Lkotlin/collections/IndexedValue;", "Landroidx/paging/PageEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "record", "", "event", "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
final class FlattenedPageController<T> {

    @NotNull
    private final FlattenedPageEventStorage<T> list = new FlattenedPageEventStorage<>();

    @NotNull
    private final Mutex lock = MutexKt.Mutex$default(false, 1, null);
    private int maxEventIndex = -1;

    /* JADX INFO: renamed from: androidx.paging.FlattenedPageController$getStateAsEvents$1 */
    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.FlattenedPageController", m86453f = "CachedPageEventFlow.kt", m86454i = {0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC}, m86456m = "getStateAsEvents", m86457n = {"this", "$this$withLock_u24default$iv"}, m86458s = {"L$0", "L$1"})
    public static final class C07531 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ FlattenedPageController<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07531(FlattenedPageController<T> flattenedPageController, Continuation<? super C07531> continuation) {
            super(continuation);
            this.this$0 = flattenedPageController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.getStateAsEvents(this);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.FlattenedPageController$record$1 */
    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.FlattenedPageController", m86453f = "CachedPageEventFlow.kt", m86454i = {0, 0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC}, m86456m = "record", m86457n = {"this", "event", "$this$withLock_u24default$iv"}, m86458s = {"L$0", "L$1", "L$2"})
    public static final class C07541 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ FlattenedPageController<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07541(FlattenedPageController<T> flattenedPageController, Continuation<? super C07541> continuation) {
            super(continuation);
            this.this$0 = flattenedPageController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.record(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object record(@NotNull IndexedValue<? extends PageEvent<T>> indexedValue, @NotNull Continuation<? super Unit> continuation) {
        C07541 c07541;
        Mutex mutex;
        FlattenedPageController<T> flattenedPageController;
        if (continuation instanceof C07541) {
            c07541 = (C07541) continuation;
            int i = c07541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c07541.label = i - Integer.MIN_VALUE;
            } else {
                c07541 = new C07541(this, continuation);
            }
        }
        Object obj = c07541.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07541.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.lock;
            c07541.L$0 = this;
            c07541.L$1 = indexedValue;
            c07541.L$2 = mutex;
            c07541.label = 1;
            if (mutex.lock(null, c07541) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flattenedPageController = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) c07541.L$2;
            IndexedValue<? extends PageEvent<T>> indexedValue2 = (IndexedValue) c07541.L$1;
            flattenedPageController = (FlattenedPageController) c07541.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            indexedValue = indexedValue2;
        }
        try {
            flattenedPageController.maxEventIndex = indexedValue.getIndex();
            flattenedPageController.list.add(indexedValue.getValue());
            Unit unit = Unit.INSTANCE;
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getStateAsEvents(@NotNull Continuation<? super List<? extends IndexedValue<? extends PageEvent<T>>>> continuation) {
        C07531 c07531;
        FlattenedPageController<T> flattenedPageController;
        Mutex mutex;
        if (continuation instanceof C07531) {
            c07531 = (C07531) continuation;
            int i = c07531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c07531.label = i - Integer.MIN_VALUE;
            } else {
                c07531 = new C07531(this, continuation);
            }
        }
        Object obj = c07531.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07531.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.lock;
            c07531.L$0 = this;
            c07531.L$1 = mutex2;
            c07531.label = 1;
            if (mutex2.lock(null, c07531) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flattenedPageController = this;
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) c07531.L$1;
            flattenedPageController = (FlattenedPageController) c07531.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            List<PageEvent<T>> asEvents = flattenedPageController.list.getAsEvents();
            int size = (flattenedPageController.maxEventIndex - asEvents.size()) + 1;
            List<PageEvent<T>> list = asEvents;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            int i3 = 0;
            for (T t : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(new IndexedValue(i3 + size, (PageEvent) t));
                i3 = i4;
            }
            mutex.unlock(null);
            return arrayList;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }
}
