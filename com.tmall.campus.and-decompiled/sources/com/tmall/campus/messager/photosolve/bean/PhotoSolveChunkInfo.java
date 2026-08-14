package com.tmall.campus.messager.photosolve.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSolveChunkInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveChunkInfo;", "", "isSuccess", "", "content", "", "done", "(ZLjava/lang/String;Z)V", "getContent", "()Ljava/lang/String;", "getDone", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PhotoSolveChunkInfo {

    @NotNull
    private final String content;
    private final boolean done;
    private final boolean isSuccess;

    public static /* synthetic */ PhotoSolveChunkInfo copy$default(PhotoSolveChunkInfo photoSolveChunkInfo, boolean z, String str, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = photoSolveChunkInfo.isSuccess;
        }
        if ((i & 2) != 0) {
            str = photoSolveChunkInfo.content;
        }
        if ((i & 4) != 0) {
            z2 = photoSolveChunkInfo.done;
        }
        return photoSolveChunkInfo.copy(z, str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDone() {
        return this.done;
    }

    @NotNull
    public final PhotoSolveChunkInfo copy(boolean isSuccess, @NotNull String content, boolean done) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new PhotoSolveChunkInfo(isSuccess, content, done);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoSolveChunkInfo)) {
            return false;
        }
        PhotoSolveChunkInfo photoSolveChunkInfo = (PhotoSolveChunkInfo) other;
        return this.isSuccess == photoSolveChunkInfo.isSuccess && Intrinsics.areEqual(this.content, photoSolveChunkInfo.content) && this.done == photoSolveChunkInfo.done;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isSuccess) * 31) + this.content.hashCode()) * 31) + Boolean.hashCode(this.done);
    }

    @NotNull
    public String toString() {
        return "PhotoSolveChunkInfo(isSuccess=" + this.isSuccess + ", content=" + this.content + ", done=" + this.done + DinamicTokenizer.TokenRPR;
    }

    public PhotoSolveChunkInfo(boolean z, @NotNull String content, boolean z2) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.isSuccess = z;
        this.content = content;
        this.done = z2;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final boolean getDone() {
        return this.done;
    }
}
