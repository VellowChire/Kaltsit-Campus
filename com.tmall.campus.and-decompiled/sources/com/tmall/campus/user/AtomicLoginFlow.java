package com.tmall.campus.user;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: AtomicLoginFlow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u000b\u0010\bJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/user/AtomicLoginFlow;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lkotlin/Pair;", "", "Lorg/json/JSONObject;", "start", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkTaoBaoBind", "Lkotlin/coroutines/Continuation;", "continuation", "", "showBindTipDialog", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V", "<init>", "()V", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAtomicLoginFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtomicLoginFlow.kt\ncom/tmall/campus/user/AtomicLoginFlow\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,80:1\n314#2,11:81\n314#2,11:92\n*S KotlinDebug\n*F\n+ 1 AtomicLoginFlow.kt\ncom/tmall/campus/user/AtomicLoginFlow\n*L\n37#1:81,11\n52#1:92,11\n*E\n"})
public final class AtomicLoginFlow {

    @NotNull
    public static final AtomicLoginFlow INSTANCE = new AtomicLoginFlow();

    /* JADX INFO: renamed from: com.tmall.campus.user.AtomicLoginFlow$login$1 */
    /* JADX INFO: compiled from: AtomicLoginFlow.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.AtomicLoginFlow", m86453f = "AtomicLoginFlow.kt", m86454i = {}, m86455l = {33, 81}, m86456m = "login", m86457n = {}, m86458s = {})
    public static final class C229731 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C229731(Continuation<? super C229731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AtomicLoginFlow.this.login(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.AtomicLoginFlow$start$1 */
    /* JADX INFO: compiled from: AtomicLoginFlow.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.AtomicLoginFlow", m86453f = "AtomicLoginFlow.kt", m86454i = {0, 0, 0, 1}, m86455l = {22, 27}, m86456m = "start", m86457n = {"this", AtomString.ATOM_EXT_context, "flowResult", "flowResult"}, m86458s = {"L$0", "L$1", "L$2", "L$0"})
    public static final class C229751 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C229751(Continuation<? super C229751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AtomicLoginFlow.this.start(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object start(@NotNull Context context, @NotNull Continuation<? super Pair<Boolean, ? extends JSONObject>> continuation) {
        C229751 c229751;
        AtomicLoginFlow atomicLoginFlow;
        Context context2;
        JSONObject jSONObject;
        if (continuation instanceof C229751) {
            c229751 = (C229751) continuation;
            int i = c229751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229751.label = i - Integer.MIN_VALUE;
            } else {
                c229751 = new C229751(continuation);
            }
        }
        Object objCheckTaoBaoBind = c229751.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229751.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCheckTaoBaoBind);
            JSONObject jSONObject2 = new JSONObject();
            c229751.L$0 = this;
            c229751.L$1 = context;
            c229751.L$2 = jSONObject2;
            c229751.label = 1;
            Object objLogin = login(c229751);
            if (objLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            atomicLoginFlow = this;
            context2 = context;
            jSONObject = jSONObject2;
            objCheckTaoBaoBind = objLogin;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jSONObject = (JSONObject) c229751.L$0;
                ResultKt.throwOnFailure(objCheckTaoBaoBind);
                boolean zBooleanValue = ((Boolean) objCheckTaoBaoBind).booleanValue();
                jSONObject.put("boundTaobao", zBooleanValue);
                return TuplesKt.m86450to(Boxing.boxBoolean(zBooleanValue), jSONObject);
            }
            jSONObject = (JSONObject) c229751.L$2;
            context2 = (Context) c229751.L$1;
            atomicLoginFlow = (AtomicLoginFlow) c229751.L$0;
            ResultKt.throwOnFailure(objCheckTaoBaoBind);
        }
        boolean zBooleanValue2 = ((Boolean) objCheckTaoBaoBind).booleanValue();
        jSONObject.put("isLoggedIn", zBooleanValue2);
        if (!zBooleanValue2) {
            return TuplesKt.m86450to(Boxing.boxBoolean(false), jSONObject);
        }
        c229751.L$0 = jSONObject;
        c229751.L$1 = null;
        c229751.L$2 = null;
        c229751.label = 2;
        objCheckTaoBaoBind = atomicLoginFlow.checkTaoBaoBind(context2, c229751);
        if (objCheckTaoBaoBind == coroutine_suspended) {
            return coroutine_suspended;
        }
        boolean zBooleanValue3 = ((Boolean) objCheckTaoBaoBind).booleanValue();
        jSONObject.put("boundTaobao", zBooleanValue3);
        return TuplesKt.m86450to(Boxing.boxBoolean(zBooleanValue3), jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.tmall.campus.user.AtomicLoginFlow$login$2$callback$1, com.tmall.campus.user.UserCallback] */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object login(Continuation<? super Boolean> continuation) throws InterruptedException {
        C229731 c229731;
        if (continuation instanceof C229731) {
            c229731 = (C229731) continuation;
            int i = c229731.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229731.label = i - Integer.MIN_VALUE;
            } else {
                c229731 = new C229731(continuation);
            }
        }
        Object objIsLogin = c229731.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229731.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsLogin);
            UserCenter userCenter = UserCenter.INSTANCE;
            c229731.label = 1;
            objIsLogin = userCenter.isLogin(c229731);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    ResultKt.throwOnFailure(objIsLogin);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objIsLogin);
        }
        if (((Boolean) objIsLogin).booleanValue()) {
            return Boxing.boxBoolean(true);
        }
        c229731.label = 2;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(c229731), 1);
        cancellableContinuationImpl.initCancellability();
        UserCenter userCenter2 = UserCenter.INSTANCE;
        userCenter2.autoLoginSync();
        final ?? r3 = new UserCallback() { // from class: com.tmall.campus.user.AtomicLoginFlow$login$2$callback$1
            @Override // com.tmall.campus.user.UserCallback
            public void callback(boolean result) {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.valueOf(result), null, 2, null);
            }
        };
        userCenter2.registerActionHandler(LoginAction.NOTIFY_LOGIN_CANCEL, new Function0<Unit>() { // from class: com.tmall.campus.user.AtomicLoginFlow$login$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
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
                UserCenter.INSTANCE.unregisterUserUpdateHandler(r3);
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.FALSE, null, 2, null);
            }
        });
        userCenter2.registerUserUpdateHandler(r3);
        objIsLogin = cancellableContinuationImpl.getResult();
        if (objIsLogin == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(c229731);
        }
        return objIsLogin == coroutine_suspended ? coroutine_suspended : objIsLogin;
    }

    public final void showBindTipDialog(Context context, final Continuation<? super Boolean> continuation) {
        final AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            ContinuationExtensionsKt.safeResume$default(continuation, Boolean.FALSE, null, 2, null);
            return;
        }
        ConfirmDialog onDismissListener = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.user_bind_taobao_title), Resource.getString(R$string.user_bind_taobao_content), Resource.getString(R$string.user_to_bind), Resource.getString(R$string.user_cancel)).setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.user.AtomicLoginFlow$showBindTipDialog$dialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    UserCenter userCenter = UserCenter.INSTANCE;
                    AppCompatActivity appCompatActivity2 = appCompatActivity;
                    final Continuation<Boolean> continuation2 = continuation;
                    userCenter.bindTaoBao(appCompatActivity2, new Function2<Integer, String, Unit>() { // from class: com.tmall.campus.user.AtomicLoginFlow$showBindTipDialog$dialog$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: invoke */
                        public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, String str) {
                            invoke(num.intValue(), str);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(int i, @Nullable String str) {
                            ContinuationExtensionsKt.safeResume$default(continuation2, Boolean.valueOf(i == 0), null, 2, null);
                        }
                    });
                    return;
                }
                ContinuationExtensionsKt.safeResume$default(continuation, Boolean.FALSE, null, 2, null);
            }
        });
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onDismissListener.show(supportFragmentManager, "AtomicLoginFlow");
    }

    public final Object checkTaoBaoBind(Context context, Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        UserInfo value = UserCenter.INSTANCE.getUserLiveData().getValue();
        if ((value != null ? value.getTaobaoInfo() : null) == null) {
            INSTANCE.showBindTipDialog(context, cancellableContinuationImpl);
        } else {
            ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boxing.boxBoolean(true), null, 2, null);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
