package com.byazt.p623rd;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rd.y */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9733y {

    /* JADX INFO: renamed from: a */
    public String f43798a;

    /* JADX INFO: renamed from: dt */
    public JSONObject f43799dt;

    /* JADX INFO: renamed from: t */
    public JSONObject f43800t;

    /* JADX INFO: renamed from: vf */
    public String f43801vf;

    /* JADX INFO: renamed from: vf */
    public static C9733y m46946vf() {
        return new C9733y();
    }

    /* JADX INFO: renamed from: vf */
    public C9733y m46954vf(JSONObject jSONObject) {
        this.f43799dt = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9733y m46953vf(String str) {
        this.f43801vf = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9733y m46947a(String str) {
        this.f43798a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9733y m46948a(JSONObject jSONObject) {
        this.f43800t = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m46949a() {
        return this.f43801vf;
    }

    /* JADX INFO: renamed from: t */
    public String m46952t() {
        return this.f43798a;
    }

    /* JADX INFO: renamed from: dt */
    public JSONObject m46950dt() {
        return this.f43800t;
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m46951i() {
        return this.f43799dt;
    }
}
