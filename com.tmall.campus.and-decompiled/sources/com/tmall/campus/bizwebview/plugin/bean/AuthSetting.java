package com.tmall.campus.bizwebview.plugin.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AuthSetting.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/bean/AuthSetting;", "", "userLocation", "", "writePhotosAlbum", "camera", "bluetooth", "remotePush", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBluetooth", "()Ljava/lang/String;", "getCamera", "getRemotePush", "getUserLocation", "getWritePhotosAlbum", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AuthSetting {

    @NotNull
    private final String bluetooth;

    @NotNull
    private final String camera;

    @NotNull
    private final String remotePush;

    @NotNull
    private final String userLocation;

    @NotNull
    private final String writePhotosAlbum;

    public static /* synthetic */ AuthSetting copy$default(AuthSetting authSetting, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = authSetting.userLocation;
        }
        if ((i & 2) != 0) {
            str2 = authSetting.writePhotosAlbum;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = authSetting.camera;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = authSetting.bluetooth;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = authSetting.remotePush;
        }
        return authSetting.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserLocation() {
        return this.userLocation;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWritePhotosAlbum() {
        return this.writePhotosAlbum;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCamera() {
        return this.camera;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBluetooth() {
        return this.bluetooth;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRemotePush() {
        return this.remotePush;
    }

    @NotNull
    public final AuthSetting copy(@NotNull String userLocation, @NotNull String writePhotosAlbum, @NotNull String camera, @NotNull String bluetooth, @NotNull String remotePush) {
        Intrinsics.checkNotNullParameter(userLocation, "userLocation");
        Intrinsics.checkNotNullParameter(writePhotosAlbum, "writePhotosAlbum");
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(bluetooth, "bluetooth");
        Intrinsics.checkNotNullParameter(remotePush, "remotePush");
        return new AuthSetting(userLocation, writePhotosAlbum, camera, bluetooth, remotePush);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthSetting)) {
            return false;
        }
        AuthSetting authSetting = (AuthSetting) other;
        return Intrinsics.areEqual(this.userLocation, authSetting.userLocation) && Intrinsics.areEqual(this.writePhotosAlbum, authSetting.writePhotosAlbum) && Intrinsics.areEqual(this.camera, authSetting.camera) && Intrinsics.areEqual(this.bluetooth, authSetting.bluetooth) && Intrinsics.areEqual(this.remotePush, authSetting.remotePush);
    }

    public int hashCode() {
        return (((((((this.userLocation.hashCode() * 31) + this.writePhotosAlbum.hashCode()) * 31) + this.camera.hashCode()) * 31) + this.bluetooth.hashCode()) * 31) + this.remotePush.hashCode();
    }

    @NotNull
    public String toString() {
        return "AuthSetting(userLocation=" + this.userLocation + ", writePhotosAlbum=" + this.writePhotosAlbum + ", camera=" + this.camera + ", bluetooth=" + this.bluetooth + ", remotePush=" + this.remotePush + DinamicTokenizer.TokenRPR;
    }

    public AuthSetting(@NotNull String userLocation, @NotNull String writePhotosAlbum, @NotNull String camera, @NotNull String bluetooth, @NotNull String remotePush) {
        Intrinsics.checkNotNullParameter(userLocation, "userLocation");
        Intrinsics.checkNotNullParameter(writePhotosAlbum, "writePhotosAlbum");
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(bluetooth, "bluetooth");
        Intrinsics.checkNotNullParameter(remotePush, "remotePush");
        this.userLocation = userLocation;
        this.writePhotosAlbum = writePhotosAlbum;
        this.camera = camera;
        this.bluetooth = bluetooth;
        this.remotePush = remotePush;
    }

    @NotNull
    public final String getUserLocation() {
        return this.userLocation;
    }

    @NotNull
    public final String getWritePhotosAlbum() {
        return this.writePhotosAlbum;
    }

    @NotNull
    public final String getCamera() {
        return this.camera;
    }

    @NotNull
    public final String getBluetooth() {
        return this.bluetooth;
    }

    @NotNull
    public final String getRemotePush() {
        return this.remotePush;
    }
}
