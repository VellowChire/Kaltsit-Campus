package com.tmall.campus.members.orderstatus;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MemberCodePollInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/members/orderstatus/MemberCodePollInfo;", "", "memberCode", "", "command", "paymentOrderId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCommand", "()Ljava/lang/String;", "getMemberCode", "getPaymentOrderId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MemberCodePollInfo {

    @Nullable
    private final String command;

    @Nullable
    private final String memberCode;

    @Nullable
    private final String paymentOrderId;

    public static /* synthetic */ MemberCodePollInfo copy$default(MemberCodePollInfo memberCodePollInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memberCodePollInfo.memberCode;
        }
        if ((i & 2) != 0) {
            str2 = memberCodePollInfo.command;
        }
        if ((i & 4) != 0) {
            str3 = memberCodePollInfo.paymentOrderId;
        }
        return memberCodePollInfo.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMemberCode() {
        return this.memberCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCommand() {
        return this.command;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPaymentOrderId() {
        return this.paymentOrderId;
    }

    @NotNull
    public final MemberCodePollInfo copy(@Nullable String memberCode, @Nullable String command, @Nullable String paymentOrderId) {
        return new MemberCodePollInfo(memberCode, command, paymentOrderId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberCodePollInfo)) {
            return false;
        }
        MemberCodePollInfo memberCodePollInfo = (MemberCodePollInfo) other;
        return Intrinsics.areEqual(this.memberCode, memberCodePollInfo.memberCode) && Intrinsics.areEqual(this.command, memberCodePollInfo.command) && Intrinsics.areEqual(this.paymentOrderId, memberCodePollInfo.paymentOrderId);
    }

    public int hashCode() {
        String str = this.memberCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.command;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentOrderId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MemberCodePollInfo(memberCode=" + this.memberCode + ", command=" + this.command + ", paymentOrderId=" + this.paymentOrderId + DinamicTokenizer.TokenRPR;
    }

    public MemberCodePollInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.memberCode = str;
        this.command = str2;
        this.paymentOrderId = str3;
    }

    @Nullable
    public final String getCommand() {
        return this.command;
    }

    @Nullable
    public final String getMemberCode() {
        return this.memberCode;
    }

    @Nullable
    public final String getPaymentOrderId() {
        return this.paymentOrderId;
    }
}
