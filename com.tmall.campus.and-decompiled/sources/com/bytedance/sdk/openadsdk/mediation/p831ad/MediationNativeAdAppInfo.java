package com.bytedance.sdk.openadsdk.mediation.p831ad;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, 1962})
public class MediationNativeAdAppInfo {

    /* JADX INFO: renamed from: a */
    private String f52304a;

    /* JADX INFO: renamed from: dt */
    private String f52305dt;

    /* JADX INFO: renamed from: fo */
    private String f52306fo;

    /* JADX INFO: renamed from: g */
    private Map<String, Object> f52307g;

    /* JADX INFO: renamed from: i */
    private Map<String, String> f52308i;

    /* JADX INFO: renamed from: mj */
    private String f52309mj;

    /* JADX INFO: renamed from: t */
    private long f52310t;

    /* JADX INFO: renamed from: vf */
    private String f52311vf;

    /* JADX INFO: renamed from: w */
    private String f52312w;

    /* JADX INFO: renamed from: y */
    private String f52313y;

    public String getAppName() {
        return this.f52311vf;
    }

    public void setAppName(String str) {
        this.f52311vf = str;
    }

    public String getAuthorName() {
        return this.f52304a;
    }

    public void setAuthorName(String str) {
        this.f52304a = str;
    }

    public long getPackageSizeBytes() {
        return this.f52310t;
    }

    public void setPackageSizeBytes(long j) {
        this.f52310t = j;
    }

    public String getPermissionsUrl() {
        return this.f52305dt;
    }

    public void setPermissionsUrl(String str) {
        this.f52305dt = str;
    }

    public Map<String, String> getPermissionsMap() {
        return this.f52308i;
    }

    public void setPermissionsMap(Map<String, String> map) {
        this.f52308i = map;
    }

    public String getPrivacyAgreement() {
        return this.f52312w;
    }

    public void setPrivacyAgreement(String str) {
        this.f52312w = str;
    }

    public String getVersionName() {
        return this.f52309mj;
    }

    public void setVersionName(String str) {
        this.f52309mj = str;
    }

    public String getFunctionDescUrl() {
        return this.f52313y;
    }

    public void setFunctionDescUrl(String str) {
        this.f52313y = str;
    }

    public Map<String, Object> getAppInfoExtra() {
        return this.f52307g;
    }

    public void setAppInfoExtra(Map<String, Object> map) {
        this.f52307g = map;
    }

    public String getRegUrl() {
        return this.f52306fo;
    }

    public void setRegUrl(String str) {
        this.f52306fo = str;
    }
}
