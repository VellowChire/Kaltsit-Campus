package com.tmall.campus.community.portrait.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InspriationResource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/bean/InspirationResource;", "", "items", "", "Lcom/tmall/campus/community/portrait/bean/InspirationResource$AIPhotoItem;", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "AIPhotoItem", "AIPhotoStyle", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class InspirationResource {

    @Nullable
    private final List<AIPhotoItem> items;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InspirationResource copy$default(InspirationResource inspirationResource, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = inspirationResource.items;
        }
        return inspirationResource.copy(list);
    }

    @Nullable
    public final List<AIPhotoItem> component1() {
        return this.items;
    }

    @NotNull
    public final InspirationResource copy(@Nullable List<AIPhotoItem> items) {
        return new InspirationResource(items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InspirationResource) && Intrinsics.areEqual(this.items, ((InspirationResource) other).items);
    }

    public int hashCode() {
        List<AIPhotoItem> list = this.items;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "InspirationResource(items=" + this.items + DinamicTokenizer.TokenRPR;
    }

    public InspirationResource(@Nullable List<AIPhotoItem> list) {
        this.items = list;
    }

    @Nullable
    public final List<AIPhotoItem> getItems() {
        return this.items;
    }

    /* JADX INFO: compiled from: InspriationResource.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b¢\u0006\u0002\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0003Jq\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001b\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/bean/InspirationResource$AIPhotoItem;", "", "id", "", "dayCanUseTimes", RemoteMessageConst.Notification.ICON, "title", "subTitle", "type", "remainingDayCanUseTimes", "subItems", "", "Lcom/tmall/campus/community/portrait/bean/InspirationResource$AIPhotoStyle;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDayCanUseTimes", "()Ljava/lang/String;", "getIcon", "getId", "getRemainingDayCanUseTimes", "getSubItems", "()Ljava/util/List;", "getSubTitle", "getTitle", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AIPhotoItem {

        @Nullable
        private final String dayCanUseTimes;

        @Nullable
        private final String icon;

        @Nullable
        private final String id;

        @Nullable
        private final String remainingDayCanUseTimes;

        @Nullable
        private final List<AIPhotoStyle> subItems;

        @Nullable
        private final String subTitle;

        @Nullable
        private final String title;

        @Nullable
        private final String type;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDayCanUseTimes() {
            return this.dayCanUseTimes;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getRemainingDayCanUseTimes() {
            return this.remainingDayCanUseTimes;
        }

        @Nullable
        public final List<AIPhotoStyle> component8() {
            return this.subItems;
        }

        @NotNull
        public final AIPhotoItem copy(@Nullable String id, @Nullable String dayCanUseTimes, @Nullable String icon, @Nullable String title, @Nullable String subTitle, @Nullable String type, @Nullable String remainingDayCanUseTimes, @Nullable List<AIPhotoStyle> subItems) {
            return new AIPhotoItem(id, dayCanUseTimes, icon, title, subTitle, type, remainingDayCanUseTimes, subItems);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AIPhotoItem)) {
                return false;
            }
            AIPhotoItem aIPhotoItem = (AIPhotoItem) other;
            return Intrinsics.areEqual(this.id, aIPhotoItem.id) && Intrinsics.areEqual(this.dayCanUseTimes, aIPhotoItem.dayCanUseTimes) && Intrinsics.areEqual(this.icon, aIPhotoItem.icon) && Intrinsics.areEqual(this.title, aIPhotoItem.title) && Intrinsics.areEqual(this.subTitle, aIPhotoItem.subTitle) && Intrinsics.areEqual(this.type, aIPhotoItem.type) && Intrinsics.areEqual(this.remainingDayCanUseTimes, aIPhotoItem.remainingDayCanUseTimes) && Intrinsics.areEqual(this.subItems, aIPhotoItem.subItems);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.dayCanUseTimes;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.icon;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.title;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.subTitle;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.type;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.remainingDayCanUseTimes;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            List<AIPhotoStyle> list = this.subItems;
            return iHashCode7 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AIPhotoItem(id=" + this.id + ", dayCanUseTimes=" + this.dayCanUseTimes + ", icon=" + this.icon + ", title=" + this.title + ", subTitle=" + this.subTitle + ", type=" + this.type + ", remainingDayCanUseTimes=" + this.remainingDayCanUseTimes + ", subItems=" + this.subItems + DinamicTokenizer.TokenRPR;
        }

        public AIPhotoItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable List<AIPhotoStyle> list) {
            this.id = str;
            this.dayCanUseTimes = str2;
            this.icon = str3;
            this.title = str4;
            this.subTitle = str5;
            this.type = str6;
            this.remainingDayCanUseTimes = str7;
            this.subItems = list;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final String getDayCanUseTimes() {
            return this.dayCanUseTimes;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getRemainingDayCanUseTimes() {
            return this.remainingDayCanUseTimes;
        }

        @Nullable
        public final List<AIPhotoStyle> getSubItems() {
            return this.subItems;
        }
    }

    /* JADX INFO: compiled from: InspriationResource.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001fHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\u0019\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006+"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/bean/InspirationResource$AIPhotoStyle;", "Landroid/os/Parcelable;", "id", "", "btnTitle", "btnColor", "backgroundGif", "backgroundImage", "title", "subTitle", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundGif", "()Ljava/lang/String;", "getBackgroundImage", "getBtnColor", "getBtnTitle", "getId", "getSubTitle", "getTitle", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AIPhotoStyle implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<AIPhotoStyle> CREATOR = new Creator();

        @Nullable
        private final String backgroundGif;

        @Nullable
        private final String backgroundImage;

        @Nullable
        private final String btnColor;

        @Nullable
        private final String btnTitle;

        @Nullable
        private final String id;

        @Nullable
        private final String subTitle;

        @Nullable
        private final String title;

        @Nullable
        private final String type;

        /* JADX INFO: compiled from: InspriationResource.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<AIPhotoStyle> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final AIPhotoStyle createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AIPhotoStyle(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final AIPhotoStyle[] newArray(int i) {
                return new AIPhotoStyle[i];
            }
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBtnTitle() {
            return this.btnTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBtnColor() {
            return this.btnColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBackgroundGif() {
            return this.backgroundGif;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final AIPhotoStyle copy(@Nullable String id, @Nullable String btnTitle, @Nullable String btnColor, @Nullable String backgroundGif, @Nullable String backgroundImage, @Nullable String title, @Nullable String subTitle, @Nullable String type) {
            return new AIPhotoStyle(id, btnTitle, btnColor, backgroundGif, backgroundImage, title, subTitle, type);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AIPhotoStyle)) {
                return false;
            }
            AIPhotoStyle aIPhotoStyle = (AIPhotoStyle) other;
            return Intrinsics.areEqual(this.id, aIPhotoStyle.id) && Intrinsics.areEqual(this.btnTitle, aIPhotoStyle.btnTitle) && Intrinsics.areEqual(this.btnColor, aIPhotoStyle.btnColor) && Intrinsics.areEqual(this.backgroundGif, aIPhotoStyle.backgroundGif) && Intrinsics.areEqual(this.backgroundImage, aIPhotoStyle.backgroundImage) && Intrinsics.areEqual(this.title, aIPhotoStyle.title) && Intrinsics.areEqual(this.subTitle, aIPhotoStyle.subTitle) && Intrinsics.areEqual(this.type, aIPhotoStyle.type);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.btnTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.btnColor;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.backgroundGif;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.backgroundImage;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.title;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.subTitle;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.type;
            return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AIPhotoStyle(id=" + this.id + ", btnTitle=" + this.btnTitle + ", btnColor=" + this.btnColor + ", backgroundGif=" + this.backgroundGif + ", backgroundImage=" + this.backgroundImage + ", title=" + this.title + ", subTitle=" + this.subTitle + ", type=" + this.type + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.id);
            parcel.writeString(this.btnTitle);
            parcel.writeString(this.btnColor);
            parcel.writeString(this.backgroundGif);
            parcel.writeString(this.backgroundImage);
            parcel.writeString(this.title);
            parcel.writeString(this.subTitle);
            parcel.writeString(this.type);
        }

        public AIPhotoStyle(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
            this.id = str;
            this.btnTitle = str2;
            this.btnColor = str3;
            this.backgroundGif = str4;
            this.backgroundImage = str5;
            this.title = str6;
            this.subTitle = str7;
            this.type = str8;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final String getBtnTitle() {
            return this.btnTitle;
        }

        @Nullable
        public final String getBtnColor() {
            return this.btnColor;
        }

        @Nullable
        public final String getBackgroundGif() {
            return this.backgroundGif;
        }

        @Nullable
        public final String getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }
    }
}
