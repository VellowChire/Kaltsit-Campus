package com.tmall.campus.photoselector;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MediaFile.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/photoselector/MediaFile;", "", "filePath", "", "mimeType", "index", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getFilePath", "()Ljava/lang/String;", "getIndex", "()I", "setIndex", "(I)V", "getMimeType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "campus_photoselector_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MediaFile {

    @Nullable
    private final String filePath;
    private int index;

    @Nullable
    private final String mimeType;

    public static /* synthetic */ MediaFile copy$default(MediaFile mediaFile, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mediaFile.filePath;
        }
        if ((i2 & 2) != 0) {
            str2 = mediaFile.mimeType;
        }
        if ((i2 & 4) != 0) {
            i = mediaFile.index;
        }
        return mediaFile.copy(str, str2, i);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    @NotNull
    public final MediaFile copy(@Nullable String filePath, @Nullable String mimeType, int index) {
        return new MediaFile(filePath, mimeType, index);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaFile)) {
            return false;
        }
        MediaFile mediaFile = (MediaFile) other;
        return Intrinsics.areEqual(this.filePath, mediaFile.filePath) && Intrinsics.areEqual(this.mimeType, mediaFile.mimeType) && this.index == mediaFile.index;
    }

    public int hashCode() {
        String str = this.filePath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mimeType;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.index);
    }

    @NotNull
    public String toString() {
        return "MediaFile(filePath=" + this.filePath + ", mimeType=" + this.mimeType + ", index=" + this.index + DinamicTokenizer.TokenRPR;
    }

    public MediaFile(@Nullable String str, @Nullable String str2, int i) {
        this.filePath = str;
        this.mimeType = str2;
        this.index = i;
    }

    public /* synthetic */ MediaFile(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? 0 : i);
    }

    @Nullable
    public final String getFilePath() {
        return this.filePath;
    }

    @Nullable
    public final String getMimeType() {
        return this.mimeType;
    }

    public final int getIndex() {
        return this.index;
    }

    public final void setIndex(int i) {
        this.index = i;
    }
}
