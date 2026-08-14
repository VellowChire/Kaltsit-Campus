package com.tmall.campus.p1481ad.manager;

import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1481ad.api.AdRepository;
import com.tmall.campus.p1481ad.bean.AdConfigData;
import com.tmall.campus.p1481ad.bean.AdConfigResource;
import com.tmall.campus.p1481ad.enums.AdSdkSourceType;
import com.tmall.campus.utils.Base64Utils;
import com.tmall.campus.utils.JsonUtil;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdConfigManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b \u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018R \u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR%\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0018¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/ad/manager/AdConfigManager;", "", "", "init", "()V", "getAdConfigData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "programNode", "Lcom/tmall/campus/ad/bean/AdConfigData;", "getAdConfig", "(Ljava/lang/String;)Lcom/tmall/campus/ad/bean/AdConfigData;", "nodeId", "getProgramType", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/tmall/campus/ad/bean/AdConfigResource$AdConfig;", "getProgramData", "(Ljava/lang/String;)Lcom/tmall/campus/ad/bean/AdConfigResource$AdConfig;", "getProgramAdId", "", "getTopLimit", "()I", "", "adConfigResource", "()Ljava/util/List;", "getLoactionAdConfig", "adConfig", "Ljava/util/List;", "defaultAdConfig$delegate", "Lkotlin/Lazy;", "getDefaultAdConfig", "defaultAdConfig", "<init>", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAdConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdConfigManager.kt\ncom/tmall/campus/ad/manager/AdConfigManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n766#2:187\n857#2,2:188\n1855#2,2:190\n1855#2,2:193\n1855#2,2:195\n1855#2,2:197\n1855#2,2:199\n1855#2,2:201\n1#3:192\n*S KotlinDebug\n*F\n+ 1 AdConfigManager.kt\ncom/tmall/campus/ad/manager/AdConfigManager\n*L\n59#1:187\n59#1:188,2\n96#1:190,2\n116#1:193,2\n129#1:195,2\n142#1:197,2\n157#1:199,2\n178#1:201,2\n*E\n"})
public final class AdConfigManager {

    @Nullable
    public static List<AdConfigResource.AdConfig> adConfig;

    @NotNull
    public static final AdConfigManager INSTANCE = new AdConfigManager();

    /* JADX INFO: renamed from: defaultAdConfig$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy defaultAdConfig = LazyKt__LazyJVMKt.lazy(new Function0<List<? extends AdConfigResource.AdConfig>>() { // from class: com.tmall.campus.ad.manager.AdConfigManager$defaultAdConfig$2
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final List<? extends AdConfigResource.AdConfig> invoke() {
            return AdConfigManager.INSTANCE.getLoactionAdConfig();
        }
    });

    /* JADX INFO: renamed from: com.tmall.campus.ad.manager.AdConfigManager$getAdConfigData$1 */
    /* JADX INFO: compiled from: AdConfigManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.manager.AdConfigManager", m86453f = "AdConfigManager.kt", m86454i = {}, m86455l = {35}, m86456m = "getAdConfigData", m86457n = {}, m86458s = {})
    public static final class C210901 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C210901(Continuation<? super C210901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdConfigManager.this.getAdConfigData(this);
        }
    }

    public final List<AdConfigResource.AdConfig> getDefaultAdConfig() {
        return (List) defaultAdConfig.getValue();
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.manager.AdConfigManager$init$1 */
    /* JADX INFO: compiled from: AdConfigManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.manager.AdConfigManager$init$1", m86453f = "AdConfigManager.kt", m86454i = {}, m86455l = {31}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C210911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C210911(Continuation<? super C210911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C210911(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C210911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AdConfigManager adConfigManager = AdConfigManager.INSTANCE;
                this.label = 1;
                if (adConfigManager.getAdConfigData(this) == coroutine_suspended) {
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
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C210911(null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAdConfigData(@NotNull Continuation<? super Unit> continuation) {
        C210901 c210901;
        if (continuation instanceof C210901) {
            c210901 = (C210901) continuation;
            int i = c210901.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c210901.label = i - Integer.MIN_VALUE;
            } else {
                c210901 = new C210901(continuation);
            }
        }
        Object adConfigCode = c210901.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c210901.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(adConfigCode);
            AdRepository adRepository = AdRepository.INSTANCE;
            c210901.label = 1;
            adConfigCode = adRepository.getAdConfigCode(c210901);
            if (adConfigCode == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(adConfigCode);
        }
        BaseResponse baseResponse = (BaseResponse) adConfigCode;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            return Unit.INSTANCE;
        }
        if (baseResponse.getData() != null) {
            KVPreferences.INSTANCE.put("ad_config", JSON.toJSONString(baseResponse.getData()));
        }
        return Unit.INSTANCE;
    }

    public final List<AdConfigResource.AdConfig> adConfigResource() {
        AdConfigResource adConfigResource;
        List<AdConfigResource.AdConfig> result;
        try {
            String str = (String) KVPreferences.INSTANCE.get("ad_config", "");
            if (!(!StringsKt__StringsJVMKt.isBlank(str)) || (adConfigResource = (AdConfigResource) JSON.parseObject(str, AdConfigResource.class)) == null || (result = adConfigResource.getResult()) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : result) {
                if (!Intrinsics.areEqual(((AdConfigResource.AdConfig) obj) != null ? r4.getProgramAdSourceType() : null, AdSdkSourceType.UBIX.getValue())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final List<AdConfigResource.AdConfig> getLoactionAdConfig() {
        AdConfigResource adConfigResource;
        try {
            String strDecodeToString = Base64Utils.INSTANCE.decodeToString(ConfigUtils.readStringConfig("advertisement_ubix_configList", ""));
            if (!JsonUtil.INSTANCE.isJson(strDecodeToString) || (adConfigResource = (AdConfigResource) JSON.parseObject(strDecodeToString, AdConfigResource.class)) == null) {
                return null;
            }
            return adConfigResource.getResult();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @NotNull
    public final AdConfigData getAdConfig(@NotNull String programNode) {
        Unit unit;
        Integer intOrNull;
        Boolean booleanStrictOrNull;
        Boolean booleanStrictOrNull2;
        Intrinsics.checkNotNullParameter(programNode, "programNode");
        List<AdConfigResource.AdConfig> listAdConfigResource = adConfigResource();
        if (listAdConfigResource != null) {
            adConfig = listAdConfigResource;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            adConfig = getDefaultAdConfig();
        }
        List<AdConfigResource.AdConfig> list = adConfig;
        int iIntValue = 0;
        if (list != null) {
            for (AdConfigResource.AdConfig adConfig2 : list) {
                if (Intrinsics.areEqual(programNode, adConfig2 != null ? adConfig2.getAdvertisingResourceCode() : null)) {
                    String androidIsOpen = adConfig2.getAndroidIsOpen();
                    boolean zBooleanValue = (androidIsOpen == null || (booleanStrictOrNull2 = StringsKt__StringsKt.toBooleanStrictOrNull(androidIsOpen)) == null) ? false : booleanStrictOrNull2.booleanValue();
                    String strIsShow = adConfig2.isShow();
                    boolean zBooleanValue2 = (strIsShow == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(strIsShow)) == null) ? true : booleanStrictOrNull.booleanValue();
                    String hasOpenFatigue = adConfig2.getHasOpenFatigue();
                    if (hasOpenFatigue == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(hasOpenFatigue), Boolean.TRUE)) {
                        iIntValue = AVMDLDataLoader.KeyIsEnableEventInfo;
                    } else {
                        String dayFatigueNum = adConfig2.getDayFatigueNum();
                        if (dayFatigueNum != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(dayFatigueNum)) != null) {
                            iIntValue = intOrNull.intValue();
                        }
                    }
                    return new AdConfigData(zBooleanValue, iIntValue, zBooleanValue2);
                }
            }
        }
        return new AdConfigData(false, 0, false);
    }

    @Nullable
    public final String getProgramType(@NotNull String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        if (adConfig == null) {
            adConfig = adConfigResource();
            Unit unit = Unit.INSTANCE;
        }
        List<AdConfigResource.AdConfig> list = adConfig;
        if (list != null) {
            for (AdConfigResource.AdConfig adConfig2 : list) {
                if (Intrinsics.areEqual(nodeId, adConfig2 != null ? adConfig2.getAdvertisingResourceCode() : null)) {
                    return adConfig2.getProgramAdType();
                }
            }
        }
        return null;
    }

    @Nullable
    public final AdConfigResource.AdConfig getProgramData(@Nullable String nodeId) {
        if (adConfig == null) {
            adConfig = adConfigResource();
            Unit unit = Unit.INSTANCE;
        }
        List<AdConfigResource.AdConfig> list = adConfig;
        if (list != null) {
            for (AdConfigResource.AdConfig adConfig2 : list) {
                if (Intrinsics.areEqual(nodeId, adConfig2 != null ? adConfig2.getAdvertisingResourceCode() : null)) {
                    return adConfig2;
                }
            }
        }
        return null;
    }

    @Nullable
    public final String getProgramAdId(@Nullable String nodeId) {
        if (adConfig == null) {
            adConfig = adConfigResource();
            Unit unit = Unit.INSTANCE;
        }
        List<AdConfigResource.AdConfig> list = adConfig;
        if (list == null) {
            return null;
        }
        for (AdConfigResource.AdConfig adConfig2 : list) {
            if (Intrinsics.areEqual(nodeId, adConfig2 != null ? adConfig2.getAdvertisingResourceCode() : null)) {
                if (adConfig2 != null) {
                    return adConfig2.getAndroidAdId();
                }
                return null;
            }
        }
        return null;
    }

    public final int getTopLimit() {
        return ConfigUtils.readIntConfig("advertisement_mix_toplimit", 5);
    }
}
