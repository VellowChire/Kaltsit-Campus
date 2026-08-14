package com.tmall.campus.user.biz;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AliPayInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/user/biz/AliPayInfo;", "", "aliPayAccount", "", "(Ljava/lang/String;)V", "getAliPayAccount", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AliPayInfo {

    @Nullable
    private final String aliPayAccount;

    public static /* synthetic */ AliPayInfo copy$default(AliPayInfo aliPayInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aliPayInfo.aliPayAccount;
        }
        return aliPayInfo.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAliPayAccount() {
        return this.aliPayAccount;
    }

    @NotNull
    public final AliPayInfo copy(@Nullable String aliPayAccount) {
        return new AliPayInfo(aliPayAccount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AliPayInfo) && Intrinsics.areEqual(this.aliPayAccount, ((AliPayInfo) other).aliPayAccount);
    }

    public int hashCode() {
        String str = this.aliPayAccount;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "AliPayInfo(aliPayAccount=" + this.aliPayAccount + DinamicTokenizer.TokenRPR;
    }

    public AliPayInfo(@Nullable String str) {
        this.aliPayAccount = str;
    }

    @Nullable
    public final String getAliPayAccount() {
        return this.aliPayAccount;
    }
}
