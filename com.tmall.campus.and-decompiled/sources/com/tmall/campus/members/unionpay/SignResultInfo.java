package com.tmall.campus.members.unionpay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SignResultInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003JA\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016HÖ\u0001R\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/members/unionpay/SignResultInfo;", "Landroid/os/Parcelable;", "signStatus", "", "contractNo", "signChannel", "benefitItems", "", "Lcom/tmall/campus/members/unionpay/BenefitItemInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getBenefitItems", "()Ljava/util/List;", "getContractNo", "()Ljava/lang/String;", "getSignChannel", "getSignStatus", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SignResultInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SignResultInfo> CREATOR = new Creator();

    @Nullable
    private final List<BenefitItemInfo> benefitItems;

    @Nullable
    private final String contractNo;

    @Nullable
    private final String signChannel;

    @Nullable
    private final String signStatus;

    /* JADX INFO: compiled from: SignResultInfo.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<SignResultInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SignResultInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ArrayList arrayList = null;
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(parcel.readInt() == 0 ? null : BenefitItemInfo.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new SignResultInfo(string, string2, string3, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SignResultInfo[] newArray(int i) {
            return new SignResultInfo[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SignResultInfo copy$default(SignResultInfo signResultInfo, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = signResultInfo.signStatus;
        }
        if ((i & 2) != 0) {
            str2 = signResultInfo.contractNo;
        }
        if ((i & 4) != 0) {
            str3 = signResultInfo.signChannel;
        }
        if ((i & 8) != 0) {
            list = signResultInfo.benefitItems;
        }
        return signResultInfo.copy(str, str2, str3, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSignStatus() {
        return this.signStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContractNo() {
        return this.contractNo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSignChannel() {
        return this.signChannel;
    }

    @Nullable
    public final List<BenefitItemInfo> component4() {
        return this.benefitItems;
    }

    @NotNull
    public final SignResultInfo copy(@Nullable String signStatus, @Nullable String contractNo, @Nullable String signChannel, @Nullable List<BenefitItemInfo> benefitItems) {
        return new SignResultInfo(signStatus, contractNo, signChannel, benefitItems);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignResultInfo)) {
            return false;
        }
        SignResultInfo signResultInfo = (SignResultInfo) other;
        return Intrinsics.areEqual(this.signStatus, signResultInfo.signStatus) && Intrinsics.areEqual(this.contractNo, signResultInfo.contractNo) && Intrinsics.areEqual(this.signChannel, signResultInfo.signChannel) && Intrinsics.areEqual(this.benefitItems, signResultInfo.benefitItems);
    }

    public int hashCode() {
        String str = this.signStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contractNo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.signChannel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<BenefitItemInfo> list = this.benefitItems;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SignResultInfo(signStatus=" + this.signStatus + ", contractNo=" + this.contractNo + ", signChannel=" + this.signChannel + ", benefitItems=" + this.benefitItems + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.signStatus);
        parcel.writeString(this.contractNo);
        parcel.writeString(this.signChannel);
        List<BenefitItemInfo> list = this.benefitItems;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (BenefitItemInfo benefitItemInfo : list) {
            if (benefitItemInfo == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                benefitItemInfo.writeToParcel(parcel, flags);
            }
        }
    }

    public SignResultInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<BenefitItemInfo> list) {
        this.signStatus = str;
        this.contractNo = str2;
        this.signChannel = str3;
        this.benefitItems = list;
    }

    @Nullable
    public final List<BenefitItemInfo> getBenefitItems() {
        return this.benefitItems;
    }

    @Nullable
    public final String getContractNo() {
        return this.contractNo;
    }

    @Nullable
    public final String getSignChannel() {
        return this.signChannel;
    }

    @Nullable
    public final String getSignStatus() {
        return this.signStatus;
    }
}
