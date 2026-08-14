package androidx.paging;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Separators.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\u0010\n\u001ak\u0010\u000b\u001a\u00020\f\"\b\b\u0000\u0010\r*\u00020\u0003\"\b\b\u0001\u0010\u0002*\u0002H\r*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\r0\u00010\u000e2\b\u0010\u0004\u001a\u0004\u0018\u0001H\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u00012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\u0010\u0011\u001aI\u0010\u000b\u001a\u00020\f\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\u000e2\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\u0010\u0012\u001ax\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\r0\u00150\u0014\"\b\b\u0000\u0010\u0002*\u0002H\r\"\b\b\u0001\u0010\r*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00172.\u0010\u0018\u001a*\b\u0001\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\r0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0019H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u001b\u001ae\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\r0\u0001\"\b\b\u0000\u0010\r*\u00020\u0003\"\b\b\u0001\u0010\u0002*\u0002H\r*\b\u0012\u0004\u0012\u0002H\u00020\u00012.\u0010\u0018\u001a*\b\u0001\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\r0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0019H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m86443d2 = {"separatorPage", "Landroidx/paging/TransformablePage;", "T", "", "separator", "originalPageOffsets", "", "hintOriginalPageOffset", "", "hintOriginalIndex", "(Ljava/lang/Object;[III)Landroidx/paging/TransformablePage;", "addSeparatorPage", "", "R", "", "adjacentPageBefore", "adjacentPageAfter", "(Ljava/util/List;Ljava/lang/Object;Landroidx/paging/TransformablePage;Landroidx/paging/TransformablePage;II)V", "(Ljava/util/List;Ljava/lang/Object;[III)V", "insertEventSeparators", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/paging/PageEvent;", "terminalSeparatorType", "Landroidx/paging/TerminalSeparatorType;", "generator", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "(Lkotlinx/coroutines/flow/Flow;Landroidx/paging/TerminalSeparatorType;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "insertInternalSeparators", "(Landroidx/paging/TransformablePage;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paging-common"}, m86444k = 2, m86445mv = {1, 5, 1}, m86447xi = 48)
public final class SeparatorsKt {

    /* JADX INFO: renamed from: androidx.paging.SeparatorsKt$insertInternalSeparators$1 */
    /* JADX INFO: compiled from: Separators.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
    @DebugMetadata(m86452c = "androidx.paging.SeparatorsKt", m86453f = "Separators.kt", m86454i = {0, 0, 0, 0, 0, 0}, m86455l = {81}, m86456m = "insertInternalSeparators", m86457n = {"$this$insertInternalSeparators", "generator", "outputList", "outputIndices", "item", "i"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$2"})
    public static final class C08491<R, T extends R> extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C08491(Continuation<? super C08491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SeparatorsKt.insertInternalSeparators(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00d8 -> B:31:0x00e1). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R, T extends R> Object insertInternalSeparators(@NotNull TransformablePage<T> transformablePage, @NotNull Function3<? super T, ? super T, ? super Continuation<? super R>, ? extends Object> function3, @NotNull Continuation<? super TransformablePage<R>> continuation) {
        C08491 c08491;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        C08491 c084912;
        int i;
        Function3<? super T, ? super T, ? super Continuation<? super R>, ? extends Object> function32;
        TransformablePage<T> transformablePage2;
        int i2;
        Integer num;
        Object objInvoke;
        if (continuation instanceof C08491) {
            c08491 = (C08491) continuation;
            int i3 = c08491.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c08491.label = i3 - Integer.MIN_VALUE;
            } else {
                c08491 = new C08491(continuation);
            }
        }
        Object obj = c08491.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c08491.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (transformablePage.getData().isEmpty()) {
                return transformablePage;
            }
            int size = transformablePage.getData().size() + 4;
            arrayList = new ArrayList(size);
            arrayList2 = new ArrayList(size);
            arrayList.add(CollectionsKt___CollectionsKt.first((List) transformablePage.getData()));
            List<Integer> hintOriginalIndices = transformablePage.getHintOriginalIndices();
            int iIntValue = 0;
            if (hintOriginalIndices != null && (num = (Integer) CollectionsKt___CollectionsKt.first((List) hintOriginalIndices)) != null) {
                iIntValue = num.intValue();
            }
            arrayList2.add(Boxing.boxInt(iIntValue));
            int size2 = transformablePage.getData().size();
            if (1 < size2) {
                arrayList3 = arrayList;
                arrayList4 = arrayList2;
                c084912 = c08491;
                i = size2;
                function32 = function3;
                transformablePage2 = transformablePage;
                i2 = 1;
                int i5 = i2 + 1;
                T t = transformablePage2.getData().get(i2);
                T t2 = transformablePage2.getData().get(i2 - 1);
                c084912.L$0 = transformablePage2;
                c084912.L$1 = function32;
                c084912.L$2 = arrayList3;
                c084912.L$3 = arrayList4;
                c084912.L$4 = t;
                c084912.I$0 = i5;
                c084912.I$1 = i;
                c084912.I$2 = i2;
                c084912.label = 1;
                objInvoke = function32.invoke(t2, t, c084912);
                if (objInvoke != coroutine_suspended) {
                }
            }
            if (arrayList.size() != transformablePage.getData().size()) {
            }
        } else if (i4 == 1) {
            i2 = c08491.I$2;
            int i6 = c08491.I$1;
            int i7 = c08491.I$0;
            Object obj2 = c08491.L$4;
            ArrayList arrayList5 = (ArrayList) c08491.L$3;
            ArrayList arrayList6 = (ArrayList) c08491.L$2;
            Function3<? super T, ? super T, ? super Continuation<? super R>, ? extends Object> function33 = (Function3) c08491.L$1;
            TransformablePage<T> transformablePage3 = (TransformablePage) c08491.L$0;
            ResultKt.throwOnFailure(obj);
            C08491 c084913 = c08491;
            i = i6;
            transformablePage2 = transformablePage3;
            ArrayList arrayList7 = arrayList6;
            ArrayList arrayList8 = arrayList5;
            Object obj3 = obj2;
            C08491 c084914 = c084913;
            if (obj != null) {
                arrayList7.add(obj);
                arrayList8.add(Boxing.boxInt(i2));
            }
            arrayList7.add(obj3);
            arrayList8.add(Boxing.boxInt(i2));
            if (i7 < i) {
                transformablePage = transformablePage2;
                arrayList2 = arrayList8;
                arrayList = arrayList7;
                return arrayList.size() != transformablePage.getData().size() ? transformablePage : new TransformablePage(transformablePage.getOriginalPageOffsets(), arrayList, transformablePage.getHintOriginalPageOffset(), arrayList2);
            }
            i2 = i7;
            c084912 = c084914;
            arrayList4 = arrayList8;
            function32 = function33;
            arrayList3 = arrayList7;
            int i52 = i2 + 1;
            T t3 = transformablePage2.getData().get(i2);
            T t22 = transformablePage2.getData().get(i2 - 1);
            c084912.L$0 = transformablePage2;
            c084912.L$1 = function32;
            c084912.L$2 = arrayList3;
            c084912.L$3 = arrayList4;
            c084912.L$4 = t3;
            c084912.I$0 = i52;
            c084912.I$1 = i;
            c084912.I$2 = i2;
            c084912.label = 1;
            objInvoke = function32.invoke(t22, t3, c084912);
            if (objInvoke != coroutine_suspended) {
                return coroutine_suspended;
            }
            function33 = function32;
            obj = objInvoke;
            arrayList7 = arrayList3;
            arrayList8 = arrayList4;
            obj3 = t3;
            c084914 = c084912;
            i7 = i52;
            if (obj != null) {
            }
            arrayList7.add(obj3);
            arrayList8.add(Boxing.boxInt(i2));
            if (i7 < i) {
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @NotNull
    public static final <T> TransformablePage<T> separatorPage(@NotNull T separator, @NotNull int[] originalPageOffsets, int i, int i2) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(originalPageOffsets, "originalPageOffsets");
        return new TransformablePage<>(originalPageOffsets, CollectionsKt__CollectionsJVMKt.listOf(separator), i, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i2)));
    }

    public static final <T> void addSeparatorPage(@NotNull List<TransformablePage<T>> list, @Nullable T t, @NotNull int[] originalPageOffsets, int i, int i2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(originalPageOffsets, "originalPageOffsets");
        if (t == null) {
            return;
        }
        list.add(separatorPage(t, originalPageOffsets, i, i2));
    }

    public static final <R, T extends R> void addSeparatorPage(@NotNull List<TransformablePage<R>> list, @Nullable R r, @Nullable TransformablePage<T> transformablePage, @Nullable TransformablePage<T> transformablePage2, int i, int i2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int[] originalPageOffsets = transformablePage == null ? null : transformablePage.getOriginalPageOffsets();
        int[] originalPageOffsets2 = transformablePage2 != null ? transformablePage2.getOriginalPageOffsets() : null;
        if (originalPageOffsets != null && originalPageOffsets2 != null) {
            originalPageOffsets = CollectionsKt___CollectionsKt.toIntArray(CollectionsKt___CollectionsKt.sorted(ArraysKt___ArraysKt.distinct(ArraysKt___ArraysJvmKt.plus(originalPageOffsets, originalPageOffsets2))));
        } else if (originalPageOffsets == null && originalPageOffsets2 != null) {
            originalPageOffsets = originalPageOffsets2;
        } else if (originalPageOffsets == null || originalPageOffsets2 != null) {
            throw new IllegalArgumentException("Separator page expected adjacentPageBefore or adjacentPageAfter, but both were null.");
        }
        addSeparatorPage(list, r, originalPageOffsets, i, i2);
    }

    @NotNull
    public static final <T extends R, R> Flow<PageEvent<R>> insertEventSeparators(@NotNull final Flow<? extends PageEvent<T>> flow, @NotNull TerminalSeparatorType terminalSeparatorType, @NotNull Function3<? super T, ? super T, ? super Continuation<? super R>, ? extends Object> generator) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(terminalSeparatorType, "terminalSeparatorType");
        Intrinsics.checkNotNullParameter(generator, "generator");
        final SeparatorState separatorState = new SeparatorState(terminalSeparatorType, new SeparatorsKt$insertEventSeparators$separatorState$1(generator, null));
        return new Flow<PageEvent<R>>() { // from class: androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1

            /* JADX INFO: Add missing generic type declarations: [T] */
            /* JADX INFO: renamed from: androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2 */
            /* JADX INFO: compiled from: Collect.kt */
            @Metadata(m86442d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m86443d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$lambda-1$$inlined$collect$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
            public static final class C08482<T> implements FlowCollector<PageEvent<T>> {
                final /* synthetic */ SeparatorState $separatorState$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(m86444k = 3, m86445mv = {1, 5, 1}, m86447xi = 48)
                @DebugMetadata(m86452c = "androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2", m86453f = "Separators.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME}, m86456m = "emit", m86457n = {}, m86458s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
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
                        return C08482.this.emit(null, this);
                    }
                }

                public C08482(FlowCollector flowCollector, SeparatorState separatorState) {
                    this.$this_unsafeFlow$inlined = flowCollector;
                    this.$separatorState$inlined = separatorState;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    FlowCollector flowCollector;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector2 = this.$this_unsafeFlow$inlined;
                        SeparatorState separatorState = this.$separatorState$inlined;
                        anonymousClass1.L$0 = flowCollector2;
                        anonymousClass1.label = 1;
                        Object objOnEvent = separatorState.onEvent((PageEvent) obj, anonymousClass1);
                        if (objOnEvent == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = objOnEvent;
                        flowCollector = flowCollector2;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                            return Unit.INSTANCE;
                        }
                        FlowCollector flowCollector3 = (FlowCollector) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        flowCollector = flowCollector3;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 2;
                    if (flowCollector.emit(obj2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = flow.collect(new C08482(flowCollector, separatorState), continuation);
                return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }
}
