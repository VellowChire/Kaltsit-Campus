package com.tmall.campus.home.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.home.bean.MainTabResource;
import com.tmall.campus.home.main.bean.MainPageInfo;
import com.tmall.campus.home.main.bean.QuickLinkDetail;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JB\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010\u000eJ(\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0007H\u0086@¢\u0006\u0002\u0010\u0016R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/home/api/MainRepository;", "", "()V", "mainPageApiService", "Lcom/tmall/campus/home/api/MainPageApiService;", "kotlin.jvm.PlatformType", "getMainPageFramework", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/home/main/bean/MainPageInfo;", "pageId", "", "isPreview", "draft", "extParam", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMainTabConfigure", "Lcom/tmall/campus/home/bean/MainTabResource;", "resourceId", "platform", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQuickLinkDetail", "Lcom/tmall/campus/home/main/bean/QuickLinkDetail;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MainRepository {

    @NotNull
    public static final MainRepository INSTANCE = new MainRepository();
    public static final MainPageApiService mainPageApiService = (MainPageApiService) APICenter.get().create(MainPageApiService.class);

    @Nullable
    public final Object getMainPageFramework(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull Continuation<? super BaseResponse<MainPageInfo>> continuation) {
        APICall<MainPageInfo> mainPageFramework = mainPageApiService.getMainPageFramework(str, str2, str3, str4);
        if (mainPageFramework == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(mainPageFramework, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getQuickLinkDetail(@NotNull Continuation<? super BaseResponse<QuickLinkDetail>> continuation) {
        APICall<QuickLinkDetail> quickLinkDetail = mainPageApiService.getQuickLinkDetail();
        if (quickLinkDetail == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(quickLinkDetail, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getMainTabConfigure(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super BaseResponse<MainTabResource>> continuation) {
        APICall<MainTabResource> mainTabConfigure = mainPageApiService.getMainTabConfigure(str, str2);
        if (mainTabConfigure == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(mainTabConfigure, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
