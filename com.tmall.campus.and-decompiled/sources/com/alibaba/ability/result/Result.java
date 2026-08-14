package com.alibaba.ability.result;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.ability.result.IErrorResult;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExecuteResultWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0013\u001a\u0004\u0018\u00018\u00018\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m86443d2 = {"Lcom/alibaba/ability/result/Result;", "", "T", "Lcom/alibaba/ability/result/IErrorResult;", ExifInterface.LONGITUDE_EAST, "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "data", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "error", "Lcom/alibaba/ability/result/IErrorResult;", "getError", "()Lcom/alibaba/ability/result/IErrorResult;", "<init>", "(Ljava/lang/Object;Lcom/alibaba/ability/result/IErrorResult;)V", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final /* data */ class Result<T, E extends IErrorResult> {

    @Nullable
    public final T data;

    @Nullable
    public final E error;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public Result() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public Result(@Nullable T t) {
        this(t, null, 2, 0 == true ? 1 : 0);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Result)) {
            return false;
        }
        Result result = (Result) other;
        return Intrinsics.areEqual(this.data, result.data) && Intrinsics.areEqual(this.error, result.error);
    }

    public int hashCode() {
        T t = this.data;
        int iHashCode = (t != null ? t.hashCode() : 0) * 31;
        E e = this.error;
        return iHashCode + (e != null ? e.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Result(data=" + this.data + ", error=" + this.error + ")";
    }

    @JvmOverloads
    public Result(@Nullable T t, @Nullable E e) {
        this.data = t;
        this.error = e;
    }

    public /* synthetic */ Result(Object obj, IErrorResult iErrorResult, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : iErrorResult);
    }

    @Nullable
    public final T getData() {
        return this.data;
    }

    @Nullable
    public final E getError() {
        return this.error;
    }
}
