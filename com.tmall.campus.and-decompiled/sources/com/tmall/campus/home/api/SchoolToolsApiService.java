package com.tmall.campus.home.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.p1499ui.bean.SchoolToolsResourceCode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SchoolToolsApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/home/api/SchoolToolsApiService;", "", "getSchoolToolsData", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/ui/bean/SchoolToolsResourceCode;", "pageId", "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface SchoolToolsApiService {
    @API(value = "mtop.tmall.kangaroo.core.service.route.FixResPageRecommend", version = "1.0")
    @Nullable
    APICall<SchoolToolsResourceCode> getSchoolToolsData(@Field("pageId") @NotNull String pageId);
}
