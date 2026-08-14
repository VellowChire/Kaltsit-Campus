package com.tmall.campus.community.portrait.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.portrait.bean.AIPhotoDetailResource;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIPhotoTasks.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/bean/AIPhotoTasks;", "Ljava/io/Serializable;", "advertising", "Lcom/tmall/campus/community/portrait/bean/Advertising;", "myTasks", "", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource$AIPhotoDetailInfo;", "(Lcom/tmall/campus/community/portrait/bean/Advertising;Ljava/util/List;)V", "getAdvertising", "()Lcom/tmall/campus/community/portrait/bean/Advertising;", "getMyTasks", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIPhotoTasks implements Serializable {

    @Nullable
    private final Advertising advertising;

    @Nullable
    private final List<AIPhotoDetailResource.AIPhotoDetailInfo> myTasks;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AIPhotoTasks copy$default(AIPhotoTasks aIPhotoTasks, Advertising advertising, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            advertising = aIPhotoTasks.advertising;
        }
        if ((i & 2) != 0) {
            list = aIPhotoTasks.myTasks;
        }
        return aIPhotoTasks.copy(advertising, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Advertising getAdvertising() {
        return this.advertising;
    }

    @Nullable
    public final List<AIPhotoDetailResource.AIPhotoDetailInfo> component2() {
        return this.myTasks;
    }

    @NotNull
    public final AIPhotoTasks copy(@Nullable Advertising advertising, @Nullable List<AIPhotoDetailResource.AIPhotoDetailInfo> myTasks) {
        return new AIPhotoTasks(advertising, myTasks);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIPhotoTasks)) {
            return false;
        }
        AIPhotoTasks aIPhotoTasks = (AIPhotoTasks) other;
        return Intrinsics.areEqual(this.advertising, aIPhotoTasks.advertising) && Intrinsics.areEqual(this.myTasks, aIPhotoTasks.myTasks);
    }

    public int hashCode() {
        Advertising advertising = this.advertising;
        int iHashCode = (advertising == null ? 0 : advertising.hashCode()) * 31;
        List<AIPhotoDetailResource.AIPhotoDetailInfo> list = this.myTasks;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AIPhotoTasks(advertising=" + this.advertising + ", myTasks=" + this.myTasks + DinamicTokenizer.TokenRPR;
    }

    public AIPhotoTasks(@Nullable Advertising advertising, @Nullable List<AIPhotoDetailResource.AIPhotoDetailInfo> list) {
        this.advertising = advertising;
        this.myTasks = list;
    }

    @Nullable
    public final Advertising getAdvertising() {
        return this.advertising;
    }

    @Nullable
    public final List<AIPhotoDetailResource.AIPhotoDetailInfo> getMyTasks() {
        return this.myTasks;
    }
}
