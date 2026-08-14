package com.tmall.campus.members.unionpay;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.members.MemberApiService;
import com.tmall.campus.members.R$string;
import com.tmall.campus.members.unionpay.UnionPayAuthActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.ToastUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UnionPayProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u000e2\u0016\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0017\u0010\u0018R&\u0010\u0019\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/members/unionpay/UnionPayProcessor;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/tmall/campus/members/unionpay/SignResultInfo;", "startUnionPaySign", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "contractNo", "getSignStatus", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "signResultInfo", "", "processUnionPaySignResult", "(Landroidx/fragment/app/FragmentManager;Lcom/tmall/campus/members/unionpay/SignResultInfo;)V", "callbackOnce", "(Lcom/tmall/campus/members/unionpay/SignResultInfo;)V", "Lkotlin/Function1;", "callback", "setOnceCallback", "(Lkotlin/jvm/functions/Function1;)V", "showUnionPayGuideDialog", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "signResultCallback", "Lkotlin/jvm/functions/Function1;", "<init>", "()V", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class UnionPayProcessor {

    @NotNull
    public static final UnionPayProcessor INSTANCE = new UnionPayProcessor();

    @Nullable
    public static Function1<? super SignResultInfo, Unit> signResultCallback;

    /* JADX INFO: renamed from: com.tmall.campus.members.unionpay.UnionPayProcessor$startUnionPaySign$1 */
    /* JADX INFO: compiled from: UnionPayProcessor.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.unionpay.UnionPayProcessor", m86453f = "UnionPayProcessor.kt", m86454i = {0}, m86455l = {27, 38}, m86456m = "startUnionPaySign", m86457n = {AtomString.ATOM_EXT_context}, m86458s = {"L$0"})
    public static final class C224321 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C224321(Continuation<? super C224321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UnionPayProcessor.this.startUnionPaySign(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startUnionPaySign(@NotNull Context context, @NotNull Continuation<? super SignResultInfo> continuation) {
        C224321 c224321;
        if (continuation instanceof C224321) {
            c224321 = (C224321) continuation;
            int i = c224321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c224321.label = i - Integer.MIN_VALUE;
            } else {
                c224321 = new C224321(continuation);
            }
        }
        Object objWithContext = c224321.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c224321.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithContext);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                UnionPayProcessor$startUnionPaySign$result$1 unionPayProcessor$startUnionPaySign$result$1 = new UnionPayProcessor$startUnionPaySign$result$1(null);
                c224321.L$0 = context;
                c224321.label = 1;
                objWithContext = BuildersKt.withContext(io2, unionPayProcessor$startUnionPaySign$result$1, c224321);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ResultKt.throwOnFailure(objWithContext);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = (Context) c224321.L$0;
                ResultKt.throwOnFailure(objWithContext);
            }
            SignInfo signInfo = (SignInfo) objWithContext;
            String outAcceptNo = signInfo != null ? signInfo.getOutAcceptNo() : null;
            String contractNo = signInfo != null ? signInfo.getContractNo() : null;
            if (outAcceptNo != null && outAcceptNo.length() != 0 && contractNo != null && contractNo.length() != 0) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C224332 c224332 = new C224332(context, outAcceptNo, signInfo, null);
                c224321.L$0 = null;
                c224321.label = 2;
                objWithContext = BuildersKt.withContext(main, c224332, c224321);
                return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.unionpay.UnionPayProcessor$startUnionPaySign$2 */
    /* JADX INFO: compiled from: UnionPayProcessor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/members/unionpay/SignResultInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.unionpay.UnionPayProcessor$startUnionPaySign$2", m86453f = "UnionPayProcessor.kt", m86454i = {}, m86455l = {39}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224332 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SignResultInfo>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $outAcceptNo;
        final /* synthetic */ SignInfo $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224332(Context context, String str, SignInfo signInfo, Continuation<? super C224332> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$outAcceptNo = str;
            this.$result = signInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224332(this.$context, this.$outAcceptNo, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super SignResultInfo> continuation) {
            return ((C224332) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UnionPayAuthActivity.Companion companion = UnionPayAuthActivity.INSTANCE;
                Context context = this.$context;
                String str = this.$outAcceptNo;
                String contractNo = this.$result.getContractNo();
                this.label = 1;
                obj = companion.start(context, str, contractNo, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.unionpay.UnionPayProcessor$getSignStatus$2 */
    /* JADX INFO: compiled from: UnionPayProcessor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/members/unionpay/SignResultInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.unionpay.UnionPayProcessor$getSignStatus$2", m86453f = "UnionPayProcessor.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SignResultInfo>, Object> {
        final /* synthetic */ String $contractNo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224302(String str, Continuation<? super C224302> continuation) {
            super(2, continuation);
            this.$contractNo = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224302(this.$contractNo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super SignResultInfo> continuation) {
            return ((C224302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<SignResultInfo> aPIResponseExecute;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                APICall<SignResultInfo> signStatus = ((MemberApiService) APICenter.get().create(MemberApiService.class)).getSignStatus(this.$contractNo);
                if (signStatus == null || (aPIResponseExecute = signStatus.execute()) == null) {
                    return null;
                }
                return aPIResponseExecute.body();
            } catch (Exception unused) {
                return null;
            }
        }
    }

    @Nullable
    public final Object getSignStatus(@NotNull String str, @NotNull Continuation<? super SignResultInfo> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C224302(str, null), continuation);
    }

    public final void processUnionPaySignResult(@NotNull FragmentManager fragmentManager, @Nullable SignResultInfo signResultInfo) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        if (!Intrinsics.areEqual(signResultInfo != null ? signResultInfo.getSignStatus() : null, "SIGNED")) {
            ToastUtils.showToast$default(Resource.getString(R$string.union_pay_sign_failed), 0, 2, null);
        } else {
            SignSuccessDialog.INSTANCE.create(signResultInfo.getBenefitItems()).show(fragmentManager, "SignSuccessDialog");
            LiveEventBus.send$default(LiveEventBus.INSTANCE, new SignStatusChangeEvent(), false, false, 6, null);
        }
    }

    public final void callbackOnce(@Nullable SignResultInfo signResultInfo) {
        Function1<? super SignResultInfo, Unit> function1 = signResultCallback;
        if (function1 != null) {
            function1.invoke(signResultInfo);
        }
        signResultCallback = null;
    }

    public final void setOnceCallback(@Nullable Function1<? super SignResultInfo, Unit> callback) {
        signResultCallback = callback;
    }

    public final void showUnionPayGuideDialog(@Nullable final Context context, @Nullable FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return;
        }
        ConfirmDialog.INSTANCE.create(Resource.getString(R$string.unionpay_install_guide_title), Resource.getString(R$string.unionpay_install_guide_content), Resource.getString(R$string.unionpay_guide_install_btn), Resource.getString(R$string.btn_cancel)).setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.members.unionpay.UnionPayProcessor.showUnionPayGuideDialog.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    if (ConfigUtils.readBoolConfig("union_pay_download_direct", false)) {
                        DeviceUtils.goToAppMarket$default(DeviceUtils.INSTANCE, null, Resource.getString(com.tmall.campus.p1499ui.R$string.union_pay_package_name), 1, null);
                        return;
                    }
                    String stringConfig = ConfigUtils.readStringConfig("union_pay_download_url", "https://youhui.95516.com/hybrid_v4/html/help/download.html?hideTitleBar=true");
                    Context context2 = context;
                    if (context2 != null) {
                        RouterExtensionsKt.openWebViewUrl(context2, stringConfig);
                    }
                }
            }
        }).show(fragmentManager, "UnionPayInstallGuide");
    }
}
