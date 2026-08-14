package com.tmall.campus.p1481ad.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdConfigData.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ad/bean/AdConfigData;", "", "switch", "", "fatiqueNum", "", "enableShow", "(ZIZ)V", "getEnableShow", "()Z", "getFatiqueNum", "()I", "getSwitch", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", AtomString.ATOM_toString, "", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AdConfigData {
    private final boolean enableShow;
    private final int fatiqueNum;
    private final boolean switch;

    public static /* synthetic */ AdConfigData copy$default(AdConfigData adConfigData, boolean z, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = adConfigData.switch;
        }
        if ((i2 & 2) != 0) {
            i = adConfigData.fatiqueNum;
        }
        if ((i2 & 4) != 0) {
            z2 = adConfigData.enableShow;
        }
        return adConfigData.copy(z, i, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSwitch() {
        return this.switch;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFatiqueNum() {
        return this.fatiqueNum;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnableShow() {
        return this.enableShow;
    }

    @NotNull
    public final AdConfigData copy(boolean z, int fatiqueNum, boolean enableShow) {
        return new AdConfigData(z, fatiqueNum, enableShow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdConfigData)) {
            return false;
        }
        AdConfigData adConfigData = (AdConfigData) other;
        return this.switch == adConfigData.switch && this.fatiqueNum == adConfigData.fatiqueNum && this.enableShow == adConfigData.enableShow;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.switch) * 31) + Integer.hashCode(this.fatiqueNum)) * 31) + Boolean.hashCode(this.enableShow);
    }

    @NotNull
    public String toString() {
        return "AdConfigData(switch=" + this.switch + ", fatiqueNum=" + this.fatiqueNum + ", enableShow=" + this.enableShow + DinamicTokenizer.TokenRPR;
    }

    public AdConfigData(boolean z, int i, boolean z2) {
        this.switch = z;
        this.fatiqueNum = i;
        this.enableShow = z2;
    }

    public final boolean getSwitch() {
        return this.switch;
    }

    public final int getFatiqueNum() {
        return this.fatiqueNum;
    }

    public final boolean getEnableShow() {
        return this.enableShow;
    }
}
