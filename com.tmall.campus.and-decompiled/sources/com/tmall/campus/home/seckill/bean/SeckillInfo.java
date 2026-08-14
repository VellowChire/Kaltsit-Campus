package com.tmall.campus.home.seckill.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SeckillInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0092\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\t2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u001fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00069"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/bean/SeckillInfo;", "", "imgUrl", "", "countDownColor", "preheatTime", "", "preheatText", "showCountDown", "", "activeTime", "activeText", "name", "endTime", "jumpUrl", "status", "Lcom/tmall/campus/home/seckill/bean/SeckillStatus;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/tmall/campus/home/seckill/bean/SeckillStatus;)V", "getActiveText", "()Ljava/lang/String;", "getActiveTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCountDownColor", "getEndTime", "getImgUrl", "getJumpUrl", "getName", "getPreheatText", "getPreheatTime", "setPreheatTime", "(Ljava/lang/Long;)V", "getShowCountDown", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStatus", "()Lcom/tmall/campus/home/seckill/bean/SeckillStatus;", "setStatus", "(Lcom/tmall/campus/home/seckill/bean/SeckillStatus;)V", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/tmall/campus/home/seckill/bean/SeckillStatus;)Lcom/tmall/campus/home/seckill/bean/SeckillInfo;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SeckillInfo {

    @Nullable
    private final String activeText;

    @Nullable
    private final Long activeTime;

    @Nullable
    private final String countDownColor;

    @Nullable
    private final Long endTime;

    @Nullable
    private final String imgUrl;

    @Nullable
    private final String jumpUrl;

    @Nullable
    private final String name;

    @Nullable
    private final String preheatText;

    @Nullable
    private Long preheatTime;

    @Nullable
    private final Boolean showCountDown;

    @Nullable
    private SeckillStatus status;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final SeckillStatus getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountDownColor() {
        return this.countDownColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getPreheatTime() {
        return this.preheatTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPreheatText() {
        return this.preheatText;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getShowCountDown() {
        return this.showCountDown;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getActiveTime() {
        return this.activeTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getActiveText() {
        return this.activeText;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final SeckillInfo copy(@Nullable String imgUrl, @Nullable String countDownColor, @Nullable Long preheatTime, @Nullable String preheatText, @Nullable Boolean showCountDown, @Nullable Long activeTime, @Nullable String activeText, @Nullable String name, @Nullable Long endTime, @Nullable String jumpUrl, @Nullable SeckillStatus status) {
        return new SeckillInfo(imgUrl, countDownColor, preheatTime, preheatText, showCountDown, activeTime, activeText, name, endTime, jumpUrl, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeckillInfo)) {
            return false;
        }
        SeckillInfo seckillInfo = (SeckillInfo) other;
        return Intrinsics.areEqual(this.imgUrl, seckillInfo.imgUrl) && Intrinsics.areEqual(this.countDownColor, seckillInfo.countDownColor) && Intrinsics.areEqual(this.preheatTime, seckillInfo.preheatTime) && Intrinsics.areEqual(this.preheatText, seckillInfo.preheatText) && Intrinsics.areEqual(this.showCountDown, seckillInfo.showCountDown) && Intrinsics.areEqual(this.activeTime, seckillInfo.activeTime) && Intrinsics.areEqual(this.activeText, seckillInfo.activeText) && Intrinsics.areEqual(this.name, seckillInfo.name) && Intrinsics.areEqual(this.endTime, seckillInfo.endTime) && Intrinsics.areEqual(this.jumpUrl, seckillInfo.jumpUrl) && this.status == seckillInfo.status;
    }

    public int hashCode() {
        String str = this.imgUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.countDownColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.preheatTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.preheatText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.showCountDown;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l2 = this.activeTime;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.activeText;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l3 = this.endTime;
        int iHashCode9 = (iHashCode8 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str6 = this.jumpUrl;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        SeckillStatus seckillStatus = this.status;
        return iHashCode10 + (seckillStatus != null ? seckillStatus.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SeckillInfo(imgUrl=" + this.imgUrl + ", countDownColor=" + this.countDownColor + ", preheatTime=" + this.preheatTime + ", preheatText=" + this.preheatText + ", showCountDown=" + this.showCountDown + ", activeTime=" + this.activeTime + ", activeText=" + this.activeText + ", name=" + this.name + ", endTime=" + this.endTime + ", jumpUrl=" + this.jumpUrl + ", status=" + this.status + DinamicTokenizer.TokenRPR;
    }

    public SeckillInfo(@Nullable String str, @Nullable String str2, @Nullable Long l, @Nullable String str3, @Nullable Boolean bool, @Nullable Long l2, @Nullable String str4, @Nullable String str5, @Nullable Long l3, @Nullable String str6, @Nullable SeckillStatus seckillStatus) {
        this.imgUrl = str;
        this.countDownColor = str2;
        this.preheatTime = l;
        this.preheatText = str3;
        this.showCountDown = bool;
        this.activeTime = l2;
        this.activeText = str4;
        this.name = str5;
        this.endTime = l3;
        this.jumpUrl = str6;
        this.status = seckillStatus;
    }

    @Nullable
    public final String getImgUrl() {
        return this.imgUrl;
    }

    @Nullable
    public final String getCountDownColor() {
        return this.countDownColor;
    }

    @Nullable
    public final Long getPreheatTime() {
        return this.preheatTime;
    }

    public final void setPreheatTime(@Nullable Long l) {
        this.preheatTime = l;
    }

    @Nullable
    public final String getPreheatText() {
        return this.preheatText;
    }

    @Nullable
    public final Boolean getShowCountDown() {
        return this.showCountDown;
    }

    @Nullable
    public final Long getActiveTime() {
        return this.activeTime;
    }

    @Nullable
    public final String getActiveText() {
        return this.activeText;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Long getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    public final SeckillStatus getStatus() {
        return this.status;
    }

    public final void setStatus(@Nullable SeckillStatus seckillStatus) {
        this.status = seckillStatus;
    }
}
