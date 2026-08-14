package com.tmall.campus.receiveshare.api;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PrintBean.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/receiveshare/api/PrintDataWrapper;", "", "code", "", "msg", "data", "Lcom/tmall/campus/receiveshare/api/PrintData;", "(Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/receiveshare/api/PrintData;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/tmall/campus/receiveshare/api/PrintData;", "getMsg", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_receiveshare_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PrintDataWrapper {

    @Nullable
    private final String code;

    @Nullable
    private final PrintData data;

    @Nullable
    private final String msg;

    public static /* synthetic */ PrintDataWrapper copy$default(PrintDataWrapper printDataWrapper, String str, String str2, PrintData printData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = printDataWrapper.code;
        }
        if ((i & 2) != 0) {
            str2 = printDataWrapper.msg;
        }
        if ((i & 4) != 0) {
            printData = printDataWrapper.data;
        }
        return printDataWrapper.copy(str, str2, printData);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PrintData getData() {
        return this.data;
    }

    @NotNull
    public final PrintDataWrapper copy(@Nullable String code, @Nullable String msg, @Nullable PrintData data) {
        return new PrintDataWrapper(code, msg, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrintDataWrapper)) {
            return false;
        }
        PrintDataWrapper printDataWrapper = (PrintDataWrapper) other;
        return Intrinsics.areEqual(this.code, printDataWrapper.code) && Intrinsics.areEqual(this.msg, printDataWrapper.msg) && Intrinsics.areEqual(this.data, printDataWrapper.data);
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.msg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PrintData printData = this.data;
        return iHashCode2 + (printData != null ? printData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PrintDataWrapper(code=" + this.code + ", msg=" + this.msg + ", data=" + this.data + DinamicTokenizer.TokenRPR;
    }

    public PrintDataWrapper(@Nullable String str, @Nullable String str2, @Nullable PrintData printData) {
        this.code = str;
        this.msg = str2;
        this.data = printData;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final String getMsg() {
        return this.msg;
    }

    @Nullable
    public final PrintData getData() {
        return this.data;
    }
}
