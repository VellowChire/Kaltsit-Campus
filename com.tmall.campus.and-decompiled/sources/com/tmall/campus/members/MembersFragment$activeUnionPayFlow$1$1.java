package com.tmall.campus.members;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.tmall.campus.members.unionpay.SignResultInfo;
import com.tmall.campus.members.unionpay.UnionPayProcessor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MembersFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.members.MembersFragment$activeUnionPayFlow$1$1", m86453f = "MembersFragment.kt", m86454i = {}, m86455l = {486}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nMembersFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembersFragment.kt\ncom/tmall/campus/members/MembersFragment$activeUnionPayFlow$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,985:1\n1#2:986\n*E\n"})
public final class MembersFragment$activeUnionPayFlow$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $it;
    int label;
    final /* synthetic */ MembersFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MembersFragment$activeUnionPayFlow$1$1(Context context, MembersFragment membersFragment, Continuation<? super MembersFragment$activeUnionPayFlow$1$1> continuation) {
        super(2, continuation);
        this.$it = context;
        this.this$0 = membersFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MembersFragment$activeUnionPayFlow$1$1(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((MembersFragment$activeUnionPayFlow$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UnionPayProcessor unionPayProcessor = UnionPayProcessor.INSTANCE;
            Context it = this.$it;
            Intrinsics.checkNotNullExpressionValue(it, "$it");
            this.label = 1;
            obj = unionPayProcessor.startUnionPaySign(it, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SignResultInfo signResultInfo = (SignResultInfo) obj;
        FragmentManager fragmentManagerSafeGetChildFragmentManager = this.this$0.safeGetChildFragmentManager();
        if (fragmentManagerSafeGetChildFragmentManager != null) {
            UnionPayProcessor.INSTANCE.processUnionPaySignResult(fragmentManagerSafeGetChildFragmentManager, signResultInfo);
        }
        return Unit.INSTANCE;
    }
}
