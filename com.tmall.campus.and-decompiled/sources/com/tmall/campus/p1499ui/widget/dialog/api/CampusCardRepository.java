package com.tmall.campus.p1499ui.widget.dialog.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.p1499ui.bean.PrizeInfo;
import com.tmall.campus.p1499ui.widget.dialog.bean.ReceiveCardStatus;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusCardRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ \u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/api/CampusCardRepository;", "", "()V", "campusCardService", "Lcom/tmall/campus/ui/widget/dialog/api/CampusCardService;", "kotlin.jvm.PlatformType", "receivePrize", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/ui/widget/dialog/bean/ReceiveCardStatus;", "recordId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scratchCard", "Lcom/tmall/campus/ui/bean/PrizeInfo;", "cardRecordId", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CampusCardRepository {

    @NotNull
    public static final CampusCardRepository INSTANCE = new CampusCardRepository();
    public static final CampusCardService campusCardService = (CampusCardService) APICenter.get().create(CampusCardService.class);

    @Nullable
    public final Object scratchCard(@NotNull String str, @NotNull Continuation<? super BaseResponse<PrizeInfo>> continuation) {
        APICall<PrizeInfo> aPICallScratchCard = campusCardService.scratchCard(str);
        if (aPICallScratchCard == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallScratchCard, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object receivePrize(@NotNull String str, @NotNull Continuation<? super BaseResponse<ReceiveCardStatus>> continuation) {
        APICall<ReceiveCardStatus> aPICallReceivePrize = campusCardService.receivePrize(str);
        if (aPICallReceivePrize == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallReceivePrize, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }
}
