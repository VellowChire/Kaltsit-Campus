package com.tmall.campus.launcher.provider;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.launcher.api.InitJobRepository;
import com.tmall.campus.launcher.provider.GrandPromotionData;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.bean.GXZConfigInfo;
import com.tmall.campus.utils.p1502kv.ConfigKVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GrandPromotionConfigProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\u0004¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/launcher/provider/GrandPromotionConfigProvider;", "", "", "getGrandPromotionConfig", "()V", "getGrandPromotion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/launcher/provider/GrandPromotionData;", "data", "saveConfig", "(Lcom/tmall/campus/launcher/provider/GrandPromotionData;)V", "clearConfig", "<init>", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class GrandPromotionConfigProvider {

    @NotNull
    public static final GrandPromotionConfigProvider INSTANCE = new GrandPromotionConfigProvider();

    /* JADX INFO: renamed from: com.tmall.campus.launcher.provider.GrandPromotionConfigProvider$getGrandPromotion$1 */
    /* JADX INFO: compiled from: GrandPromotionConfigProvider.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.launcher.provider.GrandPromotionConfigProvider", m86453f = "GrandPromotionConfigProvider.kt", m86454i = {0}, m86455l = {48}, m86456m = "getGrandPromotion", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C223531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C223531(Continuation<? super C223531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GrandPromotionConfigProvider.this.getGrandPromotion(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.launcher.provider.GrandPromotionConfigProvider$getGrandPromotionConfig$1 */
    /* JADX INFO: compiled from: GrandPromotionConfigProvider.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.launcher.provider.GrandPromotionConfigProvider$getGrandPromotionConfig$1", m86453f = "GrandPromotionConfigProvider.kt", m86454i = {}, m86455l = {32}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223541(Continuation<? super C223541> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223541(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223541) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GrandPromotionConfigProvider grandPromotionConfigProvider = GrandPromotionConfigProvider.INSTANCE;
                this.label = 1;
                if (grandPromotionConfigProvider.getGrandPromotion(this) == coroutine_suspended) {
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

    public final void getGrandPromotionConfig() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C223541(null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getGrandPromotion(Continuation<? super Unit> continuation) {
        C223531 c223531;
        String str;
        String str2;
        GrandPromotionConfigProvider grandPromotionConfigProvider;
        List<GXZConfigInfo.ResourceFrame> resourceFrameList;
        GXZConfigInfo.ResourceFrame resourceFrame;
        if (continuation instanceof C223531) {
            c223531 = (C223531) continuation;
            int i = c223531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c223531.label = i - Integer.MIN_VALUE;
            } else {
                c223531 = new C223531(continuation);
            }
        }
        Object gxzData = c223531.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c223531.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(gxzData);
            AppInfo appInfo = AppInfo.INSTANCE;
            if (appInfo.getEnv() == 0) {
                str = "158";
            } else {
                str = "157";
            }
            if (appInfo.getEnv() == 0) {
                str2 = "403";
            } else {
                str2 = "402";
            }
            InitJobRepository initJobRepository = InitJobRepository.INSTANCE;
            c223531.L$0 = this;
            c223531.label = 1;
            gxzData = initJobRepository.getGxzData(str, str2, c223531);
            if (gxzData == coroutine_suspended) {
                return coroutine_suspended;
            }
            grandPromotionConfigProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            grandPromotionConfigProvider = (GrandPromotionConfigProvider) c223531.L$0;
            ResultKt.throwOnFailure(gxzData);
        }
        BaseResponse baseResponse = (BaseResponse) gxzData;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            try {
                GXZConfigInfo gXZConfigInfo = (GXZConfigInfo) baseResponse.getData();
                JSONObject planData = (gXZConfigInfo == null || (resourceFrameList = gXZConfigInfo.getResourceFrameList()) == null || (resourceFrame = (GXZConfigInfo.ResourceFrame) CollectionsKt___CollectionsKt.firstOrNull((List) resourceFrameList)) == null) ? null : resourceFrame.getPlanData();
                if (planData == null) {
                    grandPromotionConfigProvider.clearConfig();
                    return Unit.INSTANCE;
                }
                GrandPromotionData grandPromotionData = (GrandPromotionData) JSON.parseObject(planData.toString(), GrandPromotionData.class);
                if (grandPromotionData != null) {
                    grandPromotionConfigProvider.saveConfig(grandPromotionData);
                }
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "GrandPromotionConfigProvider", "Parse grand promotion data error: " + e.getMessage(), null, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    public final void saveConfig(GrandPromotionData data) {
        String picUrl;
        String picUrl2;
        String linkUrl;
        ConfigKVPreferences configKVPreferences = ConfigKVPreferences.INSTANCE;
        GrandPromotionData.MemberCode memberCode = data.getMemberCode();
        String str = "";
        if (memberCode == null || (picUrl = memberCode.getPicUrl()) == null) {
            picUrl = "";
        }
        configKVPreferences.putString("memberCodePicUrl", picUrl);
        GrandPromotionData.Scan scan = data.getScan();
        if (scan == null || (picUrl2 = scan.getPicUrl()) == null) {
            picUrl2 = "";
        }
        configKVPreferences.putString("scanPicUrl", picUrl2);
        GrandPromotionData.Scan scan2 = data.getScan();
        if (scan2 != null && (linkUrl = scan2.getLinkUrl()) != null) {
            str = linkUrl;
        }
        configKVPreferences.putString("scanLinkUrl", str);
    }

    public final void clearConfig() {
        ConfigKVPreferences configKVPreferences = ConfigKVPreferences.INSTANCE;
        configKVPreferences.putString("memberCodePicUrl", "");
        configKVPreferences.putString("scanPicUrl", "");
        configKVPreferences.putString("scanLinkUrl", "");
    }
}
