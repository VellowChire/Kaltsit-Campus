package com.tmall.campus.home;

import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.baseschool.api.CampusDBRepository;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.baseschool.p1485db.entity.CampusEntity;
import com.tmall.campus.home.api.MainRepository;
import com.tmall.campus.home.main.bean.HomeListItem;
import com.tmall.campus.home.main.bean.MainPageInfo;
import com.tmall.campus.home.main.bean.QuickLinkDetail;
import com.tmall.campus.home.main.mapper.HomeListItemMapper;
import com.tmall.campus.launcher.review.VersionManager;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.BaseMapper;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.Collection;
import java.util.List;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: MainViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 12\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b/\u00100J\u0010\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0006\u0010\u0004J\u001a\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b\f\u0010\u0004J\u0010\u0010\r\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\r\u0010\u0004J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR-\u0010\u001f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d\u0018\u00010\u001c0\u001b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R'\u0010$\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u001c0\u001b8\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"R*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00062"}, m86443d2 = {"Lcom/tmall/campus/home/MainViewModel;", "Landroidx/lifecycle/ViewModel;", "", "hasCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "loadMainPageCache", "", "campusId", "refreshMainPageInfo", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/baseschool/bean/CampusInfo;", "getCampusInfoCache", "loadQuickLinkDetail", "campusInfo", "checkCurCampusValid", "(Lcom/tmall/campus/baseschool/bean/CampusInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPageId", "()Ljava/lang/String;", "pageId", "loadMainPageInfo", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "combineExtParam", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/tmall/campus/home/main/mapper/HomeListItemMapper;", "homeListItemMapper", "Lcom/tmall/campus/home/main/mapper/HomeListItemMapper;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "mainFrameworkInfo", "Landroidx/lifecycle/MutableLiveData;", "getMainFrameworkInfo", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/home/main/bean/QuickLinkDetail;", "quickLinkDetail", "getQuickLinkDetail", "showInvalidCampusDialog", "getShowInvalidCampusDialog", "Lkotlin/Function0;", "onSilentRefreshStart", "Lkotlin/jvm/functions/Function0;", "getOnSilentRefreshStart", "()Lkotlin/jvm/functions/Function0;", "setOnSilentRefreshStart", "(Lkotlin/jvm/functions/Function0;)V", "<init>", "()V", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMainViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainViewModel.kt\ncom/tmall/campus/home/MainViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
public final class MainViewModel extends ViewModel {

    @Nullable
    public Function0<Unit> onSilentRefreshStart;

    @NotNull
    public HomeListItemMapper homeListItemMapper = new HomeListItemMapper();

    @NotNull
    public final MutableLiveData<BaseResponse<List<HomeListItem>>> mainFrameworkInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<BaseResponse<QuickLinkDetail>> quickLinkDetail = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Boolean> showInvalidCampusDialog = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.home.MainViewModel$loadMainPageInfo$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.MainViewModel", m86453f = "MainViewModel.kt", m86454i = {0}, m86455l = {110}, m86456m = "loadMainPageInfo", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C222361 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C222361(Continuation<? super C222361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainViewModel.this.loadMainPageInfo(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.MainViewModel$loadQuickLinkDetail$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.MainViewModel", m86453f = "MainViewModel.kt", m86454i = {0}, m86455l = {155}, m86456m = "loadQuickLinkDetail", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C222371 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C222371(Continuation<? super C222371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainViewModel.this.loadQuickLinkDetail(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.MainViewModel$refreshMainPageInfo$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.MainViewModel", m86453f = "MainViewModel.kt", m86454i = {0, 0, 0}, m86455l = {99, 102}, m86456m = "refreshMainPageInfo", m86457n = {"this", "campusId", "pageId"}, m86458s = {"L$0", "L$1", "L$2"})
    public static final class C222381 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C222381(Continuation<? super C222381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainViewModel.this.refreshMainPageInfo(null, this);
        }
    }

    @NotNull
    public final MutableLiveData<BaseResponse<List<HomeListItem>>> getMainFrameworkInfo() {
        return this.mainFrameworkInfo;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<QuickLinkDetail>> getQuickLinkDetail() {
        return this.quickLinkDetail;
    }

    @NotNull
    public final MutableLiveData<Boolean> getShowInvalidCampusDialog() {
        return this.showInvalidCampusDialog;
    }

    public final void setOnSilentRefreshStart(@Nullable Function0<Unit> function0) {
        this.onSilentRefreshStart = function0;
    }

    public final String getPageId() {
        String value = VersionManager.INSTANCE.getLatestVersionInfo().getValue();
        AppInfo appInfo = AppInfo.INSTANCE;
        if (Intrinsics.areEqual(value, appInfo.getAppVersionName())) {
            Logger.d$default(Logger.INSTANCE, "MainViewModel", "hit preview env, use page id: 903001", null, 4, null);
            return "903001";
        }
        Logger.d$default(Logger.INSTANCE, "MainViewModel", "not preview env, use env page id", null, 4, null);
        return appInfo.getEnv() == 0 ? "892011" : "885003";
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.MainViewModel$hasCache$2 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.MainViewModel$hasCache$2", m86453f = "MainViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        public C222342(Continuation<? super C222342> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222342(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C222342) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((CharSequence) KVPreferences.INSTANCE.get("main_page", "")).length() > 0);
        }
    }

    @Nullable
    public final Object hasCache(@NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C222342(null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.MainViewModel$loadMainPageCache$2 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.MainViewModel$loadMainPageCache$2", m86453f = "MainViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222352 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C222352(Continuation<? super C222352> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MainViewModel.this.new C222352(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222352) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) KVPreferences.INSTANCE.get("main_page", "");
            if (str.length() > 0) {
                try {
                    MainPageInfo mainPageInfo = (MainPageInfo) JSON.parseObject(str, MainPageInfo.class);
                    HomeListItemMapper homeListItemMapper = MainViewModel.this.homeListItemMapper;
                    Intrinsics.checkNotNull(mainPageInfo);
                    List list = (List) BaseMapper.transform$default(homeListItemMapper, mainPageInfo, 0, 2, null);
                    BaseResponse<List<HomeListItem>> value = MainViewModel.this.getMainFrameworkInfo().getValue();
                    if (!Intrinsics.areEqual(list, value != null ? value.getData() : null)) {
                        MainViewModel.this.getMainFrameworkInfo().postValue(new BaseResponse<>(ErrorCode.f71445OK, null, list, false, 8, null));
                    }
                } catch (Exception unused) {
                    MainViewModel.this.getMainFrameworkInfo().postValue(null);
                }
            } else {
                MainViewModel.this.getMainFrameworkInfo().postValue(null);
            }
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object loadMainPageCache(@NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C222352(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshMainPageInfo(@Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        C222381 c222381;
        String pageId;
        Object objHasCache;
        MainViewModel mainViewModel;
        Function0<Unit> function0;
        if (continuation instanceof C222381) {
            c222381 = (C222381) continuation;
            int i = c222381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c222381.label = i - Integer.MIN_VALUE;
            } else {
                c222381 = new C222381(continuation);
            }
        }
        Object obj = c222381.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c222381.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            pageId = getPageId();
            c222381.L$0 = this;
            c222381.L$1 = str;
            c222381.L$2 = pageId;
            c222381.label = 1;
            objHasCache = hasCache(c222381);
            if (objHasCache == coroutine_suspended) {
                return coroutine_suspended;
            }
            mainViewModel = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            String str2 = (String) c222381.L$2;
            String str3 = (String) c222381.L$1;
            mainViewModel = (MainViewModel) c222381.L$0;
            ResultKt.throwOnFailure(obj);
            pageId = str2;
            str = str3;
            objHasCache = obj;
        }
        if (!((Boolean) objHasCache).booleanValue() && (function0 = mainViewModel.onSilentRefreshStart) != null) {
            function0.invoke();
        }
        c222381.L$0 = null;
        c222381.L$1 = null;
        c222381.L$2 = null;
        c222381.label = 2;
        if (mainViewModel.loadMainPageInfo(pageId, str, c222381) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadMainPageInfo(String str, String str2, Continuation<? super Unit> continuation) {
        C222361 c222361;
        MainViewModel mainViewModel;
        if (continuation instanceof C222361) {
            c222361 = (C222361) continuation;
            int i = c222361.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c222361.label = i - Integer.MIN_VALUE;
            } else {
                c222361 = new C222361(continuation);
            }
        }
        C222361 c2223612 = c222361;
        Object mainPageFramework = c2223612.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2223612.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(mainPageFramework);
            Log.d("MainViewModel", "loadMainPageInfo: ");
            MainRepository mainRepository = MainRepository.INSTANCE;
            PreviewUtils previewUtils = PreviewUtils.INSTANCE;
            String strIsMainPreviewInDebug = previewUtils.isMainPreviewInDebug();
            String strIsMainDraftInDebug = previewUtils.isMainDraftInDebug();
            String strCombineExtParam = combineExtParam(str2);
            c2223612.L$0 = this;
            c2223612.label = 1;
            mainPageFramework = mainRepository.getMainPageFramework(str, strIsMainPreviewInDebug, strIsMainDraftInDebug, strCombineExtParam, c2223612);
            if (mainPageFramework == coroutine_suspended) {
                return coroutine_suspended;
            }
            mainViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mainViewModel = (MainViewModel) c2223612.L$0;
            ResultKt.throwOnFailure(mainPageFramework);
        }
        BaseResponse baseResponse = (BaseResponse) mainPageFramework;
        Log.d("MainViewModel", "loadMainPageInfo: " + baseResponse);
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            mainViewModel.mainFrameworkInfo.postValue(new BaseResponse<>(baseResponse != null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, null, false, 8, null));
            return Unit.INSTANCE;
        }
        if (baseResponse.getData() != null) {
            MainPageInfo mainPageInfo = (MainPageInfo) baseResponse.getData();
            Object obj = mainPageInfo != null ? (List) BaseMapper.transform$default(mainViewModel.homeListItemMapper, mainPageInfo, 0, 2, null) : null;
            if (obj != null && (!((Collection) obj).isEmpty())) {
                KVPreferences.INSTANCE.put("main_page", JSON.toJSONString(baseResponse.getData()));
                mainViewModel.mainFrameworkInfo.postValue(new BaseResponse<>(ErrorCode.f71445OK, baseResponse.getMessage(), obj, false, 8, null));
            } else {
                mainViewModel.mainFrameworkInfo.postValue(new BaseResponse<>(ErrorCode.EMPTY_DATA, null, null, false, 8, null));
            }
        }
        return Unit.INSTANCE;
    }

    public final String combineExtParam(String campusId) {
        JSONObject jSONObject = new JSONObject();
        if (campusId != null) {
            jSONObject.put("campusId", campusId);
        }
        String uIDSync = UserCenter.INSTANCE.getUIDSync();
        if (uIDSync != null && uIDSync.length() != 0) {
            jSONObject.put("campusUserId", uIDSync);
        }
        jSONObject.put("platform", "android");
        jSONObject.put("clientVersion", AppInfo.INSTANCE.getAppVersionName());
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.MainViewModel$getCampusInfoCache$2 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/baseschool/bean/CampusInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.MainViewModel$getCampusInfoCache$2", m86453f = "MainViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222332 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CampusInfo>, Object> {
        int label;

        public C222332(Continuation<? super C222332> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222332(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super CampusInfo> continuation) {
            return ((C222332) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SchoolUtils.INSTANCE.parseCampusInfo((String) KVPreferences.INSTANCE.get("campus", ""));
        }
    }

    @Nullable
    public final Object getCampusInfoCache(@NotNull Continuation<? super CampusInfo> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C222332(null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadQuickLinkDetail(@NotNull Continuation<? super Unit> continuation) {
        C222371 c222371;
        MainViewModel mainViewModel;
        if (continuation instanceof C222371) {
            c222371 = (C222371) continuation;
            int i = c222371.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c222371.label = i - Integer.MIN_VALUE;
            } else {
                c222371 = new C222371(continuation);
            }
        }
        Object quickLinkDetail = c222371.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c222371.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(quickLinkDetail);
            MainRepository mainRepository = MainRepository.INSTANCE;
            c222371.L$0 = this;
            c222371.label = 1;
            quickLinkDetail = mainRepository.getQuickLinkDetail(c222371);
            if (quickLinkDetail == coroutine_suspended) {
                return coroutine_suspended;
            }
            mainViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mainViewModel = (MainViewModel) c222371.L$0;
            ResultKt.throwOnFailure(quickLinkDetail);
        }
        BaseResponse<QuickLinkDetail> baseResponse = (BaseResponse) quickLinkDetail;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            mainViewModel.quickLinkDetail.postValue(baseResponse);
            return Unit.INSTANCE;
        }
        if (baseResponse.getData() == null) {
            mainViewModel.quickLinkDetail.postValue(new BaseResponse<>(ErrorCode.EMPTY_DATA, null, null, false, 8, null));
            return Unit.INSTANCE;
        }
        mainViewModel.quickLinkDetail.postValue(baseResponse);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.MainViewModel$checkCurCampusValid$2 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.MainViewModel$checkCurCampusValid$2", m86453f = "MainViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_SWITCH_COUNT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222322 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CampusInfo $campusInfo;
        int label;
        final /* synthetic */ MainViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222322(CampusInfo campusInfo, MainViewModel mainViewModel, Continuation<? super C222322> continuation) {
            super(2, continuation);
            this.$campusInfo = campusInfo;
            this.this$0 = mainViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222322(this.$campusInfo, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222322) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CampusDBRepository campusDBRepository = CampusDBRepository.INSTANCE;
            String id = this.$campusInfo.getId();
            final MainViewModel mainViewModel = this.this$0;
            campusDBRepository.queryCampusById(id, new Function1<CampusEntity, Unit>() { // from class: com.tmall.campus.home.MainViewModel.checkCurCampusValid.2.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CampusEntity campusEntity) {
                    invoke2(campusEntity);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable CampusEntity campusEntity) {
                    mainViewModel.getShowInvalidCampusDialog().postValue(Boolean.valueOf(campusEntity == null));
                }
            });
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object checkCurCampusValid(@NotNull CampusInfo campusInfo, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C222322(campusInfo, this, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
