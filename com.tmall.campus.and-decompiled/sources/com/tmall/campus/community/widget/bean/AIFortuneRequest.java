package com.tmall.campus.community.widget.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.amap.api.services.district.DistrictSearchQuery;
import com.anythink.core.common.p119f.C4576a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIFortuneRequest.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003'()BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JQ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/community/widget/bean/AIFortuneRequest;", "Landroid/os/Parcelable;", DistrictSearchQuery.KEYWORDS_CITY, "", DistrictSearchQuery.KEYWORDS_PROVINCE, "area", "birthday", "gender", "baZi", "Lcom/tmall/campus/community/widget/bean/AIFortuneRequest$Bazi;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/community/widget/bean/AIFortuneRequest$Bazi;)V", "getArea", "()Ljava/lang/String;", "getBaZi", "()Lcom/tmall/campus/community/widget/bean/AIFortuneRequest$Bazi;", "getBirthday", "getCity", "getGender", "getProvince", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Bazi", "Dayun", "Qiyun", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIFortuneRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AIFortuneRequest> CREATOR = new Creator();

    @Nullable
    private final String area;

    @Nullable
    private final Bazi baZi;

    @Nullable
    private final String birthday;

    @Nullable
    private final String city;

    @Nullable
    private final String gender;

    @Nullable
    private final String province;

    /* JADX INFO: compiled from: AIFortuneRequest.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<AIFortuneRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AIFortuneRequest createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIFortuneRequest(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Bazi.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AIFortuneRequest[] newArray(int i) {
            return new AIFortuneRequest[i];
        }
    }

    public static /* synthetic */ AIFortuneRequest copy$default(AIFortuneRequest aIFortuneRequest, String str, String str2, String str3, String str4, String str5, Bazi bazi, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aIFortuneRequest.city;
        }
        if ((i & 2) != 0) {
            str2 = aIFortuneRequest.province;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = aIFortuneRequest.area;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = aIFortuneRequest.birthday;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = aIFortuneRequest.gender;
        }
        String str9 = str5;
        if ((i & 32) != 0) {
            bazi = aIFortuneRequest.baZi;
        }
        return aIFortuneRequest.copy(str, str6, str7, str8, str9, bazi);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProvince() {
        return this.province;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getArea() {
        return this.area;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBirthday() {
        return this.birthday;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Bazi getBaZi() {
        return this.baZi;
    }

    @NotNull
    public final AIFortuneRequest copy(@Nullable String city, @Nullable String province, @Nullable String area, @Nullable String birthday, @Nullable String gender, @Nullable Bazi baZi) {
        return new AIFortuneRequest(city, province, area, birthday, gender, baZi);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIFortuneRequest)) {
            return false;
        }
        AIFortuneRequest aIFortuneRequest = (AIFortuneRequest) other;
        return Intrinsics.areEqual(this.city, aIFortuneRequest.city) && Intrinsics.areEqual(this.province, aIFortuneRequest.province) && Intrinsics.areEqual(this.area, aIFortuneRequest.area) && Intrinsics.areEqual(this.birthday, aIFortuneRequest.birthday) && Intrinsics.areEqual(this.gender, aIFortuneRequest.gender) && Intrinsics.areEqual(this.baZi, aIFortuneRequest.baZi);
    }

    public int hashCode() {
        String str = this.city;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.province;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.area;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.birthday;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.gender;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Bazi bazi = this.baZi;
        return iHashCode5 + (bazi != null ? bazi.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AIFortuneRequest(city=" + this.city + ", province=" + this.province + ", area=" + this.area + ", birthday=" + this.birthday + ", gender=" + this.gender + ", baZi=" + this.baZi + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.city);
        parcel.writeString(this.province);
        parcel.writeString(this.area);
        parcel.writeString(this.birthday);
        parcel.writeString(this.gender);
        Bazi bazi = this.baZi;
        if (bazi == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bazi.writeToParcel(parcel, flags);
        }
    }

    public AIFortuneRequest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Bazi bazi) {
        this.city = str;
        this.province = str2;
        this.area = str3;
        this.birthday = str4;
        this.gender = str5;
        this.baZi = bazi;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getProvince() {
        return this.province;
    }

    @Nullable
    public final String getArea() {
        return this.area;
    }

    @Nullable
    public final String getBirthday() {
        return this.birthday;
    }

    @Nullable
    public final String getGender() {
        return this.gender;
    }

    @Nullable
    public final Bazi getBaZi() {
        return this.baZi;
    }

    /* JADX INFO: compiled from: AIFortuneRequest.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\nJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003JE\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/community/widget/bean/AIFortuneRequest$Bazi;", "Landroid/os/Parcelable;", "baZi", "", "", "daYunList", "Lcom/tmall/campus/community/widget/bean/AIFortuneRequest$Dayun;", "qiYun", "Lcom/tmall/campus/community/widget/bean/AIFortuneRequest$Qiyun;", "currentLiuNian", "(Ljava/util/List;Ljava/util/List;Lcom/tmall/campus/community/widget/bean/AIFortuneRequest$Qiyun;Ljava/lang/String;)V", "getBaZi", "()Ljava/util/List;", "getCurrentLiuNian", "()Ljava/lang/String;", "getDaYunList", "getQiYun", "()Lcom/tmall/campus/community/widget/bean/AIFortuneRequest$Qiyun;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Bazi implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Bazi> CREATOR = new Creator();

        @Nullable
        private final List<String> baZi;

        @Nullable
        private final String currentLiuNian;

        @Nullable
        private final List<Dayun> daYunList;

        @Nullable
        private final Qiyun qiYun;

        /* JADX INFO: compiled from: AIFortuneRequest.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<Bazi> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Bazi createFromParcel(@NotNull Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i = parcel.readInt();
                    arrayList = new ArrayList(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        arrayList.add(Dayun.CREATOR.createFromParcel(parcel));
                    }
                }
                return new Bazi(arrayListCreateStringArrayList, arrayList, parcel.readInt() != 0 ? Qiyun.CREATOR.createFromParcel(parcel) : null, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Bazi[] newArray(int i) {
                return new Bazi[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Bazi copy$default(Bazi bazi, List list, List list2, Qiyun qiyun, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = bazi.baZi;
            }
            if ((i & 2) != 0) {
                list2 = bazi.daYunList;
            }
            if ((i & 4) != 0) {
                qiyun = bazi.qiYun;
            }
            if ((i & 8) != 0) {
                str = bazi.currentLiuNian;
            }
            return bazi.copy(list, list2, qiyun, str);
        }

        @Nullable
        public final List<String> component1() {
            return this.baZi;
        }

        @Nullable
        public final List<Dayun> component2() {
            return this.daYunList;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Qiyun getQiYun() {
            return this.qiYun;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCurrentLiuNian() {
            return this.currentLiuNian;
        }

        @NotNull
        public final Bazi copy(@Nullable List<String> baZi, @Nullable List<Dayun> daYunList, @Nullable Qiyun qiYun, @Nullable String currentLiuNian) {
            return new Bazi(baZi, daYunList, qiYun, currentLiuNian);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bazi)) {
                return false;
            }
            Bazi bazi = (Bazi) other;
            return Intrinsics.areEqual(this.baZi, bazi.baZi) && Intrinsics.areEqual(this.daYunList, bazi.daYunList) && Intrinsics.areEqual(this.qiYun, bazi.qiYun) && Intrinsics.areEqual(this.currentLiuNian, bazi.currentLiuNian);
        }

        public int hashCode() {
            List<String> list = this.baZi;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<Dayun> list2 = this.daYunList;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            Qiyun qiyun = this.qiYun;
            int iHashCode3 = (iHashCode2 + (qiyun == null ? 0 : qiyun.hashCode())) * 31;
            String str = this.currentLiuNian;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Bazi(baZi=" + this.baZi + ", daYunList=" + this.daYunList + ", qiYun=" + this.qiYun + ", currentLiuNian=" + this.currentLiuNian + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeStringList(this.baZi);
            List<Dayun> list = this.daYunList;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list.size());
                Iterator<Dayun> it = list.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(parcel, flags);
                }
            }
            Qiyun qiyun = this.qiYun;
            if (qiyun == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                qiyun.writeToParcel(parcel, flags);
            }
            parcel.writeString(this.currentLiuNian);
        }

        public Bazi(@Nullable List<String> list, @Nullable List<Dayun> list2, @Nullable Qiyun qiyun, @Nullable String str) {
            this.baZi = list;
            this.daYunList = list2;
            this.qiYun = qiyun;
            this.currentLiuNian = str;
        }

        @Nullable
        public final List<String> getBaZi() {
            return this.baZi;
        }

        @Nullable
        public final List<Dayun> getDaYunList() {
            return this.daYunList;
        }

        @Nullable
        public final Qiyun getQiYun() {
            return this.qiYun;
        }

        @Nullable
        public final String getCurrentLiuNian() {
            return this.currentLiuNian;
        }
    }

    /* JADX INFO: compiled from: AIFortuneRequest.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/community/widget/bean/AIFortuneRequest$Dayun;", "Landroid/os/Parcelable;", "startAge", "", "startYear", "ganZhi", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGanZhi", "()Ljava/lang/String;", "getStartAge", "getStartYear", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Dayun implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Dayun> CREATOR = new Creator();

        @Nullable
        private final String ganZhi;

        @Nullable
        private final String startAge;

        @Nullable
        private final String startYear;

        /* JADX INFO: compiled from: AIFortuneRequest.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<Dayun> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Dayun createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Dayun(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Dayun[] newArray(int i) {
                return new Dayun[i];
            }
        }

        public static /* synthetic */ Dayun copy$default(Dayun dayun, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dayun.startAge;
            }
            if ((i & 2) != 0) {
                str2 = dayun.startYear;
            }
            if ((i & 4) != 0) {
                str3 = dayun.ganZhi;
            }
            return dayun.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStartAge() {
            return this.startAge;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStartYear() {
            return this.startYear;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGanZhi() {
            return this.ganZhi;
        }

        @NotNull
        public final Dayun copy(@Nullable String startAge, @Nullable String startYear, @Nullable String ganZhi) {
            return new Dayun(startAge, startYear, ganZhi);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dayun)) {
                return false;
            }
            Dayun dayun = (Dayun) other;
            return Intrinsics.areEqual(this.startAge, dayun.startAge) && Intrinsics.areEqual(this.startYear, dayun.startYear) && Intrinsics.areEqual(this.ganZhi, dayun.ganZhi);
        }

        public int hashCode() {
            String str = this.startAge;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.startYear;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ganZhi;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Dayun(startAge=" + this.startAge + ", startYear=" + this.startYear + ", ganZhi=" + this.ganZhi + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.startAge);
            parcel.writeString(this.startYear);
            parcel.writeString(this.ganZhi);
        }

        public Dayun(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.startAge = str;
            this.startYear = str2;
            this.ganZhi = str3;
        }

        @Nullable
        public final String getStartAge() {
            return this.startAge;
        }

        @Nullable
        public final String getStartYear() {
            return this.startYear;
        }

        @Nullable
        public final String getGanZhi() {
            return this.ganZhi;
        }
    }

    /* JADX INFO: compiled from: AIFortuneRequest.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/community/widget/bean/AIFortuneRequest$Qiyun;", "Landroid/os/Parcelable;", C4576a.a.f11998j, "", "year", C4576a.a.f11999k, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", AtomString.ATOM_EXT_getDay, "()Ljava/lang/String;", AtomString.ATOM_EXT_getMonth, AtomString.ATOM_EXT_getYear, "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Qiyun implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Qiyun> CREATOR = new Creator();

        @Nullable
        private final String day;

        @Nullable
        private final String month;

        @Nullable
        private final String year;

        /* JADX INFO: compiled from: AIFortuneRequest.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<Qiyun> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Qiyun createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Qiyun(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Qiyun[] newArray(int i) {
                return new Qiyun[i];
            }
        }

        public static /* synthetic */ Qiyun copy$default(Qiyun qiyun, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = qiyun.month;
            }
            if ((i & 2) != 0) {
                str2 = qiyun.year;
            }
            if ((i & 4) != 0) {
                str3 = qiyun.day;
            }
            return qiyun.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMonth() {
            return this.month;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getYear() {
            return this.year;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDay() {
            return this.day;
        }

        @NotNull
        public final Qiyun copy(@Nullable String month, @Nullable String year, @Nullable String day) {
            return new Qiyun(month, year, day);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Qiyun)) {
                return false;
            }
            Qiyun qiyun = (Qiyun) other;
            return Intrinsics.areEqual(this.month, qiyun.month) && Intrinsics.areEqual(this.year, qiyun.year) && Intrinsics.areEqual(this.day, qiyun.day);
        }

        public int hashCode() {
            String str = this.month;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.year;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.day;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Qiyun(month=" + this.month + ", year=" + this.year + ", day=" + this.day + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.month);
            parcel.writeString(this.year);
            parcel.writeString(this.day);
        }

        public Qiyun(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.month = str;
            this.year = str2;
            this.day = str3;
        }

        @Nullable
        public final String getMonth() {
            return this.month;
        }

        @Nullable
        public final String getYear() {
            return this.year;
        }

        @Nullable
        public final String getDay() {
            return this.day;
        }
    }
}
