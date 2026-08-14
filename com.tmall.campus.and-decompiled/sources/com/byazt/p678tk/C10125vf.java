package com.byazt.p678tk;

import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tk.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_TIMER_VERSION, 16})
public class C10125vf {

    /* JADX INFO: renamed from: a */
    public String f45686a;

    /* JADX INFO: renamed from: dt */
    public boolean f45687dt;

    /* JADX INFO: renamed from: i */
    public int f45690i;

    /* JADX INFO: renamed from: t */
    public String f45692t;

    /* JADX INFO: renamed from: vf */
    public String f45693vf;

    /* JADX INFO: renamed from: w */
    public int f45694w;

    /* JADX INFO: renamed from: mj */
    public final Map<String, String> f45691mj = new HashMap();

    /* JADX INFO: renamed from: y */
    public List<vf> f45695y = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final List<vf> f45689g = new ArrayList();

    /* JADX INFO: renamed from: fo */
    public final List<vf> f45688fo = new ArrayList();

    /* JADX INFO: renamed from: vf */
    public String m49321vf() {
        return this.f45693vf;
    }

    /* JADX INFO: renamed from: a */
    public String m49315a() {
        return this.f45686a;
    }

    /* JADX INFO: renamed from: t */
    public String m49320t() {
        return this.f45692t;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m49316dt() {
        return this.f45687dt;
    }

    /* JADX INFO: renamed from: i */
    public int m49318i() {
        return this.f45690i;
    }

    /* JADX INFO: renamed from: w */
    public Map<String, String> m49323w() {
        return this.f45691mj;
    }

    /* JADX INFO: renamed from: mj */
    public List<vf> m49319mj() {
        return this.f45695y;
    }

    public C10125vf(JSONObject jSONObject) {
        m49322vf(jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m49322vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f45693vf = jSONObject.optString("name");
        this.f45694w = jSONObject.optInt("index");
        this.f45686a = jSONObject.optString(NativeModel.JSON_KEY_SCHEME);
        this.f45692t = jSONObject.optString("condition");
        this.f45687dt = jSONObject.optBoolean("enableCondition");
        this.f45690i = jSONObject.optInt(RemoteMessageConst.Notification.PRIORITY, Integer.MAX_VALUE);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.f45691mj.put(next, jSONObjectOptJSONObject.optString(next));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("next");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    this.f45695y.add(new vf(jSONObjectOptJSONObject2.optString("name"), jSONObjectOptJSONObject2.optString("condition")));
                }
            }
        } else {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("next");
            if (jSONObjectOptJSONObject3 != null) {
                this.f45695y.add(new vf(jSONObjectOptJSONObject3.optString("name"), jSONObjectOptJSONObject3.optString("condition")));
            }
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("callback");
        if (jSONObjectOptJSONObject4 == null) {
            jSONObjectOptJSONObject4 = new JSONObject();
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject4.optJSONArray("success");
        if (jSONArrayOptJSONArray2 == null) {
            jSONArrayOptJSONArray2 = new JSONArray();
        }
        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
            JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray2.optJSONObject(i2);
            if (jSONObjectOptJSONObject5 != null) {
                this.f45689g.add(new vf(jSONObjectOptJSONObject5.optString("name"), jSONObjectOptJSONObject5.optString("condition")));
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject4.optJSONArray("fail");
        if (jSONArrayOptJSONArray3 == null) {
            jSONArrayOptJSONArray3 = new JSONArray();
        }
        for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
            JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray3.optJSONObject(i3);
            if (jSONObjectOptJSONObject6 != null) {
                this.f45688fo.add(new vf(jSONObjectOptJSONObject6.optString("name"), jSONObjectOptJSONObject6.optString("condition")));
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public List<vf> m49324y() {
        return this.f45689g;
    }

    /* JADX INFO: renamed from: g */
    public List<vf> m49317g() {
        return this.f45688fo;
    }

    /* JADX INFO: renamed from: com.byazt.tk.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_TIMER_VERSION, 303})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f45696a;

        /* JADX INFO: renamed from: vf */
        public String f45697vf;

        /* JADX INFO: renamed from: vf */
        public String m49326vf() {
            return this.f45697vf;
        }

        /* JADX INFO: renamed from: a */
        public String m49325a() {
            return this.f45696a;
        }

        public vf(String str, String str2) {
            this.f45697vf = str;
            this.f45696a = str2;
        }
    }
}
