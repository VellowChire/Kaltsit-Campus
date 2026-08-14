package com.tmall.campus.flower;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.wireless.security.SecExceptionCode;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.bean.FlowerRankInfo;
import com.tmall.campus.p1499ui.bean.FlowerRankInfoEvent;
import com.tmall.campus.p1499ui.bean.SendFlowerStatus;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.FlowerInfo;
import com.tmall.campus.user.biz.UserDataSpace;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.UUIDGenerator;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlowerResponsity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u0016J*\u0010\u0006\u001a\u00020\u00042\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007JN\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00032$\b\u0002\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/flower/FlowerRepository;", "", "Lkotlin/Function1;", "", "", "callback", "getLatestFlowers", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "bizType", "bizId", "amount", "Lkotlin/Function3;", "", "sendFlower", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/user/biz/FlowerInfo;", "getFlowerInfo", "()Landroidx/lifecycle/MutableLiveData;", "getUnClaimFlowers", "clearTask", "()V", "newInfo", "postFlowerInfo", "(Lcom/tmall/campus/user/biz/FlowerInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeNextFlowerTask", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "<init>", "biz_flowers_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class FlowerRepository {

    @NotNull
    public static final FlowerRepository INSTANCE = new FlowerRepository();

    @NotNull
    public static final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.tmall.campus.flower.FlowerRepository$postFlowerInfo$1 */
    /* JADX INFO: compiled from: FlowerResponsity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.flower.FlowerRepository", m86453f = "FlowerResponsity.kt", m86454i = {0, 0}, m86455l = {74}, m86456m = "postFlowerInfo", m86457n = {"newInfo", "currUnClaimFlowers"}, m86458s = {"L$0", "L$1"})
    public static final class C222291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C222291(Continuation<? super C222291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowerRepository.this.postFlowerInfo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.flower.FlowerRepository$getLatestFlowers$2 */
    /* JADX INFO: compiled from: FlowerResponsity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.flower.FlowerRepository$getLatestFlowers$2", m86453f = "FlowerResponsity.kt", m86454i = {1, 2, 3, 5}, m86455l = {32, 39, 44, 47, 54, 51, 54, 54}, m86456m = "invokeSuspend", m86457n = {"currUnClaimCount", "currUnClaimCount", "currUnClaimCount", "currUnClaimCount"}, m86458s = {"L$0", "L$0", "L$0", "L$0"})
    public static final class C222282 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Integer, Unit> $callback;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C222282(Function1<? super Integer, Unit> function1, Continuation<? super C222282> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222282(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00b5  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00b8 A[Catch: all -> 0x0029, Exception -> 0x003a, TRY_LEAVE, TryCatch #1 {Exception -> 0x003a, blocks: (B:14:0x0035, B:26:0x0056, B:40:0x0096, B:42:0x00a8, B:44:0x00ae, B:47:0x00b8, B:53:0x00e0, B:37:0x0088), top: B:75:0x000c }] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00e0 A[Catch: all -> 0x0029, Exception -> 0x003a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x003a, blocks: (B:14:0x0035, B:26:0x0056, B:40:0x0096, B:42:0x00a8, B:44:0x00ae, B:47:0x00b8, B:53:0x00e0, B:37:0x0088), top: B:75:0x000c }] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0117 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x014a A[RETURN] */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Throwable th;
            Ref.ObjectRef objectRef;
            MainCoroutineDispatcher main;
            AnonymousClass1 anonymousClass1;
            Object obj2;
            Ref.ObjectRef objectRef2;
            FlowerInfo flowerInfoBody;
            Ref.ObjectRef objectRef3;
            APIResponse<FlowerInfo> aPIResponseExecute;
            T t;
            MainCoroutineDispatcher main2;
            AnonymousClass1 anonymousClass12;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object obj3 = this.label;
            try {
                try {
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            switch (obj3) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    UserCenter userCenter = UserCenter.INSTANCE;
                    this.label = 1;
                    Object objIsLogin = userCenter.isLogin(this);
                    obj2 = objIsLogin;
                    if (objIsLogin == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) obj2).booleanValue()) {
                        Logger.w$default(Logger.INSTANCE, "FlowerRepository", "not login, skip to get flower info", null, 4, null);
                        return Unit.INSTANCE;
                    }
                    objectRef2 = new Ref.ObjectRef();
                    UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
                    this.L$0 = objectRef2;
                    this.label = 2;
                    if (userDataSpace.setupFlowNotifies(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    APICall<FlowerInfo> flowers = ((FlowerApiService) APICenter.get().create(FlowerApiService.class)).getFlowers();
                    flowerInfoBody = (flowers != null || (aPIResponseExecute = flowers.execute()) == null) ? null : aPIResponseExecute.body();
                    if (flowerInfoBody == null) {
                        Log.d("FlowerRepository", "getLatestFlowers: " + flowerInfoBody);
                        FlowerRepository flowerRepository = FlowerRepository.INSTANCE;
                        this.L$0 = objectRef2;
                        this.L$1 = objectRef2;
                        this.label = 3;
                        Object objPostFlowerInfo = flowerRepository.postFlowerInfo(flowerInfoBody, this);
                        if (objPostFlowerInfo == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objectRef3 = objectRef2;
                        t = objPostFlowerInfo;
                        objectRef2.element = t;
                        Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                        main2 = Dispatchers.getMain();
                        anonymousClass12 = new AnonymousClass1(this.$callback, objectRef3, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 5;
                        if (BuildersKt.withContext(main2, anonymousClass12, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        FlowerRepository.INSTANCE.subscribeNextFlowerTask();
                        return Unit.INSTANCE;
                    }
                    Logger.w$default(Logger.INSTANCE, "FlowerRepository", "server return flower info is null", null, 4, null);
                    FlowerRepository flowerRepository2 = FlowerRepository.INSTANCE;
                    this.L$0 = objectRef2;
                    this.label = 4;
                    if (FlowerRepository.postFlowerInfo$default(flowerRepository2, null, this, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef3 = objectRef2;
                    Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                    main2 = Dispatchers.getMain();
                    anonymousClass12 = new AnonymousClass1(this.$callback, objectRef3, null);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 5;
                    if (BuildersKt.withContext(main2, anonymousClass12, this) == coroutine_suspended) {
                    }
                    FlowerRepository.INSTANCE.subscribeNextFlowerTask();
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj;
                    if (((Boolean) obj2).booleanValue()) {
                    }
                    break;
                case 2:
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    APICall<FlowerInfo> flowers2 = ((FlowerApiService) APICenter.get().create(FlowerApiService.class)).getFlowers();
                    if (flowers2 != null) {
                        if (flowerInfoBody == null) {
                        }
                    }
                    FlowerRepository.INSTANCE.subscribeNextFlowerTask();
                    return Unit.INSTANCE;
                case 3:
                    objectRef2 = (Ref.ObjectRef) this.L$1;
                    objectRef3 = (Ref.ObjectRef) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        t = obj;
                        objectRef2.element = t;
                        Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                        main2 = Dispatchers.getMain();
                        anonymousClass12 = new AnonymousClass1(this.$callback, objectRef3, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 5;
                        if (BuildersKt.withContext(main2, anonymousClass12, this) == coroutine_suspended) {
                        }
                    } catch (Exception e2) {
                        e = e2;
                        obj3 = objectRef3;
                        e.printStackTrace();
                        FlowerRepository flowerRepository3 = FlowerRepository.INSTANCE;
                        this.L$0 = obj3;
                        this.L$1 = null;
                        this.label = 6;
                        objectRef = obj3;
                        if (FlowerRepository.postFlowerInfo$default(flowerRepository3, null, this, 1, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                        main = Dispatchers.getMain();
                        anonymousClass1 = new AnonymousClass1(this.$callback, objectRef, null);
                        this.L$0 = null;
                        this.label = 7;
                        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj3 = objectRef3;
                        Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                        MainCoroutineDispatcher main3 = Dispatchers.getMain();
                        AnonymousClass1 anonymousClass13 = new AnonymousClass1(this.$callback, obj3, null);
                        this.L$0 = th;
                        this.L$1 = null;
                        this.label = 8;
                        if (BuildersKt.withContext(main3, anonymousClass13, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        th = th;
                        FlowerRepository.INSTANCE.subscribeNextFlowerTask();
                        throw th;
                    }
                    FlowerRepository.INSTANCE.subscribeNextFlowerTask();
                    return Unit.INSTANCE;
                case 4:
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objectRef3 = objectRef2;
                    Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                    main2 = Dispatchers.getMain();
                    anonymousClass12 = new AnonymousClass1(this.$callback, objectRef3, null);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 5;
                    if (BuildersKt.withContext(main2, anonymousClass12, this) == coroutine_suspended) {
                    }
                    FlowerRepository.INSTANCE.subscribeNextFlowerTask();
                    return Unit.INSTANCE;
                case 5:
                case 7:
                    ResultKt.throwOnFailure(obj);
                    FlowerRepository.INSTANCE.subscribeNextFlowerTask();
                    return Unit.INSTANCE;
                case 6:
                    Ref.ObjectRef objectRef4 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objectRef = objectRef4;
                    Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                    main = Dispatchers.getMain();
                    anonymousClass1 = new AnonymousClass1(this.$callback, objectRef, null);
                    this.L$0 = null;
                    this.label = 7;
                    if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    FlowerRepository.INSTANCE.subscribeNextFlowerTask();
                    return Unit.INSTANCE;
                case 8:
                    th = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    FlowerRepository.INSTANCE.subscribeNextFlowerTask();
                    throw th;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.flower.FlowerRepository$getLatestFlowers$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: FlowerResponsity.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.flower.FlowerRepository$getLatestFlowers$2$1", m86453f = "FlowerResponsity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Integer, Unit> $callback;
            final /* synthetic */ Ref.ObjectRef<Integer> $currUnClaimCount;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Function1<? super Integer, Unit> function1, Ref.ObjectRef<Integer> objectRef, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$currUnClaimCount = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$callback, this.$currUnClaimCount, continuation);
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
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function1<Integer, Unit> function1 = this.$callback;
                if (function1 == null) {
                    return null;
                }
                function1.invoke(this.$currUnClaimCount.element);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getLatestFlowers$default(FlowerRepository flowerRepository, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        return flowerRepository.getLatestFlowers(function1, continuation);
    }

    @Nullable
    public final Object getLatestFlowers(@Nullable Function1<? super Integer, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C222282(function1, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static /* synthetic */ Object postFlowerInfo$default(FlowerRepository flowerRepository, FlowerInfo flowerInfo, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            flowerInfo = null;
        }
        return flowerRepository.postFlowerInfo(flowerInfo, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object postFlowerInfo(FlowerInfo flowerInfo, Continuation<? super Integer> continuation) {
        C222291 c222291;
        FlowerInfo flowerInfo2;
        Ref.IntRef intRef;
        if (continuation instanceof C222291) {
            c222291 = (C222291) continuation;
            int i = c222291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c222291.label = i - Integer.MIN_VALUE;
            } else {
                c222291 = new C222291(continuation);
            }
        }
        Object obj = c222291.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c222291.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (flowerInfo == null) {
                return null;
            }
            FlowerInfo value = UserDataSpace.INSTANCE.getCurrentFlowerInfo().getValue();
            int amount = value != null ? value.getAmount() : 0;
            Ref.IntRef intRef2 = new Ref.IntRef();
            Integer value2 = getUnClaimFlowers().getValue();
            if (value2 == null) {
                value2 = Boxing.boxInt(0);
            }
            intRef2.element = value2.intValue();
            int iMax = Math.max(0, flowerInfo.getAmount() - amount);
            if (iMax > 0) {
                intRef2.element += iMax;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C222302 c222302 = new C222302(intRef2, flowerInfo, null);
            c222291.L$0 = flowerInfo;
            c222291.L$1 = intRef2;
            c222291.label = 1;
            if (BuildersKt.withContext(main, c222302, c222291) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowerInfo2 = flowerInfo;
            intRef = intRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) c222291.L$1;
            flowerInfo2 = (FlowerInfo) c222291.L$0;
            ResultKt.throwOnFailure(obj);
        }
        UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
        userDataSpace.updateUnClaimFlowersStorage(intRef.element);
        StringBuilder sb = new StringBuilder();
        sb.append("postFlowerInfo: ");
        FlowerInfo value3 = userDataSpace.getCurrentFlowerInfo().getValue();
        sb.append(value3 != null ? Boxing.boxInt(value3.getAmount()) : null);
        Log.d("FlowerRepository", sb.toString());
        userDataSpace.updateFlowerStorage(flowerInfo2);
        return Boxing.boxInt(intRef.element);
    }

    /* JADX INFO: renamed from: com.tmall.campus.flower.FlowerRepository$postFlowerInfo$2 */
    /* JADX INFO: compiled from: FlowerResponsity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.flower.FlowerRepository$postFlowerInfo$2", m86453f = "FlowerResponsity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.IntRef $currUnClaimFlowers;
        final /* synthetic */ FlowerInfo $newInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222302(Ref.IntRef intRef, FlowerInfo flowerInfo, Continuation<? super C222302> continuation) {
            super(2, continuation);
            this.$currUnClaimFlowers = intRef;
            this.$newInfo = flowerInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222302(this.$currUnClaimFlowers, this.$newInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
            userDataSpace.getUnclaimedFlowers().setValue(Boxing.boxInt(this.$currUnClaimFlowers.element));
            userDataSpace.getCurrentFlowerInfo().setValue(this.$newInfo);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.flower.FlowerRepository$sendFlower$2 */
    /* JADX INFO: compiled from: FlowerResponsity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.flower.FlowerRepository$sendFlower$2", m86453f = "FlowerResponsity.kt", m86454i = {1, 1, 2, 2, 4, 4}, m86455l = {85, 93, 96, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, 103, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED}, m86456m = "invokeSuspend", m86457n = {"isSendFlower", "result", "isSendFlower", "result", "isSendFlower", "result"}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nFlowerResponsity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowerResponsity.kt\ncom/tmall/campus/flower/FlowerRepository$sendFlower$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
    public static final class C222312 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $amount;
        final /* synthetic */ String $bizId;
        final /* synthetic */ String $bizType;
        final /* synthetic */ Function3<Boolean, Integer, String, Unit> $callback;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C222312(String str, String str2, int i, Function3<? super Boolean, ? super Integer, ? super String, Unit> function3, Continuation<? super C222312> continuation) {
            super(2, continuation);
            this.$bizType = str;
            this.$bizId = str2;
            this.$amount = i;
            this.$callback = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222312(this.$bizType, this.$bizId, this.$amount, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222312) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 8, insn: 0x0064: MOVE (r12 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:20:0x0064 */
        /* JADX WARN: Not initialized variable reg: 8, insn: 0x0069: MOVE (r12 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:22:0x0069 */
        /* JADX WARN: Not initialized variable reg: 9, insn: 0x0065: MOVE (r10 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:20:0x0064 */
        /* JADX WARN: Not initialized variable reg: 9, insn: 0x006a: MOVE (r10 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:22:0x0069 */
        /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00e6 A[Catch: all -> 0x0063, Exception -> 0x0068, TRY_LEAVE, TryCatch #10 {Exception -> 0x0068, all -> 0x0063, blocks: (B:17:0x0059, B:24:0x0077, B:39:0x00c4, B:41:0x00e6), top: B:100:0x000f }] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0110 A[Catch: all -> 0x0129, Exception -> 0x012c, TryCatch #3 {Exception -> 0x012c, blocks: (B:52:0x0107, B:54:0x0110, B:56:0x0116, B:58:0x0124, B:63:0x012f, B:75:0x0181, B:77:0x0187, B:79:0x018d, B:80:0x0190), top: B:99:0x0107 }] */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0175 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0187 A[Catch: all -> 0x0129, Exception -> 0x012c, TryCatch #3 {Exception -> 0x012c, blocks: (B:52:0x0107, B:54:0x0110, B:56:0x0116, B:58:0x0124, B:63:0x012f, B:75:0x0181, B:77:0x0187, B:79:0x018d, B:80:0x0190), top: B:99:0x0107 }] */
        /* JADX WARN: Removed duplicated region for block: B:83:0x01b5 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:92:0x01e5 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:97:0x020d A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Ref.BooleanRef booleanRef;
            Ref.BooleanRef booleanRef2;
            Ref.ObjectRef objectRef3;
            Ref.ObjectRef objectRef4;
            Ref.BooleanRef booleanRef3;
            MainCoroutineDispatcher main;
            AnonymousClass3 anonymousClass3;
            MainCoroutineDispatcher main2;
            AnonymousClass3 anonymousClass32;
            Object objIsLogin;
            Ref.ObjectRef objectRef5;
            UserDataSpace userDataSpace;
            Ref.BooleanRef booleanRef4;
            Ref.ObjectRef objectRef6;
            APICall<SendFlowerStatus> aPICallSendFlowers;
            T t;
            Object objExecuteImplUseFailServMessage;
            BaseResponse baseResponse;
            BaseResponse baseResponse2;
            String message;
            Ref.BooleanRef booleanRef5;
            Ref.ObjectRef objectRef7;
            MainCoroutineDispatcher main3;
            AnonymousClass3 anonymousClass33;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
                objectRef4 = objectRef3;
                booleanRef2 = booleanRef3;
            } catch (Throwable th2) {
                th = th2;
                objectRef2 = objectRef;
                booleanRef2 = booleanRef;
            }
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    UserCenter userCenter = UserCenter.INSTANCE;
                    this.label = 1;
                    objIsLogin = userCenter.isLogin(this);
                    if (objIsLogin == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) objIsLogin).booleanValue()) {
                        Logger.w$default(Logger.INSTANCE, "FlowerRepository", "not login, skip to give flower", null, 4, null);
                        return Unit.INSTANCE;
                    }
                    Ref.BooleanRef booleanRef6 = new Ref.BooleanRef();
                    objectRef5 = new Ref.ObjectRef();
                    try {
                        userDataSpace = UserDataSpace.INSTANCE;
                        this.L$0 = booleanRef6;
                        this.L$1 = objectRef5;
                        this.label = 2;
                        break;
                    } catch (Exception e2) {
                        e = e2;
                        booleanRef2 = booleanRef6;
                        objectRef4 = objectRef5;
                        e.printStackTrace();
                        Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                        main2 = Dispatchers.getMain();
                        anonymousClass32 = new AnonymousClass3(this.$callback, booleanRef2, this.$amount, objectRef4, this.$bizId, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 7;
                        if (BuildersKt.withContext(main2, anonymousClass32, this) == coroutine_suspended) {
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th = th3;
                        booleanRef2 = booleanRef6;
                        objectRef2 = objectRef5;
                        Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                        main = Dispatchers.getMain();
                        anonymousClass3 = new AnonymousClass3(this.$callback, booleanRef2, this.$amount, objectRef2, this.$bizId, null);
                        this.L$0 = th;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 8;
                        if (BuildersKt.withContext(main, anonymousClass3, this) != coroutine_suspended) {
                        }
                    }
                    if (userDataSpace.setupFlowNotifies(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    booleanRef4 = booleanRef6;
                    objectRef6 = objectRef5;
                    aPICallSendFlowers = ((FlowerApiService) APICenter.get().create(FlowerApiService.class)).sendFlowers(this.$bizType, this.$bizId, UUIDGenerator.INSTANCE.newOne(), Boxing.boxInt(this.$amount));
                    if (aPICallSendFlowers == null) {
                        this.L$0 = booleanRef4;
                        this.L$1 = objectRef6;
                        this.L$2 = objectRef6;
                        this.label = 3;
                        objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallSendFlowers, this);
                        if (objExecuteImplUseFailServMessage == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        booleanRef2 = booleanRef4;
                        objectRef5 = objectRef6;
                        try {
                            objectRef4 = objectRef5;
                            t = (BaseResponse) objExecuteImplUseFailServMessage;
                            try {
                                objectRef6.element = t;
                                baseResponse = (BaseResponse) objectRef4.element;
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                                Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                                main2 = Dispatchers.getMain();
                                anonymousClass32 = new AnonymousClass3(this.$callback, booleanRef2, this.$amount, objectRef4, this.$bizId, null);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 7;
                                if (BuildersKt.withContext(main2, anonymousClass32, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            objectRef4 = objectRef5;
                            e.printStackTrace();
                            Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                            main2 = Dispatchers.getMain();
                            anonymousClass32 = new AnonymousClass3(this.$callback, booleanRef2, this.$amount, objectRef4, this.$bizId, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(main2, anonymousClass32, this) == coroutine_suspended) {
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th4) {
                            th = th4;
                            objectRef2 = objectRef5;
                            Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                            main = Dispatchers.getMain();
                            anonymousClass3 = new AnonymousClass3(this.$callback, booleanRef2, this.$amount, objectRef2, this.$bizId, null);
                            this.L$0 = th;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 8;
                            if (BuildersKt.withContext(main, anonymousClass3, this) != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            throw th;
                        }
                        if (baseResponse != null || !baseResponse.getIsSuccessful()) {
                            baseResponse2 = (BaseResponse) objectRef4.element;
                            if (baseResponse2 != null && (message = baseResponse2.getMessage()) != null) {
                                ToastUtils.showToast$default(message, 0, 2, null);
                            }
                            Unit unit = Unit.INSTANCE;
                            Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                            MainCoroutineDispatcher main4 = Dispatchers.getMain();
                            AnonymousClass3 anonymousClass34 = new AnonymousClass3(this.$callback, booleanRef2, this.$amount, objectRef4, this.$bizId, null);
                            this.L$0 = unit;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 4;
                            return BuildersKt.withContext(main4, anonymousClass34, this) == coroutine_suspended ? coroutine_suspended : unit;
                        }
                        FlowerInfo value = UserDataSpace.INSTANCE.getCurrentFlowerInfo().getValue();
                        int amount = value != null ? value.getAmount() : 0;
                        MainCoroutineDispatcher main5 = Dispatchers.getMain();
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(amount, this.$amount, null);
                        this.L$0 = booleanRef2;
                        this.L$1 = objectRef4;
                        this.L$2 = null;
                        this.label = 5;
                        if (BuildersKt.withContext(main5, anonymousClass2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        booleanRef5 = booleanRef2;
                        objectRef7 = objectRef4;
                        try {
                            booleanRef5.element = true;
                            Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                            main3 = Dispatchers.getMain();
                            anonymousClass33 = new AnonymousClass3(this.$callback, booleanRef5, this.$amount, objectRef7, this.$bizId, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 6;
                            if (BuildersKt.withContext(main3, anonymousClass33, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            booleanRef2 = booleanRef5;
                            objectRef4 = objectRef7;
                            e.printStackTrace();
                            Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                            main2 = Dispatchers.getMain();
                            anonymousClass32 = new AnonymousClass3(this.$callback, booleanRef2, this.$amount, objectRef4, this.$bizId, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(main2, anonymousClass32, this) == coroutine_suspended) {
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            booleanRef2 = booleanRef5;
                            objectRef2 = objectRef7;
                            Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                            main = Dispatchers.getMain();
                            anonymousClass3 = new AnonymousClass3(this.$callback, booleanRef2, this.$amount, objectRef2, this.$bizId, null);
                            this.L$0 = th;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 8;
                            if (BuildersKt.withContext(main, anonymousClass3, this) != coroutine_suspended) {
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    t = 0;
                    objectRef4 = objectRef6;
                    booleanRef2 = booleanRef4;
                    objectRef6.element = t;
                    baseResponse = (BaseResponse) objectRef4.element;
                    if (baseResponse != null) {
                    }
                    baseResponse2 = (BaseResponse) objectRef4.element;
                    if (baseResponse2 != null) {
                        ToastUtils.showToast$default(message, 0, 2, null);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                    MainCoroutineDispatcher main42 = Dispatchers.getMain();
                    AnonymousClass3 anonymousClass342 = new AnonymousClass3(this.$callback, booleanRef2, this.$amount, objectRef4, this.$bizId, null);
                    this.L$0 = unit2;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 4;
                    if (BuildersKt.withContext(main42, anonymousClass342, this) == coroutine_suspended) {
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objIsLogin = obj;
                    if (((Boolean) objIsLogin).booleanValue()) {
                    }
                    break;
                case 2:
                    objectRef6 = (Ref.ObjectRef) this.L$1;
                    booleanRef4 = (Ref.BooleanRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    aPICallSendFlowers = ((FlowerApiService) APICenter.get().create(FlowerApiService.class)).sendFlowers(this.$bizType, this.$bizId, UUIDGenerator.INSTANCE.newOne(), Boxing.boxInt(this.$amount));
                    if (aPICallSendFlowers == null) {
                    }
                    break;
                case 3:
                    Ref.ObjectRef objectRef8 = (Ref.ObjectRef) this.L$2;
                    Ref.ObjectRef objectRef9 = (Ref.ObjectRef) this.L$1;
                    Ref.BooleanRef booleanRef7 = (Ref.BooleanRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    booleanRef2 = booleanRef7;
                    objectRef5 = objectRef9;
                    objectRef6 = objectRef8;
                    objExecuteImplUseFailServMessage = obj;
                    objectRef4 = objectRef5;
                    t = (BaseResponse) objExecuteImplUseFailServMessage;
                    objectRef6.element = t;
                    baseResponse = (BaseResponse) objectRef4.element;
                    if (baseResponse != null) {
                    }
                    baseResponse2 = (BaseResponse) objectRef4.element;
                    if (baseResponse2 != null) {
                    }
                    Unit unit22 = Unit.INSTANCE;
                    Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                    MainCoroutineDispatcher main422 = Dispatchers.getMain();
                    AnonymousClass3 anonymousClass3422 = new AnonymousClass3(this.$callback, booleanRef2, this.$amount, objectRef4, this.$bizId, null);
                    this.L$0 = unit22;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 4;
                    if (BuildersKt.withContext(main422, anonymousClass3422, this) == coroutine_suspended) {
                    }
                    break;
                case 4:
                    Unit unit3 = (Unit) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    return unit3;
                case 5:
                    Ref.ObjectRef objectRef10 = (Ref.ObjectRef) this.L$1;
                    Ref.BooleanRef booleanRef8 = (Ref.BooleanRef) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objectRef7 = objectRef10;
                        booleanRef5 = booleanRef8;
                        booleanRef5.element = true;
                        Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                        main3 = Dispatchers.getMain();
                        anonymousClass33 = new AnonymousClass3(this.$callback, booleanRef5, this.$amount, objectRef7, this.$bizId, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 6;
                        if (BuildersKt.withContext(main3, anonymousClass33, this) == coroutine_suspended) {
                        }
                    } catch (Exception e6) {
                        e = e6;
                        objectRef4 = objectRef10;
                        booleanRef2 = booleanRef8;
                        e.printStackTrace();
                        Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                        main2 = Dispatchers.getMain();
                        anonymousClass32 = new AnonymousClass3(this.$callback, booleanRef2, this.$amount, objectRef4, this.$bizId, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 7;
                        if (BuildersKt.withContext(main2, anonymousClass32, this) == coroutine_suspended) {
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th6) {
                        th = th6;
                        objectRef2 = objectRef10;
                        booleanRef2 = booleanRef8;
                        Log.d("FlowerRepository", "getLatestFlowers: callback invoke");
                        main = Dispatchers.getMain();
                        anonymousClass3 = new AnonymousClass3(this.$callback, booleanRef2, this.$amount, objectRef2, this.$bizId, null);
                        this.L$0 = th;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 8;
                        if (BuildersKt.withContext(main, anonymousClass3, this) != coroutine_suspended) {
                        }
                    }
                    return Unit.INSTANCE;
                case 6:
                case 7:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 8:
                    Throwable th7 = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th7;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.flower.FlowerRepository$sendFlower$2$2, reason: invalid class name */
        /* JADX INFO: compiled from: FlowerResponsity.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.flower.FlowerRepository$sendFlower$2$2", m86453f = "FlowerResponsity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $amount;
            final /* synthetic */ int $currFlowers;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(int i, int i2, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$currFlowers = i;
                this.$amount = i2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(this.$currFlowers, this.$amount, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int i = this.$currFlowers;
                int i2 = this.$amount;
                if (i - i2 > 0) {
                    FlowerInfo flowerInfo = new FlowerInfo(i - i2);
                    UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
                    userDataSpace.getCurrentFlowerInfo().setValue(flowerInfo);
                    userDataSpace.updateFlowerStorage(flowerInfo);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.flower.FlowerRepository$sendFlower$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: FlowerResponsity.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.flower.FlowerRepository$sendFlower$2$3", m86453f = "FlowerResponsity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $amount;
            final /* synthetic */ String $bizId;
            final /* synthetic */ Function3<Boolean, Integer, String, Unit> $callback;
            final /* synthetic */ Ref.BooleanRef $isSendFlower;
            final /* synthetic */ Ref.ObjectRef<BaseResponse<SendFlowerStatus>> $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass3(Function3<? super Boolean, ? super Integer, ? super String, Unit> function3, Ref.BooleanRef booleanRef, int i, Ref.ObjectRef<BaseResponse<SendFlowerStatus>> objectRef, String str, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$callback = function3;
                this.$isSendFlower = booleanRef;
                this.$amount = i;
                this.$result = objectRef;
                this.$bizId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass3(this.$callback, this.$isSendFlower, this.$amount, this.$result, this.$bizId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                SendFlowerStatus data;
                FlowerRankInfo pointLeaderboard;
                ErrorCode code;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function3<Boolean, Integer, String, Unit> function3 = this.$callback;
                if (function3 != null) {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(this.$isSendFlower.element);
                    Integer numBoxInt = Boxing.boxInt(this.$amount);
                    BaseResponse<SendFlowerStatus> baseResponse = this.$result.element;
                    function3.invoke(boolBoxBoolean, numBoxInt, (baseResponse == null || (code = baseResponse.getCode()) == null) ? null : code.getValue());
                }
                BaseResponse<SendFlowerStatus> baseResponse2 = this.$result.element;
                if (baseResponse2 == null || (data = baseResponse2.getData()) == null || (pointLeaderboard = data.getPointLeaderboard()) == null) {
                    return null;
                }
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new FlowerRankInfoEvent(pointLeaderboard, this.$bizId), false, false, 4, null);
                return Unit.INSTANCE;
            }
        }
    }

    @Nullable
    public final Object sendFlower(@NotNull String str, @NotNull String str2, int i, @Nullable Function3<? super Boolean, ? super Integer, ? super String, Unit> function3, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C222312(str, str2, i, function3, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @NotNull
    public final MutableLiveData<FlowerInfo> getFlowerInfo() {
        return UserDataSpace.INSTANCE.getCurrentFlowerInfo();
    }

    @NotNull
    public final MutableLiveData<Integer> getUnClaimFlowers() {
        return UserDataSpace.INSTANCE.getUnclaimedFlowers();
    }

    public final void subscribeNextFlowerTask() {
        Handler handler2 = handler;
        handler2.removeCallbacksAndMessages(null);
        String stringConfig = ConfigUtils.readStringConfig("flower_task_duration", "180000");
        Runnable runnable = new Runnable() { // from class: com.tmall.campus.flower.FlowerRepository$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FlowerRepository.subscribeNextFlowerTask$lambda$0();
            }
        };
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(stringConfig);
        handler2.postDelayed(runnable, longOrNull != null ? longOrNull.longValue() : 180000L);
    }

    public static final void subscribeNextFlowerTask$lambda$0() {
        CoroutineExtensionsKt.appLaunch$default(null, null, new FlowerRepository$subscribeNextFlowerTask$1$1(null), 3, null);
    }

    public final void clearTask() {
        handler.removeCallbacksAndMessages(null);
    }
}
