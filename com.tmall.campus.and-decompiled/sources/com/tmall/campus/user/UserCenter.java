package com.tmall.campus.user;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ali.user.mobile.base.UIBaseConstants;
import com.ali.user.mobile.helper.ActivityUIHelper;
import com.ali.user.open.service.impl.SessionManager;
import com.baidu.mobads.sdk.internal.C5718ay;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.Login;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.constants.LoginSceneConstants;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.user.biz.CertificationResult;
import com.tmall.campus.user.biz.PreferenceInfo;
import com.tmall.campus.user.biz.UserApiManager;
import com.tmall.campus.user.biz.UserDataSpace;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.user.biz.UserPreferenceInfo;
import com.tmall.campus.user.preference.CommonPreferences;
import com.tmall.campus.user.preference.UserPreferences;
import com.tmall.campus.user.ucc.UCCApiManger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserCenter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b{\u0010\u000eJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011j\u0002`\u0012¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0018\u001a\u00020\u00042\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0016j\u0002`\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001f\u0010\fJ\r\u0010 \u001a\u00020\u0002¢\u0006\u0004\b \u0010!J\"\u0010\"\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0086@¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b$\u0010\fJ&\u0010&\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0087@¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020\u0004H\u0000¢\u0006\u0004\b(\u0010\u000eJ\u0010\u0010*\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b*\u0010\fJ\r\u0010+\u001a\u00020\u0002¢\u0006\u0004\b+\u0010!J\u0018\u0010.\u001a\n -*\u0004\u0018\u00010,0,H\u0086@¢\u0006\u0004\b.\u0010\fJ\u0015\u0010/\u001a\n -*\u0004\u0018\u00010,0,¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00022\u0006\u00101\u001a\u00020,¢\u0006\u0004\b2\u00103J\u001d\u00106\u001a\u00020\u00042\u0006\u00105\u001a\u0002042\u0006\u00101\u001a\u00020,¢\u0006\u0004\b6\u00107J5\u0010;\u001a\u00020\u00042\u0006\u0010\b\u001a\u0002082\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u000209\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\u0004\u0012\u00020\u00040\u0016j\u0002`:¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0002¢\u0006\u0004\b=\u0010!J\r\u0010>\u001a\u00020\u0004¢\u0006\u0004\b>\u0010\u000eJ\u0018\u0010?\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b?\u0010\nJ\u0015\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0@¢\u0006\u0004\bB\u0010CJ\r\u0010E\u001a\u00020D¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020,¢\u0006\u0004\bG\u00100J\r\u0010H\u001a\u00020,¢\u0006\u0004\bH\u00100J\r\u0010I\u001a\u00020,¢\u0006\u0004\bI\u00100J\r\u0010J\u001a\u00020\u0002¢\u0006\u0004\bJ\u0010!J\r\u0010K\u001a\u00020\u0002¢\u0006\u0004\bK\u0010!J\r\u0010L\u001a\u00020\u0002¢\u0006\u0004\bL\u0010!J\u000f\u0010M\u001a\u0004\u0018\u00010,¢\u0006\u0004\bM\u00100J\u000f\u0010N\u001a\u0004\u0018\u00010,¢\u0006\u0004\bN\u00100J\u000f\u0010O\u001a\u0004\u0018\u00010,¢\u0006\u0004\bO\u00100J\u000f\u0010P\u001a\u0004\u0018\u00010,¢\u0006\u0004\bP\u00100J\u000f\u0010Q\u001a\u0004\u0018\u00010,¢\u0006\u0004\bQ\u00100J\u0015\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0R¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0R¢\u0006\u0004\bW\u0010UJ\u0015\u0010Y\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u0002¢\u0006\u0004\bY\u0010\u0006J\r\u0010Z\u001a\u00020\u0004¢\u0006\u0004\bZ\u0010\u000eJ\u0015\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0R¢\u0006\u0004\b\\\u0010UJ\u0015\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0R¢\u0006\u0004\b]\u0010UJ%\u0010a\u001a\u00020\u00042\u0006\u0010^\u001a\u00020,2\u0006\u0010_\u001a\u00020,2\u0006\u0010`\u001a\u00020\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010d\u001a\u0004\u0018\u00010c¢\u0006\u0004\bd\u0010eJ\r\u0010f\u001a\u00020\u0002¢\u0006\u0004\bf\u0010!J\r\u0010g\u001a\u00020\u0002¢\u0006\u0004\bg\u0010!J\r\u0010h\u001a\u00020\u0002¢\u0006\u0004\bh\u0010!R\"\u0010i\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bi\u0010!\"\u0004\bk\u0010\u0006R\"\u0010l\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010j\u001a\u0004\bm\u0010!\"\u0004\bn\u0010\u0006R\u0014\u0010p\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u001c\u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tRB\u0010v\u001a\"\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020u\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010\u0019¨\u0006|"}, m86443d2 = {"Lcom/tmall/campus/user/UserCenter;", "", "", "result", "", "fullLoginCallback", "(Z)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "doLogout", "(Landroidx/appcompat/app/AppCompatActivity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureLoginSDKInited", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "realLogin", "()V", "Lcom/taobao/login4android/broadcast/LoginAction;", "action", "Lkotlin/Function0;", "Lcom/tmall/campus/user/LoginActionHandler;", "handler", "registerActionHandler", "(Lcom/taobao/login4android/broadcast/LoginAction;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function2;", "Lcom/tmall/campus/user/LoginGlobalHandler;", "registerGlobalActionHandler", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/tmall/campus/user/UserCallback;", "callback", "registerUserUpdateHandler", "(Lcom/tmall/campus/user/UserCallback;)V", "unregisterUserUpdateHandler", "startLogin", "isTrustTBLogin", "()Z", "fullLogin", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/tmall/campus/user/UserCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "campusLogin", "isNeedConfirm", C5718ay.f21134b, "(ZLandroidx/appcompat/app/AppCompatActivity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tbLogout$campus_user_release", "tbLogout", "isLogin", "isLoginSync", "", "kotlin.jvm.PlatformType", "getUID", "getUIDSync", "()Ljava/lang/String;", "url", "isQRLoginUrl", "(Ljava/lang/String;)Z", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "qrLogin", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/app/Activity;", "", "Lcom/tmall/campus/user/ucc/PlatformBindCallback;", "bindTaoBao", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function2;)V", "checkBindTaoBao", "autoLoginSync", "deactivateAccount", "Landroidx/lifecycle/LiveData;", "Lcom/tmall/campus/user/biz/UserInfo;", "getUserLiveData", "()Landroidx/lifecycle/LiveData;", "Lkotlinx/coroutines/Job;", "updateUserInfoSilence", "()Lkotlinx/coroutines/Job;", "getOriginLoginPhone", "getDefaultAvatar", "getDefaultNick", "isBindTB", "isStudentAuthSuccess", "isStudentOrSeniorAuthed", "getStudentAuthStatus", "getSeniorStudentAuthStatus", "getStudentCampus", "getNickName", "getAvatarUrl", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/user/biz/UserPreferenceInfo;", "getUserRecommendStatusLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/user/biz/CertificationResult;", "getCommunityUserAuthInfo", "open", "updateRecommendStatus", "updateCommunityAuthInfo", "Lcom/tmall/campus/user/biz/PreferenceInfo;", "getAdvertisementLiveData", "getMobileNetPreferenceLiveData", "profileId", "profileKey", "profileValue", "updateCommonStatus", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/tmall/campus/user/biz/UserInfo$MemberInfo;", "getMemberInfo", "()Lcom/tmall/campus/user/biz/UserInfo$MemberInfo;", "isVip", "isSVip", "isInfoCompleted", "isSDKInited", "Z", "setSDKInited", "userLoginOp", "getUserLoginOp", "setUserLoginOp", "Ljava/util/concurrent/atomic/AtomicBoolean;", "fullLoginLock", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/Vector;", "fullLoginPendingCallback", "Ljava/util/Vector;", "Lkotlin/coroutines/Continuation;", "logoutInterceptor", "Lkotlin/jvm/functions/Function2;", "getLogoutInterceptor", "()Lkotlin/jvm/functions/Function2;", "setLogoutInterceptor", "<init>", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nUserCenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserCenter.kt\ncom/tmall/campus/user/UserCenter\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n314#2,11:346\n1855#3,2:357\n1#4:359\n*S KotlinDebug\n*F\n+ 1 UserCenter.kt\ncom/tmall/campus/user/UserCenter\n*L\n143#1:346,11\n159#1:357,2\n*E\n"})
public final class UserCenter {

    @NotNull
    public static final UserCenter INSTANCE = new UserCenter();

    @NotNull
    public static final AtomicBoolean fullLoginLock = new AtomicBoolean(false);

    @NotNull
    public static final Vector<UserCallback> fullLoginPendingCallback = new Vector<>();
    public static volatile boolean isSDKInited;

    @Nullable
    public static Function2<? super AppCompatActivity, ? super Continuation<? super Boolean>, ? extends Object> logoutInterceptor;
    public static volatile boolean userLoginOp;

    /* JADX INFO: renamed from: com.tmall.campus.user.UserCenter$deactivateAccount$1 */
    /* JADX INFO: compiled from: UserCenter.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.UserCenter", m86453f = "UserCenter.kt", m86454i = {0, 0}, m86455l = {263}, m86456m = "deactivateAccount", m86457n = {"this", "activity"}, m86458s = {"L$0", "L$1"})
    public static final class C229781 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C229781(Continuation<? super C229781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserCenter.this.deactivateAccount(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.UserCenter$ensureLoginSDKInited$1 */
    /* JADX INFO: compiled from: UserCenter.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.UserCenter", m86453f = "UserCenter.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT}, m86456m = "ensureLoginSDKInited", m86457n = {}, m86458s = {})
    public static final class C229811 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C229811(Continuation<? super C229811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserCenter.this.ensureLoginSDKInited(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.UserCenter$fullLogin$1 */
    /* JADX INFO: compiled from: UserCenter.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.UserCenter", m86453f = "UserCenter.kt", m86454i = {0, 0}, m86455l = {99, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET}, m86456m = "fullLogin", m86457n = {"this", "activity"}, m86458s = {"L$0", "L$1"})
    public static final class C229821 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C229821(Continuation<? super C229821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserCenter.this.fullLogin(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.UserCenter$logout$1 */
    /* JADX INFO: compiled from: UserCenter.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.UserCenter", m86453f = "UserCenter.kt", m86454i = {0, 1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 188, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED}, m86456m = C5718ay.f21134b, m86457n = {"this", "this"}, m86458s = {"L$0", "L$0"})
    public static final class C229871 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C229871(Continuation<? super C229871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserCenter.this.logout(false, null, this);
        }
    }

    public final void setSDKInited(boolean z) {
        isSDKInited = z;
    }

    public final boolean getUserLoginOp() {
        return userLoginOp;
    }

    public final void setUserLoginOp(boolean z) {
        userLoginOp = z;
    }

    public final void registerActionHandler(@NotNull LoginAction action, @Nullable Function0<Unit> handler) {
        Intrinsics.checkNotNullParameter(action, "action");
        LoginManager.INSTANCE.registerHandler(action, handler);
    }

    public final void registerGlobalActionHandler(@Nullable Function2<? super LoginAction, ? super Boolean, Unit> handler) {
        LoginManager.INSTANCE.registerGlobalHandler(handler);
    }

    public final void registerUserUpdateHandler(@NotNull UserCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        UserApiManager.INSTANCE.registerCallback(callback);
    }

    public final void unregisterUserUpdateHandler(@NotNull UserCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        UserApiManager.INSTANCE.unregisterCallback(callback);
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.UserCenter$startLogin$2 */
    /* JADX INFO: compiled from: UserCenter.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.UserCenter$startLogin$2", m86453f = "UserCenter.kt", m86454i = {}, m86455l = {85}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229882 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C229882(Continuation<? super C229882> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229882(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229882) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserCenter userCenter = UserCenter.INSTANCE;
                this.label = 1;
                if (userCenter.ensureLoginSDKInited(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            UserCenter.INSTANCE.realLogin();
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object startLogin(@NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C229882(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final boolean isTrustTBLogin() {
        return UCCApiManger.INSTANCE.isTrustTBLogin();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v6, types: [com.tmall.campus.user.UserCallback, com.tmall.campus.user.UserCenter$fullLogin$userCallback$1] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fullLogin(@NotNull final AppCompatActivity appCompatActivity, @Nullable UserCallback userCallback, @NotNull Continuation<? super Unit> continuation) {
        C229821 c229821;
        UserCenter userCenter;
        if (continuation instanceof C229821) {
            c229821 = (C229821) continuation;
            int i = c229821.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229821.label = i - Integer.MIN_VALUE;
            } else {
                c229821 = new C229821(continuation);
            }
        }
        Object objIsLogin = c229821.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229821.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsLogin);
            UserLogger userLogger = UserLogger.INSTANCE;
            userLogger.m78665d("start full login flow");
            fullLoginPendingCallback.add(userCallback);
            if (!fullLoginLock.compareAndSet(false, true)) {
                userLogger.m78665d("full login has started, add pending callback");
                return Unit.INSTANCE;
            }
            c229821.L$0 = this;
            c229821.L$1 = appCompatActivity;
            c229821.label = 1;
            objIsLogin = isLogin(c229821);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            userCenter = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objIsLogin);
                return Unit.INSTANCE;
            }
            appCompatActivity = (AppCompatActivity) c229821.L$1;
            UserCenter userCenter2 = (UserCenter) c229821.L$0;
            ResultKt.throwOnFailure(objIsLogin);
            userCenter = userCenter2;
        }
        boolean zBooleanValue = ((Boolean) objIsLogin).booleanValue();
        boolean zIsBindTB = userCenter.isBindTB();
        boolean zIsTrustTBLogin = userCenter.isTrustTBLogin();
        if (zBooleanValue && zIsBindTB && zIsTrustTBLogin) {
            UserLogger.INSTANCE.m78665d("full login success");
            userCenter.fullLoginCallback(true);
            return Unit.INSTANCE;
        }
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.user.UserCenter$fullLogin$bindTaoBaoFlow$1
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
                UserLogger.INSTANCE.m78665d("start bind taobao flow");
                final ActivityUIHelper activityUIHelper = new ActivityUIHelper(appCompatActivity);
                AppCompatActivity appCompatActivity2 = appCompatActivity;
                activityUIHelper.showProgressDialog(appCompatActivity2, appCompatActivity2.getString(R$string.user_trust_login_tooltip), true);
                UCCApiManger.INSTANCE.trustLogin$campus_user_release(appCompatActivity, new Function2<Integer, String, Unit>() { // from class: com.tmall.campus.user.UserCenter$fullLogin$bindTaoBaoFlow$1.1
                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, String str) {
                        invoke(num.intValue(), str);
                        return Unit.INSTANCE;
                    }

                    public void invoke(int code, @Nullable String message) {
                        UserCenter.INSTANCE.fullLoginCallback(code == 0);
                        activityUIHelper.dismissProgressDialog();
                    }
                });
            }
        };
        if (!zBooleanValue) {
            UserLogger.INSTANCE.m78665d("not login, start login first");
            final ?? r7 = new UserCallback() { // from class: com.tmall.campus.user.UserCenter$fullLogin$userCallback$1
                @Override // com.tmall.campus.user.UserCallback
                public void callback(boolean result) {
                    UserLogger.INSTANCE.m78665d("user login result: " + result);
                    if (result) {
                        function0.invoke();
                    }
                }
            };
            userCenter.registerUserUpdateHandler(r7);
            userCenter.registerActionHandler(LoginAction.NOTIFY_LOGIN_CANCEL, new Function0<Unit>() { // from class: com.tmall.campus.user.UserCenter.fullLogin.2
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
                    UserCenter userCenter3 = UserCenter.INSTANCE;
                    userCenter3.fullLoginCallback(false);
                    userCenter3.unregisterUserUpdateHandler(r7);
                    UserLogger.INSTANCE.m78665d("user login cancel, abort");
                }
            });
            c229821.L$0 = null;
            c229821.L$1 = null;
            c229821.label = 2;
            if (userCenter.startLogin(c229821) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final void fullLoginCallback(boolean result) {
        for (UserCallback userCallback : fullLoginPendingCallback) {
            if (userCallback != null) {
                userCallback.callback(result);
            }
        }
        fullLoginPendingCallback.clear();
        fullLoginLock.compareAndSet(true, false);
    }

    public final void setLogoutInterceptor(@Nullable Function2<? super AppCompatActivity, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        logoutInterceptor = function2;
    }

    public static /* synthetic */ Object logout$default(UserCenter userCenter, boolean z, AppCompatActivity appCompatActivity, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            appCompatActivity = null;
        }
        return userCenter.logout(z, appCompatActivity, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @MainThread
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object logout(boolean z, @Nullable AppCompatActivity appCompatActivity, @NotNull Continuation<? super Unit> continuation) {
        C229871 c229871;
        UserCenter userCenter;
        if (continuation instanceof C229871) {
            c229871 = (C229871) continuation;
            int i = c229871.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229871.label = i - Integer.MIN_VALUE;
            } else {
                c229871 = new C229871(continuation);
            }
        }
        Object objConfirmLogout = c229871.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229871.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objConfirmLogout);
            Function2<? super AppCompatActivity, ? super Continuation<? super Boolean>, ? extends Object> function2 = logoutInterceptor;
            if (function2 != null) {
                c229871.L$0 = this;
                c229871.label = 1;
                objConfirmLogout = function2.mo86887invoke(appCompatActivity, c229871);
                if (objConfirmLogout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                userCenter = this;
                if (!((Boolean) objConfirmLogout).booleanValue()) {
                }
            } else if (!z || appCompatActivity == null) {
                userCenter = this;
            } else {
                DialogFactory dialogFactory = DialogFactory.INSTANCE;
                c229871.L$0 = this;
                c229871.label = 2;
                objConfirmLogout = dialogFactory.confirmLogout(appCompatActivity, c229871);
                if (objConfirmLogout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                userCenter = this;
                if (((Boolean) objConfirmLogout).booleanValue()) {
                }
            }
        } else if (i2 == 1) {
            userCenter = (UserCenter) c229871.L$0;
            ResultKt.throwOnFailure(objConfirmLogout);
            if (!((Boolean) objConfirmLogout).booleanValue()) {
                return Unit.INSTANCE;
            }
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objConfirmLogout);
                UserTracker.INSTANCE.reportLogout(new String[0]);
                return Unit.INSTANCE;
            }
            userCenter = (UserCenter) c229871.L$0;
            ResultKt.throwOnFailure(objConfirmLogout);
            if (((Boolean) objConfirmLogout).booleanValue()) {
                return Unit.INSTANCE;
            }
        }
        c229871.L$0 = null;
        c229871.label = 3;
        if (doLogout$default(userCenter, null, c229871, 1, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        UserTracker.INSTANCE.reportLogout(new String[0]);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.UserCenter$doLogout$2 */
    /* JADX INFO: compiled from: UserCenter.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.UserCenter$doLogout$2", m86453f = "UserCenter.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229802 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppCompatActivity $activity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C229802(AppCompatActivity appCompatActivity, Continuation<? super C229802> continuation) {
            super(2, continuation);
            this.$activity = appCompatActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229802(this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229802) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserCenter.INSTANCE.tbLogout$campus_user_release();
            Login.logout(this.$activity);
            UserDataSpace.INSTANCE.clearAll();
            LiveEventBus.send$default(LiveEventBus.INSTANCE, LoginAction.NOTIFY_LOGOUT, false, false, 4, null);
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Object doLogout$default(UserCenter userCenter, AppCompatActivity appCompatActivity, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            appCompatActivity = null;
        }
        return userCenter.doLogout(appCompatActivity, continuation);
    }

    public final Object doLogout(AppCompatActivity appCompatActivity, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C229802(appCompatActivity, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void tbLogout$campus_user_release() {
        SessionManager.INSTANCE.logout("taobao");
        UCCApiManger.INSTANCE.tbLogout();
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.UserCenter$isLogin$2 */
    /* JADX INFO: compiled from: UserCenter.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.UserCenter$isLogin$2", m86453f = "UserCenter.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229862 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        public C229862(Continuation<? super C229862> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229862(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C229862) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(Login.checkSessionValid());
        }
    }

    @Nullable
    public final Object isLogin(@NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C229862(null), continuation);
    }

    public final boolean isLoginSync() {
        return Login.checkSessionValid();
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.UserCenter$getUID$2 */
    /* JADX INFO: compiled from: UserCenter.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.UserCenter$getUID$2", m86453f = "UserCenter.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229852 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        public C229852(Continuation<? super C229852> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229852(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super String> continuation) {
            return ((C229852) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Login.getUserId();
        }
    }

    @Nullable
    public final Object getUID(@NotNull Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C229852(null), continuation);
    }

    public final String getUIDSync() {
        return Login.getUserId();
    }

    public final boolean isQRLoginUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return Login.isQRLoginUrl(url);
    }

    public final void qrLogin(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Login.qrLogin(context, url);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ensureLoginSDKInited(Continuation<? super Unit> continuation) {
        C229811 c229811;
        if (continuation instanceof C229811) {
            c229811 = (C229811) continuation;
            int i = c229811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229811.label = i - Integer.MIN_VALUE;
            } else {
                c229811 = new C229811(continuation);
            }
        }
        Object obj = c229811.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229811.label;
        if (i2 != 0 && i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        while (!isSDKInited) {
            c229811.label = 1;
            if (DelayKt.delay(10L, c229811) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public final void bindTaoBao(@NotNull Activity activity, @NotNull Function2<? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        UCCApiManger.INSTANCE.bindTaoBao(activity, callback);
    }

    public final boolean checkBindTaoBao() {
        UserInfo value = getUserLiveData().getValue();
        return (value != null ? value.getTaobaoInfo() : null) != null;
    }

    public final void autoLoginSync() throws InterruptedException {
        while (!isSDKInited) {
            Thread.sleep(10L);
        }
        realLogin();
    }

    public final void realLogin() {
        userLoginOp = true;
        Bundle bundle = new Bundle();
        bundle.putString(UIBaseConstants.LoginPage.PAGE_LOGIN_TYPE, UIBaseConstants.LoginPage.PAGE_ONEKEY_LOGIN);
        Login.login(true, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deactivateAccount(@NotNull final AppCompatActivity appCompatActivity, @NotNull Continuation<? super Unit> continuation) {
        C229781 c229781;
        UserCenter userCenter;
        if (continuation instanceof C229781) {
            c229781 = (C229781) continuation;
            int i = c229781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229781.label = i - Integer.MIN_VALUE;
            } else {
                c229781 = new C229781(continuation);
            }
        }
        Object objMo86887invoke = c229781.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229781.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objMo86887invoke);
            Function2<? super AppCompatActivity, ? super Continuation<? super Boolean>, ? extends Object> function2 = logoutInterceptor;
            if (function2 != null) {
                c229781.L$0 = this;
                c229781.L$1 = appCompatActivity;
                c229781.label = 1;
                objMo86887invoke = function2.mo86887invoke(appCompatActivity, c229781);
                if (objMo86887invoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                userCenter = this;
            } else {
                userCenter = this;
                userCenter.registerActionHandler(LoginAction.NOTIFY_H5_CANCEL_SITE_ACCOUNT_SUCCESS, new Function0<Unit>() { // from class: com.tmall.campus.user.UserCenter.deactivateAccount.3
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: com.tmall.campus.user.UserCenter$deactivateAccount$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: UserCenter.kt */
                    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                    @DebugMetadata(m86452c = "com.tmall.campus.user.UserCenter$deactivateAccount$3$1", m86453f = "UserCenter.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRAN_CONNECT_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ AppCompatActivity $activity;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(AppCompatActivity appCompatActivity, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$activity = appCompatActivity;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new AnonymousClass1(this.$activity, continuation);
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
                                UserCenter userCenter = UserCenter.INSTANCE;
                                LoginAction loginAction = LoginAction.NOTIFY_LOGOUT;
                                final AppCompatActivity appCompatActivity = this.$activity;
                                userCenter.registerActionHandler(loginAction, new Function0<Unit>() { // from class: com.tmall.campus.user.UserCenter.deactivateAccount.3.1.1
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
                                        appCompatActivity.finish();
                                    }
                                });
                                this.label = 1;
                                if (UserCenter.doLogout$default(userCenter, null, this, 1, null) == coroutine_suspended) {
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

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        CoroutineExtensionsKt.launch$default(appCompatActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(appCompatActivity, null), 2, (Object) null);
                    }
                });
                Login.navByScene(appCompatActivity, LoginSceneConstants.SCENE_CANCEL_SITE_ACCOUNT);
                UserTracker.INSTANCE.reportDeactivate(new String[0]);
                return Unit.INSTANCE;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            appCompatActivity = (AppCompatActivity) c229781.L$1;
            userCenter = (UserCenter) c229781.L$0;
            ResultKt.throwOnFailure(objMo86887invoke);
        }
        if (!((Boolean) objMo86887invoke).booleanValue()) {
            return Unit.INSTANCE;
        }
        userCenter.registerActionHandler(LoginAction.NOTIFY_H5_CANCEL_SITE_ACCOUNT_SUCCESS, new Function0<Unit>() { // from class: com.tmall.campus.user.UserCenter.deactivateAccount.3
            {
                super(0);
            }

            /* JADX INFO: renamed from: com.tmall.campus.user.UserCenter$deactivateAccount$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: UserCenter.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.user.UserCenter$deactivateAccount$3$1", m86453f = "UserCenter.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRAN_CONNECT_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ AppCompatActivity $activity;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(AppCompatActivity appCompatActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$activity = appCompatActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.$activity, continuation);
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
                        UserCenter userCenter = UserCenter.INSTANCE;
                        LoginAction loginAction = LoginAction.NOTIFY_LOGOUT;
                        final AppCompatActivity appCompatActivity = this.$activity;
                        userCenter.registerActionHandler(loginAction, new Function0<Unit>() { // from class: com.tmall.campus.user.UserCenter.deactivateAccount.3.1.1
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
                                appCompatActivity.finish();
                            }
                        });
                        this.label = 1;
                        if (UserCenter.doLogout$default(userCenter, null, this, 1, null) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CoroutineExtensionsKt.launch$default(appCompatActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(appCompatActivity, null), 2, (Object) null);
            }
        });
        Login.navByScene(appCompatActivity, LoginSceneConstants.SCENE_CANCEL_SITE_ACCOUNT);
        UserTracker.INSTANCE.reportDeactivate(new String[0]);
        return Unit.INSTANCE;
    }

    @NotNull
    public final LiveData<UserInfo> getUserLiveData() {
        return UserDataSpace.INSTANCE.getCurrentUserInfo();
    }

    @NotNull
    public final Job updateUserInfoSilence() {
        return UserApiManager.INSTANCE.updateUserInfo();
    }

    @NotNull
    public final String getOriginLoginPhone() {
        try {
            String loginPhone = com.taobao.login4android.session.SessionManager.getInstance(AppInfo.getAppContext()).getLoginPhone();
            Intrinsics.checkNotNull(loginPhone);
            return loginPhone;
        } catch (Exception unused) {
            String loginPhone2 = Login.getLoginPhone();
            Intrinsics.checkNotNull(loginPhone2);
            return loginPhone2;
        }
    }

    @NotNull
    public final String getDefaultAvatar() {
        return ConfigUtils.readStringConfig("user_default_avatar", "https://gw.alicdn.com/imgextra/i3/O1CN01jHuVVf1GGYYvLnrB7_!!6000000000595-2-tps-240-240.png");
    }

    @NotNull
    public final String getDefaultNick() {
        return UserDataSpace.INSTANCE.getDefaultNick$campus_user_release();
    }

    public final boolean isBindTB() {
        if (Login.checkSessionValid()) {
            UserInfo value = UserDataSpace.INSTANCE.getCurrentUserInfo().getValue();
            if ((value != null ? value.getTaobaoInfo() : null) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean isStudentAuthSuccess() {
        return Intrinsics.areEqual(getStudentAuthStatus(), "authSuccess");
    }

    public final boolean isStudentOrSeniorAuthed() {
        UserInfo value = getUserLiveData().getValue();
        return value != null && value.isStudentOrSeniorAuthed();
    }

    @Nullable
    public final String getStudentAuthStatus() {
        UserInfo.StudentAuth studentAuth;
        UserInfo value = UserDataSpace.INSTANCE.getCurrentUserInfo().getValue();
        if (value == null || (studentAuth = value.getStudentAuth()) == null) {
            return null;
        }
        return studentAuth.getAuthStatus();
    }

    @Nullable
    public final String getSeniorStudentAuthStatus() {
        UserInfo.StudentAuth seniorStudentAuth;
        UserInfo value = UserDataSpace.INSTANCE.getCurrentUserInfo().getValue();
        if (value == null || (seniorStudentAuth = value.getSeniorStudentAuth()) == null) {
            return null;
        }
        return seniorStudentAuth.getAuthStatus();
    }

    @Nullable
    public final String getStudentCampus() {
        UserInfo.StudentAuth studentAuth;
        UserInfo value = UserDataSpace.INSTANCE.getCurrentUserInfo().getValue();
        if (value == null || (studentAuth = value.getStudentAuth()) == null) {
            return null;
        }
        return studentAuth.getCampusName();
    }

    @Nullable
    public final String getNickName() {
        UserInfo value = UserDataSpace.INSTANCE.getCurrentUserInfo().getValue();
        if (value != null) {
            return value.getCampusNickName();
        }
        return null;
    }

    @Nullable
    public final String getAvatarUrl() {
        UserInfo value = UserDataSpace.INSTANCE.getCurrentUserInfo().getValue();
        if (value != null) {
            return value.getAvatarUrl();
        }
        return null;
    }

    @NotNull
    public final MutableLiveData<UserPreferenceInfo> getUserRecommendStatusLiveData() {
        return UserDataSpace.INSTANCE.getUserPreferenceInfo();
    }

    @NotNull
    public final MutableLiveData<CertificationResult> getCommunityUserAuthInfo() {
        return UserDataSpace.INSTANCE.getCommunityAuthInfo();
    }

    public final void updateRecommendStatus(boolean open) {
        UserPreferences.INSTANCE.setRecommendSwitchStatus(open);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tmall.campus.user.UserCallback, com.tmall.campus.user.UserCenter$campusLogin$2$userCallback$1] */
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
    public final Object campusLogin(@NotNull Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final ?? r1 = new UserCallback() { // from class: com.tmall.campus.user.UserCenter$campusLogin$2$userCallback$1
            @Override // com.tmall.campus.user.UserCallback
            public void callback(boolean result) {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.valueOf(result), null, 2, null);
            }
        };
        UserCenter userCenter = INSTANCE;
        userCenter.registerUserUpdateHandler(r1);
        userCenter.registerActionHandler(LoginAction.NOTIFY_LOGIN_CANCEL, new Function0<Unit>() { // from class: com.tmall.campus.user.UserCenter$campusLogin$2$1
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
                UserCenter.INSTANCE.unregisterUserUpdateHandler(r1);
                UserLogger.INSTANCE.m78665d("user login cancel, abort");
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.FALSE, null, 2, null);
            }
        });
        userCenter.realLogin();
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void updateCommunityAuthInfo() {
        UserPreferences.INSTANCE.updateCommunityStudentAuthInfo();
    }

    @NotNull
    public final MutableLiveData<PreferenceInfo> getAdvertisementLiveData() {
        return UserDataSpace.INSTANCE.getAdPreferenceInfo();
    }

    @NotNull
    public final MutableLiveData<PreferenceInfo> getMobileNetPreferenceLiveData() {
        return UserDataSpace.INSTANCE.getMobilePreferenceInfo();
    }

    public final void updateCommonStatus(@NotNull String profileId, @NotNull String profileKey, boolean profileValue) {
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        Intrinsics.checkNotNullParameter(profileKey, "profileKey");
        CommonPreferences.INSTANCE.updateCommonSwitchStatus(profileId, profileKey, profileValue);
    }

    @Nullable
    public final UserInfo.MemberInfo getMemberInfo() {
        UserInfo value = UserDataSpace.INSTANCE.getCurrentUserInfo().getValue();
        if (value != null) {
            return value.getMemberInfo();
        }
        return null;
    }

    public final boolean isVip() {
        UserInfo.MemberInfo memberInfo = getMemberInfo();
        return Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "BASIC") && Intrinsics.areEqual(memberInfo.getExpired(), Boolean.FALSE);
    }

    public final boolean isSVip() {
        UserInfo.MemberInfo memberInfo = getMemberInfo();
        return Intrinsics.areEqual(memberInfo != null ? memberInfo.getCardType() : null, "PREMIUM") && Intrinsics.areEqual(memberInfo.getExpired(), Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isInfoCompleted() {
        String departmentName;
        List<UserInfo.PersonalTag> personalityTags;
        String birthday;
        UserInfo.StudentAuth studentAuth;
        UserInfo value = UserDataSpace.INSTANCE.getCurrentUserInfo().getValue();
        UserInfo.SocialInfo socialInfo = value != null ? value.getSocialInfo() : null;
        String avatarUrl = value != null ? value.getAvatarUrl() : null;
        if (avatarUrl != null && !StringsKt__StringsJVMKt.isBlank(avatarUrl)) {
            String campusNickName = value != null ? value.getCampusNickName() : null;
            if (campusNickName == null || StringsKt__StringsJVMKt.isBlank(campusNickName)) {
                String midNickName = value != null ? value.getMidNickName() : null;
                if (midNickName != null && !StringsKt__StringsJVMKt.isBlank(midNickName)) {
                    String campusName = (value == null || (studentAuth = value.getStudentAuth()) == null) ? null : studentAuth.getCampusName();
                    if (campusName != null && !StringsKt__StringsJVMKt.isBlank(campusName)) {
                        String introduction = socialInfo != null ? socialInfo.getIntroduction() : null;
                        if (introduction != null && !StringsKt__StringsJVMKt.isBlank(introduction)) {
                            if ((socialInfo != null ? socialInfo.getSex() : null) != null && (departmentName = socialInfo.getDepartmentName()) != null && !StringsKt__StringsJVMKt.isBlank(departmentName) && (personalityTags = socialInfo.getPersonalityTags()) != null && !personalityTags.isEmpty() && (birthday = socialInfo.getBirthday()) != null && !StringsKt__StringsJVMKt.isBlank(birthday)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
