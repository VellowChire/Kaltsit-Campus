package com.tmall.campus.community.post.manager;

import androidx.fragment.app.FragmentActivity;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.post.manager.VoteManager$postVote$1$1", m86453f = "VoteManager.kt", m86454i = {}, m86455l = {67, 82, 84}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class VoteManager$postVote$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ String $postId;
    final /* synthetic */ String $voteId;
    final /* synthetic */ String $voteOptionId;
    int label;
    final /* synthetic */ VoteManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteManager$postVote$1$1(VoteManager voteManager, String str, String str2, String str3, FragmentActivity fragmentActivity, Continuation<? super VoteManager$postVote$1$1> continuation) {
        super(2, continuation);
        this.this$0 = voteManager;
        this.$postId = str;
        this.$voteId = str2;
        this.$voteOptionId = str3;
        this.$activity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VoteManager$postVote$1$1(this.this$0, this.$postId, this.$voteId, this.$voteOptionId, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((VoteManager$postVote$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.tmall.campus.community.post.manager.VoteManager$postVote$1$1$userCallback$1, com.tmall.campus.user.UserCallback] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UserCenter userCenter = UserCenter.INSTANCE;
            this.label = 1;
            obj = userCenter.isLogin(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            PostViewModel viewModel = this.this$0.getViewModel();
            String str = this.$postId;
            String str2 = this.$voteId;
            String str3 = this.$voteOptionId;
            this.label = 3;
            if (viewModel.postVote(str, str2, str3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            final FragmentActivity fragmentActivity = this.$activity;
            final VoteManager voteManager = this.this$0;
            final String str4 = this.$postId;
            final String str5 = this.$voteId;
            final String str6 = this.$voteOptionId;
            final ?? r11 = new UserCallback() { // from class: com.tmall.campus.community.post.manager.VoteManager$postVote$1$1$userCallback$1
                @Override // com.tmall.campus.user.UserCallback
                public void callback(boolean result) {
                    UserCenter.INSTANCE.unregisterUserUpdateHandler(this);
                    if (result) {
                        FragmentActivity activity = fragmentActivity;
                        Intrinsics.checkNotNullExpressionValue(activity, "$activity");
                        CoroutineExtensionsKt.launch$default(activity, Dispatchers.getMain(), (CoroutineStart) null, new VoteManager$postVote$1$1$userCallback$1$callback$1(voteManager, str4, str5, str6, null), 2, (Object) null);
                    }
                }
            };
            UserCenter userCenter2 = UserCenter.INSTANCE;
            userCenter2.registerUserUpdateHandler(r11);
            userCenter2.registerActionHandler(LoginAction.NOTIFY_LOGIN_CANCEL, new Function0<Unit>() { // from class: com.tmall.campus.community.post.manager.VoteManager$postVote$1$1.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    UserCenter.INSTANCE.unregisterUserUpdateHandler(r11);
                }
            });
            this.label = 2;
            if (userCenter2.startLogin(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
