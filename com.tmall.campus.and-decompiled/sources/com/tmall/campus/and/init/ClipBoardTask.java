package com.tmall.campus.and.init;

import com.tmall.campus.and.share.cipher.ShareCipher;
import com.tmall.campus.user.channel.UserChannelProcessor;
import com.tmall.campus.user.invite.UserInviter;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.campus.utils.ClipboardUtil;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ClipBoardTask.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/and/init/ClipBoardTask;", "", "", "init", "()V", "processClipboardContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isInit", "Z", "()Z", "setInit", "(Z)V", "<init>", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ClipBoardTask {

    @NotNull
    public static final ClipBoardTask INSTANCE = new ClipBoardTask();
    public static boolean isInit;

    public final void init() {
        if (isInit) {
            return;
        }
        isInit = true;
        CoroutineExtensionsKt.appLaunch$default(Dispatchers.getMain(), null, new C212591(null), 2, null);
        AppLifecycle.INSTANCE.registerAppLifecycleCallback(new AppLifecycle.LifecycleCallback() { // from class: com.tmall.campus.and.init.ClipBoardTask.init.2
            @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
            public void onForegroundResume() {
                CoroutineExtensionsKt.appLaunch$default(Dispatchers.getMain(), null, new ClipBoardTask$init$2$onForegroundResume$1(null), 2, null);
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.init.ClipBoardTask$init$1 */
    /* JADX INFO: compiled from: ClipBoardTask.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.init.ClipBoardTask$init$1", m86453f = "ClipBoardTask.kt", m86454i = {}, m86455l = {23, 24}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C212591(Continuation<? super C212591> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212591(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            ClipBoardTask clipBoardTask = ClipBoardTask.INSTANCE;
            this.label = 2;
            if (clipBoardTask.processClipboardContent(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public final Object processClipboardContent(Continuation<? super Unit> continuation) {
        ClipboardUtil clipboardUtil = ClipboardUtil.INSTANCE;
        String text = clipboardUtil.getText(AppInfo.getAppContext());
        if (text == null || text.length() == 0) {
            return Unit.INSTANCE;
        }
        if (UserChannelProcessor.INSTANCE.process(text)) {
            return Unit.INSTANCE;
        }
        if (UserInviter.INSTANCE.process(text)) {
            clipboardUtil.clearClipboard(AppInfo.getAppContext());
            return Unit.INSTANCE;
        }
        Object objProcess = ShareCipher.INSTANCE.process(text, continuation);
        return objProcess == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcess : Unit.INSTANCE;
    }
}
