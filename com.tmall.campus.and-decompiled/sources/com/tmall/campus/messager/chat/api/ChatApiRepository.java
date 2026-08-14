package com.tmall.campus.messager.chat.api;

import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatApiRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/api/ChatApiRepository;", "", "()V", "chatApiService", "Lcom/tmall/campus/messager/chat/api/ChatApiService;", "kotlin.jvm.PlatformType", "updateUserSession", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", InnoMain.INNO_KEY_CID, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ChatApiRepository {

    @NotNull
    public static final ChatApiRepository INSTANCE = new ChatApiRepository();
    public static ChatApiService chatApiService = (ChatApiService) APICenter.get().create(ChatApiService.class);

    @Nullable
    public final Object updateUserSession(@NotNull String str, @NotNull Continuation<? super BaseResponse<Object>> continuation) {
        APICall<Object> aPICallUpdateUserSession = chatApiService.updateUserSession(str);
        if (aPICallUpdateUserSession == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallUpdateUserSession, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
