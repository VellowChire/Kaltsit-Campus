package com.tmall.campus.and.main;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.tmall.campus.and.main.manager.MainTabManager;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.home.api.MainRepository;
import com.tmall.campus.home.bean.MainTabResource;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainActivityViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000bR!\u0010\u0003\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/and/main/MainActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "mainTabResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/home/bean/MainTabResource;", "getMainTabResource", "()Landroidx/lifecycle/MutableLiveData;", "getMainTabCache", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadMainTabConfig", "", "Companion", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MainActivityViewModel extends ViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String RESOURCEID;

    @NotNull
    public static String resourceId;

    @NotNull
    public final MutableLiveData<BaseResponse<MainTabResource>> mainTabResource = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.and.main.MainActivityViewModel$loadMainTabConfig$1 */
    /* JADX INFO: compiled from: MainActivityViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.MainActivityViewModel", m86453f = "MainActivityViewModel.kt", m86454i = {0, 1, 1}, m86455l = {40, 41}, m86456m = "loadMainTabConfig", m86457n = {"this", "this", "response"}, m86458s = {"L$0", "L$0", "L$1"})
    public static final class C212721 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C212721(Continuation<? super C212721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainActivityViewModel.this.loadMainTabConfig(this);
        }
    }

    /* JADX INFO: compiled from: MainActivityViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/and/main/MainActivityViewModel$Companion;", "", "", "RESOURCEID", "Ljava/lang/String;", "getRESOURCEID", "()Ljava/lang/String;", "CAMPUS_MAIN_TAB_RESOURCEID", "KEY_MAIN_TAB_CONFIG", "PLATFORM", "<init>", "()V", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final String getRESOURCEID() {
            return MainActivityViewModel.RESOURCEID;
        }
    }

    static {
        String str = AppInfo.INSTANCE.getEnv() == 0 ? "130" : "71";
        RESOURCEID = str;
        resourceId = str;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<MainTabResource>> getMainTabResource() {
        return this.mainTabResource;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadMainTabConfig(@NotNull Continuation<? super Unit> continuation) {
        C212721 c212721;
        MainActivityViewModel mainActivityViewModel;
        BaseResponse<MainTabResource> baseResponse;
        MainActivityViewModel mainActivityViewModel2;
        MainTabDataCheck mainTabDataCheck;
        MainTabResource data;
        if (continuation instanceof C212721) {
            c212721 = (C212721) continuation;
            int i = c212721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212721.label = i - Integer.MIN_VALUE;
            } else {
                c212721 = new C212721(continuation);
            }
        }
        Object mainTabConfigure = c212721.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212721.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(mainTabConfigure);
            if (!MainTabManager.INSTANCE.tabBarSwitch()) {
                KVPreferences.INSTANCE.remove("main_tab_config");
                return Unit.INSTANCE;
            }
            resourceId = ConfigUtils.readStringConfig("campus_main_tab_resourceId", RESOURCEID);
            MainRepository mainRepository = MainRepository.INSTANCE;
            String str = resourceId;
            c212721.L$0 = this;
            c212721.label = 1;
            mainTabConfigure = mainRepository.getMainTabConfigure(str, MUSConfig.ANDROID, c212721);
            if (mainTabConfigure == coroutine_suspended) {
                return coroutine_suspended;
            }
            mainActivityViewModel = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                baseResponse = (BaseResponse) c212721.L$1;
                mainActivityViewModel2 = (MainActivityViewModel) c212721.L$0;
                ResultKt.throwOnFailure(mainTabConfigure);
                if (baseResponse != null && baseResponse.getIsSuccessful() && baseResponse.getData() != null && !Intrinsics.areEqual(baseResponse.getData(), mainTabConfigure)) {
                    mainTabDataCheck = MainTabDataCheck.INSTANCE;
                    data = baseResponse.getData();
                    Intrinsics.checkNotNull(data);
                    if (!mainTabDataCheck.checkTabConfig(data)) {
                        KVPreferences.INSTANCE.put("main_tab_config", JSON.toJSONString(baseResponse.getData()));
                        mainActivityViewModel2.mainTabResource.postValue(baseResponse);
                    } else {
                        KVPreferences.INSTANCE.remove("main_tab_config");
                        mainActivityViewModel2.mainTabResource.postValue(null);
                    }
                }
                return Unit.INSTANCE;
            }
            mainActivityViewModel = (MainActivityViewModel) c212721.L$0;
            ResultKt.throwOnFailure(mainTabConfigure);
        }
        BaseResponse<MainTabResource> baseResponse2 = (BaseResponse) mainTabConfigure;
        c212721.L$0 = mainActivityViewModel;
        c212721.L$1 = baseResponse2;
        c212721.label = 2;
        Object mainTabCache = mainActivityViewModel.getMainTabCache(c212721);
        if (mainTabCache == coroutine_suspended) {
            return coroutine_suspended;
        }
        baseResponse = baseResponse2;
        mainTabConfigure = mainTabCache;
        mainActivityViewModel2 = mainActivityViewModel;
        if (baseResponse != null) {
            mainTabDataCheck = MainTabDataCheck.INSTANCE;
            data = baseResponse.getData();
            Intrinsics.checkNotNull(data);
            if (!mainTabDataCheck.checkTabConfig(data)) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.MainActivityViewModel$getMainTabCache$2 */
    /* JADX INFO: compiled from: MainActivityViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.MainActivityViewModel$getMainTabCache$2", m86453f = "MainActivityViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212712 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        int label;

        public C212712(Continuation<? super C212712> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212712(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo86887invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<Object> continuation) {
            return ((C212712) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) KVPreferences.INSTANCE.get("main_tab_config", "");
            if (str.length() <= 0) {
                return null;
            }
            try {
                return JSON.parseObject(str, MainTabResource.class);
            } catch (Exception e) {
                e.printStackTrace();
                return Unit.INSTANCE;
            }
        }
    }

    @Nullable
    public final Object getMainTabCache(@NotNull Continuation<Object> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C212712(null), continuation);
    }
}
