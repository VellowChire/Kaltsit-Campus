package com.byazt.p427hz;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.eyk.C7723a;
import com.byazt.eyk.C7724vf;
import com.byazt.p611qp.InterfaceC9638i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.adapter.internal.CommonCode;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hz.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_TIMEOUT, 71})
public class C8192dt implements InterfaceC9638i {

    /* JADX INFO: renamed from: a */
    public int f35725a;

    /* JADX INFO: renamed from: dt */
    public double f35728dt;

    /* JADX INFO: renamed from: fo */
    public String f35729fo;

    /* JADX INFO: renamed from: g */
    public String f35730g;

    /* JADX INFO: renamed from: i */
    public String f35732i;

    /* JADX INFO: renamed from: ju */
    public int f35734ju;

    /* JADX INFO: renamed from: l */
    public int f35735l;

    /* JADX INFO: renamed from: mj */
    public String f35737mj;

    /* JADX INFO: renamed from: t */
    public long f35739t;

    /* JADX INFO: renamed from: vf */
    public int f35741vf;

    /* JADX INFO: renamed from: w */
    public String f35742w;

    /* JADX INFO: renamed from: y */
    public String f35743y;

    /* JADX INFO: renamed from: z */
    public double f35744z;

    /* JADX INFO: renamed from: h */
    public float f35731h = -1.0f;

    /* JADX INFO: renamed from: lg */
    public int f35736lg = 0;

    /* JADX INFO: renamed from: qa */
    public int f35738qa = 0;

    /* JADX INFO: renamed from: cz */
    public int f35727cz = 0;

    /* JADX INFO: renamed from: jq */
    public int f35733jq = 0;

    /* JADX INFO: renamed from: tn */
    public int f35740tn = 307200;

    /* JADX INFO: renamed from: c */
    public int f35726c = 1;

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getFallbackEndCardJudge() {
        return this.f35735l;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setFallbackEndCardJudge(int i) {
        this.f35735l = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getCover_height() {
        return this.f35741vf;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setCover_height(int i) {
        this.f35741vf = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getCover_width() {
        return this.f35725a;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setCover_width(int i) {
        this.f35725a = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getEndcardRender() {
        return this.f35734ju;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setEndcardRender(int i) {
        this.f35734ju = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public long getSize() {
        return this.f35739t;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setSize(long j) {
        this.f35739t = j;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public double getVideo_duration() {
        return this.f35728dt;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setVideo_duration(double d) {
        this.f35728dt = d;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public double getStart() {
        return this.f35744z;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setStart(double d) {
        this.f35744z = d;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public float getPlay_speed_ratio() {
        return this.f35731h;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setPlay_speed_ratio(float f) {
        this.f35731h = f;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public String getResolution() {
        return this.f35732i;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setResolution(String str) {
        this.f35732i = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int[] getWidthAndHeight() {
        try {
            int iIndexOf = this.f35732i.indexOf("x");
            return new int[]{Integer.parseInt(this.f35732i.substring(0, iIndexOf).trim()), Integer.parseInt(this.f35732i.substring(iIndexOf + 1).trim())};
        } catch (Throwable th) {
            C7723a.m33726t("VideoInfo", "getWidthAndHeight error", th);
            return null;
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public String getCover_url() {
        return this.f35742w;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setCover_url(String str) {
        this.f35742w = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public String getVideo_url() {
        return this.f35737mj;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setVideo_url(String str) {
        this.f35737mj = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public String getEndcard() {
        return this.f35743y;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setEndcard(String str) {
        this.f35743y = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public String getPlayableZipUrl() {
        return this.f35730g;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setPlayableZipUrl(String str) {
        this.f35730g = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public String getFileHash() {
        if (TextUtils.isEmpty(this.f35729fo)) {
            this.f35729fo = C7724vf.m33735vf(this.f35737mj);
        }
        return this.f35729fo;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setFileHash(String str) {
        this.f35729fo = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getVideoPreloadSize() {
        if (this.f35740tn < 0) {
            this.f35740tn = 307200;
        }
        long j = this.f35740tn;
        long j2 = this.f35739t;
        if (j > j2) {
            this.f35740tn = (int) j2;
        }
        return this.f35740tn;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setVideoPreloadSize(int i) {
        this.f35740tn = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getRewardVideoCachedType() {
        return this.f35727cz;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setRewardVideoCachedType(int i) {
        this.f35727cz = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getExecuteCachedType() {
        return this.f35733jq;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setExecuteCachedType(int i) {
        this.f35733jq = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", getCover_height());
            jSONObject.put("cover_url", getCover_url());
            jSONObject.put("cover_width", getCover_width());
            jSONObject.put("endcard", getEndcard());
            jSONObject.put("file_hash", getFileHash());
            jSONObject.put(CommonCode.MapKey.HAS_RESOLUTION, getResolution());
            jSONObject.put("size", getSize());
            jSONObject.put("video_duration", getVideo_duration());
            jSONObject.put(C4594s.a.f12185b, getVideo_url());
            jSONObject.put("playable_download_url", getPlayableZipUrl());
            jSONObject.put("if_playable_loading_show", getPlayableLoadingShow());
            jSONObject.put("remove_loading_page_type", getPlayableLoadingHide());
            jSONObject.put("fallback_endcard_judge", getFallbackEndCardJudge());
            jSONObject.put("video_preload_size", getVideoPreloadSize());
            jSONObject.put("reward_video_cached_type", getRewardVideoCachedType());
            jSONObject.put("execute_cached_type", getExecuteCachedType());
            jSONObject.put("endcard_render", getEndcardRender());
            jSONObject.put("replay_time", getReplayTime());
            jSONObject.put("play_speed_ratio", getPlay_speed_ratio());
            if (getStart() > 0.0d) {
                jSONObject.put("start", getStart());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getPlayableLoadingShow() {
        return this.f35736lg;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setPlayableLoadingShow(int i) {
        this.f35736lg = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getPlayableLoadingHide() {
        return this.f35738qa;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setPlayableLoadingHide(int i) {
        this.f35738qa = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public boolean isExecCallbackWhenFail() {
        return this.f35733jq == 1;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public boolean isCacheAllVideo() {
        return this.f35727cz == 0;
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setReplayTime(int i) {
        this.f35726c = Math.min(4, Math.max(1, i));
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getReplayTime() {
        return this.f35726c;
    }
}
