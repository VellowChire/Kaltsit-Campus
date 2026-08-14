package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SystemPostRequest.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010#\u001a\u00020\u0004HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003JF\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u0004HÖ\u0001J\t\u0010.\u001a\u00020\u000bHÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006/"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/SystemPostRequest;", "Lcom/tmall/campus/community/post/bean/PostRequest;", "Ljava/io/Serializable;", "bizType", "", "templateId", "", "campusAreaId", "sameSchoolVisible", "", "extra", "", "(IJLjava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;)V", "getBizType", "()I", "setBizType", "(I)V", "getCampusAreaId", "()Ljava/lang/Long;", "setCampusAreaId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getExtra", "()Ljava/lang/String;", "setExtra", "(Ljava/lang/String;)V", "getSameSchoolVisible", "()Ljava/lang/Boolean;", "setSameSchoolVisible", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getTemplateId", "()J", "setTemplateId", "(J)V", "component1", "component2", "component3", "component4", "component5", "copy", "(IJLjava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tmall/campus/community/post/bean/SystemPostRequest;", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SystemPostRequest extends PostRequest implements Serializable {
    private int bizType;

    @Nullable
    private Long campusAreaId;

    @Nullable
    private String extra;

    @Nullable
    private Boolean sameSchoolVisible;
    private long templateId;

    public static /* synthetic */ SystemPostRequest copy$default(SystemPostRequest systemPostRequest, int i, long j, Long l, Boolean bool, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = systemPostRequest.bizType;
        }
        if ((i2 & 2) != 0) {
            j = systemPostRequest.templateId;
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            l = systemPostRequest.campusAreaId;
        }
        Long l2 = l;
        if ((i2 & 8) != 0) {
            bool = systemPostRequest.sameSchoolVisible;
        }
        Boolean bool2 = bool;
        if ((i2 & 16) != 0) {
            str = systemPostRequest.extra;
        }
        return systemPostRequest.copy(i, j2, l2, bool2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBizType() {
        return this.bizType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTemplateId() {
        return this.templateId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getCampusAreaId() {
        return this.campusAreaId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getSameSchoolVisible() {
        return this.sameSchoolVisible;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    @NotNull
    public final SystemPostRequest copy(int bizType, long templateId, @Nullable Long campusAreaId, @Nullable Boolean sameSchoolVisible, @Nullable String extra) {
        return new SystemPostRequest(bizType, templateId, campusAreaId, sameSchoolVisible, extra);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SystemPostRequest)) {
            return false;
        }
        SystemPostRequest systemPostRequest = (SystemPostRequest) other;
        return this.bizType == systemPostRequest.bizType && this.templateId == systemPostRequest.templateId && Intrinsics.areEqual(this.campusAreaId, systemPostRequest.campusAreaId) && Intrinsics.areEqual(this.sameSchoolVisible, systemPostRequest.sameSchoolVisible) && Intrinsics.areEqual(this.extra, systemPostRequest.extra);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.bizType) * 31) + Long.hashCode(this.templateId)) * 31;
        Long l = this.campusAreaId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.sameSchoolVisible;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.extra;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SystemPostRequest(bizType=" + this.bizType + ", templateId=" + this.templateId + ", campusAreaId=" + this.campusAreaId + ", sameSchoolVisible=" + this.sameSchoolVisible + ", extra=" + this.extra + DinamicTokenizer.TokenRPR;
    }

    public /* synthetic */ SystemPostRequest(int i, long j, Long l, Boolean bool, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, j, l, bool, str);
    }

    public final int getBizType() {
        return this.bizType;
    }

    public final void setBizType(int i) {
        this.bizType = i;
    }

    public final long getTemplateId() {
        return this.templateId;
    }

    public final void setTemplateId(long j) {
        this.templateId = j;
    }

    @Nullable
    public final Long getCampusAreaId() {
        return this.campusAreaId;
    }

    public final void setCampusAreaId(@Nullable Long l) {
        this.campusAreaId = l;
    }

    @Nullable
    public final Boolean getSameSchoolVisible() {
        return this.sameSchoolVisible;
    }

    public final void setSameSchoolVisible(@Nullable Boolean bool) {
        this.sameSchoolVisible = bool;
    }

    @Nullable
    public final String getExtra() {
        return this.extra;
    }

    public final void setExtra(@Nullable String str) {
        this.extra = str;
    }

    public SystemPostRequest(int i, long j, @Nullable Long l, @Nullable Boolean bool, @Nullable String str) {
        this.bizType = i;
        this.templateId = j;
        this.campusAreaId = l;
        this.sameSchoolVisible = bool;
        this.extra = str;
    }
}
