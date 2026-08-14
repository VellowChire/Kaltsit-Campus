package com.tmall.campus.community.topic.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.xstate.util.XStateConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostHotTopic.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001!B3\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\nJB\u0010\u0012\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0019\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/PostHotTopic;", "Landroid/os/Parcelable;", "list", "", "Lcom/tmall/campus/community/topic/bean/HotTopic;", "halfList", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHalfList", "()Ljava/util/List;", "getList", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/tmall/campus/community/topic/bean/PostHotTopic;", "describeContents", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "LocalHotTopic", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PostHotTopic implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PostHotTopic> CREATOR = new Creator();

    @Nullable
    private final Integer count;

    @Nullable
    private final List<HotTopic> halfList;

    @Nullable
    private final List<HotTopic> list;

    /* JADX INFO: compiled from: PostHotTopic.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<PostHotTopic> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PostHotTopic createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readInt() == 0 ? null : HotTopic.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(parcel.readInt() == 0 ? null : HotTopic.CREATOR.createFromParcel(parcel));
                }
            }
            return new PostHotTopic(arrayList, arrayList2, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PostHotTopic[] newArray(int i) {
            return new PostHotTopic[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostHotTopic copy$default(PostHotTopic postHotTopic, List list, List list2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            list = postHotTopic.list;
        }
        if ((i & 2) != 0) {
            list2 = postHotTopic.halfList;
        }
        if ((i & 4) != 0) {
            num = postHotTopic.count;
        }
        return postHotTopic.copy(list, list2, num);
    }

    @Nullable
    public final List<HotTopic> component1() {
        return this.list;
    }

    @Nullable
    public final List<HotTopic> component2() {
        return this.halfList;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCount() {
        return this.count;
    }

    @NotNull
    public final PostHotTopic copy(@Nullable List<HotTopic> list, @Nullable List<HotTopic> halfList, @Nullable Integer count) {
        return new PostHotTopic(list, halfList, count);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostHotTopic)) {
            return false;
        }
        PostHotTopic postHotTopic = (PostHotTopic) other;
        return Intrinsics.areEqual(this.list, postHotTopic.list) && Intrinsics.areEqual(this.halfList, postHotTopic.halfList) && Intrinsics.areEqual(this.count, postHotTopic.count);
    }

    public int hashCode() {
        List<HotTopic> list = this.list;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<HotTopic> list2 = this.halfList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.count;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostHotTopic(list=" + this.list + ", halfList=" + this.halfList + ", count=" + this.count + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        List<HotTopic> list = this.list;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (HotTopic hotTopic : list) {
                if (hotTopic == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    hotTopic.writeToParcel(parcel, flags);
                }
            }
        }
        List<HotTopic> list2 = this.halfList;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (HotTopic hotTopic2 : list2) {
                if (hotTopic2 == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    hotTopic2.writeToParcel(parcel, flags);
                }
            }
        }
        Integer num = this.count;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
    }

    public PostHotTopic(@Nullable List<HotTopic> list, @Nullable List<HotTopic> list2, @Nullable Integer num) {
        this.list = list;
        this.halfList = list2;
        this.count = num;
    }

    @Nullable
    public final List<HotTopic> getList() {
        return this.list;
    }

    @Nullable
    public final List<HotTopic> getHalfList() {
        return this.halfList;
    }

    @Nullable
    public final Integer getCount() {
        return this.count;
    }

    /* JADX INFO: compiled from: PostHotTopic.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u009e\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0007HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0016R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001e\u0010\u0016R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001f\u0010\u001bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0013R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\"\u0010\u001b¨\u00066"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;", "", "topicId", "", "topicName", "cornerPic", "cornerHeight", "", "cornerWidth", "backgroundPic", RemoteMessageConst.Notification.PRIORITY, "description", XStateConstants.KEY_PV, "", "uv", "createTime", "actType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getActType", "()Ljava/lang/String;", "getBackgroundPic", "getCornerHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCornerPic", "getCornerWidth", "getCreateTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDescription", "getPriority", "getPv", "getTopicId", "getTopicName", "getUv", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class LocalHotTopic {

        @Nullable
        private final String actType;

        @Nullable
        private final String backgroundPic;

        @Nullable
        private final Integer cornerHeight;

        @Nullable
        private final String cornerPic;

        @Nullable
        private final Integer cornerWidth;

        @Nullable
        private final Long createTime;

        @Nullable
        private final String description;

        @Nullable
        private final Integer priority;

        @Nullable
        private final Long pv;

        @Nullable
        private final String topicId;

        @Nullable
        private final String topicName;

        @Nullable
        private final Long uv;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTopicId() {
            return this.topicId;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Long getUv() {
            return this.uv;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Long getCreateTime() {
            return this.createTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getActType() {
            return this.actType;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTopicName() {
            return this.topicName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCornerPic() {
            return this.cornerPic;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getCornerHeight() {
            return this.cornerHeight;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getCornerWidth() {
            return this.cornerWidth;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getBackgroundPic() {
            return this.backgroundPic;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Integer getPriority() {
            return this.priority;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Long getPv() {
            return this.pv;
        }

        @NotNull
        public final LocalHotTopic copy(@Nullable String topicId, @Nullable String topicName, @Nullable String cornerPic, @Nullable Integer cornerHeight, @Nullable Integer cornerWidth, @Nullable String backgroundPic, @Nullable Integer priority, @Nullable String description, @Nullable Long pv, @Nullable Long uv, @Nullable Long createTime, @Nullable String actType) {
            return new LocalHotTopic(topicId, topicName, cornerPic, cornerHeight, cornerWidth, backgroundPic, priority, description, pv, uv, createTime, actType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalHotTopic)) {
                return false;
            }
            LocalHotTopic localHotTopic = (LocalHotTopic) other;
            return Intrinsics.areEqual(this.topicId, localHotTopic.topicId) && Intrinsics.areEqual(this.topicName, localHotTopic.topicName) && Intrinsics.areEqual(this.cornerPic, localHotTopic.cornerPic) && Intrinsics.areEqual(this.cornerHeight, localHotTopic.cornerHeight) && Intrinsics.areEqual(this.cornerWidth, localHotTopic.cornerWidth) && Intrinsics.areEqual(this.backgroundPic, localHotTopic.backgroundPic) && Intrinsics.areEqual(this.priority, localHotTopic.priority) && Intrinsics.areEqual(this.description, localHotTopic.description) && Intrinsics.areEqual(this.pv, localHotTopic.pv) && Intrinsics.areEqual(this.uv, localHotTopic.uv) && Intrinsics.areEqual(this.createTime, localHotTopic.createTime) && Intrinsics.areEqual(this.actType, localHotTopic.actType);
        }

        public int hashCode() {
            String str = this.topicId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.topicName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.cornerPic;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.cornerHeight;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.cornerWidth;
            int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str4 = this.backgroundPic;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num3 = this.priority;
            int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
            String str5 = this.description;
            int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Long l = this.pv;
            int iHashCode9 = (iHashCode8 + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.uv;
            int iHashCode10 = (iHashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Long l3 = this.createTime;
            int iHashCode11 = (iHashCode10 + (l3 == null ? 0 : l3.hashCode())) * 31;
            String str6 = this.actType;
            return iHashCode11 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LocalHotTopic(topicId=" + this.topicId + ", topicName=" + this.topicName + ", cornerPic=" + this.cornerPic + ", cornerHeight=" + this.cornerHeight + ", cornerWidth=" + this.cornerWidth + ", backgroundPic=" + this.backgroundPic + ", priority=" + this.priority + ", description=" + this.description + ", pv=" + this.pv + ", uv=" + this.uv + ", createTime=" + this.createTime + ", actType=" + this.actType + DinamicTokenizer.TokenRPR;
        }

        public LocalHotTopic(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable Integer num2, @Nullable String str4, @Nullable Integer num3, @Nullable String str5, @Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable String str6) {
            this.topicId = str;
            this.topicName = str2;
            this.cornerPic = str3;
            this.cornerHeight = num;
            this.cornerWidth = num2;
            this.backgroundPic = str4;
            this.priority = num3;
            this.description = str5;
            this.pv = l;
            this.uv = l2;
            this.createTime = l3;
            this.actType = str6;
        }

        @Nullable
        public final String getTopicId() {
            return this.topicId;
        }

        @Nullable
        public final String getTopicName() {
            return this.topicName;
        }

        @Nullable
        public final String getCornerPic() {
            return this.cornerPic;
        }

        @Nullable
        public final Integer getCornerHeight() {
            return this.cornerHeight;
        }

        @Nullable
        public final Integer getCornerWidth() {
            return this.cornerWidth;
        }

        @Nullable
        public final String getBackgroundPic() {
            return this.backgroundPic;
        }

        @Nullable
        public final Integer getPriority() {
            return this.priority;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final Long getPv() {
            return this.pv;
        }

        @Nullable
        public final Long getUv() {
            return this.uv;
        }

        @Nullable
        public final Long getCreateTime() {
            return this.createTime;
        }

        @Nullable
        public final String getActType() {
            return this.actType;
        }
    }
}
