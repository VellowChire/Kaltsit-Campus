package com.tmall.campus.utils.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GXZConfigInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/utils/bean/GXZConfigInfo;", "", "resourceFrameList", "", "Lcom/tmall/campus/utils/bean/GXZConfigInfo$ResourceFrame;", "resourceId", "", "(Ljava/util/List;Ljava/lang/String;)V", "getResourceFrameList", "()Ljava/util/List;", "getResourceId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "ResourceFrame", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class GXZConfigInfo {

    @NotNull
    private final List<ResourceFrame> resourceFrameList;

    @Nullable
    private final String resourceId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GXZConfigInfo copy$default(GXZConfigInfo gXZConfigInfo, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = gXZConfigInfo.resourceFrameList;
        }
        if ((i & 2) != 0) {
            str = gXZConfigInfo.resourceId;
        }
        return gXZConfigInfo.copy(list, str);
    }

    @NotNull
    public final List<ResourceFrame> component1() {
        return this.resourceFrameList;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResourceId() {
        return this.resourceId;
    }

    @NotNull
    public final GXZConfigInfo copy(@NotNull List<ResourceFrame> resourceFrameList, @Nullable String resourceId) {
        Intrinsics.checkNotNullParameter(resourceFrameList, "resourceFrameList");
        return new GXZConfigInfo(resourceFrameList, resourceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GXZConfigInfo)) {
            return false;
        }
        GXZConfigInfo gXZConfigInfo = (GXZConfigInfo) other;
        return Intrinsics.areEqual(this.resourceFrameList, gXZConfigInfo.resourceFrameList) && Intrinsics.areEqual(this.resourceId, gXZConfigInfo.resourceId);
    }

    public int hashCode() {
        int iHashCode = this.resourceFrameList.hashCode() * 31;
        String str = this.resourceId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "GXZConfigInfo(resourceFrameList=" + this.resourceFrameList + ", resourceId=" + this.resourceId + DinamicTokenizer.TokenRPR;
    }

    public GXZConfigInfo(@NotNull List<ResourceFrame> resourceFrameList, @Nullable String str) {
        Intrinsics.checkNotNullParameter(resourceFrameList, "resourceFrameList");
        this.resourceFrameList = resourceFrameList;
        this.resourceId = str;
    }

    @NotNull
    public final List<ResourceFrame> getResourceFrameList() {
        return this.resourceFrameList;
    }

    @Nullable
    public final String getResourceId() {
        return this.resourceId;
    }

    /* JADX INFO: compiled from: GXZConfigInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/utils/bean/GXZConfigInfo$ResourceFrame;", "", "planData", "Lcom/alibaba/fastjson/JSONObject;", "resourceFrameId", "", "(Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;)V", "getPlanData", "()Lcom/alibaba/fastjson/JSONObject;", "getResourceFrameId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ResourceFrame {

        @Nullable
        private final JSONObject planData;

        @Nullable
        private final String resourceFrameId;

        public static /* synthetic */ ResourceFrame copy$default(ResourceFrame resourceFrame, JSONObject jSONObject, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                jSONObject = resourceFrame.planData;
            }
            if ((i & 2) != 0) {
                str = resourceFrame.resourceFrameId;
            }
            return resourceFrame.copy(jSONObject, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JSONObject getPlanData() {
            return this.planData;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResourceFrameId() {
            return this.resourceFrameId;
        }

        @NotNull
        public final ResourceFrame copy(@Nullable JSONObject planData, @Nullable String resourceFrameId) {
            return new ResourceFrame(planData, resourceFrameId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResourceFrame)) {
                return false;
            }
            ResourceFrame resourceFrame = (ResourceFrame) other;
            return Intrinsics.areEqual(this.planData, resourceFrame.planData) && Intrinsics.areEqual(this.resourceFrameId, resourceFrame.resourceFrameId);
        }

        public int hashCode() {
            JSONObject jSONObject = this.planData;
            int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
            String str = this.resourceFrameId;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ResourceFrame(planData=" + this.planData + ", resourceFrameId=" + this.resourceFrameId + DinamicTokenizer.TokenRPR;
        }

        public ResourceFrame(@Nullable JSONObject jSONObject, @Nullable String str) {
            this.planData = jSONObject;
            this.resourceFrameId = str;
        }

        @Nullable
        public final JSONObject getPlanData() {
            return this.planData;
        }

        @Nullable
        public final String getResourceFrameId() {
            return this.resourceFrameId;
        }
    }
}
