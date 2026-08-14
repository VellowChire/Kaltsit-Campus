package com.tmall.campus.messager.photosolve.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ResourceResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/bean/ResourceResponse;", "", "resourceFrameList", "", "Lcom/tmall/campus/messager/photosolve/bean/ResourceFrame;", "resourceId", "", "(Ljava/util/List;Ljava/lang/String;)V", "getResourceFrameList", "()Ljava/util/List;", "getResourceId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ResourceResponse {

    @Nullable
    private final List<ResourceFrame> resourceFrameList;

    @Nullable
    private final String resourceId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResourceResponse copy$default(ResourceResponse resourceResponse, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = resourceResponse.resourceFrameList;
        }
        if ((i & 2) != 0) {
            str = resourceResponse.resourceId;
        }
        return resourceResponse.copy(list, str);
    }

    @Nullable
    public final List<ResourceFrame> component1() {
        return this.resourceFrameList;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResourceId() {
        return this.resourceId;
    }

    @NotNull
    public final ResourceResponse copy(@Nullable List<ResourceFrame> resourceFrameList, @Nullable String resourceId) {
        return new ResourceResponse(resourceFrameList, resourceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceResponse)) {
            return false;
        }
        ResourceResponse resourceResponse = (ResourceResponse) other;
        return Intrinsics.areEqual(this.resourceFrameList, resourceResponse.resourceFrameList) && Intrinsics.areEqual(this.resourceId, resourceResponse.resourceId);
    }

    public int hashCode() {
        List<ResourceFrame> list = this.resourceFrameList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.resourceId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ResourceResponse(resourceFrameList=" + this.resourceFrameList + ", resourceId=" + this.resourceId + DinamicTokenizer.TokenRPR;
    }

    public ResourceResponse(@Nullable List<ResourceFrame> list, @Nullable String str) {
        this.resourceFrameList = list;
        this.resourceId = str;
    }

    @Nullable
    public final List<ResourceFrame> getResourceFrameList() {
        return this.resourceFrameList;
    }

    @Nullable
    public final String getResourceId() {
        return this.resourceId;
    }
}
