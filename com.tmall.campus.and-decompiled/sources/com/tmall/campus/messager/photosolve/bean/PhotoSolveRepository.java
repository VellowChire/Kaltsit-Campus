package com.tmall.campus.messager.photosolve.bean;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveApiService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSolveRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ*\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0011J(\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0017J \u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveRepository;", "", "()V", "photoSolveApiService", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveApiService;", "getPhotoSolveApiService", "()Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveApiService;", "getDetail", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveDetailResponse;", "conversationId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getList", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveConversionResponse;", "pageIndex", "pageSize", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReSample", "Lcom/tmall/campus/messager/photosolve/bean/ResourceResponse;", "resourceId", "", "resourceFrameId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "Lcom/tmall/campus/messager/photosolve/bean/ConversationIdInfo;", "photoSolveMessage", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "(Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PhotoSolveRepository {

    @NotNull
    public static final PhotoSolveRepository INSTANCE = new PhotoSolveRepository();

    @NotNull
    public static final PhotoSolveApiService photoSolveApiService;

    static {
        Object objCreate = APICenter.get().create(PhotoSolveApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        photoSolveApiService = (PhotoSolveApiService) objCreate;
    }

    @NotNull
    public final PhotoSolveApiService getPhotoSolveApiService() {
        return photoSolveApiService;
    }

    @Nullable
    public final Object save(@NotNull PhotoSolveMessage photoSolveMessage, @NotNull Continuation<? super BaseResponse<ConversationIdInfo>> continuation) {
        APICall aPICallSave$default = PhotoSolveApiService.DefaultImpls.save$default(photoSolveApiService, photoSolveMessage.getRole(), photoSolveMessage.getConversationId(), photoSolveMessage.getContent(), photoSolveMessage.getImage(), photoSolveMessage.getWidth(), photoSolveMessage.getHeight(), photoSolveMessage.getConversationKey(), null, 128, null);
        if (aPICallSave$default == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallSave$default, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object getDetail(int i, @NotNull Continuation<? super BaseResponse<PhotoSolveDetailResponse>> continuation) {
        APICall detail$default = PhotoSolveApiService.DefaultImpls.getDetail$default(photoSolveApiService, Boxing.boxInt(i), 0, 0, null, 14, null);
        if (detail$default == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(detail$default, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object getList(int i, int i2, @NotNull Continuation<? super BaseResponse<PhotoSolveConversionResponse>> continuation) {
        APICall list$default = PhotoSolveApiService.DefaultImpls.getList$default(photoSolveApiService, i, i2, null, 4, null);
        if (list$default == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(list$default, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object getReSample(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super BaseResponse<ResourceResponse>> continuation) {
        APICall<ResourceResponse> reSample = photoSolveApiService.getReSample(str, str2);
        if (reSample == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(reSample, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
