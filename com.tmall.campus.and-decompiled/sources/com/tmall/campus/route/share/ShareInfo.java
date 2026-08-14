package com.tmall.campus.route.share;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0006\u0010\u001b\u001a\u00020\bJ\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/route/share/ShareInfo;", "Ljava/io/Serializable;", "platform", "", "data", "Lcom/tmall/campus/route/share/ShareData;", "utLog", "needQrCode", "", "(Ljava/lang/String;Lcom/tmall/campus/route/share/ShareData;Ljava/lang/String;Z)V", "getData", "()Lcom/tmall/campus/route/share/ShareData;", "getNeedQrCode", "()Z", "getPlatform", "()Ljava/lang/String;", "getUtLog", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "isValid", AtomString.ATOM_toString, "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ShareInfo implements Serializable {

    @Nullable
    private final ShareData data;
    private final boolean needQrCode;

    @Nullable
    private final String platform;

    @Nullable
    private final String utLog;

    public static /* synthetic */ ShareInfo copy$default(ShareInfo shareInfo, String str, ShareData shareData, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shareInfo.platform;
        }
        if ((i & 2) != 0) {
            shareData = shareInfo.data;
        }
        if ((i & 4) != 0) {
            str2 = shareInfo.utLog;
        }
        if ((i & 8) != 0) {
            z = shareInfo.needQrCode;
        }
        return shareInfo.copy(str, shareData, str2, z);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ShareData getData() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUtLog() {
        return this.utLog;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNeedQrCode() {
        return this.needQrCode;
    }

    @NotNull
    public final ShareInfo copy(@Nullable String platform, @Nullable ShareData data, @Nullable String utLog, boolean needQrCode) {
        return new ShareInfo(platform, data, utLog, needQrCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareInfo)) {
            return false;
        }
        ShareInfo shareInfo = (ShareInfo) other;
        return Intrinsics.areEqual(this.platform, shareInfo.platform) && Intrinsics.areEqual(this.data, shareInfo.data) && Intrinsics.areEqual(this.utLog, shareInfo.utLog) && this.needQrCode == shareInfo.needQrCode;
    }

    public int hashCode() {
        String str = this.platform;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ShareData shareData = this.data;
        int iHashCode2 = (iHashCode + (shareData == null ? 0 : shareData.hashCode())) * 31;
        String str2 = this.utLog;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.needQrCode);
    }

    @NotNull
    public String toString() {
        return "ShareInfo(platform=" + this.platform + ", data=" + this.data + ", utLog=" + this.utLog + ", needQrCode=" + this.needQrCode + DinamicTokenizer.TokenRPR;
    }

    public ShareInfo(@Nullable String str, @Nullable ShareData shareData, @Nullable String str2, boolean z) {
        this.platform = str;
        this.data = shareData;
        this.utLog = str2;
        this.needQrCode = z;
    }

    public /* synthetic */ ShareInfo(String str, ShareData shareData, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, shareData, str2, (i & 8) != 0 ? false : z);
    }

    @Nullable
    public final ShareData getData() {
        return this.data;
    }

    public final boolean getNeedQrCode() {
        return this.needQrCode;
    }

    @Nullable
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    public final String getUtLog() {
        return this.utLog;
    }

    public final boolean isValid() {
        ShareData shareData;
        String str;
        String str2 = this.platform;
        return (str2 == null || StringsKt__StringsJVMKt.isBlank(str2) || (shareData = this.data) == null || !shareData.isValid() || (str = this.utLog) == null || StringsKt__StringsJVMKt.isBlank(str)) ? false : true;
    }
}
