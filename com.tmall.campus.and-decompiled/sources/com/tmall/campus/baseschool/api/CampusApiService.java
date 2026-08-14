package com.tmall.campus.baseschool.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.baseschool.bean.CampusListInfo;
import com.tmall.campus.baseschool.bean.CampusUpdateResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006H'¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00032\b\b\u0001\u0010\n\u001a\u00020\u000bH'¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/baseschool/api/CampusApiService;", "", "getRemoteDifCampus", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/baseschool/bean/CampusListInfo;", "lastFetch", "", "(Ljava/lang/Long;)Lcom/tmall/campus/apicenter/APICall;", "updateCampusChange", "Lcom/tmall/campus/baseschool/bean/CampusUpdateResponse;", "type", "", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface CampusApiService {
    @API(value = "mtop.tmall.campus.retail.campusareainfo.incr.get", version = "1.0")
    @Nullable
    APICall<CampusListInfo> getRemoteDifCampus(@Field("lastFetch") @Nullable Long lastFetch);

    @API(value = "mtop.tmall.campus.guide.last.select.area.update", version = "1.0")
    @Nullable
    APICall<CampusUpdateResponse> updateCampusChange(@Field("type") @NotNull String type);
}
