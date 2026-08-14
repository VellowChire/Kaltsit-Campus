package com.tmall.campus.p1481ad.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.p1481ad.bean.AdConfigResource;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H\u0086@¢\u0006\u0002\u0010\tJ4\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u0010R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ad/api/AdRepository;", "", "()V", "adApiService", "Lcom/tmall/campus/ad/api/AdApiService;", "kotlin.jvm.PlatformType", "getAdConfigCode", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/ad/bean/AdConfigResource;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAdResourceCode", "Lcom/tmall/campus/ad/bean/AdResourceCode;", "resourceId", "", "platform", "campusId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdRepository {

    @NotNull
    public static final AdRepository INSTANCE = new AdRepository();
    public static final AdApiService adApiService = (AdApiService) APICenter.get().create(AdApiService.class);

    @Nullable
    public final Object getAdResourceCode(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super BaseResponse<AdResourceCode>> continuation) {
        APICall<AdResourceCode> adData = adApiService.getAdData(str, str2, str3);
        if (adData == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(adData, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getAdConfigCode(@NotNull Continuation<? super BaseResponse<AdConfigResource>> continuation) {
        APICall<AdConfigResource> adConfig = adApiService.getAdConfig();
        if (adConfig == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(adConfig, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
