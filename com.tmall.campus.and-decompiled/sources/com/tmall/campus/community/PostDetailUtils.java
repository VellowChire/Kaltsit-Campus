package com.tmall.campus.community;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ali.user.mobile.app.constant.UTConstant;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.ResponseException;
import com.tmall.campus.community.api.CommunityApiService;
import com.tmall.campus.community.post.bean.PublicOrDeleteResult;
import com.tmall.campus.messager.Messager;
import com.tmall.campus.p1499ui.bean.CommentOnResult;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.PostOperate;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.UnsupportedEncodingException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostDetailUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jj\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000b0\u0016H\u0086@¢\u0006\u0002\u0010\u0018J,\u0010\u0019\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ0\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010\f\u001a\u00020\u00102\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010&H\u0002J,\u0010'\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010(\u001a\u0004\u0018\u00010\r2\b\u0010)\u001a\u0004\u0018\u00010\u001eJ0\u0010*\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010+\u001a\u00020,2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\"\u0010-\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\rJ5\u0010.\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\u0010\f\u001a\u0004\u0018\u00010\u00102\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010&¢\u0006\u0002\u0010/J\u0010\u00100\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\"J2\u00101\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u00102\u001a\u00020,2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010&H\u0086@¢\u0006\u0002\u00103J*\u00104\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020,2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010&H\u0086@¢\u0006\u0002\u00105R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u00066"}, m86443d2 = {"Lcom/tmall/campus/community/PostDetailUtils;", "", "()V", "communityApiService", "Lcom/tmall/campus/community/api/CommunityApiService;", "kotlin.jvm.PlatformType", "getCommunityApiService", "()Lcom/tmall/campus/community/api/CommunityApiService;", "communityApiService$delegate", "Lkotlin/Lazy;", "commentOnPostToServer", "", "postId", "", "content", "parentCommentId", "", "refCommentId", "mediaType", "mediaListStr", "mentionList", "listener", "Lkotlin/Function1;", "Lcom/tmall/campus/ui/bean/CommentOnResult;", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doChat", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "userId", "postInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "(Landroid/content/Context;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doPublicOrDelete", "activity", "Landroidx/fragment/app/FragmentActivity;", "operate", "Lcom/tmall/campus/ui/enums/PostOperate;", "action", "Lkotlin/Function0;", "goPostDetail", AppManifest.OfflineResource.PRELOAD_STRATEGY, "data", "goProfilePostPage", "isOneself", "", "reportUserPost", "showPublicOrDeleteDialog", "(Landroidx/fragment/app/FragmentActivity;Lcom/tmall/campus/ui/enums/PostOperate;Ljava/lang/Long;Lkotlin/jvm/functions/Function0;)V", "showUpgrade", "verifyAllProcess", "isExecuteAfterLogin", "(Landroidx/fragment/app/FragmentActivity;ZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyLogin", "(ZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PostDetailUtils {

    @NotNull
    public static final PostDetailUtils INSTANCE = new PostDetailUtils();

    /* JADX INFO: renamed from: communityApiService$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy communityApiService = LazyKt__LazyJVMKt.lazy(new Function0<CommunityApiService>() { // from class: com.tmall.campus.community.PostDetailUtils$communityApiService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CommunityApiService invoke() {
            return (CommunityApiService) APICenter.get().create(CommunityApiService.class);
        }
    });

    /* JADX INFO: renamed from: com.tmall.campus.community.PostDetailUtils$commentOnPostToServer$1 */
    /* JADX INFO: compiled from: PostDetailUtils.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.PostDetailUtils", m86453f = "PostDetailUtils.kt", m86454i = {0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS}, m86456m = "commentOnPostToServer", m86457n = {"listener", "parentCommentId"}, m86458s = {"L$0", "J$0"})
    public static final class C215821 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C215821(Continuation<? super C215821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostDetailUtils.this.commentOnPostToServer(null, null, 0L, 0L, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.PostDetailUtils$verifyAllProcess$1 */
    /* JADX INFO: compiled from: PostDetailUtils.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.PostDetailUtils", m86453f = "PostDetailUtils.kt", m86454i = {0, 0, 0, 1, 1, 1, 2, 2}, m86455l = {64, 68, 72, 84}, m86456m = "verifyAllProcess", m86457n = {"activity", "action", UTConstant.CustomEvent.UT_LOGIN_ACTION, "activity", "action", UTConstant.CustomEvent.UT_LOGIN_ACTION, "activity", UTConstant.CustomEvent.UT_LOGIN_ACTION}, m86458s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"})
    public static final class C215841 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C215841(Continuation<? super C215841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostDetailUtils.this.verifyAllProcess(null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.PostDetailUtils$verifyLogin$1 */
    /* JADX INFO: compiled from: PostDetailUtils.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.PostDetailUtils", m86453f = "PostDetailUtils.kt", m86454i = {0}, m86455l = {94, 108}, m86456m = "verifyLogin", m86457n = {UTConstant.CustomEvent.UT_LOGIN_ACTION}, m86458s = {"L$0"})
    public static final class C215861 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C215861(Continuation<? super C215861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostDetailUtils.this.verifyLogin(false, null, this);
        }
    }

    public final CommunityApiService getCommunityApiService() {
        return (CommunityApiService) communityApiService.getValue();
    }

    public static /* synthetic */ Object doChat$default(PostDetailUtils postDetailUtils, Context context, String str, PostInfo postInfo, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            postInfo = null;
        }
        return postDetailUtils.doChat(context, str, postInfo, continuation);
    }

    @Nullable
    public final Object doChat(@Nullable Context context, @NotNull String str, @Nullable PostInfo postInfo, @NotNull Continuation<? super Unit> continuation) throws UnsupportedEncodingException {
        String strDecryptUserId = DecryptUtil.INSTANCE.decryptUserId(str);
        if (strDecryptUserId == null || StringsKt__StringsJVMKt.isBlank(strDecryptUserId)) {
            ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
            return Unit.INSTANCE;
        }
        Object objCreateSession = Messager.INSTANCE.createSession(context, strDecryptUserId, postInfo, continuation);
        return objCreateSession == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCreateSession : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object verifyAllProcess$default(PostDetailUtils postDetailUtils, FragmentActivity fragmentActivity, boolean z, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        return postDetailUtils.verifyAllProcess(fragmentActivity, z, function0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.tmall.campus.community.PostDetailUtils$verifyAllProcess$userCallback$1, com.tmall.campus.user.UserCallback] */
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
        C215841 c215841;
        Function0<Unit> function02;
        final FragmentActivity fragmentActivity2;
        final Function0<Unit> function03;
        if (continuation instanceof C215841) {
            c215841 = (C215841) continuation;
            int i = c215841.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c215841.label = i - Integer.MIN_VALUE;
            } else {
                c215841 = new C215841(continuation);
            }
        }
        Object objIsLogin = c215841.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c215841.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsLogin);
            function02 = z ? function0 : null;
            UserCenter userCenter = UserCenter.INSTANCE;
            c215841.L$0 = fragmentActivity;
            c215841.L$1 = function0;
            c215841.L$2 = function02;
            c215841.label = 1;
            objIsLogin = userCenter.isLogin(c215841);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 == 1) {
            Function0<Unit> function04 = (Function0) c215841.L$2;
            function0 = (Function0) c215841.L$1;
            FragmentActivity fragmentActivity3 = (FragmentActivity) c215841.L$0;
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
                function03 = (Function0) c215841.L$1;
                fragmentActivity2 = (FragmentActivity) c215841.L$0;
                ResultKt.throwOnFailure(objIsLogin);
                if (((Boolean) objIsLogin).booleanValue()) {
                    return Unit.INSTANCE;
                }
                final ?? r12 = new UserCallback() { // from class: com.tmall.campus.community.PostDetailUtils$verifyAllProcess$userCallback$1
                    @Override // com.tmall.campus.user.UserCallback
                    public void callback(boolean result) {
                        if (result) {
                            CommunityUserUtils.INSTANCE.checkTBBindStatus(fragmentActivity2, null, function03);
                        }
                    }
                };
                UserCenter userCenter2 = UserCenter.INSTANCE;
                userCenter2.registerUserUpdateHandler(r12);
                userCenter2.registerActionHandler(LoginAction.NOTIFY_LOGIN_CANCEL, new Function0<Unit>() { // from class: com.tmall.campus.community.PostDetailUtils.verifyAllProcess.2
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
                c215841.L$0 = null;
                c215841.L$1 = null;
                c215841.label = 4;
                if (userCenter2.startLogin(c215841) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            function03 = (Function0) c215841.L$2;
            Function0<Unit> function05 = (Function0) c215841.L$1;
            FragmentActivity fragmentActivity4 = (FragmentActivity) c215841.L$0;
            ResultKt.throwOnFailure(objIsLogin);
            function0 = function05;
            fragmentActivity2 = fragmentActivity4;
            if (!((Boolean) objIsLogin).booleanValue() && !UserCenter.INSTANCE.isBindTB()) {
                CommunityUserUtils.INSTANCE.showBindTipDialog(fragmentActivity2, null, function0);
                return Unit.INSTANCE;
            }
            UserCenter userCenter3 = UserCenter.INSTANCE;
            c215841.L$0 = fragmentActivity2;
            c215841.L$1 = function03;
            c215841.L$2 = null;
            c215841.label = 3;
            objIsLogin = userCenter3.isLogin(c215841);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) objIsLogin).booleanValue()) {
            }
        }
        if (((Boolean) objIsLogin).booleanValue() && UserCenter.INSTANCE.isBindTB()) {
            CommunityUserUtils.INSTANCE.checkAuthentication(fragmentActivity, null, function0);
            return Unit.INSTANCE;
        }
        UserCenter userCenter4 = UserCenter.INSTANCE;
        c215841.L$0 = fragmentActivity;
        c215841.L$1 = function0;
        c215841.L$2 = function02;
        c215841.label = 2;
        objIsLogin = userCenter4.isLogin(c215841);
        if (objIsLogin == coroutine_suspended) {
            return coroutine_suspended;
        }
        Function0<Unit> function06 = function02;
        fragmentActivity2 = fragmentActivity;
        function03 = function06;
        if (!((Boolean) objIsLogin).booleanValue()) {
        }
        UserCenter userCenter32 = UserCenter.INSTANCE;
        c215841.L$0 = fragmentActivity2;
        c215841.L$1 = function03;
        c215841.L$2 = null;
        c215841.label = 3;
        objIsLogin = userCenter32.isLogin(c215841);
        if (objIsLogin == coroutine_suspended) {
        }
        if (((Boolean) objIsLogin).booleanValue()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.tmall.campus.community.PostDetailUtils$verifyLogin$userCallback$1, com.tmall.campus.user.UserCallback] */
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
    public final Object verifyLogin(boolean z, @Nullable Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) {
        C215861 c215861;
        final Function0<Unit> function02;
        if (continuation instanceof C215861) {
            c215861 = (C215861) continuation;
            int i = c215861.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c215861.label = i - Integer.MIN_VALUE;
            } else {
                c215861 = new C215861(continuation);
            }
        }
        Object objIsLogin = c215861.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c215861.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsLogin);
            if (!z) {
                function0 = null;
            }
            UserCenter userCenter = UserCenter.INSTANCE;
            c215861.L$0 = function0;
            c215861.label = 1;
            objIsLogin = userCenter.isLogin(c215861);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            function02 = function0;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objIsLogin);
                return Unit.INSTANCE;
            }
            function02 = (Function0) c215861.L$0;
            ResultKt.throwOnFailure(objIsLogin);
        }
        if (!((Boolean) objIsLogin).booleanValue()) {
            final ?? r8 = new UserCallback() { // from class: com.tmall.campus.community.PostDetailUtils$verifyLogin$userCallback$1
                @Override // com.tmall.campus.user.UserCallback
                public void callback(boolean result) {
                    Function0<Unit> function03;
                    if (!result || (function03 = function02) == null) {
                        return;
                    }
                    function03.invoke();
                }
            };
            UserCenter userCenter2 = UserCenter.INSTANCE;
            userCenter2.registerUserUpdateHandler(r8);
            userCenter2.registerActionHandler(LoginAction.NOTIFY_LOGIN_CANCEL, new Function0<Unit>() { // from class: com.tmall.campus.community.PostDetailUtils.verifyLogin.2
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
                    UserCenter.INSTANCE.unregisterUserUpdateHandler(r8);
                }
            });
            c215861.L$0 = null;
            c215861.label = 2;
            if (userCenter2.startLogin(c215861) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (function02 != null) {
            function02.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object commentOnPostToServer(@NotNull String str, @NotNull String str2, long j, long j2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull Function1<? super CommentOnResult, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        C215821 c215821;
        Function1<? super CommentOnResult, Unit> function12;
        long j3;
        String commentId;
        if (continuation instanceof C215821) {
            c215821 = (C215821) continuation;
            int i = c215821.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c215821.label = i - Integer.MIN_VALUE;
            } else {
                c215821 = new C215821(continuation);
            }
        }
        Object objWithContext = c215821.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c215821.label;
        try {
        } catch (ResponseException e) {
            MtopResponseExtensionsKt.handleResponseException$default(e, null, 1, null);
        } catch (Exception unused) {
            ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            if (longOrNull != null) {
                long jLongValue = longOrNull.longValue();
                CoroutineDispatcher io2 = Dispatchers.getIO();
                PostDetailUtils$commentOnPostToServer$2$commentOnResult$1 postDetailUtils$commentOnPostToServer$2$commentOnResult$1 = new PostDetailUtils$commentOnPostToServer$2$commentOnResult$1(jLongValue, j, j2, str2, str3, str4, str5, null);
                function12 = function1;
                c215821.L$0 = function12;
                j3 = j;
                c215821.J$0 = j3;
                c215821.label = 1;
                objWithContext = BuildersKt.withContext(io2, postDetailUtils$commentOnPostToServer$2$commentOnResult$1, c215821);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long j4 = c215821.J$0;
        Function1<? super CommentOnResult, Unit> function13 = (Function1) c215821.L$0;
        ResultKt.throwOnFailure(objWithContext);
        function12 = function13;
        j3 = j4;
        CommentOnResult commentOnResult = (CommentOnResult) objWithContext;
        if (commentOnResult != null && (commentId = commentOnResult.getCommentId()) != null && (!StringsKt__StringsJVMKt.isBlank(commentId))) {
            ToastUtils.showToast$default(Resource.getString(j3 == 0 ? com.tmall.campus.p1499ui.R$string.comment_on_success : com.tmall.campus.p1499ui.R$string.reply_on_success), 0, 2, null);
            function12.invoke(commentOnResult);
        }
        return Unit.INSTANCE;
    }

    public final void showPublicOrDeleteDialog(@NotNull final FragmentActivity activity, @NotNull final PostOperate operate, @Nullable final Long postId, @Nullable final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(operate, "operate");
        if (postId == null) {
            return;
        }
        boolean z = operate == PostOperate.DELETE;
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(z ? com.tmall.campus.p1499ui.R$string.delete_dialog_title : com.tmall.campus.p1499ui.R$string.public_dialog_title), Resource.getString(z ? com.tmall.campus.p1499ui.R$string.delete_dialog_content : com.tmall.campus.p1499ui.R$string.public_dialog_content), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_positive_text), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_negative_text));
        normalConfirmDialogNewInstance.setContentGravity(17);
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.PostDetailUtils$showPublicOrDeleteDialog$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z2) {
                if (z2) {
                    PostDetailUtils.INSTANCE.doPublicOrDelete(activity, operate, postId.longValue(), action);
                }
            }
        });
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    public final void showUpgrade(@Nullable FragmentActivity activity) {
        FragmentManager supportFragmentManager;
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(com.tmall.campus.p1499ui.R$string.go_upgrade_title), Resource.getString(com.tmall.campus.p1499ui.R$string.go_upgrade_content), Resource.getString(com.tmall.campus.p1499ui.R$string.please_go_upgrade), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_negative_text));
        normalConfirmDialogNewInstance.setContentGravity(17);
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.PostDetailUtils$showUpgrade$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    DeviceUtils.goToAppMarket$default(DeviceUtils.INSTANCE, null, null, 3, null);
                }
            }
        });
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.PostDetailUtils$doPublicOrDelete$1 */
    /* JADX INFO: compiled from: PostDetailUtils.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.PostDetailUtils$doPublicOrDelete$1", m86453f = "PostDetailUtils.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostDetailUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailUtils.kt\ncom/tmall/campus/community/PostDetailUtils$doPublicOrDelete$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,223:1\n1#2:224\n*E\n"})
    public static final class C215831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $action;
        final /* synthetic */ boolean $isDelete;
        final /* synthetic */ long $postId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215831(Function0<Unit> function0, boolean z, long j, Continuation<? super C215831> continuation) {
            super(2, continuation);
            this.$action = function0;
            this.$isDelete = z;
            this.$postId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215831(this.$action, this.$isDelete, this.$postId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String result;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    PostDetailUtils$doPublicOrDelete$1$publicOrDeleteResult$1 postDetailUtils$doPublicOrDelete$1$publicOrDeleteResult$1 = new PostDetailUtils$doPublicOrDelete$1$publicOrDeleteResult$1(this.$isDelete, this.$postId, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io2, postDetailUtils$doPublicOrDelete$1$publicOrDeleteResult$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                PublicOrDeleteResult publicOrDeleteResult = (PublicOrDeleteResult) obj;
                if (publicOrDeleteResult != null && (result = publicOrDeleteResult.getResult()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(result), Boxing.boxBoolean(true))) {
                    Function0<Unit> function0 = this.$action;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                }
            } catch (Exception e) {
                String message = e.getMessage();
                if (message != null) {
                    ToastUtils.showToast$default(message, 0, 2, null);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void doPublicOrDelete(FragmentActivity activity, PostOperate operate, long postId, Function0<Unit> action) {
        CoroutineExtensionsKt.launch$default(activity, Dispatchers.getMain(), (CoroutineStart) null, new C215831(action, operate == PostOperate.DELETE, postId, null), 2, (Object) null);
    }

    public final void reportUserPost(@NotNull Context context, @Nullable String userId, @Nullable String postId) {
        String report_user_url;
        Intrinsics.checkNotNullParameter(context, "context");
        if (userId == null || StringsKt__StringsJVMKt.isBlank(userId) || postId == null || StringsKt__StringsJVMKt.isBlank(postId)) {
            return;
        }
        try {
            report_user_url = Uri.parse(LocalUrlConfig.INSTANCE.getREPORT_USER_URL()).buildUpon().appendQueryParameter("reportUserId", userId).appendQueryParameter("postId", postId).build().toString();
        } catch (Exception unused) {
            report_user_url = LocalUrlConfig.INSTANCE.getREPORT_USER_URL();
        }
        Intrinsics.checkNotNull(report_user_url);
        RouterExtensionsKt.openWebViewUrl(context, report_user_url);
    }

    public final void goPostDetail(@NotNull Context context, @Nullable String postId, @Nullable String preload, @Nullable PostInfo data) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (postId == null) {
            return;
        }
        ((Request) ((Request) ((Request) DRouter.build("/post/detail").putExtra("postId", postId)).putExtra(AppManifest.OfflineResource.PRELOAD_STRATEGY, preload)).putExtra("postInfo", data)).start(context);
    }

    public static /* synthetic */ void goProfilePostPage$default(PostDetailUtils postDetailUtils, Context context, boolean z, String str, PostInfo postInfo, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            postInfo = null;
        }
        postDetailUtils.goProfilePostPage(context, z, str, postInfo);
    }

    public final void goProfilePostPage(@Nullable Context context, boolean isOneself, @Nullable String userId, @Nullable PostInfo postInfo) {
        if (isOneself) {
            Request requestBuild = DRouter.build("/user/profile");
            if (context == null) {
                return;
            }
            requestBuild.start(context);
            return;
        }
        ((Request) ((Request) DRouter.build("/user/profile").putExtra("uid", userId)).putExtra("postInfo", postInfo)).start(context);
    }
}
