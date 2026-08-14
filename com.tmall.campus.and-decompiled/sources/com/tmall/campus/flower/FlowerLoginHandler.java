package com.tmall.campus.flower;

import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlowerLoginHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/flower/FlowerLoginHandler;", "", "()V", "setup", "", "biz_flowers_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FlowerLoginHandler {

    @NotNull
    public static final FlowerLoginHandler INSTANCE = new FlowerLoginHandler();

    public final void setup() {
        UserCenter.INSTANCE.registerGlobalActionHandler(new Function2<LoginAction, Boolean, Unit>() { // from class: com.tmall.campus.flower.FlowerLoginHandler.setup.1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(LoginAction loginAction, Boolean bool) {
                invoke(loginAction, bool.booleanValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.flower.FlowerLoginHandler$setup$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: FlowerLoginHandler.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.flower.FlowerLoginHandler$setup$1$1", m86453f = "FlowerLoginHandler.kt", m86454i = {}, m86455l = {12}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;

                public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowerRepository flowerRepository = FlowerRepository.INSTANCE;
                        this.label = 1;
                        if (FlowerRepository.getLatestFlowers$default(flowerRepository, null, this, 1, null) == coroutine_suspended) {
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
            }

            public final void invoke(@NotNull LoginAction action, boolean z) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action == LoginAction.NOTIFY_LOGIN_SUCCESS) {
                    CoroutineExtensionsKt.appLaunch$default(null, null, new AnonymousClass1(null), 3, null);
                }
            }
        });
    }
}
