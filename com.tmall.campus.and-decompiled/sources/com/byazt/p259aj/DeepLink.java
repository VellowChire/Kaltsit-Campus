package com.byazt.p259aj;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME, 1799})
public class DeepLink {

    /* JADX INFO: renamed from: id */
    public long f28242id;
    public JSONObject json;
    public String mCloudGameUrl;
    public String mOpenUrl;
    public String mWebTitle;
    public String mWebUrl;
    public String packageName;

    public DeepLink(String str, String str2, String str3) {
        this.mOpenUrl = str;
        this.mWebUrl = str2;
        this.mWebTitle = str3;
    }

    public DeepLink() {
    }

    public String getWebUrl() {
        return this.mWebUrl;
    }

    public void setWebUrl(String str) {
        this.mWebUrl = str;
    }

    public String getOpenUrl() {
        return this.mOpenUrl;
    }

    public void setOpenUrl(String str) {
        this.mOpenUrl = str;
    }

    public void setCloudGameUrl(String str) {
        this.mCloudGameUrl = str;
    }

    public String getCloudGameUrl() {
        return this.mCloudGameUrl;
    }

    public String getWebTitle() {
        return this.mWebTitle;
    }

    public void setWebTitle(String str) {
        this.mWebTitle = str;
    }

    public long getId() {
        return this.f28242id;
    }

    public void setId(long j) {
        this.f28242id = j;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setJson(JSONObject jSONObject) {
        this.json = jSONObject;
    }

    public JSONObject getJson() {
        return this.json;
    }
}
