package com.tmall.campus.p1481ad.manager;

import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.api.AdRepository;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1481ad.mapper.AdMapper;
import com.tmall.campus.p1481ad.ubixad.splashad.utils.SplashAdUtil;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: compiled from: AdManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/ad/manager/AdManager;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", "init", "()V", "getAdResourceData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/tmall/campus/ad/bean/AdResourceCode;", "data", "updateCampusAdData", "(Lcom/tmall/campus/ad/bean/AdResourceCode;)V", "RESOURCEID", "Ljava/lang/String;", "resourceId", "", "isDownloading", "Z", "<init>", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdManager.kt\ncom/tmall/campus/ad/manager/AdManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
public final class AdManager implements IConfigListener {

    @NotNull
    public static final AdManager INSTANCE = new AdManager();

    @NotNull
    public static final String RESOURCEID;
    public static boolean isDownloading;

    @NotNull
    public static String resourceId;

    /* JADX INFO: renamed from: com.tmall.campus.ad.manager.AdManager$getAdResourceData$1 */
    /* JADX INFO: compiled from: AdManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.manager.AdManager", m86453f = "AdManager.kt", m86454i = {0, 1, 1}, m86455l = {37, 49}, m86456m = "getAdResourceData", m86457n = {"this", "this", "response"}, m86458s = {"L$0", "L$0", "L$1"})
    public static final class C210931 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C210931(Continuation<? super C210931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdManager.this.getAdResourceData(this);
        }
    }

    static {
        String str = AppInfo.INSTANCE.getEnv() == 0 ? "16" : AgooConstants.ACK_PACK_ERROR;
        RESOURCEID = str;
        resourceId = str;
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.manager.AdManager$init$1 */
    /* JADX INFO: compiled from: AdManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.manager.AdManager$init$1", m86453f = "AdManager.kt", m86454i = {}, m86455l = {30}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C210941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C210941(Continuation<? super C210941> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C210941(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C210941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AdManager adManager = AdManager.INSTANCE;
                this.label = 1;
                if (adManager.getAdResourceData(this) == coroutine_suspended) {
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

    public final void init() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C210941(null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAdResourceData(@NotNull Continuation<? super Unit> continuation) {
        C210931 c210931;
        AdManager adManager;
        BaseResponse baseResponse;
        AdManager adManager2;
        if (continuation instanceof C210931) {
            c210931 = (C210931) continuation;
            int i = c210931.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c210931.label = i - Integer.MIN_VALUE;
            } else {
                c210931 = new C210931(continuation);
            }
        }
        Object adResourceCode = c210931.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c210931.label;
        try {
            try {
            } catch (Exception e) {
                System.out.println((Object) ("An error occurred during image downloading: " + e.getMessage()));
            }
            if (i2 == 0) {
                ResultKt.throwOnFailure(adResourceCode);
                if (SplashAdUtil.INSTANCE.operateAdSwitch() && !isDownloading) {
                    resourceId = ConfigUtils.readStringConfig("campus_advertisement_resourceId", RESOURCEID);
                    AdRepository adRepository = AdRepository.INSTANCE;
                    String str = resourceId;
                    String campusId = SchoolUtils.INSTANCE.getCampusId();
                    if (campusId == null) {
                        campusId = BiddingConst.ADN_ID.OTHER;
                    }
                    c210931.L$0 = this;
                    c210931.label = 1;
                    adResourceCode = adRepository.getAdResourceCode(str, MUSConfig.ANDROID, campusId, c210931);
                    if (adResourceCode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    adManager = this;
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                baseResponse = (BaseResponse) c210931.L$1;
                adManager2 = (AdManager) c210931.L$0;
                ResultKt.throwOnFailure(adResourceCode);
                adManager2.updateCampusAdData((AdResourceCode) baseResponse.getData());
                return Unit.INSTANCE;
            }
            adManager = (AdManager) c210931.L$0;
            ResultKt.throwOnFailure(adResourceCode);
            BaseResponse baseResponse2 = (BaseResponse) adResourceCode;
            if (baseResponse2 == null || !baseResponse2.getIsSuccessful()) {
                KVPreferences.INSTANCE.remove("ad_resource_list");
                return Unit.INSTANCE;
            }
            if (baseResponse2.getData() != null) {
                AdResourceCode adResourceCode2 = (AdResourceCode) baseResponse2.getData();
                if (adResourceCode2 != null) {
                    SplashAdUtil.INSTANCE.compareAdCache(adResourceCode2);
                }
                List<String> adDownloadUrl = AdMapper.INSTANCE.getAdDownloadUrl((AdResourceCode) baseResponse2.getData());
                isDownloading = true;
                AdResourceManager adResourceManager = AdResourceManager.INSTANCE;
                c210931.L$0 = adManager;
                c210931.L$1 = baseResponse2;
                c210931.label = 2;
                if (adResourceManager.downloadImage(adDownloadUrl, c210931) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                baseResponse = baseResponse2;
                adManager2 = adManager;
                adManager2.updateCampusAdData((AdResourceCode) baseResponse.getData());
            }
            return Unit.INSTANCE;
        } finally {
            isDownloading = false;
        }
    }

    public final void updateCampusAdData(AdResourceCode data) {
        CampusAd.INSTANCE.updateAdData(data);
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "campus_advertisement_resourceId")) {
            if (value == null) {
                value = RESOURCEID;
            }
            resourceId = value;
        }
    }
}
