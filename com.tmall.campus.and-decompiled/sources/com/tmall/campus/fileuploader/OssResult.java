package com.tmall.campus.fileuploader;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OssResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0004¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/fileuploader/OssResult;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "objectKey", "Ljava/lang/String;", "getObjectKey", "isClientException", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "message", "getMessage", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "campus_fileuploader_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class OssResult {

    @Nullable
    public final Boolean isClientException;

    @Nullable
    public final String message;

    @Nullable
    public final String objectKey;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OssResult)) {
            return false;
        }
        OssResult ossResult = (OssResult) other;
        return Intrinsics.areEqual(this.objectKey, ossResult.objectKey) && Intrinsics.areEqual(this.isClientException, ossResult.isClientException) && Intrinsics.areEqual(this.message, ossResult.message);
    }

    public int hashCode() {
        String str = this.objectKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isClientException;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.message;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OssResult(objectKey=" + this.objectKey + ", isClientException=" + this.isClientException + ", message=" + this.message + DinamicTokenizer.TokenRPR;
    }

    public OssResult(@Nullable String str, @Nullable Boolean bool, @Nullable String str2) {
        this.objectKey = str;
        this.isClientException = bool;
        this.message = str2;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getObjectKey() {
        return this.objectKey;
    }

    @Nullable
    /* JADX INFO: renamed from: isClientException, reason: from getter */
    public final Boolean getIsClientException() {
        return this.isClientException;
    }
}
