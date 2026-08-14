package com.tmall.campus.apicenter.bean;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B/\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0005R\u0019\u0010\u0015\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/apicenter/bean/BaseResponse;", "T", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/tmall/campus/apicenter/bean/ErrorCode;", "code", "Lcom/tmall/campus/apicenter/bean/ErrorCode;", "getCode", "()Lcom/tmall/campus/apicenter/bean/ErrorCode;", "message", "Ljava/lang/String;", "getMessage", "data", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "isSuccessful", "Z", "()Z", "<init>", "(Lcom/tmall/campus/apicenter/bean/ErrorCode;Ljava/lang/String;Ljava/lang/Object;Z)V", "campus_apicenter_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class BaseResponse<T> {

    @Nullable
    public final ErrorCode code;

    @Nullable
    public final T data;
    public final boolean isSuccessful;

    @Nullable
    public final String message;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseResponse)) {
            return false;
        }
        BaseResponse baseResponse = (BaseResponse) other;
        return this.code == baseResponse.code && Intrinsics.areEqual(this.message, baseResponse.message) && Intrinsics.areEqual(this.data, baseResponse.data) && this.isSuccessful == baseResponse.isSuccessful;
    }

    public int hashCode() {
        ErrorCode errorCode = this.code;
        int iHashCode = (errorCode == null ? 0 : errorCode.hashCode()) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        T t = this.data;
        return ((iHashCode2 + (t != null ? t.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSuccessful);
    }

    @NotNull
    public String toString() {
        return "BaseResponse(code=" + this.code + ", message=" + this.message + ", data=" + this.data + ", isSuccessful=" + this.isSuccessful + DinamicTokenizer.TokenRPR;
    }

    public BaseResponse(@Nullable ErrorCode errorCode, @Nullable String str, @Nullable T t, boolean z) {
        this.code = errorCode;
        this.message = str;
        this.data = t;
        this.isSuccessful = z;
    }

    @Nullable
    public final ErrorCode getCode() {
        return this.code;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final T getData() {
        return this.data;
    }

    public /* synthetic */ BaseResponse(ErrorCode errorCode, String str, Object obj, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(errorCode, str, obj, (i & 8) != 0 ? errorCode == ErrorCode.f71445OK : z);
    }

    /* JADX INFO: renamed from: isSuccessful, reason: from getter */
    public final boolean getIsSuccessful() {
        return this.isSuccessful;
    }
}
