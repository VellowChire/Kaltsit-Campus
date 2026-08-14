package com.tmall.campus.user.intercepter;

import android.content.Context;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.router.Request;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.p1499ui.widget.dialog.CommonLoadingDialog;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.ElemeAuthorizedResult;
import com.tmall.campus.user.biz.UserApiService;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ElemeLoginInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/user/intercepter/ElemeLoginInterceptor;", "Lcom/didi/drouter/router/IRouterInterceptor;", "()V", "createLoadingDialogShow", "Landroidx/fragment/app/DialogFragment;", "activity", "Landroidx/fragment/app/FragmentActivity;", "getElemeAuthorizedUrl", "", "sourceUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handle", "", "request", "Lcom/didi/drouter/router/Request;", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ElemeLoginInterceptor implements IRouterInterceptor {
    @Override // com.didi.drouter.router.IRouterInterceptor
    public void handle(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String string = request.extra.getString("url");
        Context context = request.getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            request.getInterceptor().onContinue();
            return;
        }
        if (string != null) {
            Uri uri = Uri.parse(string);
            String host = uri.getHost();
            if (host == null || !StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "h5.ele.me", false, 2, (Object) null)) {
                request.getInterceptor().onContinue();
                return;
            }
            String queryParameter = uri.getQueryParameter("elemeLogin");
            if (queryParameter == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter), Boolean.TRUE)) {
                request.getInterceptor().onContinue();
                return;
            } else {
                CoroutineExtensionsKt.launch$default(appCompatActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C230011(appCompatActivity, string, request, null), 2, (Object) null);
                return;
            }
        }
        request.getInterceptor().onContinue();
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.intercepter.ElemeLoginInterceptor$handle$1 */
    /* JADX INFO: compiled from: ElemeLoginInterceptor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.intercepter.ElemeLoginInterceptor$handle$1", m86453f = "ElemeLoginInterceptor.kt", m86454i = {2}, m86455l = {43, 43, 46}, m86456m = "invokeSuspend", m86457n = {MUSConstants.ARIA_ROLE_DIALOG}, m86458s = {"L$0"})
    public static final class C230011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppCompatActivity $activity;
        final /* synthetic */ Request $request;
        final /* synthetic */ String $webUrl;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230011(AppCompatActivity appCompatActivity, String str, Request request, Continuation<? super C230011> continuation) {
            super(2, continuation);
            this.$activity = appCompatActivity;
            this.$webUrl = str;
            this.$request = request;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ElemeLoginInterceptor.this.new C230011(this.$activity, this.$webUrl, this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x008d A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            Object elemeAuthorizedUrl;
            DialogFragment dialogFragment;
            String str;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserCenter userCenter = UserCenter.INSTANCE;
                this.label = 1;
                obj = userCenter.getUID(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        dialogFragment = (DialogFragment) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str = (String) obj;
                        dialogFragment.dismiss();
                        if (str == null) {
                            this.$request.extra.putString("url", str);
                            this.$request.getInterceptor().onContinue();
                        } else {
                            this.$request.getInterceptor().onInterrupt();
                        }
                        return Unit.INSTANCE;
                    }
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual(obj2, obj) && ((Boolean) KVPreferences.INSTANCE.get("elemeAuth", Boxing.boxBoolean(false))).booleanValue()) {
                        DialogFragment dialogFragmentCreateLoadingDialogShow = ElemeLoginInterceptor.this.createLoadingDialogShow(this.$activity);
                        ElemeLoginInterceptor elemeLoginInterceptor = ElemeLoginInterceptor.this;
                        String str2 = this.$webUrl;
                        this.L$0 = dialogFragmentCreateLoadingDialogShow;
                        this.label = 3;
                        elemeAuthorizedUrl = elemeLoginInterceptor.getElemeAuthorizedUrl(str2, this);
                        if (elemeAuthorizedUrl != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        dialogFragment = dialogFragmentCreateLoadingDialogShow;
                        obj = elemeAuthorizedUrl;
                        str = (String) obj;
                        dialogFragment.dismiss();
                        if (str == null) {
                        }
                        return Unit.INSTANCE;
                    }
                    ((Request) DRouter.build("/eleme/auth").putExtra("elemeUrl", this.$webUrl)).start(this.$activity);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence != null && !StringsKt__StringsJVMKt.isBlank(charSequence)) {
                obj2 = KVPreferences.INSTANCE.get("elemeUserid", "");
                UserCenter userCenter2 = UserCenter.INSTANCE;
                this.L$0 = obj2;
                this.label = 2;
                obj = userCenter2.getUID(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (Intrinsics.areEqual(obj2, obj)) {
                    DialogFragment dialogFragmentCreateLoadingDialogShow2 = ElemeLoginInterceptor.this.createLoadingDialogShow(this.$activity);
                    ElemeLoginInterceptor elemeLoginInterceptor2 = ElemeLoginInterceptor.this;
                    String str22 = this.$webUrl;
                    this.L$0 = dialogFragmentCreateLoadingDialogShow2;
                    this.label = 3;
                    elemeAuthorizedUrl = elemeLoginInterceptor2.getElemeAuthorizedUrl(str22, this);
                    if (elemeAuthorizedUrl != coroutine_suspended) {
                    }
                }
            }
            ((Request) DRouter.build("/eleme/auth").putExtra("elemeUrl", this.$webUrl)).start(this.$activity);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.intercepter.ElemeLoginInterceptor$getElemeAuthorizedUrl$2 */
    /* JADX INFO: compiled from: ElemeLoginInterceptor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.intercepter.ElemeLoginInterceptor$getElemeAuthorizedUrl$2", m86453f = "ElemeLoginInterceptor.kt", m86454i = {}, m86455l = {66}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nElemeLoginInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElemeLoginInterceptor.kt\ncom/tmall/campus/user/intercepter/ElemeLoginInterceptor$getElemeAuthorizedUrl$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
    public static final class C230002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $sourceUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230002(String str, Continuation<? super C230002> continuation) {
            super(2, continuation);
            this.$sourceUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230002(this.$sourceUrl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super String> continuation) {
            return ((C230002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            BaseResponse baseResponse;
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                APICall<ElemeAuthorizedResult> elemeUrl = ((UserApiService) APICenter.get().create(UserApiService.class)).getElemeUrl(this.$sourceUrl);
                if (elemeUrl == null) {
                    baseResponse = null;
                    if (baseResponse == null && baseResponse.getIsSuccessful()) {
                        ElemeAuthorizedResult elemeAuthorizedResult = (ElemeAuthorizedResult) baseResponse.getData();
                        if (elemeAuthorizedResult != null) {
                            return elemeAuthorizedResult.getResult();
                        }
                        return null;
                    }
                    if (baseResponse == null && (message = baseResponse.getMessage()) != null) {
                        ToastUtils.showToast$default(message, 0, 2, null);
                        return null;
                    }
                }
                this.label = 1;
                obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(elemeUrl, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            baseResponse = (BaseResponse) obj;
            if (baseResponse == null) {
            }
            return baseResponse == null ? null : null;
        }
    }

    public final Object getElemeAuthorizedUrl(String str, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C230002(str, null), continuation);
    }

    public final DialogFragment createLoadingDialogShow(FragmentActivity activity) {
        CommonLoadingDialog commonLoadingDialogNewInstance = CommonLoadingDialog.INSTANCE.newInstance();
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        commonLoadingDialogNewInstance.show(supportFragmentManager, "elemeLoading");
        return commonLoadingDialogNewInstance;
    }
}
