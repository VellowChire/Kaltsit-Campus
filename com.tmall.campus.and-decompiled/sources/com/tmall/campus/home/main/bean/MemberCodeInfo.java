package com.tmall.campus.home.main.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MemberCodeInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/MemberCodeInfo;", "", "memberCodeDetail", "Lcom/tmall/campus/home/main/bean/MemberCodeDetail;", "moduleName", "", "(Lcom/tmall/campus/home/main/bean/MemberCodeDetail;Ljava/lang/String;)V", "getMemberCodeDetail", "()Lcom/tmall/campus/home/main/bean/MemberCodeDetail;", "getModuleName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MemberCodeInfo {

    @Nullable
    private final MemberCodeDetail memberCodeDetail;

    @Nullable
    private final String moduleName;

    public static /* synthetic */ MemberCodeInfo copy$default(MemberCodeInfo memberCodeInfo, MemberCodeDetail memberCodeDetail, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            memberCodeDetail = memberCodeInfo.memberCodeDetail;
        }
        if ((i & 2) != 0) {
            str = memberCodeInfo.moduleName;
        }
        return memberCodeInfo.copy(memberCodeDetail, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MemberCodeDetail getMemberCodeDetail() {
        return this.memberCodeDetail;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @NotNull
    public final MemberCodeInfo copy(@JSONField(name = "member-code-detail") @Nullable MemberCodeDetail memberCodeDetail, @Nullable String moduleName) {
        return new MemberCodeInfo(memberCodeDetail, moduleName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberCodeInfo)) {
            return false;
        }
        MemberCodeInfo memberCodeInfo = (MemberCodeInfo) other;
        return Intrinsics.areEqual(this.memberCodeDetail, memberCodeInfo.memberCodeDetail) && Intrinsics.areEqual(this.moduleName, memberCodeInfo.moduleName);
    }

    public int hashCode() {
        MemberCodeDetail memberCodeDetail = this.memberCodeDetail;
        int iHashCode = (memberCodeDetail == null ? 0 : memberCodeDetail.hashCode()) * 31;
        String str = this.moduleName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MemberCodeInfo(memberCodeDetail=" + this.memberCodeDetail + ", moduleName=" + this.moduleName + DinamicTokenizer.TokenRPR;
    }

    public MemberCodeInfo(@JSONField(name = "member-code-detail") @Nullable MemberCodeDetail memberCodeDetail, @Nullable String str) {
        this.memberCodeDetail = memberCodeDetail;
        this.moduleName = str;
    }

    @Nullable
    public final MemberCodeDetail getMemberCodeDetail() {
        return this.memberCodeDetail;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }
}
