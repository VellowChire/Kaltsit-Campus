package com.tmall.campus.bizwebview.plugin.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SystemInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u000eHÆ\u0003J\t\u0010#\u001a\u00020\u000eHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003Jw\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eHÆ\u0001J\u0013\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0007HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/bean/SystemInfo;", "", "deviceId", "", "pixelRatio", "", "screenWidth", "", "screenHeight", "language", "version", "platform", "statusBarHeight", "bluetoothEnabled", "", "locationEnabled", "wifiEnabled", "(Ljava/lang/String;FIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZ)V", "getBluetoothEnabled", "()Z", "getDeviceId", "()Ljava/lang/String;", "getLanguage", "getLocationEnabled", "getPixelRatio", "()F", "getPlatform", "getScreenHeight", "()I", "getScreenWidth", "getStatusBarHeight", "getVersion", "getWifiEnabled", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", AtomString.ATOM_toString, "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SystemInfo {
    private final boolean bluetoothEnabled;

    @NotNull
    private final String deviceId;

    @NotNull
    private final String language;
    private final boolean locationEnabled;
    private final float pixelRatio;

    @NotNull
    private final String platform;
    private final int screenHeight;
    private final int screenWidth;
    private final int statusBarHeight;

    @NotNull
    private final String version;
    private final boolean wifiEnabled;

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getLocationEnabled() {
        return this.locationEnabled;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getWifiEnabled() {
        return this.wifiEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getPixelRatio() {
        return this.pixelRatio;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getScreenWidth() {
        return this.screenWidth;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getScreenHeight() {
        return this.screenHeight;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getStatusBarHeight() {
        return this.statusBarHeight;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getBluetoothEnabled() {
        return this.bluetoothEnabled;
    }

    @NotNull
    public final SystemInfo copy(@NotNull String deviceId, float pixelRatio, int screenWidth, int screenHeight, @NotNull String language, @NotNull String version, @NotNull String platform, int statusBarHeight, boolean bluetoothEnabled, boolean locationEnabled, boolean wifiEnabled) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new SystemInfo(deviceId, pixelRatio, screenWidth, screenHeight, language, version, platform, statusBarHeight, bluetoothEnabled, locationEnabled, wifiEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SystemInfo)) {
            return false;
        }
        SystemInfo systemInfo = (SystemInfo) other;
        return Intrinsics.areEqual(this.deviceId, systemInfo.deviceId) && Float.compare(this.pixelRatio, systemInfo.pixelRatio) == 0 && this.screenWidth == systemInfo.screenWidth && this.screenHeight == systemInfo.screenHeight && Intrinsics.areEqual(this.language, systemInfo.language) && Intrinsics.areEqual(this.version, systemInfo.version) && Intrinsics.areEqual(this.platform, systemInfo.platform) && this.statusBarHeight == systemInfo.statusBarHeight && this.bluetoothEnabled == systemInfo.bluetoothEnabled && this.locationEnabled == systemInfo.locationEnabled && this.wifiEnabled == systemInfo.wifiEnabled;
    }

    public int hashCode() {
        return (((((((((((((((((((this.deviceId.hashCode() * 31) + Float.hashCode(this.pixelRatio)) * 31) + Integer.hashCode(this.screenWidth)) * 31) + Integer.hashCode(this.screenHeight)) * 31) + this.language.hashCode()) * 31) + this.version.hashCode()) * 31) + this.platform.hashCode()) * 31) + Integer.hashCode(this.statusBarHeight)) * 31) + Boolean.hashCode(this.bluetoothEnabled)) * 31) + Boolean.hashCode(this.locationEnabled)) * 31) + Boolean.hashCode(this.wifiEnabled);
    }

    @NotNull
    public String toString() {
        return "SystemInfo(deviceId=" + this.deviceId + ", pixelRatio=" + this.pixelRatio + ", screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", language=" + this.language + ", version=" + this.version + ", platform=" + this.platform + ", statusBarHeight=" + this.statusBarHeight + ", bluetoothEnabled=" + this.bluetoothEnabled + ", locationEnabled=" + this.locationEnabled + ", wifiEnabled=" + this.wifiEnabled + DinamicTokenizer.TokenRPR;
    }

    public SystemInfo(@NotNull String deviceId, float f, int i, int i2, @NotNull String language, @NotNull String version, @NotNull String platform, int i3, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.deviceId = deviceId;
        this.pixelRatio = f;
        this.screenWidth = i;
        this.screenHeight = i2;
        this.language = language;
        this.version = version;
        this.platform = platform;
        this.statusBarHeight = i3;
        this.bluetoothEnabled = z;
        this.locationEnabled = z2;
        this.wifiEnabled = z3;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    public final float getPixelRatio() {
        return this.pixelRatio;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final String getPlatform() {
        return this.platform;
    }

    public final int getStatusBarHeight() {
        return this.statusBarHeight;
    }

    public final boolean getBluetoothEnabled() {
        return this.bluetoothEnabled;
    }

    public final boolean getLocationEnabled() {
        return this.locationEnabled;
    }

    public final boolean getWifiEnabled() {
        return this.wifiEnabled;
    }
}
