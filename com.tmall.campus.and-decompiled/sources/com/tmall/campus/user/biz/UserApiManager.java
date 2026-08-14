package com.tmall.campus.user.biz;

import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import com.p1580ut.mini.UTAnalytics;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.Login;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.UserLogger;
import com.tmall.campus.user.UserTracker;
import com.tmall.campus.user.biz.UserApiService;
import com.tmall.campus.user.ucc.UCCApiManger;
import com.tmall.campus.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserApiManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b%\u0010\u0007J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0003\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0082@¢\u0006\u0004\b\u0003\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0082@¢\u0006\u0004\b\u0018\u0010\u0010J\u001a\u0010\u001a\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0082@¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0007J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/user/biz/UserApiManager;", "", "Lkotlinx/coroutines/Job;", "updateUserInfo", "()Lkotlinx/coroutines/Job;", "", "clearUserCache", "()V", "Lcom/tmall/campus/user/UserCallback;", "callback", "registerCallback", "(Lcom/tmall/campus/user/UserCallback;)V", "unregisterCallback", "Lcom/tmall/campus/user/biz/UserInfo;", "serverInfo", "onLoadUserInfoSuccess", "(Lcom/tmall/campus/user/biz/UserInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "message", "onLoadUserInfoFailed", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newValue", "newUser", "", "processTBLoginStatus", AtomString.ATOM_EXT_current, "onTaoBaoInfoChanged", "updateLoggerUserFields", "updateLoggerNickName", "", "callbacks", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "currentUserInfo", "Landroidx/lifecycle/MutableLiveData;", "getCurrentUserInfo", "()Landroidx/lifecycle/MutableLiveData;", "<init>", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nUserApiManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserApiManager.kt\ncom/tmall/campus/user/biz/UserApiManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
public final class UserApiManager {

    @NotNull
    public static final UserApiManager INSTANCE = new UserApiManager();

    @NotNull
    public static final List<UserCallback> callbacks = new ArrayList();

    @NotNull
    public static final MutableLiveData<UserInfo> currentUserInfo = UserDataSpace.INSTANCE.getCurrentUserInfo();

    /* JADX INFO: renamed from: com.tmall.campus.user.biz.UserApiManager$onLoadUserInfoSuccess$1 */
    /* JADX INFO: compiled from: UserApiManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.biz.UserApiManager", m86453f = "UserApiManager.kt", m86454i = {0}, m86455l = {54}, m86456m = "onLoadUserInfoSuccess", m86457n = {"serverInfo"}, m86458s = {"L$0"})
    public static final class C229911 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C229911(Continuation<? super C229911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserApiManager.this.onLoadUserInfoSuccess(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.biz.UserApiManager$processTBLoginStatus$1 */
    /* JADX INFO: compiled from: UserApiManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.biz.UserApiManager", m86453f = "UserApiManager.kt", m86454i = {}, m86455l = {89, 93, 100}, m86456m = "processTBLoginStatus", m86457n = {}, m86458s = {})
    public static final class C229921 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C229921(Continuation<? super C229921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserApiManager.this.processTBLoginStatus(null, this);
        }
    }

    @NotNull
    public final MutableLiveData<UserInfo> getCurrentUserInfo() {
        return currentUserInfo;
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.biz.UserApiManager$updateUserInfo$1 */
    /* JADX INFO: compiled from: UserApiManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.biz.UserApiManager$updateUserInfo$1", m86453f = "UserApiManager.kt", m86454i = {1, 3, 5}, m86455l = {48, 36, 48, 39, 48, 41, 48, 48}, m86456m = "invokeSuspend", m86457n = {"serverInfo", "serverInfo", "serverInfo"}, m86458s = {"L$0", "L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nUserApiManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserApiManager.kt\ncom/tmall/campus/user/biz/UserApiManager$updateUserInfo$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1855#2,2:162\n1#3:164\n*S KotlinDebug\n*F\n+ 1 UserApiManager.kt\ncom/tmall/campus/user/biz/UserApiManager$updateUserInfo$1\n*L\n46#1:162,2\n*E\n"})
    public static final class C229931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C229931(Continuation<? super C229931> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229931(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x012f  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0197  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x01b5  */
        /* JADX WARN: Type inference failed for: r1v0, types: [int, java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
        /* JADX WARN: Type inference failed for: r5v14 */
        /* JADX WARN: Type inference failed for: r5v15, types: [T, com.tmall.campus.user.biz.UserInfo] */
        /* JADX WARN: Type inference failed for: r5v33 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Throwable th;
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            APIResponse aPIResponseExecute;
            Unit unit;
            Iterator it;
            UserInfo userInfo;
            Unit unit2;
            Iterator it2;
            UserInfo userInfo2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            try {
                try {
                } catch (Exception e) {
                    UserApiManager userApiManager = UserApiManager.INSTANCE;
                    String message = e.getMessage();
                    this.L$0 = r1;
                    this.label = 6;
                    objectRef = r1;
                    if (userApiManager.onLoadUserInfoFailed(message, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (Throwable th2) {
                UserApiManager.INSTANCE.updateLoggerNickName();
                LiveEventBus.send$default(LiveEventBus.INSTANCE, "userInfoUpdateEvent", true, false, false, 12, (Object) null);
                Iterator it3 = UserApiManager.callbacks.iterator();
                while (it3.hasNext()) {
                    ((UserCallback) it3.next()).callback(r1.element != 0);
                }
                UserApiManager.callbacks.clear();
                UserInfo userInfo3 = (UserInfo) r1.element;
                if (userInfo3 == null) {
                    throw th2;
                }
                UserApiManager userApiManager2 = UserApiManager.INSTANCE;
                this.L$0 = th2;
                this.label = 8;
                Object objProcessTBLoginStatus = userApiManager2.processTBLoginStatus(userInfo3, this);
                if (objProcessTBLoginStatus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                th = th2;
                obj = objProcessTBLoginStatus;
            }
            switch (r1) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    objectRef2 = new Ref.ObjectRef();
                    if (!Login.checkSessionValid()) {
                        UserLogger.INSTANCE.m78665d("not login, skip update user info");
                        Unit unit3 = Unit.INSTANCE;
                        UserApiManager.INSTANCE.updateLoggerNickName();
                        LiveEventBus.send$default(LiveEventBus.INSTANCE, "userInfoUpdateEvent", true, false, false, 12, (Object) null);
                        Iterator it4 = UserApiManager.callbacks.iterator();
                        while (it4.hasNext()) {
                            ((UserCallback) it4.next()).callback(objectRef2.element != 0);
                        }
                        UserApiManager.callbacks.clear();
                        UserInfo userInfo4 = (UserInfo) objectRef2.element;
                        if (userInfo4 == null) {
                            return unit3;
                        }
                        UserApiManager userApiManager3 = UserApiManager.INSTANCE;
                        this.L$0 = unit3;
                        this.label = 1;
                        Object objProcessTBLoginStatus2 = userApiManager3.processTBLoginStatus(userInfo4, this);
                        if (objProcessTBLoginStatus2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        unit = unit3;
                        obj = objProcessTBLoginStatus2;
                        Boxing.boxBoolean(((Boolean) obj).booleanValue());
                        return unit;
                    }
                    UserApiManager userApiManager4 = UserApiManager.INSTANCE;
                    userApiManager4.updateLoggerUserFields();
                    UserTracker.INSTANCE.reportUpdate(1100, new String[0]);
                    UserApiService userApiService = (UserApiService) APICenter.get().create(UserApiService.class);
                    Intrinsics.checkNotNull(userApiService);
                    APICall userInfo$default = UserApiService.DefaultImpls.getUserInfo$default(userApiService, null, 1, null);
                    ?? r5 = (userInfo$default == null || (aPIResponseExecute = userInfo$default.execute()) == null) ? 0 : (UserInfo) aPIResponseExecute.body();
                    objectRef2.element = r5;
                    if (r5 != 0) {
                        this.L$0 = objectRef2;
                        this.label = 4;
                        if (userApiManager4.onLoadUserInfoSuccess(r5, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        UserApiManager.INSTANCE.updateLoggerNickName();
                        LiveEventBus.send$default(LiveEventBus.INSTANCE, "userInfoUpdateEvent", true, false, false, 12, (Object) null);
                        it2 = UserApiManager.callbacks.iterator();
                        while (it2.hasNext()) {
                            ((UserCallback) it2.next()).callback(objectRef2.element != 0);
                        }
                        UserApiManager.callbacks.clear();
                        userInfo2 = (UserInfo) objectRef2.element;
                        if (userInfo2 != null) {
                            UserApiManager userApiManager5 = UserApiManager.INSTANCE;
                            this.L$0 = null;
                            this.label = 5;
                            obj = userApiManager5.processTBLoginStatus(userInfo2, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Boxing.boxBoolean(((Boolean) obj).booleanValue());
                        }
                        return Unit.INSTANCE;
                    }
                    this.L$0 = objectRef2;
                    this.label = 2;
                    if (userApiManager4.onLoadUserInfoFailed("server return null", this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit4 = Unit.INSTANCE;
                    UserApiManager.INSTANCE.updateLoggerNickName();
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, "userInfoUpdateEvent", true, false, false, 12, (Object) null);
                    it = UserApiManager.callbacks.iterator();
                    while (it.hasNext()) {
                        ((UserCallback) it.next()).callback(objectRef2.element != 0);
                    }
                    UserApiManager.callbacks.clear();
                    userInfo = (UserInfo) objectRef2.element;
                    if (userInfo != null) {
                        return unit4;
                    }
                    UserApiManager userApiManager6 = UserApiManager.INSTANCE;
                    this.L$0 = unit4;
                    this.label = 3;
                    Object objProcessTBLoginStatus3 = userApiManager6.processTBLoginStatus(userInfo, this);
                    if (objProcessTBLoginStatus3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    unit2 = unit4;
                    obj = objProcessTBLoginStatus3;
                    Boxing.boxBoolean(((Boolean) obj).booleanValue());
                    return unit2;
                case 1:
                    unit = (Unit) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    Boxing.boxBoolean(((Boolean) obj).booleanValue());
                    return unit;
                case 2:
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    Unit unit42 = Unit.INSTANCE;
                    UserApiManager.INSTANCE.updateLoggerNickName();
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, "userInfoUpdateEvent", true, false, false, 12, (Object) null);
                    it = UserApiManager.callbacks.iterator();
                    while (it.hasNext()) {
                    }
                    UserApiManager.callbacks.clear();
                    userInfo = (UserInfo) objectRef2.element;
                    if (userInfo != null) {
                    }
                    break;
                case 3:
                    unit2 = (Unit) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    Boxing.boxBoolean(((Boolean) obj).booleanValue());
                    return unit2;
                case 4:
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    UserApiManager.INSTANCE.updateLoggerNickName();
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, "userInfoUpdateEvent", true, false, false, 12, (Object) null);
                    it2 = UserApiManager.callbacks.iterator();
                    while (it2.hasNext()) {
                    }
                    UserApiManager.callbacks.clear();
                    userInfo2 = (UserInfo) objectRef2.element;
                    if (userInfo2 != null) {
                    }
                    return Unit.INSTANCE;
                case 5:
                case 7:
                    ResultKt.throwOnFailure(obj);
                    Boxing.boxBoolean(((Boolean) obj).booleanValue());
                    return Unit.INSTANCE;
                case 6:
                    Ref.ObjectRef objectRef3 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objectRef = objectRef3;
                    UserApiManager.INSTANCE.updateLoggerNickName();
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, "userInfoUpdateEvent", true, false, false, 12, (Object) null);
                    Iterator it5 = UserApiManager.callbacks.iterator();
                    while (it5.hasNext()) {
                        ((UserCallback) it5.next()).callback(objectRef.element != 0);
                    }
                    UserApiManager.callbacks.clear();
                    UserInfo userInfo5 = (UserInfo) objectRef.element;
                    if (userInfo5 != null) {
                        UserApiManager userApiManager7 = UserApiManager.INSTANCE;
                        this.L$0 = null;
                        this.label = 7;
                        obj = userApiManager7.processTBLoginStatus(userInfo5, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Boxing.boxBoolean(((Boolean) obj).booleanValue());
                    }
                    return Unit.INSTANCE;
                case 8:
                    th = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    Boxing.boxBoolean(((Boolean) obj).booleanValue());
                    throw th;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @NotNull
    public final Job updateUserInfo() {
        return BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new C229931(null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onLoadUserInfoSuccess(UserInfo userInfo, Continuation<? super Unit> continuation) {
        C229911 c229911;
        if (continuation instanceof C229911) {
            c229911 = (C229911) continuation;
            int i = c229911.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229911.label = i - Integer.MIN_VALUE;
            } else {
                c229911 = new C229911(continuation);
            }
        }
        Object obj = c229911.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229911.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            UserLogger.INSTANCE.m78665d("server userinfo get success!");
            c229911.L$0 = userInfo;
            c229911.label = 1;
            if (updateUserInfo(userInfo, c229911) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            userInfo = (UserInfo) c229911.L$0;
            ResultKt.throwOnFailure(obj);
        }
        UserDataSpace.INSTANCE.storageUserInfo(userInfo);
        UserTracker.INSTANCE.reportUpdate(1101, new String[0]);
        return Unit.INSTANCE;
    }

    public final Object onLoadUserInfoFailed(String str, Continuation<? super Unit> continuation) {
        UserLogger.INSTANCE.m78665d("update user info failed: " + str);
        UserTracker.INSTANCE.reportUpdate(1102, String.valueOf(str));
        UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
        UserInfo value = userDataSpace.getCurrentUserInfo().getValue();
        if (value == null && (value = userDataSpace.getCacheUserInfo()) == null) {
            value = userDataSpace.generateUserFromCacheOrDefault();
        }
        Object objUpdateUserInfo = updateUserInfo(value, continuation);
        return objUpdateUserInfo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateUserInfo : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.biz.UserApiManager$updateUserInfo$3 */
    /* JADX INFO: compiled from: UserApiManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.biz.UserApiManager$updateUserInfo$3", m86453f = "UserApiManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229943 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserInfo $newValue;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C229943(UserInfo userInfo, Continuation<? super C229943> continuation) {
            super(2, continuation);
            this.$newValue = userInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229943(this.$newValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229943) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserDataSpace.INSTANCE.getCurrentUserInfo().setValue(this.$newValue);
            return Unit.INSTANCE;
        }
    }

    public final Object updateUserInfo(UserInfo userInfo, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C229943(userInfo, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void clearUserCache() {
        UserDataSpace.INSTANCE.clearAll();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processTBLoginStatus(UserInfo userInfo, Continuation<? super Boolean> continuation) {
        C229921 c229921;
        if (continuation instanceof C229921) {
            c229921 = (C229921) continuation;
            int i = c229921.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229921.label = i - Integer.MIN_VALUE;
            } else {
                c229921 = new C229921(continuation);
            }
        }
        Object objOnTaoBaoInfoChanged = c229921.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229921.label;
        boolean zBooleanValue = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objOnTaoBaoInfoChanged);
            UserLogger userLogger = UserLogger.INSTANCE;
            userLogger.m78665d("start process taobao login status");
            UserInfo value = UserDataSpace.INSTANCE.getCurrentUserInfo().getValue();
            TaobaoInfo taobaoInfo = value != null ? value.getTaobaoInfo() : null;
            TaobaoInfo taobaoInfo2 = userInfo != null ? userInfo.getTaobaoInfo() : null;
            if (taobaoInfo == null) {
                if (taobaoInfo2 != null) {
                    userLogger.m78665d("user taobao info changed, start trust login");
                    c229921.label = 3;
                    objOnTaoBaoInfoChanged = onTaoBaoInfoChanged(userInfo, c229921);
                    return objOnTaoBaoInfoChanged == coroutine_suspended ? coroutine_suspended : objOnTaoBaoInfoChanged;
                }
                userLogger.m78665d("no any taobao user info, do nothing...");
                return Boxing.boxBoolean(false);
            }
            if (taobaoInfo2 == null) {
                userLogger.m78665d("taobao unbound! logout login status");
                UserCenter.INSTANCE.tbLogout$campus_user_release();
            } else if (!Intrinsics.areEqual(taobaoInfo, taobaoInfo2)) {
                userLogger.m78665d("taobao bound info change!");
                c229921.label = 1;
                objOnTaoBaoInfoChanged = onTaoBaoInfoChanged(userInfo, c229921);
                if (objOnTaoBaoInfoChanged == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zBooleanValue = ((Boolean) objOnTaoBaoInfoChanged).booleanValue();
            } else {
                userLogger.m78665d("user taobao info no change, trust login again");
                c229921.label = 2;
                objOnTaoBaoInfoChanged = onTaoBaoInfoChanged(userInfo, c229921);
                if (objOnTaoBaoInfoChanged == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zBooleanValue = ((Boolean) objOnTaoBaoInfoChanged).booleanValue();
            }
        } else if (i2 == 1) {
            ResultKt.throwOnFailure(objOnTaoBaoInfoChanged);
            zBooleanValue = ((Boolean) objOnTaoBaoInfoChanged).booleanValue();
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    ResultKt.throwOnFailure(objOnTaoBaoInfoChanged);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objOnTaoBaoInfoChanged);
            zBooleanValue = ((Boolean) objOnTaoBaoInfoChanged).booleanValue();
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    public final Object onTaoBaoInfoChanged(UserInfo userInfo, Continuation<? super Boolean> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        Activity top2 = ActivityStack.INSTANCE.getTop();
        if ((userInfo != null ? userInfo.getTaobaoInfo() : null) != null && top2 != null) {
            UCCApiManger.INSTANCE.trustLogin$campus_user_release(top2, new Function2<Integer, String, Unit>() { // from class: com.tmall.campus.user.biz.UserApiManager$onTaoBaoInfoChanged$2$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, String str) {
                    invoke(num.intValue(), str);
                    return Unit.INSTANCE;
                }

                public void invoke(int code, @Nullable String message) {
                    Continuation<Boolean> continuation2 = safeContinuation;
                    Result.Companion companion = Result.INSTANCE;
                    continuation2.resumeWith(Result.m87511constructorimpl(Boolean.valueOf(code == 0)));
                }
            });
        } else {
            UserLogger.INSTANCE.m78665d("taobao trust login failed!");
            Result.Companion companion = Result.INSTANCE;
            safeContinuation.resumeWith(Result.m87511constructorimpl(Boxing.boxBoolean(false)));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final void updateLoggerUserFields() {
        Logger.INSTANCE.updateUserInfo(Login.getUserId(), UserCenter.INSTANCE.getOriginLoginPhone());
    }

    public final void updateLoggerNickName() {
        UserInfo value = UserDataSpace.INSTANCE.getCurrentUserInfo().getValue();
        String campusNickName = value != null ? value.getCampusNickName() : null;
        String userId = Login.getUserId();
        Logger.INSTANCE.updateNickNameField(campusNickName);
        UTAnalytics.getInstance().updateUserAccount(campusNickName, userId, null);
    }

    public final synchronized void registerCallback(@NotNull UserCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callbacks.add(callback);
    }

    public final synchronized void unregisterCallback(@NotNull UserCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callbacks.remove(callback);
    }
}
