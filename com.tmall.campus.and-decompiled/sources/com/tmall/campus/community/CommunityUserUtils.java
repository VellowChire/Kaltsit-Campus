package com.tmall.campus.community;

import android.app.Activity;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ChatLimitBottomDialog;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.GuideAuthenticationBottomDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.CertificationResult;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityUserUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nJ(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nJ0\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nH\u0086@¢\u0006\u0002\u0010\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J(\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/community/CommunityUserUtils;", "", "()V", "checkAuthentication", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "action", "Lkotlin/Function0;", "checkTBBindStatus", "checkUserStatus", "(Landroidx/fragment/app/FragmentActivity;Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isInNewStudentAuthWay", "", "showAuthExpiredDialog", "showBindTipDialog", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCommunityUserUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommunityUserUtils.kt\ncom/tmall/campus/community/CommunityUserUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
public final class CommunityUserUtils {

    @NotNull
    public static final CommunityUserUtils INSTANCE = new CommunityUserUtils();

    /* JADX INFO: renamed from: com.tmall.campus.community.CommunityUserUtils$checkUserStatus$1 */
    /* JADX INFO: compiled from: CommunityUserUtils.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.CommunityUserUtils", m86453f = "CommunityUserUtils.kt", m86454i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, m86455l = {28, 32, 36, 50}, m86456m = "checkUserStatus", m86457n = {"this", "activity", "callback", "action", "this", "activity", "callback", "action", "activity", "callback", "action"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    public static final class C215731 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C215731(Continuation<? super C215731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunityUserUtils.this.checkUserStatus(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v21, types: [com.tmall.campus.community.CommunityUserUtils$checkUserStatus$userCallback$1, com.tmall.campus.user.UserCallback] */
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkUserStatus(@NotNull FragmentActivity fragmentActivity, @Nullable final WVCallBackContext wVCallBackContext, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) {
        C215731 c215731;
        CommunityUserUtils communityUserUtils;
        final FragmentActivity fragmentActivity2;
        final Function0<Unit> function02;
        if (continuation instanceof C215731) {
            c215731 = (C215731) continuation;
            int i = c215731.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c215731.label = i - Integer.MIN_VALUE;
            } else {
                c215731 = new C215731(continuation);
            }
        }
        Object objIsLogin = c215731.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c215731.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsLogin);
            UserCenter userCenter = UserCenter.INSTANCE;
            c215731.L$0 = this;
            c215731.L$1 = fragmentActivity;
            c215731.L$2 = wVCallBackContext;
            c215731.L$3 = function0;
            c215731.label = 1;
            objIsLogin = userCenter.isLogin(c215731);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            communityUserUtils = this;
        } else if (i2 == 1) {
            function0 = (Function0) c215731.L$3;
            wVCallBackContext = (WVCallBackContext) c215731.L$2;
            fragmentActivity = (FragmentActivity) c215731.L$1;
            communityUserUtils = (CommunityUserUtils) c215731.L$0;
            ResultKt.throwOnFailure(objIsLogin);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objIsLogin);
                    return Unit.INSTANCE;
                }
                function02 = (Function0) c215731.L$2;
                wVCallBackContext = (WVCallBackContext) c215731.L$1;
                fragmentActivity2 = (FragmentActivity) c215731.L$0;
                ResultKt.throwOnFailure(objIsLogin);
                if (((Boolean) objIsLogin).booleanValue()) {
                    return Unit.INSTANCE;
                }
                final ?? r13 = new UserCallback() { // from class: com.tmall.campus.community.CommunityUserUtils$checkUserStatus$userCallback$1
                    @Override // com.tmall.campus.user.UserCallback
                    public void callback(boolean result) {
                        if (result) {
                            CommunityUserUtils.INSTANCE.checkTBBindStatus(fragmentActivity2, wVCallBackContext, function02);
                            return;
                        }
                        WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                        if (wVCallBackContext2 != null) {
                            WindVaneExtensionsKt.safeError(wVCallBackContext2, "HY_FAILED", Resource.getString(R$string.error_user_not_login), "USER_UNCERTIFIED");
                        }
                    }
                };
                UserCenter userCenter2 = UserCenter.INSTANCE;
                userCenter2.registerUserUpdateHandler(r13);
                userCenter2.registerActionHandler(LoginAction.NOTIFY_LOGIN_CANCEL, new Function0<Unit>() { // from class: com.tmall.campus.community.CommunityUserUtils.checkUserStatus.2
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
                        UserCenter.INSTANCE.unregisterUserUpdateHandler(r13);
                    }
                });
                c215731.L$0 = null;
                c215731.L$1 = null;
                c215731.L$2 = null;
                c215731.label = 4;
                if (userCenter2.startLogin(c215731) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            function02 = (Function0) c215731.L$3;
            wVCallBackContext = (WVCallBackContext) c215731.L$2;
            fragmentActivity2 = (FragmentActivity) c215731.L$1;
            communityUserUtils = (CommunityUserUtils) c215731.L$0;
            ResultKt.throwOnFailure(objIsLogin);
            if (!((Boolean) objIsLogin).booleanValue() && !UserCenter.INSTANCE.isBindTB()) {
                communityUserUtils.showBindTipDialog(fragmentActivity2, wVCallBackContext, function02);
                return Unit.INSTANCE;
            }
            UserCenter userCenter3 = UserCenter.INSTANCE;
            c215731.L$0 = fragmentActivity2;
            c215731.L$1 = wVCallBackContext;
            c215731.L$2 = function02;
            c215731.L$3 = null;
            c215731.label = 3;
            objIsLogin = userCenter3.isLogin(c215731);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) objIsLogin).booleanValue()) {
            }
        }
        if (((Boolean) objIsLogin).booleanValue() && UserCenter.INSTANCE.isBindTB()) {
            communityUserUtils.checkAuthentication(fragmentActivity, wVCallBackContext, function0);
            return Unit.INSTANCE;
        }
        UserCenter userCenter4 = UserCenter.INSTANCE;
        c215731.L$0 = communityUserUtils;
        c215731.L$1 = fragmentActivity;
        c215731.L$2 = wVCallBackContext;
        c215731.L$3 = function0;
        c215731.label = 2;
        objIsLogin = userCenter4.isLogin(c215731);
        if (objIsLogin == coroutine_suspended) {
            return coroutine_suspended;
        }
        Function0<Unit> function03 = function0;
        fragmentActivity2 = fragmentActivity;
        function02 = function03;
        if (!((Boolean) objIsLogin).booleanValue()) {
        }
        UserCenter userCenter32 = UserCenter.INSTANCE;
        c215731.L$0 = fragmentActivity2;
        c215731.L$1 = wVCallBackContext;
        c215731.L$2 = function02;
        c215731.L$3 = null;
        c215731.label = 3;
        objIsLogin = userCenter32.isLogin(c215731);
        if (objIsLogin == coroutine_suspended) {
        }
        if (((Boolean) objIsLogin).booleanValue()) {
        }
    }

    public final void checkTBBindStatus(@NotNull FragmentActivity activity, @Nullable WVCallBackContext callback, @Nullable Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!UserCenter.INSTANCE.isBindTB()) {
            showBindTipDialog(activity, callback, action);
        } else {
            checkAuthentication(activity, callback, action);
        }
    }

    public final void showBindTipDialog(@NotNull final FragmentActivity activity, @Nullable final WVCallBackContext callback, @Nullable final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ConfirmDialog onDismissListener = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(com.tmall.campus.user.R$string.user_bind_taobao_title), Resource.getString(com.tmall.campus.user.R$string.user_bind_taobao_content), Resource.getString(com.tmall.campus.user.R$string.user_to_bind), Resource.getString(com.tmall.campus.user.R$string.user_cancel)).setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.CommunityUserUtils$showBindTipDialog$dialog$1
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
                    UserCenter userCenter = UserCenter.INSTANCE;
                    final FragmentActivity fragmentActivity = activity;
                    final WVCallBackContext wVCallBackContext = callback;
                    final Function0<Unit> function0 = action;
                    userCenter.bindTaoBao(fragmentActivity, new Function2<Integer, String, Unit>() { // from class: com.tmall.campus.community.CommunityUserUtils$showBindTipDialog$dialog$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                            if (i == 0) {
                                CommunityUserUtils.INSTANCE.checkAuthentication(fragmentActivity, wVCallBackContext, function0);
                                return;
                            }
                            WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                            if (wVCallBackContext2 != null) {
                                WindVaneExtensionsKt.safeError(wVCallBackContext2, "HY_FAILED", Resource.getString(R$string.error_user_tb_unbind), "USER_UNCERTIFIED");
                            }
                        }
                    });
                }
            }
        });
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onDismissListener.show(supportFragmentManager, (String) null);
    }

    public static /* synthetic */ void checkAuthentication$default(CommunityUserUtils communityUserUtils, FragmentActivity fragmentActivity, WVCallBackContext wVCallBackContext, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            wVCallBackContext = null;
        }
        communityUserUtils.checkAuthentication(fragmentActivity, wVCallBackContext, function0);
    }

    public final void checkAuthentication(@NotNull FragmentActivity activity, @Nullable WVCallBackContext callback, @Nullable Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        UserCenter userCenter = UserCenter.INSTANCE;
        String studentAuthStatus = userCenter.getStudentAuthStatus();
        if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.NOT_AUTHENTICATE.getValue()) || Intrinsics.areEqual(studentAuthStatus, AuthStatus.AUTHENTICATE_FAILED.getValue()) || Intrinsics.areEqual(studentAuthStatus, AuthStatus.AUTH_EXPIRE.getValue())) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, "HY_FAILED", Resource.getString(R$string.error_user_uncertified), "USER_UNCERTIFIED");
            }
            if (isInNewStudentAuthWay()) {
                CertificationResult value = userCenter.getCommunityUserAuthInfo().getValue();
                if (value != null) {
                    CommunityUtils.INSTANCE.showStudentAuthDialog(value, activity);
                    return;
                }
                return;
            }
            GuideAuthenticationBottomDialog guideAuthenticationBottomDialogNewInstance = GuideAuthenticationBottomDialog.INSTANCE.newInstance(Resource.getString(com.tmall.campus.p1499ui.R$string.guided_authentication_title));
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            guideAuthenticationBottomDialogNewInstance.show(supportFragmentManager, (String) null);
            return;
        }
        if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.UNDER_REVIEW.getValue())) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, "HY_FAILED", Resource.getString(R$string.error_user_uncertified), "USER_UNCERTIFIED");
            }
            ToastUtils.showToast$default(Resource.getString(R$string.authenticate_under_review), 0, 2, null);
        } else if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.AUTHENTICATED.getValue())) {
            String studentCampus = userCenter.getStudentCampus();
            if (studentCampus == null || StringsKt__StringsJVMKt.isBlank(studentCampus)) {
                if (callback != null) {
                    WindVaneExtensionsKt.safeError(callback, "HY_FAILED", Resource.getString(R$string.error_user_uncertified), "USER_UNCERTIFIED");
                }
                showAuthExpiredDialog(activity);
            } else if (action != null) {
                action.invoke();
            }
        }
    }

    public final void showAuthExpiredDialog(@NotNull final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final ChatLimitBottomDialog chatLimitBottomDialogNewInstance = ChatLimitBottomDialog.INSTANCE.newInstance(Resource.getString(com.tmall.campus.messager.R$string.student_auth_expired), Resource.getString(com.tmall.campus.messager.R$string.student_auth_expired_tooltip), com.tmall.campus.p1499ui.R$drawable.ic_auth_expired, Resource.getString(com.tmall.campus.messager.R$string.btn_customer_service));
        chatLimitBottomDialogNewInstance.setOnJumpClickListener(new Function0<Unit>() { // from class: com.tmall.campus.community.CommunityUserUtils.showAuthExpiredDialog.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_zdz_homepage", BlockEnum.POST_AUTHENTICATION_EXPIRED.getBlock(), null, 4, null);
                RouterExtensionsKt.openWebViewUrl((Activity) activity, LocalUrlConfig.getFeedbackUrl$default(LocalUrlConfig.INSTANCE, null, 1, null));
                chatLimitBottomDialogNewInstance.dismiss();
            }
        });
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        chatLimitBottomDialogNewInstance.show(supportFragmentManager, "AuthExpired");
    }

    public final boolean isInNewStudentAuthWay() {
        CertificationResult value = UserCenter.INSTANCE.getCommunityUserAuthInfo().getValue();
        if (value != null) {
            return Intrinsics.areEqual(value.getBootstrapAuthentication(), Boolean.TRUE);
        }
        return false;
    }
}
