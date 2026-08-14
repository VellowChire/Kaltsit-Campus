package com.tmall.campus.home.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.home.bean.MainTabResource;
import com.tmall.campus.home.main.bean.MainPageInfo;
import com.tmall.campus.home.main.bean.QuickLinkDetail;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainPageApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J@\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0006H'J(\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00032\b\b\u0001\u0010\f\u001a\u00020\u00062\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0006H'J\u0012\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0003H'¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/home/api/MainPageApiService;", "", "getMainPageFramework", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/home/main/bean/MainPageInfo;", "pageId", "", "isPreView", "draft", "extParam", "getMainTabConfigure", "Lcom/tmall/campus/home/bean/MainTabResource;", "resourceId", "platform", "getQuickLinkDetail", "Lcom/tmall/campus/home/main/bean/QuickLinkDetail;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface MainPageApiService {
    @API(value = "mtop.tmall.kangaroo.core.service.route.FixResPageRecommend", version = "1.0")
    @Nullable
    APICall<MainPageInfo> getMainPageFramework(@Field("pageId") @NotNull String pageId, @Field("isPreview") @Nullable String isPreView, @Field("draft") @Nullable String draft, @Field("extParam") @Nullable String extParam);

    @API(value = "mtop.tmall.campus.guide.delivering.recall.general.data.query", version = "1.0")
    @Nullable
    APICall<MainTabResource> getMainTabConfigure(@Field("resourceId") @NotNull String resourceId, @Field("platform") @Nullable String platform);

    @API(value = "mtop.tmall.campus.app.quicklink.detail.get", version = "1.0")
    @Nullable
    APICall<QuickLinkDetail> getQuickLinkDetail();
}
