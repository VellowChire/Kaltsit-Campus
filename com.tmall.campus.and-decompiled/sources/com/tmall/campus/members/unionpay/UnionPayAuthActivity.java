package com.tmall.campus.members.unionpay;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.didi.drouter.annotation.Router;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.unionpay.UPPayAssistEx;
import com.unionpay.tsmservice.mini.data.Constant;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UnionPayAuthActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/unionpay/auth")
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0002\u0010\u000bJ\n\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/members/unionpay/UnionPayAuthActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "contractNo", "", "getLayoutId", "", "getSignStatus", "Lcom/tmall/campus/members/unionpay/SignResultInfo;", "data", "Landroid/content/Intent;", "(Landroid/content/Intent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTrackPageName", "onActivityResult", "", "requestCode", Constant.KEY_RESULT_CODE, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResult", "status", "startPay", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "tn", "Companion", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UnionPayAuthActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public String contractNo;

    /* JADX INFO: renamed from: com.tmall.campus.members.unionpay.UnionPayAuthActivity$getSignStatus$1 */
    /* JADX INFO: compiled from: UnionPayAuthActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.unionpay.UnionPayAuthActivity", m86453f = "UnionPayAuthActivity.kt", m86454i = {}, m86455l = {66}, m86456m = "getSignStatus", m86457n = {}, m86458s = {})
    public static final class C224281 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C224281(Continuation<? super C224281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UnionPayAuthActivity.this.getSignStatus(null, this);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return 0;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageName() {
        return null;
    }

    /* JADX INFO: compiled from: UnionPayAuthActivity.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/members/unionpay/UnionPayAuthActivity$Companion;", "", "()V", "KEY_CONTACT_NO", "", "KEY_TN", "start", "Lcom/tmall/campus/members/unionpay/SignResultInfo;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "tn", "contractNo", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @Nullable
        public final Object start(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull Continuation<? super SignResultInfo> continuation) {
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
            Intent intent = new Intent(context, (Class<?>) UnionPayAuthActivity.class);
            intent.putExtra("tn", str);
            intent.putExtra("contractNo", str2);
            context.startActivity(intent);
            UnionPayProcessor.INSTANCE.setOnceCallback(new Function1<SignResultInfo, Unit>() { // from class: com.tmall.campus.members.unionpay.UnionPayAuthActivity$Companion$start$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SignResultInfo signResultInfo) {
                    invoke2(signResultInfo);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable SignResultInfo signResultInfo) {
                    safeContinuation.resumeWith(Result.m87511constructorimpl(signResultInfo));
                }
            });
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return orThrow;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra("tn");
        String stringExtra2 = getIntent().getStringExtra("contractNo");
        if (stringExtra == null || stringExtra.length() == 0 || stringExtra2 == null || stringExtra2.length() == 0) {
            onResult(null);
        } else {
            this.contractNo = stringExtra2;
            startPay(this, stringExtra);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.unionpay.UnionPayAuthActivity$onActivityResult$1 */
    /* JADX INFO: compiled from: UnionPayAuthActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.unionpay.UnionPayAuthActivity$onActivityResult$1", m86453f = "UnionPayAuthActivity.kt", m86454i = {}, m86455l = {50}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Intent $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224291(Intent intent, Continuation<? super C224291> continuation) {
            super(2, continuation);
            this.$data = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UnionPayAuthActivity.this.new C224291(this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UnionPayAuthActivity unionPayAuthActivity = UnionPayAuthActivity.this;
                Intent intent = this.$data;
                this.label = 1;
                obj = unionPayAuthActivity.getSignStatus(intent, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            UnionPayAuthActivity.this.onResult((SignResultInfo) obj);
            UnionPayAuthActivity.this.finish();
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C224291(data, null), 2, (Object) null);
    }

    public final void onResult(SignResultInfo status) {
        UnionPayProcessor.INSTANCE.callbackOnce(status);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getSignStatus(Intent intent, Continuation<? super SignResultInfo> continuation) {
        C224281 c224281;
        Bundle extras;
        String string;
        if (continuation instanceof C224281) {
            c224281 = (C224281) continuation;
            int i = c224281.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c224281.label = i - Integer.MIN_VALUE;
            } else {
                c224281 = new C224281(continuation);
            }
        }
        Object signStatus = c224281.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c224281.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(signStatus);
                if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("pay_result")) == null) {
                    return null;
                }
                if (StringsKt__StringsJVMKt.equals(string, "success", true)) {
                    UnionPayProcessor unionPayProcessor = UnionPayProcessor.INSTANCE;
                    String str = this.contractNo;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contractNo");
                        str = null;
                    }
                    c224281.label = 1;
                    signStatus = unionPayProcessor.getSignStatus(str, c224281);
                    if (signStatus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (StringsKt__StringsJVMKt.equals(string, "fail", true)) {
                        return null;
                    }
                    StringsKt__StringsJVMKt.equals(string, EventBusEnum.ResultType.RESULT_CANCEL, true);
                    return null;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(signStatus);
            }
            return (SignResultInfo) signStatus;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void startPay(Context context, String tn) {
        AppInfo.INSTANCE.isDebug();
        UPPayAssistEx.startPay(context, null, null, tn, "00");
    }
}
