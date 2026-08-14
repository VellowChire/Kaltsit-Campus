package com.tmall.campus.community;

import androidx.appcompat.app.AppCompatActivity;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LoadingExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"showCommunityLoading", "", "Lcom/tmall/campus/ui/base/BaseActivity;", "bgColor", "", "(Lcom/tmall/campus/ui/base/BaseActivity;Ljava/lang/Integer;)V", "Lcom/tmall/campus/ui/base/BaseFragment;", "biz_community_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LoadingExtensionsKt {

    /* JADX INFO: renamed from: com.tmall.campus.community.LoadingExtensionsKt$showCommunityLoading$1 */
    /* JADX INFO: compiled from: LoadingExtensions.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.LoadingExtensionsKt$showCommunityLoading$1", m86453f = "LoadingExtensions.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseFragment $this_showCommunityLoading;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215791(BaseFragment baseFragment, Continuation<? super C215791> continuation) {
            super(2, continuation);
            this.$this_showCommunityLoading = baseFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215791(this.$this_showCommunityLoading, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseFragment.showLoading$default(this.$this_showCommunityLoading, null, "assets://pag/community_refresh.pag", Boxing.boxInt(com.tmall.campus.p1499ui.R$color.color_FF2842), null, Boxing.boxInt((int) Resource.getDimens(R$dimen.dp_30)), Boxing.boxInt((int) Resource.getDimens(R$dimen.dp_60)), null, 73, null);
            return Unit.INSTANCE;
        }
    }

    public static final void showCommunityLoading(@NotNull BaseFragment baseFragment) {
        Intrinsics.checkNotNullParameter(baseFragment, "<this>");
        CoroutineExtensionsKt.launch$default(baseFragment, Dispatchers.getMain(), (CoroutineStart) null, new C215791(baseFragment, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.LoadingExtensionsKt$showCommunityLoading$2 */
    /* JADX INFO: compiled from: LoadingExtensions.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.LoadingExtensionsKt$showCommunityLoading$2", m86453f = "LoadingExtensions.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215802 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $bgColor;
        final /* synthetic */ BaseActivity $this_showCommunityLoading;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215802(BaseActivity baseActivity, Integer num, Continuation<? super C215802> continuation) {
            super(2, continuation);
            this.$this_showCommunityLoading = baseActivity;
            this.$bgColor = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215802(this.$this_showCommunityLoading, this.$bgColor, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215802) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseActivity.showLoading$default(this.$this_showCommunityLoading, null, "assets://pag/community_refresh.pag", Boxing.boxInt(com.tmall.campus.p1499ui.R$color.color_FF2842), this.$bgColor, Boxing.boxInt((int) Resource.getDimens(R$dimen.dp_30)), Boxing.boxInt((int) Resource.getDimens(R$dimen.dp_60)), null, 65, null);
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void showCommunityLoading$default(BaseActivity baseActivity, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        showCommunityLoading(baseActivity, num);
    }

    public static final void showCommunityLoading(@NotNull BaseActivity baseActivity, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(baseActivity, "<this>");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) baseActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C215802(baseActivity, num, null), 2, (Object) null);
    }
}
