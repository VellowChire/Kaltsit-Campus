package com.tmall.campus.route.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExtUserInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/route/bean/VipInfo;", "Ljava/io/Serializable;", "vipType", "", "expireAt", "", "(Ljava/lang/String;Ljava/lang/Long;)V", "getExpireAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getVipType", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/tmall/campus/route/bean/VipInfo;", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class VipInfo implements Serializable {

    @Nullable
    private final Long expireAt;

    @Nullable
    private final String vipType;

    public static /* synthetic */ VipInfo copy$default(VipInfo vipInfo, String str, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vipInfo.vipType;
        }
        if ((i & 2) != 0) {
            l = vipInfo.expireAt;
        }
        return vipInfo.copy(str, l);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVipType() {
        return this.vipType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getExpireAt() {
        return this.expireAt;
    }

    @NotNull
    public final VipInfo copy(@Nullable String vipType, @Nullable Long expireAt) {
        return new VipInfo(vipType, expireAt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipInfo)) {
            return false;
        }
        VipInfo vipInfo = (VipInfo) other;
        return Intrinsics.areEqual(this.vipType, vipInfo.vipType) && Intrinsics.areEqual(this.expireAt, vipInfo.expireAt);
    }

    public int hashCode() {
        String str = this.vipType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.expireAt;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VipInfo(vipType=" + this.vipType + ", expireAt=" + this.expireAt + DinamicTokenizer.TokenRPR;
    }

    public VipInfo(@Nullable String str, @Nullable Long l) {
        this.vipType = str;
        this.expireAt = l;
    }

    @Nullable
    public final String getVipType() {
        return this.vipType;
    }

    @Nullable
    public final Long getExpireAt() {
        return this.expireAt;
    }
}
