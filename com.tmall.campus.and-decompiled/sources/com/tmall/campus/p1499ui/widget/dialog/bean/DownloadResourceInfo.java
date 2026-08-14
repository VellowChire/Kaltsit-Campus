package com.tmall.campus.p1499ui.widget.dialog.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DownloadResourceInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000212BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010!\u001a\u00020\bHÖ\u0001J\u0013\u0010\"\u001a\u00020\u001a2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\bHÖ\u0001J\u0006\u0010&\u001a\u00020\u001aJ\u0006\u0010'\u001a\u00020\u001aJ\u0006\u0010(\u001a\u00020\u001aJ\u0006\u0010)\u001a\u00020\u001aJ\u0006\u0010*\u001a\u00020\u001aJ\t\u0010+\u001a\u00020\u0003HÖ\u0001J\u0019\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013¨\u00063"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/bean/DownloadResourceInfo;", "Landroid/os/Parcelable;", "title", "", "fileList", "", "Lcom/tmall/campus/ui/widget/dialog/bean/DownloadResourceInfo$FileInfo;", UpdateKey.MARKET_DLD_STATUS, "", "progress", "localFilePath", "(Ljava/lang/String;Ljava/util/List;IILjava/lang/String;)V", "getDownloadStatus", "()I", "setDownloadStatus", "(I)V", "getFileList", "()Ljava/util/List;", "getLocalFilePath", "()Ljava/lang/String;", "setLocalFilePath", "(Ljava/lang/String;)V", "getProgress", "setProgress", "getTitle", "canDelete", "", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "other", "", "hashCode", "isCompleted", "isDownloading", "isFailed", "isPaused", "isWaiting", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "FileInfo", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class DownloadResourceInfo implements Parcelable {
    public static final int STATUS_COMPLETED = 4;
    public static final int STATUS_DOWNLOADING = 2;
    public static final int STATUS_FAILED = 5;
    public static final int STATUS_NOT_DOWNLOADED = 0;
    public static final int STATUS_PAUSED = 3;
    public static final int STATUS_WAITING = 1;
    private int downloadStatus;

    @Nullable
    private final List<FileInfo> fileList;

    @Nullable
    private String localFilePath;
    private int progress;

    @Nullable
    private final String title;

    @NotNull
    public static final Parcelable.Creator<DownloadResourceInfo> CREATOR = new Creator();

    /* JADX INFO: compiled from: DownloadResourceInfo.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<DownloadResourceInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final DownloadResourceInfo createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readInt() == 0 ? null : FileInfo.CREATOR.createFromParcel(parcel));
                }
            }
            return new DownloadResourceInfo(string, arrayList, parcel.readInt(), parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final DownloadResourceInfo[] newArray(int i) {
            return new DownloadResourceInfo[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DownloadResourceInfo copy$default(DownloadResourceInfo downloadResourceInfo, String str, List list, int i, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = downloadResourceInfo.title;
        }
        if ((i3 & 2) != 0) {
            list = downloadResourceInfo.fileList;
        }
        List list2 = list;
        if ((i3 & 4) != 0) {
            i = downloadResourceInfo.downloadStatus;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = downloadResourceInfo.progress;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            str2 = downloadResourceInfo.localFilePath;
        }
        return downloadResourceInfo.copy(str, list2, i4, i5, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<FileInfo> component2() {
        return this.fileList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDownloadStatus() {
        return this.downloadStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLocalFilePath() {
        return this.localFilePath;
    }

    @NotNull
    public final DownloadResourceInfo copy(@Nullable String title, @Nullable List<FileInfo> fileList, int downloadStatus, int progress, @Nullable String localFilePath) {
        return new DownloadResourceInfo(title, fileList, downloadStatus, progress, localFilePath);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadResourceInfo)) {
            return false;
        }
        DownloadResourceInfo downloadResourceInfo = (DownloadResourceInfo) other;
        return Intrinsics.areEqual(this.title, downloadResourceInfo.title) && Intrinsics.areEqual(this.fileList, downloadResourceInfo.fileList) && this.downloadStatus == downloadResourceInfo.downloadStatus && this.progress == downloadResourceInfo.progress && Intrinsics.areEqual(this.localFilePath, downloadResourceInfo.localFilePath);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<FileInfo> list = this.fileList;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.downloadStatus)) * 31) + Integer.hashCode(this.progress)) * 31;
        String str2 = this.localFilePath;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DownloadResourceInfo(title=" + this.title + ", fileList=" + this.fileList + ", downloadStatus=" + this.downloadStatus + ", progress=" + this.progress + ", localFilePath=" + this.localFilePath + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.title);
        List<FileInfo> list = this.fileList;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (FileInfo fileInfo : list) {
                if (fileInfo == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    fileInfo.writeToParcel(parcel, flags);
                }
            }
        }
        parcel.writeInt(this.downloadStatus);
        parcel.writeInt(this.progress);
        parcel.writeString(this.localFilePath);
    }

    public DownloadResourceInfo(@Nullable String str, @Nullable List<FileInfo> list, int i, int i2, @Nullable String str2) {
        this.title = str;
        this.fileList = list;
        this.downloadStatus = i;
        this.progress = i2;
        this.localFilePath = str2;
    }

    public /* synthetic */ DownloadResourceInfo(String str, List list, int i, int i2, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? null : str2);
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<FileInfo> getFileList() {
        return this.fileList;
    }

    public final int getDownloadStatus() {
        return this.downloadStatus;
    }

    public final void setDownloadStatus(int i) {
        this.downloadStatus = i;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    @Nullable
    public final String getLocalFilePath() {
        return this.localFilePath;
    }

    public final void setLocalFilePath(@Nullable String str) {
        this.localFilePath = str;
    }

    /* JADX INFO: compiled from: DownloadResourceInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/bean/DownloadResourceInfo$FileInfo;", "Landroid/os/Parcelable;", "fileId", "", "fileName", "fileSize", TLogEventConst.PARAM_UPLOAD_FILE_TYPE, "downloadUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDownloadUrl", "()Ljava/lang/String;", "getFileId", "getFileName", "getFileSize", "getFileType", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class FileInfo implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<FileInfo> CREATOR = new Creator();

        @Nullable
        private final String downloadUrl;

        @Nullable
        private final String fileId;

        @Nullable
        private final String fileName;

        @Nullable
        private final String fileSize;

        @Nullable
        private final String fileType;

        /* JADX INFO: compiled from: DownloadResourceInfo.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<FileInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final FileInfo createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new FileInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final FileInfo[] newArray(int i) {
                return new FileInfo[i];
            }
        }

        public static /* synthetic */ FileInfo copy$default(FileInfo fileInfo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fileInfo.fileId;
            }
            if ((i & 2) != 0) {
                str2 = fileInfo.fileName;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = fileInfo.fileSize;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = fileInfo.fileType;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = fileInfo.downloadUrl;
            }
            return fileInfo.copy(str, str6, str7, str8, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFileId() {
            return this.fileId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFileSize() {
            return this.fileSize;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getFileType() {
            return this.fileType;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDownloadUrl() {
            return this.downloadUrl;
        }

        @NotNull
        public final FileInfo copy(@Nullable String fileId, @Nullable String fileName, @Nullable String fileSize, @Nullable String fileType, @Nullable String downloadUrl) {
            return new FileInfo(fileId, fileName, fileSize, fileType, downloadUrl);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileInfo)) {
                return false;
            }
            FileInfo fileInfo = (FileInfo) other;
            return Intrinsics.areEqual(this.fileId, fileInfo.fileId) && Intrinsics.areEqual(this.fileName, fileInfo.fileName) && Intrinsics.areEqual(this.fileSize, fileInfo.fileSize) && Intrinsics.areEqual(this.fileType, fileInfo.fileType) && Intrinsics.areEqual(this.downloadUrl, fileInfo.downloadUrl);
        }

        public int hashCode() {
            String str = this.fileId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.fileName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.fileSize;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.fileType;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.downloadUrl;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FileInfo(fileId=" + this.fileId + ", fileName=" + this.fileName + ", fileSize=" + this.fileSize + ", fileType=" + this.fileType + ", downloadUrl=" + this.downloadUrl + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.fileId);
            parcel.writeString(this.fileName);
            parcel.writeString(this.fileSize);
            parcel.writeString(this.fileType);
            parcel.writeString(this.downloadUrl);
        }

        public FileInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.fileId = str;
            this.fileName = str2;
            this.fileSize = str3;
            this.fileType = str4;
            this.downloadUrl = str5;
        }

        @Nullable
        public final String getFileId() {
            return this.fileId;
        }

        @Nullable
        public final String getFileName() {
            return this.fileName;
        }

        @Nullable
        public final String getFileSize() {
            return this.fileSize;
        }

        @Nullable
        public final String getFileType() {
            return this.fileType;
        }

        @Nullable
        public final String getDownloadUrl() {
            return this.downloadUrl;
        }
    }

    public final boolean isWaiting() {
        return this.downloadStatus == 1;
    }

    public final boolean isDownloading() {
        return this.downloadStatus == 2;
    }

    public final boolean isPaused() {
        return this.downloadStatus == 3;
    }

    public final boolean isCompleted() {
        return this.downloadStatus == 4;
    }

    public final boolean isFailed() {
        return this.downloadStatus == 5;
    }

    public final boolean canDelete() {
        String str;
        return (this.downloadStatus != 4 || (str = this.localFilePath) == null || str.length() == 0) ? false : true;
    }
}
