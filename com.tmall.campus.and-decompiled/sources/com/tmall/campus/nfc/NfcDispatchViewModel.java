package com.tmall.campus.nfc;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.nfc.api.NfcRepository;
import com.tmall.campus.nfc.api.UserParseCardResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NfcDispatchViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0002\u0010\rR!\u0010\u0003\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/nfc/NfcDispatchViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "nfcCardInfo", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/nfc/api/UserParseCardResponse;", "getNfcCardInfo", "()Landroidx/lifecycle/MutableLiveData;", "parseCard", "", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "campus_nfc_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NfcDispatchViewModel extends ViewModel {

    @NotNull
    public final MutableLiveData<BaseResponse<UserParseCardResponse>> nfcCardInfo = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.nfc.NfcDispatchViewModel$parseCard$1 */
    /* JADX INFO: compiled from: NfcDispatchViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.nfc.NfcDispatchViewModel", m86453f = "NfcDispatchViewModel.kt", m86454i = {0}, m86455l = {13}, m86456m = "parseCard", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C225941 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C225941(Continuation<? super C225941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NfcDispatchViewModel.this.parseCard(null, this);
        }
    }

    @NotNull
    public final MutableLiveData<BaseResponse<UserParseCardResponse>> getNfcCardInfo() {
        return this.nfcCardInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object parseCard(@Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        C225941 c225941;
        NfcDispatchViewModel nfcDispatchViewModel;
        if (continuation instanceof C225941) {
            c225941 = (C225941) continuation;
            int i = c225941.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c225941.label = i - Integer.MIN_VALUE;
            } else {
                c225941 = new C225941(continuation);
            }
        }
        Object card = c225941.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c225941.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(card);
            NfcRepository nfcRepository = NfcRepository.INSTANCE;
            c225941.L$0 = this;
            c225941.label = 1;
            card = nfcRepository.parseCard(str, c225941);
            if (card == coroutine_suspended) {
                return coroutine_suspended;
            }
            nfcDispatchViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            nfcDispatchViewModel = (NfcDispatchViewModel) c225941.L$0;
            ResultKt.throwOnFailure(card);
        }
        nfcDispatchViewModel.nfcCardInfo.postValue((BaseResponse) card);
        return Unit.INSTANCE;
    }
}
