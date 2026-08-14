package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.bykv.p828vk.component.ttvideo.player.MediaFormat;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomPostLocalRequest.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001e\u001f !\"B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest;", "Lcom/tmall/campus/community/post/bean/PostRequest;", "customPostRequest", "Lcom/tmall/campus/community/post/bean/CustomPostRequest;", "paidContent", "Lcom/tmall/campus/community/post/bean/PostPaidContent;", "paidFileZipPath", "", "(Lcom/tmall/campus/community/post/bean/CustomPostRequest;Lcom/tmall/campus/community/post/bean/PostPaidContent;Ljava/lang/String;)V", "getCustomPostRequest", "()Lcom/tmall/campus/community/post/bean/CustomPostRequest;", "getPaidContent", "()Lcom/tmall/campus/community/post/bean/PostPaidContent;", "setPaidContent", "(Lcom/tmall/campus/community/post/bean/PostPaidContent;)V", "getPaidFileZipPath", "()Ljava/lang/String;", "setPaidFileZipPath", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "AudioInfo", "AudioMediaItem", "MediaItem", "MediaItemWithIndex", "VidInfo", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CustomPostLocalRequest extends PostRequest {

    @NotNull
    private final CustomPostRequest customPostRequest;

    @Nullable
    private PostPaidContent paidContent;

    @Nullable
    private String paidFileZipPath;

    public static /* synthetic */ CustomPostLocalRequest copy$default(CustomPostLocalRequest customPostLocalRequest, CustomPostRequest customPostRequest, PostPaidContent postPaidContent, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            customPostRequest = customPostLocalRequest.customPostRequest;
        }
        if ((i & 2) != 0) {
            postPaidContent = customPostLocalRequest.paidContent;
        }
        if ((i & 4) != 0) {
            str = customPostLocalRequest.paidFileZipPath;
        }
        return customPostLocalRequest.copy(customPostRequest, postPaidContent, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CustomPostRequest getCustomPostRequest() {
        return this.customPostRequest;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PostPaidContent getPaidContent() {
        return this.paidContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPaidFileZipPath() {
        return this.paidFileZipPath;
    }

    @NotNull
    public final CustomPostLocalRequest copy(@NotNull CustomPostRequest customPostRequest, @Nullable PostPaidContent paidContent, @Nullable String paidFileZipPath) {
        Intrinsics.checkNotNullParameter(customPostRequest, "customPostRequest");
        return new CustomPostLocalRequest(customPostRequest, paidContent, paidFileZipPath);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomPostLocalRequest)) {
            return false;
        }
        CustomPostLocalRequest customPostLocalRequest = (CustomPostLocalRequest) other;
        return Intrinsics.areEqual(this.customPostRequest, customPostLocalRequest.customPostRequest) && Intrinsics.areEqual(this.paidContent, customPostLocalRequest.paidContent) && Intrinsics.areEqual(this.paidFileZipPath, customPostLocalRequest.paidFileZipPath);
    }

    public int hashCode() {
        int iHashCode = this.customPostRequest.hashCode() * 31;
        PostPaidContent postPaidContent = this.paidContent;
        int iHashCode2 = (iHashCode + (postPaidContent == null ? 0 : postPaidContent.hashCode())) * 31;
        String str = this.paidFileZipPath;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CustomPostLocalRequest(customPostRequest=" + this.customPostRequest + ", paidContent=" + this.paidContent + ", paidFileZipPath=" + this.paidFileZipPath + DinamicTokenizer.TokenRPR;
    }

    @NotNull
    public final CustomPostRequest getCustomPostRequest() {
        return this.customPostRequest;
    }

    @Nullable
    public final PostPaidContent getPaidContent() {
        return this.paidContent;
    }

    public final void setPaidContent(@Nullable PostPaidContent postPaidContent) {
        this.paidContent = postPaidContent;
    }

    @Nullable
    public final String getPaidFileZipPath() {
        return this.paidFileZipPath;
    }

    public final void setPaidFileZipPath(@Nullable String str) {
        this.paidFileZipPath = str;
    }

    public CustomPostLocalRequest(@NotNull CustomPostRequest customPostRequest, @Nullable PostPaidContent postPaidContent, @Nullable String str) {
        Intrinsics.checkNotNullParameter(customPostRequest, "customPostRequest");
        this.customPostRequest = customPostRequest;
        this.paidContent = postPaidContent;
        this.paidFileZipPath = str;
    }

    /* JADX INFO: compiled from: CustomPostLocalRequest.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003JV\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0006HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000f¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$MediaItem;", "", "type", "", "imgKey", "width", "", "height", "vidKey", "vidInfo", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$VidInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$VidInfo;)V", "getHeight", "()Ljava/lang/Integer;", "setHeight", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getImgKey", "()Ljava/lang/String;", "setImgKey", "(Ljava/lang/String;)V", "getType", "setType", "getVidInfo", "()Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$VidInfo;", "setVidInfo", "(Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$VidInfo;)V", "getVidKey", "setVidKey", "getWidth", "setWidth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$VidInfo;)Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$MediaItem;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MediaItem {

        @Nullable
        private Integer height;

        @Nullable
        private String imgKey;

        @Nullable
        private String type;

        @Nullable
        private VidInfo vidInfo;

        @Nullable
        private String vidKey;

        @Nullable
        private Integer width;

        public static /* synthetic */ MediaItem copy$default(MediaItem mediaItem, String str, String str2, Integer num, Integer num2, String str3, VidInfo vidInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mediaItem.type;
            }
            if ((i & 2) != 0) {
                str2 = mediaItem.imgKey;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                num = mediaItem.width;
            }
            Integer num3 = num;
            if ((i & 8) != 0) {
                num2 = mediaItem.height;
            }
            Integer num4 = num2;
            if ((i & 16) != 0) {
                str3 = mediaItem.vidKey;
            }
            String str5 = str3;
            if ((i & 32) != 0) {
                vidInfo = mediaItem.vidInfo;
            }
            return mediaItem.copy(str, str4, num3, num4, str5, vidInfo);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImgKey() {
            return this.imgKey;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getWidth() {
            return this.width;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getHeight() {
            return this.height;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getVidKey() {
            return this.vidKey;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final VidInfo getVidInfo() {
            return this.vidInfo;
        }

        @NotNull
        public final MediaItem copy(@Nullable String type, @Nullable String imgKey, @Nullable Integer width, @Nullable Integer height, @Nullable String vidKey, @Nullable VidInfo vidInfo) {
            return new MediaItem(type, imgKey, width, height, vidKey, vidInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaItem)) {
                return false;
            }
            MediaItem mediaItem = (MediaItem) other;
            return Intrinsics.areEqual(this.type, mediaItem.type) && Intrinsics.areEqual(this.imgKey, mediaItem.imgKey) && Intrinsics.areEqual(this.width, mediaItem.width) && Intrinsics.areEqual(this.height, mediaItem.height) && Intrinsics.areEqual(this.vidKey, mediaItem.vidKey) && Intrinsics.areEqual(this.vidInfo, mediaItem.vidInfo);
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.imgKey;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.width;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.height;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str3 = this.vidKey;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            VidInfo vidInfo = this.vidInfo;
            return iHashCode5 + (vidInfo != null ? vidInfo.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MediaItem(type=" + this.type + ", imgKey=" + this.imgKey + ", width=" + this.width + ", height=" + this.height + ", vidKey=" + this.vidKey + ", vidInfo=" + this.vidInfo + DinamicTokenizer.TokenRPR;
        }

        public MediaItem(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable String str3, @Nullable VidInfo vidInfo) {
            this.type = str;
            this.imgKey = str2;
            this.width = num;
            this.height = num2;
            this.vidKey = str3;
            this.vidInfo = vidInfo;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        public final void setType(@Nullable String str) {
            this.type = str;
        }

        @Nullable
        public final String getImgKey() {
            return this.imgKey;
        }

        public final void setImgKey(@Nullable String str) {
            this.imgKey = str;
        }

        @Nullable
        public final Integer getWidth() {
            return this.width;
        }

        public final void setWidth(@Nullable Integer num) {
            this.width = num;
        }

        @Nullable
        public final Integer getHeight() {
            return this.height;
        }

        public final void setHeight(@Nullable Integer num) {
            this.height = num;
        }

        @Nullable
        public final String getVidKey() {
            return this.vidKey;
        }

        public final void setVidKey(@Nullable String str) {
            this.vidKey = str;
        }

        @Nullable
        public final VidInfo getVidInfo() {
            return this.vidInfo;
        }

        public final void setVidInfo(@Nullable VidInfo vidInfo) {
            this.vidInfo = vidInfo;
        }
    }

    /* JADX INFO: compiled from: CustomPostLocalRequest.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0002\u0010\u000fJ\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00105\u001a\u00020\u0006HÆ\u0003Jx\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\u0006HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010\u0017R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010\u001b¨\u0006="}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$MediaItemWithIndex;", "", "type", "", "imgKey", "width", "", "height", "vidKey", "vidInfo", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$VidInfo;", "audioKey", "audioInfo", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioInfo;", "index", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$VidInfo;Ljava/lang/String;Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioInfo;I)V", "getAudioInfo", "()Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioInfo;", "setAudioInfo", "(Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioInfo;)V", "getAudioKey", "()Ljava/lang/String;", "setAudioKey", "(Ljava/lang/String;)V", "getHeight", "()Ljava/lang/Integer;", "setHeight", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getImgKey", "setImgKey", "getIndex", "()I", "setIndex", "(I)V", "getType", "setType", "getVidInfo", "()Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$VidInfo;", "setVidInfo", "(Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$VidInfo;)V", "getVidKey", "setVidKey", "getWidth", "setWidth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$VidInfo;Ljava/lang/String;Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioInfo;I)Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$MediaItemWithIndex;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MediaItemWithIndex {

        @Nullable
        private AudioInfo audioInfo;

        @Nullable
        private String audioKey;

        @Nullable
        private Integer height;

        @Nullable
        private String imgKey;
        private int index;

        @Nullable
        private String type;

        @Nullable
        private VidInfo vidInfo;

        @Nullable
        private String vidKey;

        @Nullable
        private Integer width;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImgKey() {
            return this.imgKey;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getWidth() {
            return this.width;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getHeight() {
            return this.height;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getVidKey() {
            return this.vidKey;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final VidInfo getVidInfo() {
            return this.vidInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getAudioKey() {
            return this.audioKey;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final AudioInfo getAudioInfo() {
            return this.audioInfo;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        @NotNull
        public final MediaItemWithIndex copy(@Nullable String type, @Nullable String imgKey, @Nullable Integer width, @Nullable Integer height, @Nullable String vidKey, @Nullable VidInfo vidInfo, @Nullable String audioKey, @Nullable AudioInfo audioInfo, int index) {
            return new MediaItemWithIndex(type, imgKey, width, height, vidKey, vidInfo, audioKey, audioInfo, index);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaItemWithIndex)) {
                return false;
            }
            MediaItemWithIndex mediaItemWithIndex = (MediaItemWithIndex) other;
            return Intrinsics.areEqual(this.type, mediaItemWithIndex.type) && Intrinsics.areEqual(this.imgKey, mediaItemWithIndex.imgKey) && Intrinsics.areEqual(this.width, mediaItemWithIndex.width) && Intrinsics.areEqual(this.height, mediaItemWithIndex.height) && Intrinsics.areEqual(this.vidKey, mediaItemWithIndex.vidKey) && Intrinsics.areEqual(this.vidInfo, mediaItemWithIndex.vidInfo) && Intrinsics.areEqual(this.audioKey, mediaItemWithIndex.audioKey) && Intrinsics.areEqual(this.audioInfo, mediaItemWithIndex.audioInfo) && this.index == mediaItemWithIndex.index;
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.imgKey;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.width;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.height;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str3 = this.vidKey;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            VidInfo vidInfo = this.vidInfo;
            int iHashCode6 = (iHashCode5 + (vidInfo == null ? 0 : vidInfo.hashCode())) * 31;
            String str4 = this.audioKey;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            AudioInfo audioInfo = this.audioInfo;
            return ((iHashCode7 + (audioInfo != null ? audioInfo.hashCode() : 0)) * 31) + Integer.hashCode(this.index);
        }

        @NotNull
        public String toString() {
            return "MediaItemWithIndex(type=" + this.type + ", imgKey=" + this.imgKey + ", width=" + this.width + ", height=" + this.height + ", vidKey=" + this.vidKey + ", vidInfo=" + this.vidInfo + ", audioKey=" + this.audioKey + ", audioInfo=" + this.audioInfo + ", index=" + this.index + DinamicTokenizer.TokenRPR;
        }

        public MediaItemWithIndex(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable String str3, @Nullable VidInfo vidInfo, @Nullable String str4, @Nullable AudioInfo audioInfo, int i) {
            this.type = str;
            this.imgKey = str2;
            this.width = num;
            this.height = num2;
            this.vidKey = str3;
            this.vidInfo = vidInfo;
            this.audioKey = str4;
            this.audioInfo = audioInfo;
            this.index = i;
        }

        public /* synthetic */ MediaItemWithIndex(String str, String str2, Integer num, Integer num2, String str3, VidInfo vidInfo, String str4, AudioInfo audioInfo, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, num, num2, str3, vidInfo, str4, audioInfo, (i2 & 256) != 0 ? 0 : i);
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        public final void setType(@Nullable String str) {
            this.type = str;
        }

        @Nullable
        public final String getImgKey() {
            return this.imgKey;
        }

        public final void setImgKey(@Nullable String str) {
            this.imgKey = str;
        }

        @Nullable
        public final Integer getWidth() {
            return this.width;
        }

        public final void setWidth(@Nullable Integer num) {
            this.width = num;
        }

        @Nullable
        public final Integer getHeight() {
            return this.height;
        }

        public final void setHeight(@Nullable Integer num) {
            this.height = num;
        }

        @Nullable
        public final String getVidKey() {
            return this.vidKey;
        }

        public final void setVidKey(@Nullable String str) {
            this.vidKey = str;
        }

        @Nullable
        public final VidInfo getVidInfo() {
            return this.vidInfo;
        }

        public final void setVidInfo(@Nullable VidInfo vidInfo) {
            this.vidInfo = vidInfo;
        }

        @Nullable
        public final String getAudioKey() {
            return this.audioKey;
        }

        public final void setAudioKey(@Nullable String str) {
            this.audioKey = str;
        }

        @Nullable
        public final AudioInfo getAudioInfo() {
            return this.audioInfo;
        }

        public final void setAudioInfo(@Nullable AudioInfo audioInfo) {
            this.audioInfo = audioInfo;
        }

        public final int getIndex() {
            return this.index;
        }

        public final void setIndex(int i) {
            this.index = i;
        }
    }

    /* JADX INFO: compiled from: CustomPostLocalRequest.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$VidInfo;", "", MediaFormat.KEY_BIT_RATE, "", "duration", "format", "width", "", "height", "framerate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getBitrate", "()Ljava/lang/String;", "getDuration", "getFormat", "getFramerate", "getHeight", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWidth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$VidInfo;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class VidInfo {

        @Nullable
        private final String bitrate;

        @Nullable
        private final String duration;

        @Nullable
        private final String format;

        @Nullable
        private final String framerate;

        @Nullable
        private final Long height;

        @Nullable
        private final Long width;

        public static /* synthetic */ VidInfo copy$default(VidInfo vidInfo, String str, String str2, String str3, Long l, Long l2, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = vidInfo.bitrate;
            }
            if ((i & 2) != 0) {
                str2 = vidInfo.duration;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = vidInfo.format;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                l = vidInfo.width;
            }
            Long l3 = l;
            if ((i & 16) != 0) {
                l2 = vidInfo.height;
            }
            Long l4 = l2;
            if ((i & 32) != 0) {
                str4 = vidInfo.framerate;
            }
            return vidInfo.copy(str, str5, str6, l3, l4, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBitrate() {
            return this.bitrate;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDuration() {
            return this.duration;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getWidth() {
            return this.width;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Long getHeight() {
            return this.height;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getFramerate() {
            return this.framerate;
        }

        @NotNull
        public final VidInfo copy(@Nullable String bitrate, @Nullable String duration, @Nullable String format, @Nullable Long width, @Nullable Long height, @Nullable String framerate) {
            return new VidInfo(bitrate, duration, format, width, height, framerate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VidInfo)) {
                return false;
            }
            VidInfo vidInfo = (VidInfo) other;
            return Intrinsics.areEqual(this.bitrate, vidInfo.bitrate) && Intrinsics.areEqual(this.duration, vidInfo.duration) && Intrinsics.areEqual(this.format, vidInfo.format) && Intrinsics.areEqual(this.width, vidInfo.width) && Intrinsics.areEqual(this.height, vidInfo.height) && Intrinsics.areEqual(this.framerate, vidInfo.framerate);
        }

        public int hashCode() {
            String str = this.bitrate;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.duration;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.format;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Long l = this.width;
            int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.height;
            int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
            String str4 = this.framerate;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "VidInfo(bitrate=" + this.bitrate + ", duration=" + this.duration + ", format=" + this.format + ", width=" + this.width + ", height=" + this.height + ", framerate=" + this.framerate + DinamicTokenizer.TokenRPR;
        }

        public VidInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Long l, @Nullable Long l2, @Nullable String str4) {
            this.bitrate = str;
            this.duration = str2;
            this.format = str3;
            this.width = l;
            this.height = l2;
            this.framerate = str4;
        }

        @Nullable
        public final String getBitrate() {
            return this.bitrate;
        }

        @Nullable
        public final String getDuration() {
            return this.duration;
        }

        @Nullable
        public final String getFormat() {
            return this.format;
        }

        @Nullable
        public final Long getWidth() {
            return this.width;
        }

        @Nullable
        public final Long getHeight() {
            return this.height;
        }

        @Nullable
        public final String getFramerate() {
            return this.framerate;
        }
    }

    /* JADX INFO: compiled from: CustomPostLocalRequest.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioMediaItem;", "", "audioKey", "", "type", "audioInfo", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioInfo;", "(Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioInfo;)V", "getAudioInfo", "()Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioInfo;", "getAudioKey", "()Ljava/lang/String;", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AudioMediaItem {

        @Nullable
        private final AudioInfo audioInfo;

        @Nullable
        private final String audioKey;

        @Nullable
        private final String type;

        public static /* synthetic */ AudioMediaItem copy$default(AudioMediaItem audioMediaItem, String str, String str2, AudioInfo audioInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                str = audioMediaItem.audioKey;
            }
            if ((i & 2) != 0) {
                str2 = audioMediaItem.type;
            }
            if ((i & 4) != 0) {
                audioInfo = audioMediaItem.audioInfo;
            }
            return audioMediaItem.copy(str, str2, audioInfo);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAudioKey() {
            return this.audioKey;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final AudioInfo getAudioInfo() {
            return this.audioInfo;
        }

        @NotNull
        public final AudioMediaItem copy(@Nullable String audioKey, @Nullable String type, @Nullable AudioInfo audioInfo) {
            return new AudioMediaItem(audioKey, type, audioInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AudioMediaItem)) {
                return false;
            }
            AudioMediaItem audioMediaItem = (AudioMediaItem) other;
            return Intrinsics.areEqual(this.audioKey, audioMediaItem.audioKey) && Intrinsics.areEqual(this.type, audioMediaItem.type) && Intrinsics.areEqual(this.audioInfo, audioMediaItem.audioInfo);
        }

        public int hashCode() {
            String str = this.audioKey;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.type;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            AudioInfo audioInfo = this.audioInfo;
            return iHashCode2 + (audioInfo != null ? audioInfo.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AudioMediaItem(audioKey=" + this.audioKey + ", type=" + this.type + ", audioInfo=" + this.audioInfo + DinamicTokenizer.TokenRPR;
        }

        public AudioMediaItem(@Nullable String str, @Nullable String str2, @Nullable AudioInfo audioInfo) {
            this.audioKey = str;
            this.type = str2;
            this.audioInfo = audioInfo;
        }

        @Nullable
        public final String getAudioKey() {
            return this.audioKey;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final AudioInfo getAudioInfo() {
            return this.audioInfo;
        }
    }

    /* JADX INFO: compiled from: CustomPostLocalRequest.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioInfo;", "", "format", "", "duration", MediaFormat.KEY_BIT_RATE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBitrate", "()Ljava/lang/String;", "getDuration", "getFormat", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AudioInfo {

        @Nullable
        private final String bitrate;

        @Nullable
        private final String duration;

        @Nullable
        private final String format;

        public static /* synthetic */ AudioInfo copy$default(AudioInfo audioInfo, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = audioInfo.format;
            }
            if ((i & 2) != 0) {
                str2 = audioInfo.duration;
            }
            if ((i & 4) != 0) {
                str3 = audioInfo.bitrate;
            }
            return audioInfo.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDuration() {
            return this.duration;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBitrate() {
            return this.bitrate;
        }

        @NotNull
        public final AudioInfo copy(@Nullable String format, @Nullable String duration, @Nullable String bitrate) {
            return new AudioInfo(format, duration, bitrate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AudioInfo)) {
                return false;
            }
            AudioInfo audioInfo = (AudioInfo) other;
            return Intrinsics.areEqual(this.format, audioInfo.format) && Intrinsics.areEqual(this.duration, audioInfo.duration) && Intrinsics.areEqual(this.bitrate, audioInfo.bitrate);
        }

        public int hashCode() {
            String str = this.format;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.duration;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.bitrate;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AudioInfo(format=" + this.format + ", duration=" + this.duration + ", bitrate=" + this.bitrate + DinamicTokenizer.TokenRPR;
        }

        public AudioInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.format = str;
            this.duration = str2;
            this.bitrate = str3;
        }

        @Nullable
        public final String getFormat() {
            return this.format;
        }

        @Nullable
        public final String getDuration() {
            return this.duration;
        }

        @Nullable
        public final String getBitrate() {
            return this.bitrate;
        }
    }
}
