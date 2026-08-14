package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PaidContent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001!B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0003JM\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PaidContent;", "Ljava/io/Serializable;", "isPaid", "", "paidCount", "itemName", "pointAmount", "content", "", "Lcom/tmall/campus/ui/bean/PaidContent$FileDownloadInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getContent", "()Ljava/util/List;", "()Ljava/lang/String;", "setPaid", "(Ljava/lang/String;)V", "getItemName", "getPaidCount", "getPointAmount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "getIsPaid", "hashCode", "", AtomString.ATOM_toString, "FileDownloadInfo", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PaidContent implements Serializable {

    @Nullable
    private final List<FileDownloadInfo> content;

    @Nullable
    private String isPaid;

    @Nullable
    private final String itemName;

    @Nullable
    private final String paidCount;

    @Nullable
    private final String pointAmount;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaidContent copy$default(PaidContent paidContent, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paidContent.isPaid;
        }
        if ((i & 2) != 0) {
            str2 = paidContent.paidCount;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = paidContent.itemName;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = paidContent.pointAmount;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            list = paidContent.content;
        }
        return paidContent.copy(str, str5, str6, str7, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIsPaid() {
        return this.isPaid;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPaidCount() {
        return this.paidCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPointAmount() {
        return this.pointAmount;
    }

    @Nullable
    public final List<FileDownloadInfo> component5() {
        return this.content;
    }

    @NotNull
    public final PaidContent copy(@Nullable String isPaid, @Nullable String paidCount, @Nullable String itemName, @Nullable String pointAmount, @Nullable List<FileDownloadInfo> content) {
        return new PaidContent(isPaid, paidCount, itemName, pointAmount, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaidContent)) {
            return false;
        }
        PaidContent paidContent = (PaidContent) other;
        return Intrinsics.areEqual(this.isPaid, paidContent.isPaid) && Intrinsics.areEqual(this.paidCount, paidContent.paidCount) && Intrinsics.areEqual(this.itemName, paidContent.itemName) && Intrinsics.areEqual(this.pointAmount, paidContent.pointAmount) && Intrinsics.areEqual(this.content, paidContent.content);
    }

    public int hashCode() {
        String str = this.isPaid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.paidCount;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pointAmount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<FileDownloadInfo> list = this.content;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaidContent(isPaid=" + this.isPaid + ", paidCount=" + this.paidCount + ", itemName=" + this.itemName + ", pointAmount=" + this.pointAmount + ", content=" + this.content + DinamicTokenizer.TokenRPR;
    }

    public PaidContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<FileDownloadInfo> list) {
        this.isPaid = str;
        this.paidCount = str2;
        this.itemName = str3;
        this.pointAmount = str4;
        this.content = list;
    }

    @Nullable
    public final String isPaid() {
        return this.isPaid;
    }

    public final void setPaid(@Nullable String str) {
        this.isPaid = str;
    }

    @Nullable
    public final String getPaidCount() {
        return this.paidCount;
    }

    @Nullable
    public final String getItemName() {
        return this.itemName;
    }

    @Nullable
    public final String getPointAmount() {
        return this.pointAmount;
    }

    @Nullable
    public final List<FileDownloadInfo> getContent() {
        return this.content;
    }

    /* JADX INFO: compiled from: PaidContent.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PaidContent$FileDownloadInfo;", "Ljava/io/Serializable;", "url", "", "size", "(Ljava/lang/String;Ljava/lang/String;)V", "getSize", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class FileDownloadInfo implements Serializable {

        @Nullable
        private final String size;

        @Nullable
        private final String url;

        public static /* synthetic */ FileDownloadInfo copy$default(FileDownloadInfo fileDownloadInfo, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fileDownloadInfo.url;
            }
            if ((i & 2) != 0) {
                str2 = fileDownloadInfo.size;
            }
            return fileDownloadInfo.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSize() {
            return this.size;
        }

        @NotNull
        public final FileDownloadInfo copy(@Nullable String url, @Nullable String size) {
            return new FileDownloadInfo(url, size);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileDownloadInfo)) {
                return false;
            }
            FileDownloadInfo fileDownloadInfo = (FileDownloadInfo) other;
            return Intrinsics.areEqual(this.url, fileDownloadInfo.url) && Intrinsics.areEqual(this.size, fileDownloadInfo.size);
        }

        public int hashCode() {
            String str = this.url;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.size;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FileDownloadInfo(url=" + this.url + ", size=" + this.size + DinamicTokenizer.TokenRPR;
        }

        public FileDownloadInfo(@Nullable String str, @Nullable String str2) {
            this.url = str;
            this.size = str2;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        public final String getSize() {
            return this.size;
        }
    }

    @Nullable
    public final String getIsPaid() {
        return this.isPaid;
    }
}
