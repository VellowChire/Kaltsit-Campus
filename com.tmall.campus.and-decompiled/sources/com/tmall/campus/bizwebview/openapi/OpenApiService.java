package com.tmall.campus.bizwebview.openapi;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.bizwebview.openapi.bean.AuthToken;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OpenApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H'¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/openapi/OpenApiService;", "", "getAuthToken", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/bizwebview/openapi/bean/AuthToken;", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface OpenApiService {
    @API(value = "mtop.tmall.campus.user.phone.access.token.get", version = "1.0")
    @Nullable
    APICall<AuthToken> getAuthToken();
}
