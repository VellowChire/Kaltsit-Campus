package com.byazt.p822zs;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zs.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD, 16})
public class C11186vf {

    /* JADX INFO: renamed from: a */
    public int f51293a;

    /* JADX INFO: renamed from: dt */
    public String f51294dt;

    /* JADX INFO: renamed from: i */
    public int f51295i;

    /* JADX INFO: renamed from: mj */
    public int f51296mj;

    /* JADX INFO: renamed from: t */
    public String f51297t;

    /* JADX INFO: renamed from: vf */
    public int f51298vf;

    /* JADX INFO: renamed from: w */
    public int f51299w;

    /* JADX INFO: renamed from: vf */
    public String m54919vf() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason", this.f51298vf);
            jSONObject.put("fill_error_code", this.f51293a);
            jSONObject.put("fill_error_msg", this.f51297t);
            jSONObject.put("mediation_rit", this.f51294dt);
            jSONObject.put("load_sort", this.f51295i);
            jSONObject.put("show_sort", this.f51299w);
            jSONObject.put("has_shown", this.f51296mj);
            return jSONObject.toString();
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return "{\"name\": \"json err\"}";
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54920vf(int i) {
        this.f51296mj = i;
    }

    /* JADX INFO: renamed from: a */
    public void m54914a(int i) {
        this.f51298vf = i;
    }

    /* JADX INFO: renamed from: t */
    public void m54918t(int i) {
        this.f51293a = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m54921vf(String str) {
        this.f51297t = str;
    }

    /* JADX INFO: renamed from: a */
    public void m54915a(String str) {
        this.f51294dt = str;
    }

    /* JADX INFO: renamed from: dt */
    public void m54916dt(int i) {
        this.f51295i = i;
    }

    /* JADX INFO: renamed from: i */
    public void m54917i(int i) {
        this.f51299w = i;
    }
}
