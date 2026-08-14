package com.tmall.campus.p1499ui.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CardInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\b\u0010)\u001a\u0004\u0018\u00010\u0003J\t\u0010*\u001a\u00020$HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\u0019\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020$HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/CardInfo;", "Landroid/os/Parcelable;", "cardId", "", "cardRecordId", "backImageUrl", "frontImageUrl", "isScratched", "buttonColor", "wishColor", "cardType", "cardEvent", "brandJumpUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackImageUrl", "()Ljava/lang/String;", "getBrandJumpUrl", "getButtonColor", "getCardEvent", "getCardId", "getCardRecordId", "getCardType", "getFrontImageUrl", "getWishColor", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "getIsScratched", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CardInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CardInfo> CREATOR = new Creator();

    @Nullable
    private final String backImageUrl;

    @Nullable
    private final String brandJumpUrl;

    @Nullable
    private final String buttonColor;

    @Nullable
    private final String cardEvent;

    @Nullable
    private final String cardId;

    @Nullable
    private final String cardRecordId;

    @Nullable
    private final String cardType;

    @Nullable
    private final String frontImageUrl;

    @Nullable
    private final String isScratched;

    @Nullable
    private final String wishColor;

    /* JADX INFO: compiled from: CardInfo.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<CardInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final CardInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CardInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final CardInfo[] newArray(int i) {
            return new CardInfo[i];
        }
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBrandJumpUrl() {
        return this.brandJumpUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardRecordId() {
        return this.cardRecordId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackImageUrl() {
        return this.backImageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFrontImageUrl() {
        return this.frontImageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIsScratched() {
        return this.isScratched;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getButtonColor() {
        return this.buttonColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getWishColor() {
        return this.wishColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCardEvent() {
        return this.cardEvent;
    }

    @NotNull
    public final CardInfo copy(@Nullable String cardId, @Nullable String cardRecordId, @Nullable String backImageUrl, @Nullable String frontImageUrl, @Nullable String isScratched, @Nullable String buttonColor, @Nullable String wishColor, @Nullable String cardType, @Nullable String cardEvent, @Nullable String brandJumpUrl) {
        return new CardInfo(cardId, cardRecordId, backImageUrl, frontImageUrl, isScratched, buttonColor, wishColor, cardType, cardEvent, brandJumpUrl);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardInfo)) {
            return false;
        }
        CardInfo cardInfo = (CardInfo) other;
        return Intrinsics.areEqual(this.cardId, cardInfo.cardId) && Intrinsics.areEqual(this.cardRecordId, cardInfo.cardRecordId) && Intrinsics.areEqual(this.backImageUrl, cardInfo.backImageUrl) && Intrinsics.areEqual(this.frontImageUrl, cardInfo.frontImageUrl) && Intrinsics.areEqual(this.isScratched, cardInfo.isScratched) && Intrinsics.areEqual(this.buttonColor, cardInfo.buttonColor) && Intrinsics.areEqual(this.wishColor, cardInfo.wishColor) && Intrinsics.areEqual(this.cardType, cardInfo.cardType) && Intrinsics.areEqual(this.cardEvent, cardInfo.cardEvent) && Intrinsics.areEqual(this.brandJumpUrl, cardInfo.brandJumpUrl);
    }

    public int hashCode() {
        String str = this.cardId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardRecordId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backImageUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.frontImageUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.isScratched;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.buttonColor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.wishColor;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.cardType;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.cardEvent;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.brandJumpUrl;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CardInfo(cardId=" + this.cardId + ", cardRecordId=" + this.cardRecordId + ", backImageUrl=" + this.backImageUrl + ", frontImageUrl=" + this.frontImageUrl + ", isScratched=" + this.isScratched + ", buttonColor=" + this.buttonColor + ", wishColor=" + this.wishColor + ", cardType=" + this.cardType + ", cardEvent=" + this.cardEvent + ", brandJumpUrl=" + this.brandJumpUrl + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.cardId);
        parcel.writeString(this.cardRecordId);
        parcel.writeString(this.backImageUrl);
        parcel.writeString(this.frontImageUrl);
        parcel.writeString(this.isScratched);
        parcel.writeString(this.buttonColor);
        parcel.writeString(this.wishColor);
        parcel.writeString(this.cardType);
        parcel.writeString(this.cardEvent);
        parcel.writeString(this.brandJumpUrl);
    }

    public CardInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        this.cardId = str;
        this.cardRecordId = str2;
        this.backImageUrl = str3;
        this.frontImageUrl = str4;
        this.isScratched = str5;
        this.buttonColor = str6;
        this.wishColor = str7;
        this.cardType = str8;
        this.cardEvent = str9;
        this.brandJumpUrl = str10;
    }

    @Nullable
    public final String getCardId() {
        return this.cardId;
    }

    @Nullable
    public final String getCardRecordId() {
        return this.cardRecordId;
    }

    @Nullable
    public final String getBackImageUrl() {
        return this.backImageUrl;
    }

    @Nullable
    public final String getFrontImageUrl() {
        return this.frontImageUrl;
    }

    @Nullable
    public final String isScratched() {
        return this.isScratched;
    }

    @Nullable
    public final String getButtonColor() {
        return this.buttonColor;
    }

    @Nullable
    public final String getWishColor() {
        return this.wishColor;
    }

    @Nullable
    public final String getCardType() {
        return this.cardType;
    }

    @Nullable
    public final String getCardEvent() {
        return this.cardEvent;
    }

    @Nullable
    public final String getBrandJumpUrl() {
        return this.brandJumpUrl;
    }

    @Nullable
    public final String getIsScratched() {
        return this.isScratched;
    }
}
