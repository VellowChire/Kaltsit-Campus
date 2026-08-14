package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SocialAuthMarkData.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/SocialAuthMarkData;", "", "bigImage", "Lcom/tmall/campus/ui/bean/SocialAuthMarkData$ImageData;", "smallImage", "(Lcom/tmall/campus/ui/bean/SocialAuthMarkData$ImageData;Lcom/tmall/campus/ui/bean/SocialAuthMarkData$ImageData;)V", "getBigImage", "()Lcom/tmall/campus/ui/bean/SocialAuthMarkData$ImageData;", "getSmallImage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "ImageData", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SocialAuthMarkData {

    @Nullable
    private final ImageData bigImage;

    @Nullable
    private final ImageData smallImage;

    public static /* synthetic */ SocialAuthMarkData copy$default(SocialAuthMarkData socialAuthMarkData, ImageData imageData, ImageData imageData2, int i, Object obj) {
        if ((i & 1) != 0) {
            imageData = socialAuthMarkData.bigImage;
        }
        if ((i & 2) != 0) {
            imageData2 = socialAuthMarkData.smallImage;
        }
        return socialAuthMarkData.copy(imageData, imageData2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImageData getBigImage() {
        return this.bigImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageData getSmallImage() {
        return this.smallImage;
    }

    @NotNull
    public final SocialAuthMarkData copy(@Nullable ImageData bigImage, @Nullable ImageData smallImage) {
        return new SocialAuthMarkData(bigImage, smallImage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialAuthMarkData)) {
            return false;
        }
        SocialAuthMarkData socialAuthMarkData = (SocialAuthMarkData) other;
        return Intrinsics.areEqual(this.bigImage, socialAuthMarkData.bigImage) && Intrinsics.areEqual(this.smallImage, socialAuthMarkData.smallImage);
    }

    public int hashCode() {
        ImageData imageData = this.bigImage;
        int iHashCode = (imageData == null ? 0 : imageData.hashCode()) * 31;
        ImageData imageData2 = this.smallImage;
        return iHashCode + (imageData2 != null ? imageData2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SocialAuthMarkData(bigImage=" + this.bigImage + ", smallImage=" + this.smallImage + DinamicTokenizer.TokenRPR;
    }

    public SocialAuthMarkData(@Nullable ImageData imageData, @Nullable ImageData imageData2) {
        this.bigImage = imageData;
        this.smallImage = imageData2;
    }

    @Nullable
    public final ImageData getBigImage() {
        return this.bigImage;
    }

    @Nullable
    public final ImageData getSmallImage() {
        return this.smallImage;
    }

    /* JADX INFO: compiled from: SocialAuthMarkData.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/SocialAuthMarkData$ImageData;", "", XQRichTextView.IMAGE_URL, "", "width", "height", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeight", "()Ljava/lang/String;", "getImageUrl", "getWidth", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ImageData {

        @Nullable
        private final String height;

        @Nullable
        private final String imageUrl;

        @Nullable
        private final String width;

        public static /* synthetic */ ImageData copy$default(ImageData imageData, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = imageData.imageUrl;
            }
            if ((i & 2) != 0) {
                str2 = imageData.width;
            }
            if ((i & 4) != 0) {
                str3 = imageData.height;
            }
            return imageData.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHeight() {
            return this.height;
        }

        @NotNull
        public final ImageData copy(@Nullable String imageUrl, @Nullable String width, @Nullable String height) {
            return new ImageData(imageUrl, width, height);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageData)) {
                return false;
            }
            ImageData imageData = (ImageData) other;
            return Intrinsics.areEqual(this.imageUrl, imageData.imageUrl) && Intrinsics.areEqual(this.width, imageData.width) && Intrinsics.areEqual(this.height, imageData.height);
        }

        public int hashCode() {
            String str = this.imageUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.width;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.height;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ImageData(imageUrl=" + this.imageUrl + ", width=" + this.width + ", height=" + this.height + DinamicTokenizer.TokenRPR;
        }

        public ImageData(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.imageUrl = str;
            this.width = str2;
            this.height = str3;
        }

        @Nullable
        public final String getImageUrl() {
            return this.imageUrl;
        }

        @Nullable
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        public final String getHeight() {
            return this.height;
        }
    }
}
