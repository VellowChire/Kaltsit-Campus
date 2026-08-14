package com.tmall.campus.members.unionpay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SignResultInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/members/unionpay/BenefitItemInfo;", "Landroid/os/Parcelable;", "benefitDesc", "", "benefitType", "(Ljava/lang/String;Ljava/lang/String;)V", "getBenefitDesc", "()Ljava/lang/String;", "getBenefitType", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class BenefitItemInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BenefitItemInfo> CREATOR = new Creator();

    @Nullable
    private final String benefitDesc;

    @Nullable
    private final String benefitType;

    /* JADX INFO: compiled from: SignResultInfo.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<BenefitItemInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BenefitItemInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BenefitItemInfo(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BenefitItemInfo[] newArray(int i) {
            return new BenefitItemInfo[i];
        }
    }

    public static /* synthetic */ BenefitItemInfo copy$default(BenefitItemInfo benefitItemInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = benefitItemInfo.benefitDesc;
        }
        if ((i & 2) != 0) {
            str2 = benefitItemInfo.benefitType;
        }
        return benefitItemInfo.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBenefitDesc() {
        return this.benefitDesc;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBenefitType() {
        return this.benefitType;
    }

    @NotNull
    public final BenefitItemInfo copy(@Nullable String benefitDesc, @Nullable String benefitType) {
        return new BenefitItemInfo(benefitDesc, benefitType);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BenefitItemInfo)) {
            return false;
        }
        BenefitItemInfo benefitItemInfo = (BenefitItemInfo) other;
        return Intrinsics.areEqual(this.benefitDesc, benefitItemInfo.benefitDesc) && Intrinsics.areEqual(this.benefitType, benefitItemInfo.benefitType);
    }

    public int hashCode() {
        String str = this.benefitDesc;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.benefitType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BenefitItemInfo(benefitDesc=" + this.benefitDesc + ", benefitType=" + this.benefitType + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.benefitDesc);
        parcel.writeString(this.benefitType);
    }

    public BenefitItemInfo(@Nullable String str, @Nullable String str2) {
        this.benefitDesc = str;
        this.benefitType = str2;
    }

    @Nullable
    public final String getBenefitDesc() {
        return this.benefitDesc;
    }

    @Nullable
    public final String getBenefitType() {
        return this.benefitType;
    }
}
