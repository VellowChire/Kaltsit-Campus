package com.tmall.campus.home.main.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MemberCodeInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/OperationInfo;", "", "operationText", "", "(Ljava/lang/String;)V", "getOperationText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class OperationInfo {

    @Nullable
    private final String operationText;

    public static /* synthetic */ OperationInfo copy$default(OperationInfo operationInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = operationInfo.operationText;
        }
        return operationInfo.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOperationText() {
        return this.operationText;
    }

    @NotNull
    public final OperationInfo copy(@Nullable String operationText) {
        return new OperationInfo(operationText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OperationInfo) && Intrinsics.areEqual(this.operationText, ((OperationInfo) other).operationText);
    }

    public int hashCode() {
        String str = this.operationText;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "OperationInfo(operationText=" + this.operationText + DinamicTokenizer.TokenRPR;
    }

    public OperationInfo(@Nullable String str) {
        this.operationText = str;
    }

    @Nullable
    public final String getOperationText() {
        return this.operationText;
    }
}
