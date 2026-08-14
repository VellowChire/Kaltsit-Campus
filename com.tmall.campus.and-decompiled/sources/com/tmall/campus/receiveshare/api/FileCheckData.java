package com.tmall.campus.receiveshare.api;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PrintBean.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/receiveshare/api/FileCheckData;", "", "existA4Pdf", "", "existPhotoFilePdf", "exists", "isRefuse", "photoFileId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getExistA4Pdf", "()Ljava/lang/String;", "getExistPhotoFilePdf", "getExists", "getPhotoFileId", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_receiveshare_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class FileCheckData {

    @Nullable
    private final String existA4Pdf;

    @Nullable
    private final String existPhotoFilePdf;

    @Nullable
    private final String exists;

    @Nullable
    private final String isRefuse;

    @Nullable
    private final Object photoFileId;

    public static /* synthetic */ FileCheckData copy$default(FileCheckData fileCheckData, String str, String str2, String str3, String str4, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = fileCheckData.existA4Pdf;
        }
        if ((i & 2) != 0) {
            str2 = fileCheckData.existPhotoFilePdf;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = fileCheckData.exists;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = fileCheckData.isRefuse;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            obj = fileCheckData.photoFileId;
        }
        return fileCheckData.copy(str, str5, str6, str7, obj);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExistA4Pdf() {
        return this.existA4Pdf;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExistPhotoFilePdf() {
        return this.existPhotoFilePdf;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExists() {
        return this.exists;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIsRefuse() {
        return this.isRefuse;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Object getPhotoFileId() {
        return this.photoFileId;
    }

    @NotNull
    public final FileCheckData copy(@Nullable String existA4Pdf, @Nullable String existPhotoFilePdf, @Nullable String exists, @Nullable String isRefuse, @Nullable Object photoFileId) {
        return new FileCheckData(existA4Pdf, existPhotoFilePdf, exists, isRefuse, photoFileId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileCheckData)) {
            return false;
        }
        FileCheckData fileCheckData = (FileCheckData) other;
        return Intrinsics.areEqual(this.existA4Pdf, fileCheckData.existA4Pdf) && Intrinsics.areEqual(this.existPhotoFilePdf, fileCheckData.existPhotoFilePdf) && Intrinsics.areEqual(this.exists, fileCheckData.exists) && Intrinsics.areEqual(this.isRefuse, fileCheckData.isRefuse) && Intrinsics.areEqual(this.photoFileId, fileCheckData.photoFileId);
    }

    public int hashCode() {
        String str = this.existA4Pdf;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.existPhotoFilePdf;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.exists;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.isRefuse;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Object obj = this.photoFileId;
        return iHashCode4 + (obj != null ? obj.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FileCheckData(existA4Pdf=" + this.existA4Pdf + ", existPhotoFilePdf=" + this.existPhotoFilePdf + ", exists=" + this.exists + ", isRefuse=" + this.isRefuse + ", photoFileId=" + this.photoFileId + DinamicTokenizer.TokenRPR;
    }

    public FileCheckData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Object obj) {
        this.existA4Pdf = str;
        this.existPhotoFilePdf = str2;
        this.exists = str3;
        this.isRefuse = str4;
        this.photoFileId = obj;
    }

    @Nullable
    public final String getExistA4Pdf() {
        return this.existA4Pdf;
    }

    @Nullable
    public final String getExistPhotoFilePdf() {
        return this.existPhotoFilePdf;
    }

    @Nullable
    public final String getExists() {
        return this.exists;
    }

    @Nullable
    public final String isRefuse() {
        return this.isRefuse;
    }

    @Nullable
    public final Object getPhotoFileId() {
        return this.photoFileId;
    }
}
