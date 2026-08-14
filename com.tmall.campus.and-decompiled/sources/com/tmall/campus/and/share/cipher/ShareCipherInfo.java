package com.tmall.campus.and.share.cipher;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareCipherInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 52\u00020\u0001:\u00015B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004Bs\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u008d\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\b\u0010*\u001a\u00020+H\u0016J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020+HÖ\u0001J\t\u00101\u001a\u00020\u0006HÖ\u0001J\u0018\u00102\u001a\u0002032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00104\u001a\u00020+H\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013¨\u00066"}, m86443d2 = {"Lcom/tmall/campus/and/share/cipher/ShareCipherInfo;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "shareLinkTitle", "", "shareLinkDesc", "shareLinkUrl", "shareLinkImage", "shareLinkBusinessType", "businessParam", "userNick", "avatar", "actionText", "buttonText", "cipher", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActionText", "()Ljava/lang/String;", "getAvatar", "getBusinessParam", "getButtonText", "getCipher", "getShareLinkBusinessType", "getShareLinkDesc", "getShareLinkImage", "getShareLinkTitle", "getShareLinkUrl", "getUserNick", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "flags", "CREATOR", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ShareCipherInfo implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String actionText;

    @Nullable
    private final String avatar;

    @Nullable
    private final String businessParam;

    @Nullable
    private final String buttonText;

    @Nullable
    private final String cipher;

    @Nullable
    private final String shareLinkBusinessType;

    @Nullable
    private final String shareLinkDesc;

    @Nullable
    private final String shareLinkImage;

    @Nullable
    private final String shareLinkTitle;

    @Nullable
    private final String shareLinkUrl;

    @Nullable
    private final String userNick;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getShareLinkTitle() {
        return this.shareLinkTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCipher() {
        return this.cipher;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShareLinkDesc() {
        return this.shareLinkDesc;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShareLinkUrl() {
        return this.shareLinkUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShareLinkImage() {
        return this.shareLinkImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShareLinkBusinessType() {
        return this.shareLinkBusinessType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBusinessParam() {
        return this.businessParam;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUserNick() {
        return this.userNick;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getActionText() {
        return this.actionText;
    }

    @NotNull
    public final ShareCipherInfo copy(@Nullable String shareLinkTitle, @Nullable String shareLinkDesc, @Nullable String shareLinkUrl, @Nullable String shareLinkImage, @Nullable String shareLinkBusinessType, @Nullable String businessParam, @Nullable String userNick, @Nullable String avatar, @Nullable String actionText, @Nullable String buttonText, @Nullable String cipher) {
        return new ShareCipherInfo(shareLinkTitle, shareLinkDesc, shareLinkUrl, shareLinkImage, shareLinkBusinessType, businessParam, userNick, avatar, actionText, buttonText, cipher);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareCipherInfo)) {
            return false;
        }
        ShareCipherInfo shareCipherInfo = (ShareCipherInfo) other;
        return Intrinsics.areEqual(this.shareLinkTitle, shareCipherInfo.shareLinkTitle) && Intrinsics.areEqual(this.shareLinkDesc, shareCipherInfo.shareLinkDesc) && Intrinsics.areEqual(this.shareLinkUrl, shareCipherInfo.shareLinkUrl) && Intrinsics.areEqual(this.shareLinkImage, shareCipherInfo.shareLinkImage) && Intrinsics.areEqual(this.shareLinkBusinessType, shareCipherInfo.shareLinkBusinessType) && Intrinsics.areEqual(this.businessParam, shareCipherInfo.businessParam) && Intrinsics.areEqual(this.userNick, shareCipherInfo.userNick) && Intrinsics.areEqual(this.avatar, shareCipherInfo.avatar) && Intrinsics.areEqual(this.actionText, shareCipherInfo.actionText) && Intrinsics.areEqual(this.buttonText, shareCipherInfo.buttonText) && Intrinsics.areEqual(this.cipher, shareCipherInfo.cipher);
    }

    public int hashCode() {
        String str = this.shareLinkTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shareLinkDesc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shareLinkUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shareLinkImage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.shareLinkBusinessType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.businessParam;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.userNick;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.avatar;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.actionText;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.buttonText;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.cipher;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShareCipherInfo(shareLinkTitle=" + this.shareLinkTitle + ", shareLinkDesc=" + this.shareLinkDesc + ", shareLinkUrl=" + this.shareLinkUrl + ", shareLinkImage=" + this.shareLinkImage + ", shareLinkBusinessType=" + this.shareLinkBusinessType + ", businessParam=" + this.businessParam + ", userNick=" + this.userNick + ", avatar=" + this.avatar + ", actionText=" + this.actionText + ", buttonText=" + this.buttonText + ", cipher=" + this.cipher + DinamicTokenizer.TokenRPR;
    }

    public ShareCipherInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11) {
        this.shareLinkTitle = str;
        this.shareLinkDesc = str2;
        this.shareLinkUrl = str3;
        this.shareLinkImage = str4;
        this.shareLinkBusinessType = str5;
        this.businessParam = str6;
        this.userNick = str7;
        this.avatar = str8;
        this.actionText = str9;
        this.buttonText = str10;
        this.cipher = str11;
    }

    @Nullable
    public final String getShareLinkTitle() {
        return this.shareLinkTitle;
    }

    @Nullable
    public final String getShareLinkDesc() {
        return this.shareLinkDesc;
    }

    @Nullable
    public final String getShareLinkUrl() {
        return this.shareLinkUrl;
    }

    @Nullable
    public final String getShareLinkImage() {
        return this.shareLinkImage;
    }

    @Nullable
    public final String getShareLinkBusinessType() {
        return this.shareLinkBusinessType;
    }

    @Nullable
    public final String getBusinessParam() {
        return this.businessParam;
    }

    @Nullable
    public final String getUserNick() {
        return this.userNick;
    }

    @Nullable
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    public final String getActionText() {
        return this.actionText;
    }

    @Nullable
    public final String getButtonText() {
        return this.buttonText;
    }

    @Nullable
    public final String getCipher() {
        return this.cipher;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShareCipherInfo(@NotNull Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.shareLinkTitle);
        parcel.writeString(this.shareLinkDesc);
        parcel.writeString(this.shareLinkUrl);
        parcel.writeString(this.shareLinkImage);
        parcel.writeString(this.shareLinkBusinessType);
        parcel.writeString(this.businessParam);
        parcel.writeString(this.userNick);
        parcel.writeString(this.avatar);
        parcel.writeString(this.actionText);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.cipher);
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.cipher.ShareCipherInfo$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ShareCipherInfo.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/and/share/cipher/ShareCipherInfo$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/tmall/campus/and/share/cipher/ShareCipherInfo;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/tmall/campus/and/share/cipher/ShareCipherInfo;", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion implements Parcelable.Creator<ShareCipherInfo> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ShareCipherInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareCipherInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ShareCipherInfo[] newArray(int size) {
            return new ShareCipherInfo[size];
        }
    }
}
