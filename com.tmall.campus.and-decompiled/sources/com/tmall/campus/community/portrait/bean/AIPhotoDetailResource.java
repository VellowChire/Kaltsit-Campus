package com.tmall.campus.community.portrait.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIPhotoDetailResource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource;", "", "myTask", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource$AIPhotoDetailInfo;", "(Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource$AIPhotoDetailInfo;)V", "getMyTask", "()Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource$AIPhotoDetailInfo;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "AIPhotoDetailInfo", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIPhotoDetailResource {

    @Nullable
    private final AIPhotoDetailInfo myTask;

    public static /* synthetic */ AIPhotoDetailResource copy$default(AIPhotoDetailResource aIPhotoDetailResource, AIPhotoDetailInfo aIPhotoDetailInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            aIPhotoDetailInfo = aIPhotoDetailResource.myTask;
        }
        return aIPhotoDetailResource.copy(aIPhotoDetailInfo);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AIPhotoDetailInfo getMyTask() {
        return this.myTask;
    }

    @NotNull
    public final AIPhotoDetailResource copy(@Nullable AIPhotoDetailInfo myTask) {
        return new AIPhotoDetailResource(myTask);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AIPhotoDetailResource) && Intrinsics.areEqual(this.myTask, ((AIPhotoDetailResource) other).myTask);
    }

    public int hashCode() {
        AIPhotoDetailInfo aIPhotoDetailInfo = this.myTask;
        if (aIPhotoDetailInfo == null) {
            return 0;
        }
        return aIPhotoDetailInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "AIPhotoDetailResource(myTask=" + this.myTask + DinamicTokenizer.TokenRPR;
    }

    public AIPhotoDetailResource(@Nullable AIPhotoDetailInfo aIPhotoDetailInfo) {
        this.myTask = aIPhotoDetailInfo;
    }

    @Nullable
    public final AIPhotoDetailInfo getMyTask() {
        return this.myTask;
    }

    /* JADX INFO: compiled from: AIPhotoDetailResource.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b3\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÉ\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015¨\u0006="}, m86443d2 = {"Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource$AIPhotoDetailInfo;", "Ljava/io/Serializable;", "id", "", "styleId", "styleTitle", "originalImage", "generateImage", "generateImageWidth", "generateImageHeight", "styleMaskImage", "regenerateCount", "scheduleStartTime", "generateProgress", "styleMaskImageHeight", "styleMaskImageWidth", "status", "generateThumbnailImage", "originalThumbnailImage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGenerateImage", "()Ljava/lang/String;", "getGenerateImageHeight", "getGenerateImageWidth", "getGenerateProgress", "getGenerateThumbnailImage", "getId", "getOriginalImage", "getOriginalThumbnailImage", "getRegenerateCount", "getScheduleStartTime", "getStatus", "getStyleId", "getStyleMaskImage", "getStyleMaskImageHeight", "getStyleMaskImageWidth", "getStyleTitle", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AIPhotoDetailInfo implements Serializable {

        @Nullable
        private final String generateImage;

        @Nullable
        private final String generateImageHeight;

        @Nullable
        private final String generateImageWidth;

        @Nullable
        private final String generateProgress;

        @Nullable
        private final String generateThumbnailImage;

        @Nullable
        private final String id;

        @Nullable
        private final String originalImage;

        @Nullable
        private final String originalThumbnailImage;

        @Nullable
        private final String regenerateCount;

        @Nullable
        private final String scheduleStartTime;

        @Nullable
        private final String status;

        @Nullable
        private final String styleId;

        @Nullable
        private final String styleMaskImage;

        @Nullable
        private final String styleMaskImageHeight;

        @Nullable
        private final String styleMaskImageWidth;

        @Nullable
        private final String styleTitle;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getScheduleStartTime() {
            return this.scheduleStartTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getGenerateProgress() {
            return this.generateProgress;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getStyleMaskImageHeight() {
            return this.styleMaskImageHeight;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getStyleMaskImageWidth() {
            return this.styleMaskImageWidth;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getGenerateThumbnailImage() {
            return this.generateThumbnailImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getOriginalThumbnailImage() {
            return this.originalThumbnailImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStyleId() {
            return this.styleId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStyleTitle() {
            return this.styleTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOriginalImage() {
            return this.originalImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getGenerateImage() {
            return this.generateImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getGenerateImageWidth() {
            return this.generateImageWidth;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getGenerateImageHeight() {
            return this.generateImageHeight;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getStyleMaskImage() {
            return this.styleMaskImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getRegenerateCount() {
            return this.regenerateCount;
        }

        @NotNull
        public final AIPhotoDetailInfo copy(@Nullable String id, @Nullable String styleId, @Nullable String styleTitle, @Nullable String originalImage, @Nullable String generateImage, @Nullable String generateImageWidth, @Nullable String generateImageHeight, @Nullable String styleMaskImage, @Nullable String regenerateCount, @Nullable String scheduleStartTime, @Nullable String generateProgress, @Nullable String styleMaskImageHeight, @Nullable String styleMaskImageWidth, @Nullable String status, @Nullable String generateThumbnailImage, @Nullable String originalThumbnailImage) {
            return new AIPhotoDetailInfo(id, styleId, styleTitle, originalImage, generateImage, generateImageWidth, generateImageHeight, styleMaskImage, regenerateCount, scheduleStartTime, generateProgress, styleMaskImageHeight, styleMaskImageWidth, status, generateThumbnailImage, originalThumbnailImage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AIPhotoDetailInfo)) {
                return false;
            }
            AIPhotoDetailInfo aIPhotoDetailInfo = (AIPhotoDetailInfo) other;
            return Intrinsics.areEqual(this.id, aIPhotoDetailInfo.id) && Intrinsics.areEqual(this.styleId, aIPhotoDetailInfo.styleId) && Intrinsics.areEqual(this.styleTitle, aIPhotoDetailInfo.styleTitle) && Intrinsics.areEqual(this.originalImage, aIPhotoDetailInfo.originalImage) && Intrinsics.areEqual(this.generateImage, aIPhotoDetailInfo.generateImage) && Intrinsics.areEqual(this.generateImageWidth, aIPhotoDetailInfo.generateImageWidth) && Intrinsics.areEqual(this.generateImageHeight, aIPhotoDetailInfo.generateImageHeight) && Intrinsics.areEqual(this.styleMaskImage, aIPhotoDetailInfo.styleMaskImage) && Intrinsics.areEqual(this.regenerateCount, aIPhotoDetailInfo.regenerateCount) && Intrinsics.areEqual(this.scheduleStartTime, aIPhotoDetailInfo.scheduleStartTime) && Intrinsics.areEqual(this.generateProgress, aIPhotoDetailInfo.generateProgress) && Intrinsics.areEqual(this.styleMaskImageHeight, aIPhotoDetailInfo.styleMaskImageHeight) && Intrinsics.areEqual(this.styleMaskImageWidth, aIPhotoDetailInfo.styleMaskImageWidth) && Intrinsics.areEqual(this.status, aIPhotoDetailInfo.status) && Intrinsics.areEqual(this.generateThumbnailImage, aIPhotoDetailInfo.generateThumbnailImage) && Intrinsics.areEqual(this.originalThumbnailImage, aIPhotoDetailInfo.originalThumbnailImage);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.styleId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.styleTitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.originalImage;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.generateImage;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.generateImageWidth;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.generateImageHeight;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.styleMaskImage;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.regenerateCount;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.scheduleStartTime;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.generateProgress;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.styleMaskImageHeight;
            int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.styleMaskImageWidth;
            int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.status;
            int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.generateThumbnailImage;
            int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
            String str16 = this.originalThumbnailImage;
            return iHashCode15 + (str16 != null ? str16.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AIPhotoDetailInfo(id=" + this.id + ", styleId=" + this.styleId + ", styleTitle=" + this.styleTitle + ", originalImage=" + this.originalImage + ", generateImage=" + this.generateImage + ", generateImageWidth=" + this.generateImageWidth + ", generateImageHeight=" + this.generateImageHeight + ", styleMaskImage=" + this.styleMaskImage + ", regenerateCount=" + this.regenerateCount + ", scheduleStartTime=" + this.scheduleStartTime + ", generateProgress=" + this.generateProgress + ", styleMaskImageHeight=" + this.styleMaskImageHeight + ", styleMaskImageWidth=" + this.styleMaskImageWidth + ", status=" + this.status + ", generateThumbnailImage=" + this.generateThumbnailImage + ", originalThumbnailImage=" + this.originalThumbnailImage + DinamicTokenizer.TokenRPR;
        }

        public AIPhotoDetailInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16) {
            this.id = str;
            this.styleId = str2;
            this.styleTitle = str3;
            this.originalImage = str4;
            this.generateImage = str5;
            this.generateImageWidth = str6;
            this.generateImageHeight = str7;
            this.styleMaskImage = str8;
            this.regenerateCount = str9;
            this.scheduleStartTime = str10;
            this.generateProgress = str11;
            this.styleMaskImageHeight = str12;
            this.styleMaskImageWidth = str13;
            this.status = str14;
            this.generateThumbnailImage = str15;
            this.originalThumbnailImage = str16;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final String getStyleId() {
            return this.styleId;
        }

        @Nullable
        public final String getStyleTitle() {
            return this.styleTitle;
        }

        @Nullable
        public final String getOriginalImage() {
            return this.originalImage;
        }

        @Nullable
        public final String getGenerateImage() {
            return this.generateImage;
        }

        @Nullable
        public final String getGenerateImageWidth() {
            return this.generateImageWidth;
        }

        @Nullable
        public final String getGenerateImageHeight() {
            return this.generateImageHeight;
        }

        @Nullable
        public final String getStyleMaskImage() {
            return this.styleMaskImage;
        }

        @Nullable
        public final String getRegenerateCount() {
            return this.regenerateCount;
        }

        @Nullable
        public final String getScheduleStartTime() {
            return this.scheduleStartTime;
        }

        @Nullable
        public final String getGenerateProgress() {
            return this.generateProgress;
        }

        @Nullable
        public final String getStyleMaskImageHeight() {
            return this.styleMaskImageHeight;
        }

        @Nullable
        public final String getStyleMaskImageWidth() {
            return this.styleMaskImageWidth;
        }

        @Nullable
        public final String getStatus() {
            return this.status;
        }

        @Nullable
        public final String getGenerateThumbnailImage() {
            return this.generateThumbnailImage;
        }

        @Nullable
        public final String getOriginalThumbnailImage() {
            return this.originalThumbnailImage;
        }
    }
}
