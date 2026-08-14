package com.tmall.campus.messager.chat.api;

import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/api/ChatApiService;", "", "updateUserSession", "Lcom/tmall/campus/apicenter/APICall;", InnoMain.INNO_KEY_CID, "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface ChatApiService {
    @API(value = "mtop.tmall.campus.content.user.session.update", version = "1.0")
    @Nullable
    APICall<Object> updateUserSession(@Field(InnoMain.INNO_KEY_CID) @NotNull String cid);
}
