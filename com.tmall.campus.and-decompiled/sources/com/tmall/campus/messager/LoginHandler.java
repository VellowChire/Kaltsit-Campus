package com.tmall.campus.messager;

import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import androidx.lifecycle.LifecycleKt$$ExternalSyntheticBackportWithForwarding0;
import com.alibaba.dingpaas.aim.AIMConvListListener;
import com.alibaba.dingpaas.aim.AIMConvService;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.base.DPSError;
import com.alibaba.dingpaas.base.DPSLogoutListener;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.messager.session.SessionUtils;
import com.tmall.campus.messager.session.SimpleConvChangeListener;
import com.tmall.campus.messager.session.bean.SessionExtensionsKt;
import com.tmall.campus.p1494im.DingPaaS;
import com.tmall.campus.p1494im.IMLoginCallback;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: MessagerLogin.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0001j\u0002`\u00052\u00020\u00062\u00020\u0007:\u0001CB\t\b\u0002¢\u0006\u0004\bB\u0010\tJ\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u0013\u001a\u00020\u00042\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J,\u0010\u0016\u001a\u00020\u00152\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011H\u0082@¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\u00020\f2\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u000eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J \u0010#\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\f¢\u0006\u0004\b%\u0010\u000eJ\u0010\u0010&\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b&\u0010'J+\u0010(\u001a\u00020\u00042\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011H\u0016¢\u0006\u0004\b(\u0010)J+\u0010*\u001a\u00020\u00042\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011H\u0016¢\u0006\u0004\b*\u0010)J+\u0010,\u001a\u00020\u00042\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020+\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020+\u0018\u0001`\u0011H\u0016¢\u0006\u0004\b,\u0010)J+\u0010-\u001a\u00020\u00042\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011H\u0016¢\u0006\u0004\b-\u0010)J+\u0010.\u001a\u00020\u00042\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011H\u0016¢\u0006\u0004\b.\u0010)J\r\u0010/\u001a\u00020\u0003¢\u0006\u0004\b/\u00100J)\u00104\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u000101j\u0002`2¢\u0006\u0004\b4\u00105R \u00107\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u0015068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u00109\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u0015068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00108R\"\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R&\u0010@\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0004010?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, m86443d2 = {"Lcom/tmall/campus/messager/LoginHandler;", "Lkotlin/Function2;", "Lcom/taobao/login4android/broadcast/LoginAction;", "", "", "Lcom/tmall/campus/user/LoginGlobalHandler;", "Lcom/tmall/campus/messager/session/SimpleConvChangeListener;", "Lcom/alibaba/dingpaas/aim/AIMConvListListener;", "imLogout", "()V", "registerListeners", "unregisterListeners", "Lkotlinx/coroutines/Job;", "initUnReadMessages", "()Lkotlinx/coroutines/Job;", "Ljava/util/ArrayList;", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "Lkotlin/collections/ArrayList;", "list", "initUnReadMap", "(Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "calculateUnread", "customerServiceCurr", "notifyUnReadCustomerMessageChanged", "(I)V", "updateUnReadMessageCount", "(Ljava/util/ArrayList;)Lkotlinx/coroutines/Job;", "clearUnReadCount", "clearCustomerServiceUnReadCount", "Lcom/tmall/campus/messager/LoginHandler$IMLoginAction;", "action", "callback", "(Lcom/tmall/campus/messager/LoginHandler$IMLoginAction;)V", "isAutoLogin", "invoke", "(Lcom/taobao/login4android/broadcast/LoginAction;Z)V", "imLogin", "imFullLogin", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onRefreshedConversations", "(Ljava/util/ArrayList;)V", "onAddedConversations", "", "onRemovedConversations", "onConvUnreadCountChanged", "onConvStatusChanged", "isLogin", "()Z", "Lkotlin/Function0;", "Lcom/tmall/campus/messager/IMLoginActionHandler;", "handler", "registerHandler", "(Lcom/tmall/campus/messager/LoginHandler$IMLoginAction;Lkotlin/jvm/functions/Function0;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "unreadMap", "Ljava/util/concurrent/ConcurrentHashMap;", "unreadCustomerServiceMessageMap", "Ljava/util/concurrent/atomic/AtomicReference;", "loginUID", "Ljava/util/concurrent/atomic/AtomicReference;", "getLoginUID$biz_messager_release", "()Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/WeakHashMap;", "callbacks", "Ljava/util/WeakHashMap;", "<init>", "IMLoginAction", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMessagerLogin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessagerLogin.kt\ncom/tmall/campus/messager/LoginHandler\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,241:1\n314#2,11:242\n1#3:253\n1855#4,2:254\n1855#4,2:256\n*S KotlinDebug\n*F\n+ 1 MessagerLogin.kt\ncom/tmall/campus/messager/LoginHandler\n*L\n89#1:242,11\n164#1:254,2\n192#1:256,2\n*E\n"})
public final class LoginHandler extends SimpleConvChangeListener implements Function2<LoginAction, Boolean, Unit>, AIMConvListListener {

    @NotNull
    public static final LoginHandler INSTANCE = new LoginHandler();

    @NotNull
    public static final ConcurrentHashMap<String, Integer> unreadMap = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, Integer> unreadCustomerServiceMessageMap = new ConcurrentHashMap<>();

    @NotNull
    public static final AtomicReference<String> loginUID = new AtomicReference<>();

    @NotNull
    public static final WeakHashMap<IMLoginAction, Function0<Unit>> callbacks = new WeakHashMap<>();

    /* JADX INFO: renamed from: com.tmall.campus.messager.LoginHandler$calculateUnread$1 */
    /* JADX INFO: compiled from: MessagerLogin.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.LoginHandler", m86453f = "MessagerLogin.kt", m86454i = {0, 0, 1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DASH_ABR, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_SWITCH_COUNT}, m86456m = "calculateUnread", m86457n = {"curr", "customerServiceCurr", "curr"}, m86458s = {"I$0", "I$1", "I$0"})
    public static final class C224841 extends ContinuationImpl {
        int I$0;
        int I$1;
        int label;
        /* synthetic */ Object result;

        public C224841(Continuation<? super C224841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoginHandler.this.calculateUnread(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.LoginHandler$initUnReadMap$1 */
    /* JADX INFO: compiled from: MessagerLogin.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.LoginHandler", m86453f = "MessagerLogin.kt", m86454i = {}, m86455l = {159}, m86456m = "initUnReadMap", m86457n = {}, m86458s = {})
    public static final class C224911 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C224911(Continuation<? super C224911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoginHandler.this.initUnReadMap(null, this);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Unit mo86887invoke(LoginAction loginAction, Boolean bool) {
        invoke(loginAction, bool.booleanValue());
        return Unit.INSTANCE;
    }

    @NotNull
    public final AtomicReference<String> getLoginUID$biz_messager_release() {
        return loginUID;
    }

    public void invoke(@NotNull LoginAction action, boolean isAutoLogin) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == LoginAction.NOTIFY_LOGIN_SUCCESS) {
            imLogin();
        } else if (action == LoginAction.NOTIFY_LOGOUT) {
            imLogout();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.LoginHandler$imLogin$1 */
    /* JADX INFO: compiled from: MessagerLogin.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.LoginHandler$imLogin$1", m86453f = "MessagerLogin.kt", m86454i = {0}, m86455l = {54}, m86456m = "invokeSuspend", m86457n = {"$this$launch"}, m86458s = {"L$0"})
    @SourceDebugExtension({"SMAP\nMessagerLogin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessagerLogin.kt\ncom/tmall/campus/messager/LoginHandler$imLogin$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n1#2:242\n*E\n"})
    public static final class C224891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C224891(Continuation<? super C224891> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C224891 c224891 = new C224891(continuation);
            c224891.L$0 = obj;
            return c224891;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224891) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            final CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                UserCenter userCenter = UserCenter.INSTANCE;
                this.L$0 = coroutineScope2;
                this.label = 1;
                Object uid = userCenter.getUID(this);
                if (uid == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
                obj = uid;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            final String str = (String) obj;
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                return Unit.INSTANCE;
            }
            LoginHandler loginHandler = LoginHandler.INSTANCE;
            if (!LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m320m(loginHandler.getLoginUID$biz_messager_release(), null, str)) {
                MessagerTracker messagerTracker = MessagerTracker.INSTANCE;
                String strValueOf = String.valueOf(loginHandler.getLoginUID$biz_messager_release().get());
                Intrinsics.checkNotNull(str);
                messagerTracker.trackLogin(1006, false, strValueOf, str);
                return Unit.INSTANCE;
            }
            MessagerTracker messagerTracker2 = MessagerTracker.INSTANCE;
            String strValueOf2 = String.valueOf(loginHandler.getLoginUID$biz_messager_release().get());
            Intrinsics.checkNotNull(str);
            messagerTracker2.trackLogin(1000, true, strValueOf2, str);
            DingPaaS.INSTANCE.login(str, new IMLoginCallback() { // from class: com.tmall.campus.messager.LoginHandler.imLogin.1.3
                @Override // com.tmall.campus.p1494im.IMLoginCallback
                public void authSuccess() {
                    LoginHandler loginHandler2 = LoginHandler.INSTANCE;
                    loginHandler2.registerListeners();
                    loginHandler2.initUnReadMessages();
                    LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m320m(loginHandler2.getLoginUID$biz_messager_release(), null, str);
                    MessagerTracker messagerTracker3 = MessagerTracker.INSTANCE;
                    String str2 = str;
                    Intrinsics.checkNotNull(str2);
                    messagerTracker3.trackLogin(1001, true, str2);
                    loginHandler2.callback(IMLoginAction.SUCCESS);
                }

                @Override // com.tmall.campus.p1494im.IMLoginCallback
                public void kickout(@NotNull String s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    LoginHandler loginHandler2 = LoginHandler.INSTANCE;
                    loginHandler2.getLoginUID$biz_messager_release().set(null);
                    ToastUtils.showToast$default(Resource.getString(R$string.kick_out_tooltip), 0, 2, null);
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LoginHandler$imLogin$1$3$kickout$1(null), 3, null);
                    MessagerTracker.INSTANCE.trackLogin(1005, true, s);
                    loginHandler2.callback(IMLoginAction.KICK_OUT);
                }

                @Override // com.tmall.campus.p1494im.IMLoginCallback
                public void authFail(@Nullable DPSError error) {
                    MessagerTracker messagerTracker3 = MessagerTracker.INSTANCE;
                    String jSONString = JSON.toJSONString(error);
                    Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                    messagerTracker3.trackLogin(1002, false, jSONString);
                    LoginHandler loginHandler2 = LoginHandler.INSTANCE;
                    loginHandler2.getLoginUID$biz_messager_release().set(null);
                    loginHandler2.callback(IMLoginAction.FAILED);
                }
            });
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job imLogin() {
        return CoroutineExtensionsKt.launch$default(AppInfo.getAppContext(), (CoroutineContext) null, (CoroutineStart) null, new C224891(null), 3, (Object) null);
    }

    public final void imLogout() {
        unregisterListeners();
        AtomicReference<String> atomicReference = loginUID;
        final String str = atomicReference.get();
        clearUnReadCount();
        clearCustomerServiceUnReadCount();
        atomicReference.set(null);
        unreadMap.clear();
        unreadCustomerServiceMessageMap.clear();
        DingPaaS.INSTANCE.logout(new DPSLogoutListener() { // from class: com.tmall.campus.messager.LoginHandler.imLogout.1
            @Override // com.alibaba.dingpaas.base.DPSLogoutListener
            public void onSuccess() {
                MessagerTracker.INSTANCE.trackLogin(1003, true, String.valueOf(str));
            }

            @Override // com.alibaba.dingpaas.base.DPSLogoutListener
            public void onFailure(@Nullable DPSError error) {
                MessagerLogger.INSTANCE.m78662e(String.valueOf(error != null ? error.developerMessage : null));
                MessagerTracker messagerTracker = MessagerTracker.INSTANCE;
                String jSONString = JSON.toJSONString(error);
                Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                messagerTracker.trackLogin(1004, false, jSONString);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerListeners() {
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null) {
            return;
        }
        sessionConvService.addConvChangeListener(this);
        sessionConvService.addConvListListener(this);
        IMMessageReceiver.INSTANCE.setup();
    }

    public final void unregisterListeners() {
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null) {
            return;
        }
        sessionConvService.removeConvChangeListener(this);
        sessionConvService.removeConvChangeListener(this);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.LoginHandler$initUnReadMessages$1 */
    /* JADX INFO: compiled from: MessagerLogin.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.LoginHandler$initUnReadMessages$1", m86453f = "MessagerLogin.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF, 153}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C224921(Continuation<? super C224921> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224921(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SessionUtils sessionUtils = SessionUtils.INSTANCE;
                this.label = 1;
                obj = sessionUtils.loadSessionList(0, 100, this);
                if (obj == coroutine_suspended) {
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
            LoginHandler loginHandler = LoginHandler.INSTANCE;
            this.label = 2;
            if (loginHandler.initUnReadMap((ArrayList) obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public final synchronized Job initUnReadMessages() {
        return CoroutineExtensionsKt.launch$default(AppInfo.getAppContext(), Dispatchers.getIO(), (CoroutineStart) null, new C224921(null), 2, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object initUnReadMap(ArrayList<AIMConversation> arrayList, Continuation<? super Unit> continuation) {
        C224911 c224911;
        if (continuation instanceof C224911) {
            c224911 = (C224911) continuation;
            int i = c224911.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c224911.label = i - Integer.MIN_VALUE;
            } else {
                c224911 = new C224911(continuation);
            }
        }
        Object objCalculateUnread = c224911.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c224911.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCalculateUnread);
            unreadMap.clear();
            unreadCustomerServiceMessageMap.clear();
            c224911.label = 1;
            objCalculateUnread = calculateUnread(arrayList, c224911);
            if (objCalculateUnread == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCalculateUnread);
        }
        int iIntValue = ((Number) objCalculateUnread).intValue();
        MessagerTracker.INSTANCE.trackMessage(true, "init: " + iIntValue);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object calculateUnread(ArrayList<AIMConversation> arrayList, Continuation<? super Integer> continuation) {
        C224841 c224841;
        int i;
        int i2;
        int i3;
        if (continuation instanceof C224841) {
            c224841 = (C224841) continuation;
            int i4 = c224841.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c224841.label = i4 - Integer.MIN_VALUE;
            } else {
                c224841 = new C224841(continuation);
            }
        }
        Object obj = c224841.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c224841.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            if (arrayList != null) {
                for (AIMConversation aIMConversation : arrayList) {
                    if (SessionExtensionsKt.isService(aIMConversation)) {
                        ConcurrentHashMap<String, Integer> concurrentHashMap = unreadCustomerServiceMessageMap;
                        String cid = aIMConversation.cid;
                        Intrinsics.checkNotNullExpressionValue(cid, "cid");
                        concurrentHashMap.put(cid, Boxing.boxInt(aIMConversation.redPoint));
                    }
                    ConcurrentHashMap<String, Integer> concurrentHashMap2 = unreadMap;
                    String cid2 = aIMConversation.cid;
                    Intrinsics.checkNotNullExpressionValue(cid2, "cid");
                    concurrentHashMap2.put(cid2, Boxing.boxInt(aIMConversation.redPoint));
                }
            }
            Collection<Integer> collectionValues = unreadMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            int iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(collectionValues);
            Collection<Integer> collectionValues2 = unreadCustomerServiceMessageMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            int iSumOfInt2 = CollectionsKt___CollectionsKt.sumOfInt(collectionValues2);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C224853 c224853 = new C224853(iSumOfInt, null);
            c224841.I$0 = iSumOfInt;
            c224841.I$1 = iSumOfInt2;
            c224841.label = 1;
            if (BuildersKt.withContext(main, c224853, c224841) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = iSumOfInt;
            i2 = iSumOfInt2;
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = c224841.I$0;
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(i3);
            }
            i2 = c224841.I$1;
            i = c224841.I$0;
            ResultKt.throwOnFailure(obj);
        }
        MainCoroutineDispatcher main2 = Dispatchers.getMain();
        C224864 c224864 = new C224864(i2, null);
        c224841.I$0 = i;
        c224841.label = 2;
        if (BuildersKt.withContext(main2, c224864, c224841) == coroutine_suspended) {
            return coroutine_suspended;
        }
        i3 = i;
        return Boxing.boxInt(i3);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.LoginHandler$calculateUnread$3 */
    /* JADX INFO: compiled from: MessagerLogin.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.LoginHandler$calculateUnread$3", m86453f = "MessagerLogin.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224853 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $curr;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224853(int i, Continuation<? super C224853> continuation) {
            super(2, continuation);
            this.$curr = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224853(this.$curr, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224853) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Messager.INSTANCE.getUnReadMessageCount().setValue(Boxing.boxInt(this.$curr));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.LoginHandler$calculateUnread$4 */
    /* JADX INFO: compiled from: MessagerLogin.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.LoginHandler$calculateUnread$4", m86453f = "MessagerLogin.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224864 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $customerServiceCurr;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224864(int i, Continuation<? super C224864> continuation) {
            super(2, continuation);
            this.$customerServiceCurr = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224864(this.$customerServiceCurr, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224864) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LoginHandler.INSTANCE.notifyUnReadCustomerMessageChanged(this.$customerServiceCurr);
            return Unit.INSTANCE;
        }
    }

    public final void notifyUnReadCustomerMessageChanged(int customerServiceCurr) {
        Messager.INSTANCE.getUnReadCustomerServiceMessageCount().setValue(Integer.valueOf(customerServiceCurr));
        String string = new JSONObject().put("data", customerServiceCurr).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        WVStandardEventCenter.postNotificationToJS("CustomerServerRedPointNotification", string);
    }

    @Override // com.alibaba.dingpaas.aim.AIMConvListListener
    public void onRefreshedConversations(@Nullable ArrayList<AIMConversation> list) {
        updateUnReadMessageCount(list);
    }

    @Override // com.alibaba.dingpaas.aim.AIMConvListListener
    public void onAddedConversations(@Nullable ArrayList<AIMConversation> list) {
        updateUnReadMessageCount(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvUnreadCountChanged(@Nullable ArrayList<AIMConversation> list) {
        updateUnReadMessageCount(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvStatusChanged(@Nullable ArrayList<AIMConversation> list) {
        updateUnReadMessageCount(list);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.LoginHandler$updateUnReadMessageCount$1 */
    /* JADX INFO: compiled from: MessagerLogin.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.LoginHandler$updateUnReadMessageCount$1", m86453f = "MessagerLogin.kt", m86454i = {}, m86455l = {209}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nMessagerLogin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessagerLogin.kt\ncom/tmall/campus/messager/LoginHandler$updateUnReadMessageCount$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n1#2:242\n*E\n"})
    public static final class C224931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrayList<AIMConversation> $list;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224931(ArrayList<AIMConversation> arrayList, Continuation<? super C224931> continuation) {
            super(2, continuation);
            this.$list = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224931(this.$list, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoginHandler loginHandler = LoginHandler.INSTANCE;
                if (!loginHandler.isLogin()) {
                    return Unit.INSTANCE;
                }
                ArrayList<AIMConversation> arrayList = this.$list;
                this.label = 1;
                obj = loginHandler.calculateUnread(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            MessagerTracker.INSTANCE.trackMessage(true, "update: " + iIntValue);
            return Unit.INSTANCE;
        }
    }

    public final synchronized Job updateUnReadMessageCount(ArrayList<AIMConversation> list) {
        return CoroutineExtensionsKt.appLaunch$default(Dispatchers.getIO(), null, new C224931(list, null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.LoginHandler$clearUnReadCount$1 */
    /* JADX INFO: compiled from: MessagerLogin.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.LoginHandler$clearUnReadCount$1", m86453f = "MessagerLogin.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C224881(Continuation<? super C224881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224881(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Messager.INSTANCE.getUnReadMessageCount().setValue(Boxing.boxInt(0));
            return Unit.INSTANCE;
        }
    }

    public final synchronized Job clearUnReadCount() {
        return CoroutineExtensionsKt.appLaunch$default(Dispatchers.getMain(), null, new C224881(null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.LoginHandler$clearCustomerServiceUnReadCount$1 */
    /* JADX INFO: compiled from: MessagerLogin.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.LoginHandler$clearCustomerServiceUnReadCount$1", m86453f = "MessagerLogin.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C224871(Continuation<? super C224871> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224871(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Messager.INSTANCE.getUnReadCustomerServiceMessageCount().setValue(Boxing.boxInt(0));
            return Unit.INSTANCE;
        }
    }

    public final synchronized Job clearCustomerServiceUnReadCount() {
        return CoroutineExtensionsKt.appLaunch$default(Dispatchers.getMain(), null, new C224871(null), 2, null);
    }

    public final boolean isLogin() {
        String str = loginUID.get();
        return !(str == null || StringsKt__StringsJVMKt.isBlank(str));
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MessagerLogin.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/messager/LoginHandler$IMLoginAction;", "", "(Ljava/lang/String;I)V", "SUCCESS", "FAILED", "KICK_OUT", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class IMLoginAction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ IMLoginAction[] $VALUES;
        public static final IMLoginAction SUCCESS = new IMLoginAction("SUCCESS", 0);
        public static final IMLoginAction FAILED = new IMLoginAction("FAILED", 1);
        public static final IMLoginAction KICK_OUT = new IMLoginAction("KICK_OUT", 2);

        private static final /* synthetic */ IMLoginAction[] $values() {
            return new IMLoginAction[]{SUCCESS, FAILED, KICK_OUT};
        }

        @NotNull
        public static EnumEntries<IMLoginAction> getEntries() {
            return $ENTRIES;
        }

        public static IMLoginAction valueOf(String str) {
            return (IMLoginAction) Enum.valueOf(IMLoginAction.class, str);
        }

        public static IMLoginAction[] values() {
            return (IMLoginAction[]) $VALUES.clone();
        }

        private IMLoginAction(String str, int i) {
        }

        static {
            IMLoginAction[] iMLoginActionArr$values = $values();
            $VALUES = iMLoginActionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(iMLoginActionArr$values);
        }
    }

    public final synchronized void registerHandler(@NotNull IMLoginAction action, @Nullable Function0<Unit> handler) {
        Intrinsics.checkNotNullParameter(action, "action");
        WeakHashMap<IMLoginAction, Function0<Unit>> weakHashMap = callbacks;
        Pair pairM86450to = TuplesKt.m86450to(action, handler);
        weakHashMap.put((IMLoginAction) pairM86450to.getFirst(), (Function0<Unit>) pairM86450to.getSecond());
    }

    public final void callback(IMLoginAction action) {
        WeakHashMap<IMLoginAction, Function0<Unit>> weakHashMap = callbacks;
        Function0<Unit> function0 = weakHashMap.get(action);
        if (function0 != null) {
            function0.invoke();
            weakHashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tmall.campus.messager.LoginHandler$imFullLogin$2$userCallback$1, com.tmall.campus.user.UserCallback] */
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
    public final Object imFullLogin(@NotNull Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        LoginHandler loginHandler = INSTANCE;
        loginHandler.registerHandler(IMLoginAction.SUCCESS, new Function0<Unit>() { // from class: com.tmall.campus.messager.LoginHandler$imFullLogin$2$1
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
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.TRUE, null, 2, null);
            }
        });
        loginHandler.registerHandler(IMLoginAction.FAILED, new Function0<Unit>() { // from class: com.tmall.campus.messager.LoginHandler$imFullLogin$2$2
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
                ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.FALSE, null, 2, null);
            }
        });
        final ?? r1 = new UserCallback() { // from class: com.tmall.campus.messager.LoginHandler$imFullLogin$2$userCallback$1
            @Override // com.tmall.campus.user.UserCallback
            public void callback(boolean result) {
                UserCenter.INSTANCE.unregisterUserUpdateHandler(this);
                if (result) {
                    LoginHandler.INSTANCE.imLogin();
                } else {
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.FALSE, null, 2, null);
                }
            }
        };
        UserCenter userCenter = UserCenter.INSTANCE;
        userCenter.registerUserUpdateHandler(r1);
        userCenter.registerActionHandler(LoginAction.NOTIFY_LOGIN_CANCEL, new Function0<Unit>() { // from class: com.tmall.campus.messager.LoginHandler$imFullLogin$2$3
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
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.FALSE, null, 2, null);
            }
        });
        userCenter.registerActionHandler(LoginAction.NOTIFY_LOGIN_FAILED, new Function0<Unit>() { // from class: com.tmall.campus.messager.LoginHandler$imFullLogin$2$4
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
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.FALSE, null, 2, null);
            }
        });
        userCenter.autoLoginSync();
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Override // com.alibaba.dingpaas.aim.AIMConvListListener
    public void onRemovedConversations(@Nullable ArrayList<String> list) {
        if (list != null) {
            for (String str : list) {
                unreadMap.remove(str);
                unreadCustomerServiceMessageMap.remove(str);
            }
        }
    }
}
