package com.tmall.campus.community.widget.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIFortuneInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001$B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/community/widget/bean/AIFortuneInfo;", "Landroid/os/Parcelable;", "success", "", "msgCode", "", "msgInfo", "data", "Lcom/tmall/campus/community/widget/bean/AIFortuneInfo$AIFortuneData;", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/community/widget/bean/AIFortuneInfo$AIFortuneData;)V", "getData", "()Lcom/tmall/campus/community/widget/bean/AIFortuneInfo$AIFortuneData;", "getMsgCode", "()Ljava/lang/String;", "getMsgInfo", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/community/widget/bean/AIFortuneInfo$AIFortuneData;)Lcom/tmall/campus/community/widget/bean/AIFortuneInfo;", "describeContents", "", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AIFortuneData", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIFortuneInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AIFortuneInfo> CREATOR = new Creator();

    @Nullable
    private final AIFortuneData data;

    @Nullable
    private final String msgCode;

    @Nullable
    private final String msgInfo;

    @Nullable
    private final Boolean success;

    /* JADX INFO: compiled from: AIFortuneInfo.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<AIFortuneInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AIFortuneInfo createFromParcel(@NotNull Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new AIFortuneInfo(boolValueOf, parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? AIFortuneData.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AIFortuneInfo[] newArray(int i) {
            return new AIFortuneInfo[i];
        }
    }

    public static /* synthetic */ AIFortuneInfo copy$default(AIFortuneInfo aIFortuneInfo, Boolean bool, String str, String str2, AIFortuneData aIFortuneData, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = aIFortuneInfo.success;
        }
        if ((i & 2) != 0) {
            str = aIFortuneInfo.msgCode;
        }
        if ((i & 4) != 0) {
            str2 = aIFortuneInfo.msgInfo;
        }
        if ((i & 8) != 0) {
            aIFortuneData = aIFortuneInfo.data;
        }
        return aIFortuneInfo.copy(bool, str, str2, aIFortuneData);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsgCode() {
        return this.msgCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMsgInfo() {
        return this.msgInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AIFortuneData getData() {
        return this.data;
    }

    @NotNull
    public final AIFortuneInfo copy(@Nullable Boolean success, @Nullable String msgCode, @Nullable String msgInfo, @Nullable AIFortuneData data) {
        return new AIFortuneInfo(success, msgCode, msgInfo, data);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIFortuneInfo)) {
            return false;
        }
        AIFortuneInfo aIFortuneInfo = (AIFortuneInfo) other;
        return Intrinsics.areEqual(this.success, aIFortuneInfo.success) && Intrinsics.areEqual(this.msgCode, aIFortuneInfo.msgCode) && Intrinsics.areEqual(this.msgInfo, aIFortuneInfo.msgInfo) && Intrinsics.areEqual(this.data, aIFortuneInfo.data);
    }

    public int hashCode() {
        Boolean bool = this.success;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.msgCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.msgInfo;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AIFortuneData aIFortuneData = this.data;
        return iHashCode3 + (aIFortuneData != null ? aIFortuneData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AIFortuneInfo(success=" + this.success + ", msgCode=" + this.msgCode + ", msgInfo=" + this.msgInfo + ", data=" + this.data + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        Boolean bool = this.success;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.msgCode);
        parcel.writeString(this.msgInfo);
        AIFortuneData aIFortuneData = this.data;
        if (aIFortuneData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            aIFortuneData.writeToParcel(parcel, flags);
        }
    }

    public AIFortuneInfo(@Nullable Boolean bool, @Nullable String str, @Nullable String str2, @Nullable AIFortuneData aIFortuneData) {
        this.success = bool;
        this.msgCode = str;
        this.msgInfo = str2;
        this.data = aIFortuneData;
    }

    @Nullable
    public final Boolean getSuccess() {
        return this.success;
    }

    @Nullable
    public final String getMsgCode() {
        return this.msgCode;
    }

    @Nullable
    public final String getMsgInfo() {
        return this.msgInfo;
    }

    @Nullable
    public final AIFortuneData getData() {
        return this.data;
    }

    /* JADX INFO: compiled from: AIFortuneInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0012HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/community/widget/bean/AIFortuneInfo$AIFortuneData;", "Landroid/os/Parcelable;", "lunarDate", "", "auspiciousActivities", "", "inauspiciousActivities", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getAuspiciousActivities", "()Ljava/util/List;", "getInauspiciousActivities", "getLunarDate", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AIFortuneData implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<AIFortuneData> CREATOR = new Creator();

        @Nullable
        private final List<String> auspiciousActivities;

        @Nullable
        private final List<String> inauspiciousActivities;

        @Nullable
        private final String lunarDate;

        /* JADX INFO: compiled from: AIFortuneInfo.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<AIFortuneData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final AIFortuneData createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AIFortuneData(parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final AIFortuneData[] newArray(int i) {
                return new AIFortuneData[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AIFortuneData copy$default(AIFortuneData aIFortuneData, String str, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aIFortuneData.lunarDate;
            }
            if ((i & 2) != 0) {
                list = aIFortuneData.auspiciousActivities;
            }
            if ((i & 4) != 0) {
                list2 = aIFortuneData.inauspiciousActivities;
            }
            return aIFortuneData.copy(str, list, list2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLunarDate() {
            return this.lunarDate;
        }

        @Nullable
        public final List<String> component2() {
            return this.auspiciousActivities;
        }

        @Nullable
        public final List<String> component3() {
            return this.inauspiciousActivities;
        }

        @NotNull
        public final AIFortuneData copy(@Nullable String lunarDate, @Nullable List<String> auspiciousActivities, @Nullable List<String> inauspiciousActivities) {
            return new AIFortuneData(lunarDate, auspiciousActivities, inauspiciousActivities);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AIFortuneData)) {
                return false;
            }
            AIFortuneData aIFortuneData = (AIFortuneData) other;
            return Intrinsics.areEqual(this.lunarDate, aIFortuneData.lunarDate) && Intrinsics.areEqual(this.auspiciousActivities, aIFortuneData.auspiciousActivities) && Intrinsics.areEqual(this.inauspiciousActivities, aIFortuneData.inauspiciousActivities);
        }

        public int hashCode() {
            String str = this.lunarDate;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<String> list = this.auspiciousActivities;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.inauspiciousActivities;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AIFortuneData(lunarDate=" + this.lunarDate + ", auspiciousActivities=" + this.auspiciousActivities + ", inauspiciousActivities=" + this.inauspiciousActivities + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.lunarDate);
            parcel.writeStringList(this.auspiciousActivities);
            parcel.writeStringList(this.inauspiciousActivities);
        }

        public AIFortuneData(@Nullable String str, @Nullable List<String> list, @Nullable List<String> list2) {
            this.lunarDate = str;
            this.auspiciousActivities = list;
            this.inauspiciousActivities = list2;
        }

        @Nullable
        public final String getLunarDate() {
            return this.lunarDate;
        }

        @Nullable
        public final List<String> getAuspiciousActivities() {
            return this.auspiciousActivities;
        }

        @Nullable
        public final List<String> getInauspiciousActivities() {
            return this.inauspiciousActivities;
        }
    }
}
