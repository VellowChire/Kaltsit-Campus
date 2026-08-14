package com.tmall.campus.community.post.config;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.PostInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ConfigInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001AB\u0083\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u00101\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0010HÆ\u0003J¤\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00105J\t\u00106\u001a\u00020\u0007HÖ\u0001J\u0013\u00107\u001a\u00020\u00032\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\u0007HÖ\u0001J\t\u0010;\u001a\u00020\tHÖ\u0001J\u0019\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b#\u0010\u0016R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b$\u0010\u0016R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b%\u0010\u0016R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006B"}, m86443d2 = {"Lcom/tmall/campus/community/post/config/ConfigInfo;", "Landroid/os/Parcelable;", "supportAI", "", "supportSystemPost", "onlySameSchool", "minContentNumber", "", MUSConstants.PLACE_HOLDER, "", "minPicSize", "publisherTitle", "topicList", "", "Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;", "linkTag", "Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;", "sync", "serverExtra", "backToMainPage", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V", "getBackToMainPage", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLinkTag", "()Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;", "getMinContentNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMinPicSize", "getOnlySameSchool", "getPlaceholder", "()Ljava/lang/String;", "getPublisherTitle", "getServerExtra", "getSupportAI", "getSupportSystemPost", "getSync", "getTopicList", "()Ljava/util/List;", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/community/post/config/ConfigInfo;", "describeContents", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "TopicInfo", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ConfigInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ConfigInfo> CREATOR = new Creator();

    @Nullable
    private final Boolean backToMainPage;

    @Nullable
    private final PostInfo.LinkTag linkTag;

    @Nullable
    private final Integer minContentNumber;

    @Nullable
    private final Integer minPicSize;

    @Nullable
    private final Boolean onlySameSchool;

    @Nullable
    private final String placeholder;

    @Nullable
    private final String publisherTitle;

    @Nullable
    private final String serverExtra;

    @Nullable
    private final Boolean supportAI;

    @Nullable
    private final Boolean supportSystemPost;

    @Nullable
    private final Boolean sync;

    @Nullable
    private final List<TopicInfo> topicList;

    /* JADX INFO: compiled from: ConfigInfo.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<ConfigInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ConfigInfo createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf3 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string = parcel.readString();
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(TopicInfo.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new ConfigInfo(boolValueOf, boolValueOf2, boolValueOf3, numValueOf, string, numValueOf2, string2, arrayList, (PostInfo.LinkTag) parcel.readSerializable(), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readString(), parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ConfigInfo[] newArray(int i) {
            return new ConfigInfo[i];
        }
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getSupportAI() {
        return this.supportAI;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getSync() {
        return this.sync;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getServerExtra() {
        return this.serverExtra;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getBackToMainPage() {
        return this.backToMainPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getSupportSystemPost() {
        return this.supportSystemPost;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getOnlySameSchool() {
        return this.onlySameSchool;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMinContentNumber() {
        return this.minContentNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getMinPicSize() {
        return this.minPicSize;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPublisherTitle() {
        return this.publisherTitle;
    }

    @Nullable
    public final List<TopicInfo> component8() {
        return this.topicList;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PostInfo.LinkTag getLinkTag() {
        return this.linkTag;
    }

    @NotNull
    public final ConfigInfo copy(@Nullable Boolean supportAI, @Nullable Boolean supportSystemPost, @Nullable Boolean onlySameSchool, @Nullable Integer minContentNumber, @Nullable String placeholder, @Nullable Integer minPicSize, @Nullable String publisherTitle, @Nullable List<TopicInfo> topicList, @Nullable PostInfo.LinkTag linkTag, @Nullable Boolean sync, @Nullable String serverExtra, @Nullable Boolean backToMainPage) {
        return new ConfigInfo(supportAI, supportSystemPost, onlySameSchool, minContentNumber, placeholder, minPicSize, publisherTitle, topicList, linkTag, sync, serverExtra, backToMainPage);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigInfo)) {
            return false;
        }
        ConfigInfo configInfo = (ConfigInfo) other;
        return Intrinsics.areEqual(this.supportAI, configInfo.supportAI) && Intrinsics.areEqual(this.supportSystemPost, configInfo.supportSystemPost) && Intrinsics.areEqual(this.onlySameSchool, configInfo.onlySameSchool) && Intrinsics.areEqual(this.minContentNumber, configInfo.minContentNumber) && Intrinsics.areEqual(this.placeholder, configInfo.placeholder) && Intrinsics.areEqual(this.minPicSize, configInfo.minPicSize) && Intrinsics.areEqual(this.publisherTitle, configInfo.publisherTitle) && Intrinsics.areEqual(this.topicList, configInfo.topicList) && Intrinsics.areEqual(this.linkTag, configInfo.linkTag) && Intrinsics.areEqual(this.sync, configInfo.sync) && Intrinsics.areEqual(this.serverExtra, configInfo.serverExtra) && Intrinsics.areEqual(this.backToMainPage, configInfo.backToMainPage);
    }

    public int hashCode() {
        Boolean bool = this.supportAI;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.supportSystemPost;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.onlySameSchool;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.minContentNumber;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.placeholder;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.minPicSize;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.publisherTitle;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<TopicInfo> list = this.topicList;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        PostInfo.LinkTag linkTag = this.linkTag;
        int iHashCode9 = (iHashCode8 + (linkTag == null ? 0 : linkTag.hashCode())) * 31;
        Boolean bool4 = this.sync;
        int iHashCode10 = (iHashCode9 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str3 = this.serverExtra;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool5 = this.backToMainPage;
        return iHashCode11 + (bool5 != null ? bool5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConfigInfo(supportAI=" + this.supportAI + ", supportSystemPost=" + this.supportSystemPost + ", onlySameSchool=" + this.onlySameSchool + ", minContentNumber=" + this.minContentNumber + ", placeholder=" + this.placeholder + ", minPicSize=" + this.minPicSize + ", publisherTitle=" + this.publisherTitle + ", topicList=" + this.topicList + ", linkTag=" + this.linkTag + ", sync=" + this.sync + ", serverExtra=" + this.serverExtra + ", backToMainPage=" + this.backToMainPage + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        Boolean bool = this.supportAI;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.supportSystemPost;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.onlySameSchool;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Integer num = this.minContentNumber;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.placeholder);
        Integer num2 = this.minPicSize;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.publisherTitle);
        List<TopicInfo> list = this.topicList;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<TopicInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, flags);
            }
        }
        parcel.writeSerializable(this.linkTag);
        Boolean bool4 = this.sync;
        if (bool4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.serverExtra);
        Boolean bool5 = this.backToMainPage;
        if (bool5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool5.booleanValue() ? 1 : 0);
        }
    }

    public ConfigInfo(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable String str2, @Nullable List<TopicInfo> list, @Nullable PostInfo.LinkTag linkTag, @Nullable Boolean bool4, @Nullable String str3, @Nullable Boolean bool5) {
        this.supportAI = bool;
        this.supportSystemPost = bool2;
        this.onlySameSchool = bool3;
        this.minContentNumber = num;
        this.placeholder = str;
        this.minPicSize = num2;
        this.publisherTitle = str2;
        this.topicList = list;
        this.linkTag = linkTag;
        this.sync = bool4;
        this.serverExtra = str3;
        this.backToMainPage = bool5;
    }

    @Nullable
    public final Boolean getSupportAI() {
        return this.supportAI;
    }

    @Nullable
    public final Boolean getSupportSystemPost() {
        return this.supportSystemPost;
    }

    @Nullable
    public final Boolean getOnlySameSchool() {
        return this.onlySameSchool;
    }

    @Nullable
    public final Integer getMinContentNumber() {
        return this.minContentNumber;
    }

    @Nullable
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @Nullable
    public final Integer getMinPicSize() {
        return this.minPicSize;
    }

    @Nullable
    public final String getPublisherTitle() {
        return this.publisherTitle;
    }

    @Nullable
    public final List<TopicInfo> getTopicList() {
        return this.topicList;
    }

    @Nullable
    public final PostInfo.LinkTag getLinkTag() {
        return this.linkTag;
    }

    @Nullable
    public final Boolean getSync() {
        return this.sync;
    }

    @Nullable
    public final String getServerExtra() {
        return this.serverExtra;
    }

    @Nullable
    public final Boolean getBackToMainPage() {
        return this.backToMainPage;
    }

    /* JADX INFO: compiled from: ConfigInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0016HÖ\u0001R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;", "Landroid/os/Parcelable;", "topicId", "", "topicName", "topicDeletable", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getTopicDeletable", "()Ljava/lang/Boolean;", "setTopicDeletable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getTopicId", "()Ljava/lang/String;", "getTopicName", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;", "describeContents", "", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class TopicInfo implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<TopicInfo> CREATOR = new Creator();

        @Nullable
        private Boolean topicDeletable;

        @Nullable
        private final String topicId;

        @Nullable
        private final String topicName;

        /* JADX INFO: compiled from: ConfigInfo.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<TopicInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final TopicInfo createFromParcel(@NotNull Parcel parcel) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                if (parcel.readInt() == 0) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                }
                return new TopicInfo(string, string2, boolValueOf);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final TopicInfo[] newArray(int i) {
                return new TopicInfo[i];
            }
        }

        public static /* synthetic */ TopicInfo copy$default(TopicInfo topicInfo, String str, String str2, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = topicInfo.topicId;
            }
            if ((i & 2) != 0) {
                str2 = topicInfo.topicName;
            }
            if ((i & 4) != 0) {
                bool = topicInfo.topicDeletable;
            }
            return topicInfo.copy(str, str2, bool);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTopicId() {
            return this.topicId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTopicName() {
            return this.topicName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getTopicDeletable() {
            return this.topicDeletable;
        }

        @NotNull
        public final TopicInfo copy(@Nullable String topicId, @Nullable String topicName, @Nullable Boolean topicDeletable) {
            return new TopicInfo(topicId, topicName, topicDeletable);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TopicInfo)) {
                return false;
            }
            TopicInfo topicInfo = (TopicInfo) other;
            return Intrinsics.areEqual(this.topicId, topicInfo.topicId) && Intrinsics.areEqual(this.topicName, topicInfo.topicName) && Intrinsics.areEqual(this.topicDeletable, topicInfo.topicDeletable);
        }

        public int hashCode() {
            String str = this.topicId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.topicName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.topicDeletable;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TopicInfo(topicId=" + this.topicId + ", topicName=" + this.topicName + ", topicDeletable=" + this.topicDeletable + DinamicTokenizer.TokenRPR;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [android.os.Parcel, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v6, types: [int] */
        /* JADX WARN: Type inference failed for: r3v7 */
        /* JADX WARN: Type inference failed for: r3v8 */
        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            ?? BooleanValue;
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.topicId);
            parcel.writeString(this.topicName);
            Boolean bool = this.topicDeletable;
            if (bool == null) {
                BooleanValue = 0;
            } else {
                parcel.writeInt(1);
                BooleanValue = bool.booleanValue();
            }
            parcel.writeInt(BooleanValue);
        }

        public TopicInfo(@Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
            this.topicId = str;
            this.topicName = str2;
            this.topicDeletable = bool;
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
        public final Boolean getTopicDeletable() {
            return this.topicDeletable;
        }

        public final void setTopicDeletable(@Nullable Boolean bool) {
            this.topicDeletable = bool;
        }
    }
}
