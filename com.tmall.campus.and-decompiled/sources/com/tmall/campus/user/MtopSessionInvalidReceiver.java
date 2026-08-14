package com.tmall.campus.user;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.ali.user.mobile.rpc.ApiConstants;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.route.Router;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MtopSessionInvalidReceiver.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/user/MtopSessionInvalidReceiver;", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "register", "(Landroid/content/Context;)V", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "api", "onTaobaoSessionInvalid", "(Landroid/content/Context;Ljava/lang/String;)V", "onCampusSessionInvalid", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<init>", "()V", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MtopSessionInvalidReceiver extends BroadcastReceiver {

    @NotNull
    public static final MtopSessionInvalidReceiver INSTANCE = new MtopSessionInvalidReceiver();

    /* JADX INFO: renamed from: com.tmall.campus.user.MtopSessionInvalidReceiver$onCampusSessionInvalid$1 */
    /* JADX INFO: compiled from: MtopSessionInvalidReceiver.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.MtopSessionInvalidReceiver", m86453f = "MtopSessionInvalidReceiver.kt", m86454i = {0, 0, 1, 1}, m86455l = {46, 49}, m86456m = "onCampusSessionInvalid", m86457n = {AtomString.ATOM_EXT_context, "api", AtomString.ATOM_EXT_context, "api"}, m86458s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C229761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C229761(Continuation<? super C229761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MtopSessionInvalidReceiver.this.onCampusSessionInvalid(null, null, this);
        }
    }

    private MtopSessionInvalidReceiver() {
    }

    public final void register(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(localBroadcastManager, "getInstance(...)");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("taobao.mtop.session.invalid");
        intentFilter.addAction("campus.mtop.session.invalid");
        localBroadcastManager.registerReceiver(INSTANCE, intentFilter);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("api");
        if (stringExtra == null) {
            return;
        }
        if (Intrinsics.areEqual(intent.getAction(), "campus.mtop.session.invalid")) {
            if (StringsKt__StringsJVMKt.startsWith$default(stringExtra, ApiConstants.ApiName.LOGOUT, false, 2, null)) {
                return;
            }
            CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C229771(context, stringExtra, null), 2, (Object) null);
        } else if (Intrinsics.areEqual(intent.getAction(), "taobao.mtop.session.invalid")) {
            onTaobaoSessionInvalid(context, stringExtra);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.MtopSessionInvalidReceiver$onReceive$1 */
    /* JADX INFO: compiled from: MtopSessionInvalidReceiver.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.MtopSessionInvalidReceiver$onReceive$1", m86453f = "MtopSessionInvalidReceiver.kt", m86454i = {}, m86455l = {32}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $api;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C229771(Context context, String str, Continuation<? super C229771> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$api = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229771(this.$context, this.$api, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MtopSessionInvalidReceiver mtopSessionInvalidReceiver = MtopSessionInvalidReceiver.INSTANCE;
                Context context = this.$context;
                String str = this.$api;
                this.label = 1;
                if (mtopSessionInvalidReceiver.onCampusSessionInvalid(context, str, this) == coroutine_suspended) {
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

    public final void onTaobaoSessionInvalid(Context context, String api) {
        UserLogger.INSTANCE.m78665d("onTaobaoSessionInvalid");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onCampusSessionInvalid(Context context, String str, Continuation<? super Unit> continuation) {
        C229761 c229761;
        Context context2;
        String str2;
        if (continuation instanceof C229761) {
            c229761 = (C229761) continuation;
            int i = c229761.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229761.label = i - Integer.MIN_VALUE;
            } else {
                c229761 = new C229761(continuation);
            }
        }
        C229761 c2297612 = c229761;
        Object objIsLogin = c2297612.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2297612.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsLogin);
            UserLogger.INSTANCE.m78665d("onCampusSessionInvalid");
            UserCenter userCenter = UserCenter.INSTANCE;
            c2297612.L$0 = context;
            c2297612.L$1 = str;
            c2297612.label = 1;
            objIsLogin = userCenter.isLogin(c2297612);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) c2297612.L$1;
                context2 = (Context) c2297612.L$0;
                ResultKt.throwOnFailure(objIsLogin);
                Router.INSTANCE.navigation(context2, "/main/page", new Pair[0]);
                String string = context2.getString(R$string.user_session_invalid_tooltip);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ToastUtils.showToast$default(string, 0, 2, null);
                UserLogger.INSTANCE.m78665d("logout, cause: " + str2);
                return Unit.INSTANCE;
            }
            str = (String) c2297612.L$1;
            context = (Context) c2297612.L$0;
            ResultKt.throwOnFailure(objIsLogin);
        }
        if (!((Boolean) objIsLogin).booleanValue()) {
            return Unit.INSTANCE;
        }
        UserCenter userCenter2 = UserCenter.INSTANCE;
        c2297612.L$0 = context;
        c2297612.L$1 = str;
        c2297612.label = 2;
        if (UserCenter.logout$default(userCenter2, false, null, c2297612, 3, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        String str3 = str;
        context2 = context;
        str2 = str3;
        Router.INSTANCE.navigation(context2, "/main/page", new Pair[0]);
        String string2 = context2.getString(R$string.user_session_invalid_tooltip);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ToastUtils.showToast$default(string2, 0, 2, null);
        UserLogger.INSTANCE.m78665d("logout, cause: " + str2);
        return Unit.INSTANCE;
    }
}
