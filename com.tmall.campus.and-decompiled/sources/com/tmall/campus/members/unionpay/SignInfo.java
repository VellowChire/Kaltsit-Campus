package com.tmall.campus.members.unionpay;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SignInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/members/unionpay/SignInfo;", "", "outAcceptNo", "", "contractNo", "signChannel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContractNo", "()Ljava/lang/String;", "getOutAcceptNo", "getSignChannel", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SignInfo {

    @Nullable
    private final String contractNo;

    @Nullable
    private final String outAcceptNo;

    @Nullable
    private final String signChannel;

    public static /* synthetic */ SignInfo copy$default(SignInfo signInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = signInfo.outAcceptNo;
        }
        if ((i & 2) != 0) {
            str2 = signInfo.contractNo;
        }
        if ((i & 4) != 0) {
            str3 = signInfo.signChannel;
        }
        return signInfo.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOutAcceptNo() {
        return this.outAcceptNo;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContractNo() {
        return this.contractNo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSignChannel() {
        return this.signChannel;
    }

    @NotNull
    public final SignInfo copy(@Nullable String outAcceptNo, @Nullable String contractNo, @Nullable String signChannel) {
        return new SignInfo(outAcceptNo, contractNo, signChannel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignInfo)) {
            return false;
        }
        SignInfo signInfo = (SignInfo) other;
        return Intrinsics.areEqual(this.outAcceptNo, signInfo.outAcceptNo) && Intrinsics.areEqual(this.contractNo, signInfo.contractNo) && Intrinsics.areEqual(this.signChannel, signInfo.signChannel);
    }

    public int hashCode() {
        String str = this.outAcceptNo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contractNo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.signChannel;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SignInfo(outAcceptNo=" + this.outAcceptNo + ", contractNo=" + this.contractNo + ", signChannel=" + this.signChannel + DinamicTokenizer.TokenRPR;
    }

    public SignInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.outAcceptNo = str;
        this.contractNo = str2;
        this.signChannel = str3;
    }

    @Nullable
    public final String getContractNo() {
        return this.contractNo;
    }

    @Nullable
    public final String getOutAcceptNo() {
        return this.outAcceptNo;
    }

    @Nullable
    public final String getSignChannel() {
        return this.signChannel;
    }
}
