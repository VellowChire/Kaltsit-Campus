package com.tmall.campus.home.popup;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainPagePopupService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006H'¢\u0006\u0002\u0010\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/home/popup/MainPagePopupService;", "", "getMainPopupInfo", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/home/popup/PopupInfo;", "isPreView", "", "ignoreAllRead", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/tmall/campus/apicenter/APICall;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface MainPagePopupService {
    @API(value = "mtop.tmall.campus.guide.app.home.pop.get", version = "1.0")
    @Nullable
    APICall<PopupInfo> getMainPopupInfo(@Field("isPreview") @Nullable Boolean isPreView, @Field("ignoreAllRead") @Nullable Boolean ignoreAllRead);
}
