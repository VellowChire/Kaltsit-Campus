package com.tmall.campus.home.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.p1499ui.bean.SchoolToolsResourceCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SchoolToolsRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/home/api/SchoolToolsRepository;", "", "()V", "schoolToolsApiService", "Lcom/tmall/campus/home/api/SchoolToolsApiService;", "kotlin.jvm.PlatformType", "getSchoolToolsResourceCode", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/ui/bean/SchoolToolsResourceCode;", "pageId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SchoolToolsRepository {

    @NotNull
    public static final SchoolToolsRepository INSTANCE = new SchoolToolsRepository();
    public static final SchoolToolsApiService schoolToolsApiService = (SchoolToolsApiService) APICenter.get().create(SchoolToolsApiService.class);

    @Nullable
    public final Object getSchoolToolsResourceCode(@NotNull String str, @NotNull Continuation<? super BaseResponse<SchoolToolsResourceCode>> continuation) {
        APICall<SchoolToolsResourceCode> schoolToolsData = schoolToolsApiService.getSchoolToolsData(str);
        if (schoolToolsData == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(schoolToolsData, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
