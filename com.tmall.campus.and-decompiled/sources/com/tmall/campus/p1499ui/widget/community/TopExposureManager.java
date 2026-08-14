package com.tmall.campus.p1499ui.widget.community;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TopExposureManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/TopExposureManager;", "", "", "postId", "", "addExposurePost", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getExposureCount", "(Ljava/lang/String;)I", "addUnFoldPost", "(Ljava/lang/String;)V", "", "needExposureFold", "resolveFoldPost", "()V", "resolveUnfoldPost", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/collections/ArrayDeque;", "foldPostArrayDeque", "Lkotlin/collections/ArrayDeque;", "unFoldPostArrayDeque", "<init>", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TopExposureManager {

    @NotNull
    public static final TopExposureManager INSTANCE = new TopExposureManager();

    @NotNull
    public static final ArrayDeque<String> foldPostArrayDeque = new ArrayDeque<>();

    @NotNull
    public static final ArrayDeque<String> unFoldPostArrayDeque = new ArrayDeque<>();

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.community.TopExposureManager$addExposurePost$1 */
    /* JADX INFO: compiled from: TopExposureManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.community.TopExposureManager", m86453f = "TopExposureManager.kt", m86454i = {0, 0, 0}, m86455l = {23}, m86456m = "addExposurePost", m86457n = {"this", "postId", "storeKey"}, m86458s = {"L$0", "L$1", "L$2"})
    public static final class C229121 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C229121(Continuation<? super C229121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TopExposureManager.this.addExposurePost(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.community.TopExposureManager$needExposureFold$1 */
    /* JADX INFO: compiled from: TopExposureManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.community.TopExposureManager", m86453f = "TopExposureManager.kt", m86454i = {0}, m86455l = {92}, m86456m = "needExposureFold", m86457n = {"postId"}, m86458s = {"L$0"})
    public static final class C229141 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C229141(Continuation<? super C229141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TopExposureManager.this.needExposureFold(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addExposurePost(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        C229121 c229121;
        String str2;
        Object objNeedExposureFold;
        TopExposureManager topExposureManager;
        if (continuation instanceof C229121) {
            c229121 = (C229121) continuation;
            int i = c229121.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229121.label = i - Integer.MIN_VALUE;
            } else {
                c229121 = new C229121(continuation);
            }
        }
        Object obj = c229121.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229121.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            resolveFoldPost();
            str2 = "exposure_post_id_" + str;
            c229121.L$0 = this;
            c229121.L$1 = str;
            c229121.L$2 = str2;
            c229121.label = 1;
            objNeedExposureFold = needExposureFold(str, c229121);
            if (objNeedExposureFold == coroutine_suspended) {
                return coroutine_suspended;
            }
            topExposureManager = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = (String) c229121.L$2;
            String str4 = (String) c229121.L$1;
            TopExposureManager topExposureManager2 = (TopExposureManager) c229121.L$0;
            ResultKt.throwOnFailure(obj);
            str2 = str3;
            str = str4;
            topExposureManager = topExposureManager2;
            objNeedExposureFold = obj;
        }
        if (!((Boolean) objNeedExposureFold).booleanValue()) {
            ArrayDeque<String> arrayDeque = foldPostArrayDeque;
            if (arrayDeque.contains(str)) {
                arrayDeque.remove(str);
                KVPreferences.INSTANCE.remove("exposure_post_id_" + str);
            }
            return Unit.INSTANCE;
        }
        ArrayDeque<String> arrayDeque2 = foldPostArrayDeque;
        if (arrayDeque2.contains(str)) {
            KVPreferences.INSTANCE.put(str2, Boxing.boxInt(topExposureManager.getExposureCount(str) + 1));
            return Unit.INSTANCE;
        }
        if (arrayDeque2.size() == 100) {
            String strRemoveFirst = arrayDeque2.removeFirst();
            KVPreferences.INSTANCE.remove("exposure_post_id_" + strRemoveFirst);
        }
        arrayDeque2.addLast(str);
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        kVPreferences.put(str2, Boxing.boxInt(1));
        kVPreferences.put("exposure_posts", JSON.toJSONString(arrayDeque2));
        return Unit.INSTANCE;
    }

    public final void resolveFoldPost() {
        try {
            List array = JSON.parseArray((String) KVPreferences.INSTANCE.get("exposure_posts", ""), String.class);
            ArrayDeque<String> arrayDeque = foldPostArrayDeque;
            arrayDeque.clear();
            Intrinsics.checkNotNull(array);
            arrayDeque.addAll(array);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.community.TopExposureManager$resolveUnfoldPost$2 */
    /* JADX INFO: compiled from: TopExposureManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.community.TopExposureManager$resolveUnfoldPost$2", m86453f = "TopExposureManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229152 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        int label;

        public C229152(Continuation<? super C229152> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229152(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo86887invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<Object> continuation) {
            return ((C229152) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                List array = JSON.parseArray((String) KVPreferences.INSTANCE.get("needn't_exposure_fold_posts", ""), String.class);
                TopExposureManager.unFoldPostArrayDeque.clear();
                ArrayDeque arrayDeque = TopExposureManager.unFoldPostArrayDeque;
                Intrinsics.checkNotNull(array);
                return Boxing.boxBoolean(arrayDeque.addAll(array));
            } catch (Exception unused) {
                return Unit.INSTANCE;
            }
        }
    }

    public final Object resolveUnfoldPost(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C229152(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final int getExposureCount(@NotNull String postId) {
        Intrinsics.checkNotNullParameter(postId, "postId");
        return ((Number) KVPreferences.INSTANCE.get("exposure_post_id_" + postId, 0)).intValue();
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.community.TopExposureManager$addUnFoldPost$1 */
    /* JADX INFO: compiled from: TopExposureManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.community.TopExposureManager$addUnFoldPost$1", m86453f = "TopExposureManager.kt", m86454i = {}, m86455l = {77}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $postId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C229131(String str, Continuation<? super C229131> continuation) {
            super(2, continuation);
            this.$postId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229131(this.$postId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TopExposureManager topExposureManager = TopExposureManager.INSTANCE;
                this.label = 1;
                if (topExposureManager.resolveUnfoldPost(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (TopExposureManager.unFoldPostArrayDeque.contains(this.$postId)) {
                return Unit.INSTANCE;
            }
            if (TopExposureManager.unFoldPostArrayDeque.size() == 100) {
                TopExposureManager.unFoldPostArrayDeque.removeFirst();
            }
            TopExposureManager.unFoldPostArrayDeque.addLast(this.$postId);
            KVPreferences kVPreferences = KVPreferences.INSTANCE;
            kVPreferences.remove("exposure_post_id_" + this.$postId);
            kVPreferences.put("needn't_exposure_fold_posts", JSON.toJSONString(TopExposureManager.unFoldPostArrayDeque));
            return Unit.INSTANCE;
        }
    }

    public final void addUnFoldPost(@NotNull String postId) {
        Intrinsics.checkNotNullParameter(postId, "postId");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C229131(postId, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object needExposureFold(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        C229141 c229141;
        if (continuation instanceof C229141) {
            c229141 = (C229141) continuation;
            int i = c229141.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229141.label = i - Integer.MIN_VALUE;
            } else {
                c229141 = new C229141(continuation);
            }
        }
        Object obj = c229141.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229141.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c229141.L$0 = str;
            c229141.label = 1;
            if (resolveUnfoldPost(c229141) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c229141.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(!unFoldPostArrayDeque.contains(str));
    }
}
