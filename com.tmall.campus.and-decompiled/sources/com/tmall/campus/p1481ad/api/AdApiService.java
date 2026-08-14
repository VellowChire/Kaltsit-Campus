package com.tmall.campus.p1481ad.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.p1481ad.bean.AdConfigResource;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H'J4\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00032\b\b\u0001\u0010\u0007\u001a\u00020\b2\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\bH'¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ad/api/AdApiService;", "", "getAdConfig", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/ad/bean/AdConfigResource;", "getAdData", "Lcom/tmall/campus/ad/bean/AdResourceCode;", "resourceId", "", "platform", "campusId", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface AdApiService {
    @API(value = "mtop.tmall.campus.guide.advertising.config.list", version = "1.0")
    @Nullable
    APICall<AdConfigResource> getAdConfig();

    @API(value = "mtop.tmall.campus.guide.delivering.recall.general.data.query", version = "1.0")
    @Nullable
    APICall<AdResourceCode> getAdData(@Field("resourceId") @NotNull String resourceId, @Field("platform") @Nullable String platform, @Field("campusId") @Nullable String campusId);
}
