package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostPaidContent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J5\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostPaidContent;", "", "itemName", "", "pointAmount", "content", "", "Lcom/tmall/campus/community/post/bean/PostPaidContent$FileContent;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getContent", "()Ljava/util/List;", "getItemName", "()Ljava/lang/String;", "getPointAmount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "FileContent", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PostPaidContent {

    @Nullable
    private final List<FileContent> content;

    @Nullable
    private final String itemName;

    @Nullable
    private final String pointAmount;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostPaidContent copy$default(PostPaidContent postPaidContent, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = postPaidContent.itemName;
        }
        if ((i & 2) != 0) {
            str2 = postPaidContent.pointAmount;
        }
        if ((i & 4) != 0) {
            list = postPaidContent.content;
        }
        return postPaidContent.copy(str, str2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPointAmount() {
        return this.pointAmount;
    }

    @Nullable
    public final List<FileContent> component3() {
        return this.content;
    }

    @NotNull
    public final PostPaidContent copy(@Nullable String itemName, @Nullable String pointAmount, @Nullable List<FileContent> content) {
        return new PostPaidContent(itemName, pointAmount, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostPaidContent)) {
            return false;
        }
        PostPaidContent postPaidContent = (PostPaidContent) other;
        return Intrinsics.areEqual(this.itemName, postPaidContent.itemName) && Intrinsics.areEqual(this.pointAmount, postPaidContent.pointAmount) && Intrinsics.areEqual(this.content, postPaidContent.content);
    }

    public int hashCode() {
        String str = this.itemName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pointAmount;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<FileContent> list = this.content;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostPaidContent(itemName=" + this.itemName + ", pointAmount=" + this.pointAmount + ", content=" + this.content + DinamicTokenizer.TokenRPR;
    }

    public PostPaidContent(@Nullable String str, @Nullable String str2, @Nullable List<FileContent> list) {
        this.itemName = str;
        this.pointAmount = str2;
        this.content = list;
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
    public final List<FileContent> getContent() {
        return this.content;
    }

    /* JADX INFO: compiled from: PostPaidContent.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostPaidContent$FileContent;", "", "url", "", "size", "", "(Ljava/lang/String;Ljava/lang/Long;)V", "getSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/tmall/campus/community/post/bean/PostPaidContent$FileContent;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class FileContent {

        @Nullable
        private final Long size;

        @Nullable
        private String url;

        public static /* synthetic */ FileContent copy$default(FileContent fileContent, String str, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fileContent.url;
            }
            if ((i & 2) != 0) {
                l = fileContent.size;
            }
            return fileContent.copy(str, l);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getSize() {
            return this.size;
        }

        @NotNull
        public final FileContent copy(@Nullable String url, @Nullable Long size) {
            return new FileContent(url, size);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileContent)) {
                return false;
            }
            FileContent fileContent = (FileContent) other;
            return Intrinsics.areEqual(this.url, fileContent.url) && Intrinsics.areEqual(this.size, fileContent.size);
        }

        public int hashCode() {
            String str = this.url;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Long l = this.size;
            return iHashCode + (l != null ? l.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FileContent(url=" + this.url + ", size=" + this.size + DinamicTokenizer.TokenRPR;
        }

        public FileContent(@Nullable String str, @Nullable Long l) {
            this.url = str;
            this.size = l;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public final void setUrl(@Nullable String str) {
            this.url = str;
        }

        @Nullable
        public final Long getSize() {
            return this.size;
        }
    }
}
