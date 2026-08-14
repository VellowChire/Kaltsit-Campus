package com.taobao.themis.kernel.utils;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExperimentGroupDetail.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0017"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/ExperimentGroupDetail;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "groupName", "Ljava/lang/String;", "getGroupName", "isExperimentGroup", "Z", "()Z", "index", "I", "getIndex", "<init>", "(Ljava/lang/String;ZI)V", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final /* data */ class ExperimentGroupDetail {

    @NotNull
    public final String groupName;
    public final int index;
    public final boolean isExperimentGroup;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentGroupDetail)) {
            return false;
        }
        ExperimentGroupDetail experimentGroupDetail = (ExperimentGroupDetail) other;
        return Intrinsics.areEqual(this.groupName, experimentGroupDetail.groupName) && this.isExperimentGroup == experimentGroupDetail.isExperimentGroup && this.index == experimentGroupDetail.index;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int iHashCode = this.groupName.hashCode() * 31;
        boolean z = this.isExperimentGroup;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.index;
    }

    @NotNull
    public String toString() {
        return "ExperimentGroupDetail(groupName=" + this.groupName + ", isExperimentGroup=" + this.isExperimentGroup + ", index=" + this.index + DinamicTokenizer.TokenRPR;
    }

    public ExperimentGroupDetail(@NotNull String groupName, boolean z, int i) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        this.groupName = groupName;
        this.isExperimentGroup = z;
        this.index = i;
    }

    @NotNull
    public final String getGroupName() {
        return this.groupName;
    }

    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: isExperimentGroup, reason: from getter */
    public final boolean getIsExperimentGroup() {
        return this.isExperimentGroup;
    }
}
