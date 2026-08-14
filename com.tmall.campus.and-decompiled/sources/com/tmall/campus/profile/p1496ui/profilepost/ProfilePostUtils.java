package com.tmall.campus.profile.p1496ui.profilepost;

import android.app.Activity;
import android.content.Context;
import android.media.MediaMetadataRetriever;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ali.user.mobile.app.constant.UTConstant;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.asm.Opcodes;
import com.bykv.p828vk.component.ttvideo.player.MediaFormat;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.ResponseException;
import com.tmall.campus.fileuploader.FileUploader;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.bean.CommentOnResult;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ChatLimitBottomDialog;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.GuideAuthenticationBottomDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.profile.api.ProfileApiService;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.R$string;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ToastUtils;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfilePostUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fJ\u001e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fJJ\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b0\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J,\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010 \u001a\u0004\u0018\u00010\u00132\b\u0010!\u001a\u0004\u0018\u00010\"J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001e\u0010$\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fJ&\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001b2\u0006\u0010&\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010'J2\u0010(\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010)\u001a\u00020*2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fH\u0086@¢\u0006\u0002\u0010+R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/ProfilePostUtils;", "", "()V", "profileAPIService", "Lcom/tmall/campus/profile/api/ProfileApiService;", "kotlin.jvm.PlatformType", "getProfileAPIService", "()Lcom/tmall/campus/profile/api/ProfileApiService;", "profileAPIService$delegate", "Lkotlin/Lazy;", "checkAuthentication", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "action", "Lkotlin/Function0;", "checkTBBindStatus", "commentOnPostToServer", "postId", "", "content", "voiceFilePath", "mentionList", "listener", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAudioInfo", "", "filePath", "goPostDetail", AtomString.ATOM_EXT_context, "Landroid/content/Context;", AppManifest.OfflineResource.PRELOAD_STRATEGY, "data", "Lcom/tmall/campus/ui/bean/PostInfo;", "showAuthExpiredDialog", "showBindTipDialog", "uploadAudioFile", "audioFilePath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyAllProcess", "isExecuteAfterLogin", "", "(Landroidx/fragment/app/FragmentActivity;ZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nProfilePostUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePostUtils.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1#2:237\n*E\n"})
public final class ProfilePostUtils {

    @NotNull
    public static final ProfilePostUtils INSTANCE = new ProfilePostUtils();

    /* JADX INFO: renamed from: profileAPIService$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy profileAPIService = LazyKt__LazyJVMKt.lazy(new Function0<ProfileApiService>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostUtils$profileAPIService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ProfileApiService invoke() {
            return (ProfileApiService) APICenter.get().create(ProfileApiService.class);
        }
    });

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostUtils$commentOnPostToServer$1 */
    /* JADX INFO: compiled from: ProfilePostUtils.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostUtils", m86453f = "ProfilePostUtils.kt", m86454i = {0, 0, 0, 0, 0, 0, 1}, m86455l = {157, Opcodes.RET}, m86456m = "commentOnPostToServer", m86457n = {"postId", "content", "mentionList", "listener", "mediaType", "mediaListStr", "listener"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0"})
    public static final class C227701 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C227701(Continuation<? super C227701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfilePostUtils.this.commentOnPostToServer(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostUtils$verifyAllProcess$1 */
    /* JADX INFO: compiled from: ProfilePostUtils.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostUtils", m86453f = "ProfilePostUtils.kt", m86454i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2}, m86455l = {51, 55, 59, 71}, m86456m = "verifyAllProcess", m86457n = {"this", "activity", "action", UTConstant.CustomEvent.UT_LOGIN_ACTION, "this", "activity", "action", UTConstant.CustomEvent.UT_LOGIN_ACTION, "activity", UTConstant.CustomEvent.UT_LOGIN_ACTION}, m86458s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    public static final class C227741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C227741(Continuation<? super C227741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfilePostUtils.this.verifyAllProcess(null, false, null, this);
        }
    }

    public final ProfileApiService getProfileAPIService() {
        return (ProfileApiService) profileAPIService.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.tmall.campus.profile.ui.profilepost.ProfilePostUtils$verifyAllProcess$userCallback$1, com.tmall.campus.user.UserCallback] */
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
    public final Object verifyAllProcess(@NotNull FragmentActivity fragmentActivity, boolean z, @Nullable Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) {
        C227741 c227741;
        Function0<Unit> function02;
        ProfilePostUtils profilePostUtils;
        final FragmentActivity fragmentActivity2;
        final Function0<Unit> function03;
        if (continuation instanceof C227741) {
            c227741 = (C227741) continuation;
            int i = c227741.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c227741.label = i - Integer.MIN_VALUE;
            } else {
                c227741 = new C227741(continuation);
            }
        }
        Object objIsLogin = c227741.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c227741.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsLogin);
            function02 = z ? function0 : null;
            UserCenter userCenter = UserCenter.INSTANCE;
            c227741.L$0 = this;
            c227741.L$1 = fragmentActivity;
            c227741.L$2 = function0;
            c227741.L$3 = function02;
            c227741.label = 1;
            objIsLogin = userCenter.isLogin(c227741);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            profilePostUtils = this;
        } else if (i2 == 1) {
            Function0<Unit> function04 = (Function0) c227741.L$3;
            function0 = (Function0) c227741.L$2;
            FragmentActivity fragmentActivity3 = (FragmentActivity) c227741.L$1;
            profilePostUtils = (ProfilePostUtils) c227741.L$0;
            ResultKt.throwOnFailure(objIsLogin);
            function02 = function04;
            fragmentActivity = fragmentActivity3;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objIsLogin);
                    return Unit.INSTANCE;
                }
                function03 = (Function0) c227741.L$1;
                fragmentActivity2 = (FragmentActivity) c227741.L$0;
                ResultKt.throwOnFailure(objIsLogin);
                if (((Boolean) objIsLogin).booleanValue()) {
                    return Unit.INSTANCE;
                }
                final ?? r12 = new UserCallback() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostUtils$verifyAllProcess$userCallback$1
                    @Override // com.tmall.campus.user.UserCallback
                    public void callback(boolean result) {
                        if (result) {
                            ProfilePostUtils.INSTANCE.checkTBBindStatus(fragmentActivity2, function03);
                        }
                    }
                };
                UserCenter userCenter2 = UserCenter.INSTANCE;
                userCenter2.registerUserUpdateHandler(r12);
                userCenter2.registerActionHandler(LoginAction.NOTIFY_LOGIN_CANCEL, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostUtils.verifyAllProcess.2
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
                        UserCenter.INSTANCE.unregisterUserUpdateHandler(r12);
                    }
                });
                c227741.L$0 = null;
                c227741.L$1 = null;
                c227741.label = 4;
                if (userCenter2.startLogin(c227741) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            function03 = (Function0) c227741.L$3;
            Function0<Unit> function05 = (Function0) c227741.L$2;
            FragmentActivity fragmentActivity4 = (FragmentActivity) c227741.L$1;
            profilePostUtils = (ProfilePostUtils) c227741.L$0;
            ResultKt.throwOnFailure(objIsLogin);
            function0 = function05;
            fragmentActivity2 = fragmentActivity4;
            if (!((Boolean) objIsLogin).booleanValue() && !UserCenter.INSTANCE.isBindTB()) {
                profilePostUtils.showBindTipDialog(fragmentActivity2, function0);
                return Unit.INSTANCE;
            }
            UserCenter userCenter3 = UserCenter.INSTANCE;
            c227741.L$0 = fragmentActivity2;
            c227741.L$1 = function03;
            c227741.L$2 = null;
            c227741.L$3 = null;
            c227741.label = 3;
            objIsLogin = userCenter3.isLogin(c227741);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) objIsLogin).booleanValue()) {
            }
        }
        if (((Boolean) objIsLogin).booleanValue() && UserCenter.INSTANCE.isBindTB()) {
            profilePostUtils.checkAuthentication(fragmentActivity, function0);
            return Unit.INSTANCE;
        }
        UserCenter userCenter4 = UserCenter.INSTANCE;
        c227741.L$0 = profilePostUtils;
        c227741.L$1 = fragmentActivity;
        c227741.L$2 = function0;
        c227741.L$3 = function02;
        c227741.label = 2;
        objIsLogin = userCenter4.isLogin(c227741);
        if (objIsLogin == coroutine_suspended) {
            return coroutine_suspended;
        }
        Function0<Unit> function06 = function02;
        fragmentActivity2 = fragmentActivity;
        function03 = function06;
        if (!((Boolean) objIsLogin).booleanValue()) {
        }
        UserCenter userCenter32 = UserCenter.INSTANCE;
        c227741.L$0 = fragmentActivity2;
        c227741.L$1 = function03;
        c227741.L$2 = null;
        c227741.L$3 = null;
        c227741.label = 3;
        objIsLogin = userCenter32.isLogin(c227741);
        if (objIsLogin == coroutine_suspended) {
        }
        if (((Boolean) objIsLogin).booleanValue()) {
        }
    }

    public final void checkTBBindStatus(@NotNull FragmentActivity activity, @Nullable Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!UserCenter.INSTANCE.isBindTB()) {
            showBindTipDialog(activity, action);
        } else {
            checkAuthentication(activity, action);
        }
    }

    public final void showBindTipDialog(@NotNull final FragmentActivity activity, @Nullable final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ConfirmDialog onDismissListener = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.user_bind_taobao_title), Resource.getString(R$string.user_bind_taobao_content), Resource.getString(R$string.user_to_bind), Resource.getString(R$string.user_cancel)).setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostUtils$showBindTipDialog$dialog$1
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
                    final Function0<Unit> function0 = action;
                    userCenter.bindTaoBao(fragmentActivity, new Function2<Integer, String, Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostUtils$showBindTipDialog$dialog$1.1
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
                                ProfilePostUtils.INSTANCE.checkAuthentication(fragmentActivity, function0);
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

    public final void checkAuthentication(@NotNull FragmentActivity activity, @Nullable Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        UserCenter userCenter = UserCenter.INSTANCE;
        String studentAuthStatus = userCenter.getStudentAuthStatus();
        if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.NOT_AUTHENTICATE.getValue()) || Intrinsics.areEqual(studentAuthStatus, AuthStatus.AUTHENTICATE_FAILED.getValue()) || Intrinsics.areEqual(studentAuthStatus, AuthStatus.AUTH_EXPIRE.getValue())) {
            GuideAuthenticationBottomDialog guideAuthenticationBottomDialogNewInstance = GuideAuthenticationBottomDialog.INSTANCE.newInstance(Resource.getString(com.tmall.campus.p1499ui.R$string.guided_authentication_title));
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            guideAuthenticationBottomDialogNewInstance.show(supportFragmentManager, (String) null);
            return;
        }
        if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.UNDER_REVIEW.getValue())) {
            ToastUtils.showToast$default(Resource.getString(com.tmall.campus.messager.R$string.authenticate_under_review), 0, 2, null);
            return;
        }
        if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.AUTHENTICATED.getValue())) {
            String studentCampus = userCenter.getStudentCampus();
            if (studentCampus == null || StringsKt__StringsJVMKt.isBlank(studentCampus)) {
                showAuthExpiredDialog(activity);
            } else if (action != null) {
                action.invoke();
            }
        }
    }

    public final void showAuthExpiredDialog(final FragmentActivity activity) {
        final ChatLimitBottomDialog chatLimitBottomDialogNewInstance = ChatLimitBottomDialog.INSTANCE.newInstance(Resource.getString(com.tmall.campus.messager.R$string.student_auth_expired), Resource.getString(com.tmall.campus.messager.R$string.student_auth_expired_tooltip), R$drawable.ic_auth_expired, Resource.getString(com.tmall.campus.messager.R$string.btn_customer_service));
        chatLimitBottomDialogNewInstance.setOnJumpClickListener(new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.ProfilePostUtils.showAuthExpiredDialog.1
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

    public final void goPostDetail(@NotNull Context context, @Nullable String postId, @Nullable String preload, @Nullable PostInfo data) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (postId == null) {
            return;
        }
        ((Request) ((Request) ((Request) DRouter.build("/post/detail").putExtra("postId", postId)).putExtra(AppManifest.OfflineResource.PRELOAD_STRATEGY, preload)).putExtra("postInfo", data)).start(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0122 A[Catch: ResponseException -> 0x0039, Exception -> 0x0126, TRY_LEAVE, TryCatch #2 {ResponseException -> 0x0039, Exception -> 0x0126, blocks: (B:13:0x0034, B:42:0x0102, B:44:0x0106, B:46:0x010c, B:48:0x0113, B:50:0x0122, B:39:0x00e1), top: B:56:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r14v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10, types: [T, java.lang.String] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object commentOnPostToServer(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull Function1<? super String, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        C227701 c227701;
        Ref.ObjectRef objectRef;
        String str5;
        String str6;
        String str7;
        Function1<? super String, Unit> function12;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Function1<? super String, Unit> function13;
        Long longOrNull;
        CommentOnResult commentOnResult;
        String commentId;
        String commentId2;
        if (continuation instanceof C227701) {
            c227701 = (C227701) continuation;
            int i = c227701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c227701.label = i - Integer.MIN_VALUE;
            } else {
                c227701 = new C227701(continuation);
            }
        }
        Object objWithContext = c227701.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c227701.label;
        try {
        } catch (ResponseException e) {
            MtopResponseExtensionsKt.handleResponseException$default(e, null, 1, null);
        } catch (Exception unused) {
            ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            objectRef = new Ref.ObjectRef();
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            if (str3 != null && !StringsKt__StringsJVMKt.isBlank(str3)) {
                str5 = str;
                c227701.L$0 = str5;
                str6 = str2;
                c227701.L$1 = str6;
                str7 = str4;
                c227701.L$2 = str7;
                function12 = function1;
                c227701.L$3 = function12;
                c227701.L$4 = objectRef;
                c227701.L$5 = objectRef4;
                c227701.label = 1;
                Object objUploadAudioFile = uploadAudioFile(str3, c227701);
                if (objUploadAudioFile == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objWithContext = objUploadAudioFile;
                objectRef3 = objectRef4;
            } else {
                str5 = str;
                str6 = str2;
                str7 = str4;
                function12 = function1;
                objectRef2 = objectRef4;
                Ref.ObjectRef objectRef5 = objectRef;
                String str8 = str6;
                String str9 = str7;
                function13 = function12;
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str5);
                if (longOrNull != null) {
                    long jLongValue = longOrNull.longValue();
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    ProfilePostUtils$commentOnPostToServer$2$commentOnResult$1 profilePostUtils$commentOnPostToServer$2$commentOnResult$1 = new ProfilePostUtils$commentOnPostToServer$2$commentOnResult$1(jLongValue, str8, objectRef5, objectRef2, str9, null);
                    c227701.L$0 = function13;
                    c227701.L$1 = null;
                    c227701.L$2 = null;
                    c227701.L$3 = null;
                    c227701.L$4 = null;
                    c227701.L$5 = null;
                    c227701.label = 2;
                    objWithContext = BuildersKt.withContext(io2, profilePostUtils$commentOnPostToServer$2$commentOnResult$1, c227701);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    commentOnResult = (CommentOnResult) objWithContext;
                    if (commentOnResult != null) {
                        ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.comment_on_success), 0, 2, null);
                        commentId2 = commentOnResult.getCommentId();
                        if (commentId2 != null) {
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function13 = (Function1) c227701.L$0;
                ResultKt.throwOnFailure(objWithContext);
                commentOnResult = (CommentOnResult) objWithContext;
                if (commentOnResult != null && (commentId = commentOnResult.getCommentId()) != null && (!StringsKt__StringsJVMKt.isBlank(commentId))) {
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.comment_on_success), 0, 2, null);
                    commentId2 = commentOnResult.getCommentId();
                    if (commentId2 != null) {
                        function13.invoke(commentId2);
                    }
                }
                return Unit.INSTANCE;
            }
            objectRef3 = (Ref.ObjectRef) c227701.L$5;
            objectRef = (Ref.ObjectRef) c227701.L$4;
            Function1<? super String, Unit> function14 = (Function1) c227701.L$3;
            String str10 = (String) c227701.L$2;
            String str11 = (String) c227701.L$1;
            String str12 = (String) c227701.L$0;
            ResultKt.throwOnFailure(objWithContext);
            function12 = function14;
            str5 = str12;
            str7 = str10;
            str6 = str11;
        }
        Map map = (Map) objWithContext;
        if (map != null) {
            objectRef.element = CommunitySourceType.AUD.getType();
            objectRef3.element = JSON.toJSONString(CollectionsKt__CollectionsJVMKt.listOf(map));
            objectRef2 = objectRef3;
            Ref.ObjectRef objectRef52 = objectRef;
            String str82 = str6;
            String str92 = str7;
            function13 = function12;
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str5);
            if (longOrNull != null) {
            }
            return Unit.INSTANCE;
        }
        ToastUtils.showToast$default(Resource.getString(com.tmall.common.community.R$string.audio_upload_failed), 0, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostUtils$uploadAudioFile$2 */
    /* JADX INFO: compiled from: ProfilePostUtils.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001*\u00020\u0004H\u008a@"}, m86443d2 = {"<anonymous>", "", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostUtils$uploadAudioFile$2", m86453f = "ProfilePostUtils.kt", m86454i = {}, m86455l = {189}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227732 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends Object>>, Object> {
        final /* synthetic */ String $audioFilePath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227732(String str, Continuation<? super C227732> continuation) {
            super(2, continuation);
            this.$audioFilePath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C227732(this.$audioFilePath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Map<String, ? extends Object>> continuation) {
            return ((C227732) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FileUploader fileUploader = FileUploader.INSTANCE;
                String str = this.$audioFilePath;
                this.label = 1;
                obj = FileUploader.upload$default(fileUploader, str, false, false, null, this, 8, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            OssResult ossResult = (OssResult) obj;
            Map audioInfo = ProfilePostUtils.INSTANCE.getAudioInfo(this.$audioFilePath);
            String objectKey = ossResult != null ? ossResult.getObjectKey() : null;
            if (objectKey == null || StringsKt__StringsJVMKt.isBlank(objectKey) || audioInfo == null) {
                return null;
            }
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.m86450to("type", CommunitySourceType.AUD.getType());
            pairArr[1] = TuplesKt.m86450to("audioKey", ossResult != null ? ossResult.getObjectKey() : null);
            pairArr[2] = TuplesKt.m86450to("audioInfo", audioInfo);
            return MapsKt__MapsKt.mapOf(pairArr);
        }
    }

    public final Object uploadAudioFile(String str, Continuation<? super Map<String, ? extends Object>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C227732(str, null), continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:6|(8:43|7|(1:14)(1:11)|15|(1:20)(1:19)|21|(1:23)|24)|41|25|35) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map<String, String> getAudioInfo(String filePath) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        Integer intOrNull;
        Long longOrNull;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        mapMapOf = null;
        Map<String, String> mapMapOf = null;
        try {
        } catch (Exception unused) {
            mediaMetadataRetriever = null;
        } catch (Throwable th) {
            th = th;
        }
        if (!new File(filePath).exists()) {
            return null;
        }
        mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(filePath);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(12);
            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(9);
            long jLongValue = (strExtractMetadata2 == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strExtractMetadata2)) == null) ? 0L : longOrNull.longValue();
            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(20);
            int iIntValue = (strExtractMetadata3 == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strExtractMetadata3)) == null) ? 0 : intOrNull.intValue();
            Pair[] pairArr = new Pair[3];
            if (strExtractMetadata == null) {
                strExtractMetadata = "";
            }
            pairArr[0] = TuplesKt.m86450to("format", strExtractMetadata);
            pairArr[1] = TuplesKt.m86450to("duration", String.valueOf(MathKt__MathJVMKt.roundToInt(jLongValue / 1000.0d)));
            pairArr[2] = TuplesKt.m86450to(MediaFormat.KEY_BIT_RATE, String.valueOf(iIntValue));
            mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        } catch (Exception unused2) {
            if (mediaMetadataRetriever != null) {
            }
            return mapMapOf;
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
        mediaMetadataRetriever.release();
        return mapMapOf;
        if (mediaMetadataRetriever != null) {
            mediaMetadataRetriever.release();
        }
        return mapMapOf;
    }
}
