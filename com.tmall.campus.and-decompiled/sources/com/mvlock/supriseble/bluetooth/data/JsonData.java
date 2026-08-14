package com.mvlock.supriseble.bluetooth.data;

import com.unionpay.tsmservice.mini.data.Constant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: JsonData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u00028\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m86443d2 = {"Lcom/mvlock/supriseble/bluetooth/data/JsonData;", "T", "", "", Constant.KEY_RESULT_CODE, "I", "getResultCode", "()I", "setResultCode", "(I)V", "", "resultMsg", "Ljava/lang/String;", "getResultMsg", "()Ljava/lang/String;", "setResultMsg", "(Ljava/lang/String;)V", "resultData", "Ljava/lang/Object;", "getResultData", "()Ljava/lang/Object;", "setResultData", "(Ljava/lang/Object;)V", "<init>", "(ILjava/lang/String;Ljava/lang/Object;)V", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class JsonData<T> {
    public int resultCode;
    public T resultData;

    @NotNull
    public String resultMsg;

    public JsonData(int i, @NotNull String resultMsg, T t) {
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        this.resultCode = i;
        this.resultMsg = resultMsg;
        this.resultData = t;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public final T getResultData() {
        return this.resultData;
    }

    @NotNull
    public final String getResultMsg() {
        return this.resultMsg;
    }
}
