package com.tmall.campus.user.ucc;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: UCCTokenService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H'¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/user/ucc/UCCTokenService;", "", "getUccToken", "Lcom/tmall/campus/apicenter/APICall;", "Lorg/json/JSONObject;", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface UCCTokenService {
    @API(value = "mtop.tmall.campus.member.wechat.user.ucc.token.get", version = "1.0")
    @NotNull
    APICall<JSONObject> getUccToken();
}
