package com.tmall.campus.messager.photosolve.bean;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSolveApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001JO\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\n\u001a\u00020\u0005H'¢\u0006\u0002\u0010\u000bJA\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u000e2\b\b\u0003\u0010\u000f\u001a\u00020\u000e2\b\b\u0003\u0010\u0010\u001a\u00020\u000e2\b\b\u0003\u0010\n\u001a\u00020\u0005H'¢\u0006\u0002\u0010\u0011J0\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u000e2\b\b\u0003\u0010\u000f\u001a\u00020\u000e2\b\b\u0003\u0010\n\u001a\u00020\u0005H'J&\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00032\b\b\u0001\u0010\u0016\u001a\u00020\u00052\b\b\u0001\u0010\u0017\u001a\u00020\u0005H'Ju\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00032\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\n\u001a\u00020\u0005H'¢\u0006\u0002\u0010\u001e¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveApiService;", "", "chat", "Lcom/tmall/campus/apicenter/APICall;", "content", "", "image", "conversationId", "", "subtype", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "getDetail", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveDetailResponse;", "", "pageSize", "pageIndex", "(Ljava/lang/Integer;IILjava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "getList", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveConversionResponse;", "getReSample", "Lcom/tmall/campus/messager/photosolve/bean/ResourceResponse;", "resourceId", "resourceFrameId", "save", "Lcom/tmall/campus/messager/photosolve/bean/ConversationIdInfo;", "role", "width", "height", "conversationKey", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface PhotoSolveApiService {
    @API(value = "mtop.tmall.campus.guide.ai.chat", version = "1.0")
    @Nullable
    APICall<Object> chat(@Field("content") @Nullable String content, @Field("image") @Nullable String image, @Field("conversationId") @Nullable Long conversationId, @Field("subtype") @NotNull String subtype, @Field("type") @NotNull String type);

    @API(value = "mtop.tmall.campus.guide.ai.conversation.detail", version = "1.0")
    @Nullable
    APICall<PhotoSolveDetailResponse> getDetail(@Field("conversationId") @Nullable Integer conversationId, @Field("pageSize") int pageSize, @Field("pageIndex") int pageIndex, @Field("type") @NotNull String type);

    @API(value = "mtop.tmall.campus.guide.ai.conversation.list", version = "1.0")
    @Nullable
    APICall<PhotoSolveConversionResponse> getList(@Field("pageIndex") int pageIndex, @Field("pageSize") int pageSize, @Field("type") @NotNull String type);

    @API(value = "mtop.tmall.campus.guide.delivering.recall.general.data.query", version = "1.0")
    @Nullable
    APICall<ResourceResponse> getReSample(@Field("resourceId") @NotNull String resourceId, @Field("resourceFrameId") @NotNull String resourceFrameId);

    @API(method = "POST", value = "mtop.tmall.campus.guide.ai.conversation.save", version = "1.0")
    @Nullable
    APICall<ConversationIdInfo> save(@Field("role") @Nullable String role, @Field("conversationId") @Nullable Long conversationId, @Field("content") @Nullable String content, @Field("image") @Nullable String image, @Field("width") @Nullable Integer width, @Field("height") @Nullable Integer height, @Field("conversationKey") @Nullable String conversationKey, @Field("type") @NotNull String type);

    /* JADX INFO: compiled from: PhotoSolveApiService.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ APICall save$default(PhotoSolveApiService photoSolveApiService, String str, Long l, String str2, String str3, Integer num, Integer num2, String str4, String str5, int i, Object obj) {
            if (obj == null) {
                return photoSolveApiService.save(str, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, (i & 64) == 0 ? str4 : null, (i & 128) != 0 ? "photosolve" : str5);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: save");
        }

        public static /* synthetic */ APICall chat$default(PhotoSolveApiService photoSolveApiService, String str, String str2, Long l, String str3, String str4, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: chat");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                l = null;
            }
            if ((i & 8) != 0) {
                str3 = "photosolve";
            }
            if ((i & 16) != 0) {
                str4 = "photosolve";
            }
            return photoSolveApiService.chat(str, str2, l, str3, str4);
        }

        public static /* synthetic */ APICall getDetail$default(PhotoSolveApiService photoSolveApiService, Integer num, int i, int i2, String str, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDetail");
            }
            if ((i3 & 1) != 0) {
                num = null;
            }
            if ((i3 & 2) != 0) {
                i = 1000;
            }
            if ((i3 & 4) != 0) {
                i2 = 1;
            }
            if ((i3 & 8) != 0) {
                str = "photosolve";
            }
            return photoSolveApiService.getDetail(num, i, i2, str);
        }

        public static /* synthetic */ APICall getList$default(PhotoSolveApiService photoSolveApiService, int i, int i2, String str, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getList");
            }
            if ((i3 & 2) != 0) {
                i2 = 10;
            }
            if ((i3 & 4) != 0) {
                str = "photosolve";
            }
            return photoSolveApiService.getList(i, i2, str);
        }
    }
}
