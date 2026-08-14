package com.tmall.campus.p1481ad.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdNodeInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0006\u0010\u0011\u001a\u00020\rJ\u0006\u0010\u0012\u001a\u00020\rJ\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ad/bean/AdNodeInfo;", "", "node", "", "programNode", "(Ljava/lang/String;Ljava/lang/String;)V", "getNode", "()Ljava/lang/String;", "getProgramNode", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "isInValid", "isProgramInValid", AtomString.ATOM_toString, "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AdNodeInfo {

    @Nullable
    private final String node;

    @Nullable
    private final String programNode;

    public static /* synthetic */ AdNodeInfo copy$default(AdNodeInfo adNodeInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adNodeInfo.node;
        }
        if ((i & 2) != 0) {
            str2 = adNodeInfo.programNode;
        }
        return adNodeInfo.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNode() {
        return this.node;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProgramNode() {
        return this.programNode;
    }

    @NotNull
    public final AdNodeInfo copy(@Nullable String node, @Nullable String programNode) {
        return new AdNodeInfo(node, programNode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdNodeInfo)) {
            return false;
        }
        AdNodeInfo adNodeInfo = (AdNodeInfo) other;
        return Intrinsics.areEqual(this.node, adNodeInfo.node) && Intrinsics.areEqual(this.programNode, adNodeInfo.programNode);
    }

    public int hashCode() {
        String str = this.node;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.programNode;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdNodeInfo(node=" + this.node + ", programNode=" + this.programNode + DinamicTokenizer.TokenRPR;
    }

    public AdNodeInfo(@Nullable String str, @Nullable String str2) {
        this.node = str;
        this.programNode = str2;
    }

    @Nullable
    public final String getNode() {
        return this.node;
    }

    @Nullable
    public final String getProgramNode() {
        return this.programNode;
    }

    public final boolean isInValid() {
        String str;
        String str2 = this.node;
        return (str2 == null || str2.length() == 0) && ((str = this.programNode) == null || str.length() == 0);
    }

    public final boolean isProgramInValid() {
        String str = this.programNode;
        return str == null || StringsKt__StringsJVMKt.isBlank(str);
    }
}
