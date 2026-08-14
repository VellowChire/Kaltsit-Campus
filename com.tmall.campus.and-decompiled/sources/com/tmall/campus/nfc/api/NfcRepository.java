package com.tmall.campus.nfc.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.nfc.api.NfcApiService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NfcRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/nfc/api/NfcRepository;", "", "()V", "nfcApiService", "Lcom/tmall/campus/nfc/api/NfcApiService;", "parseCard", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/nfc/api/UserParseCardResponse;", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "campus_nfc_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NfcRepository {

    @NotNull
    public static final NfcRepository INSTANCE = new NfcRepository();

    @NotNull
    public static NfcApiService nfcApiService;

    static {
        Object objCreate = APICenter.get().create(NfcApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        nfcApiService = (NfcApiService) objCreate;
    }

    @Nullable
    public final Object parseCard(@Nullable String str, @NotNull Continuation<? super BaseResponse<UserParseCardResponse>> continuation) {
        APICall card$default = NfcApiService.DefaultImpls.parseCard$default(nfcApiService, str, null, 2, null);
        if (card$default == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(card$default, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
