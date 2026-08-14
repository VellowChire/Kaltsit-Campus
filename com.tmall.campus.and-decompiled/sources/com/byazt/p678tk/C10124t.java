package com.byazt.p678tk;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p409hg.C8124vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p678tk.C10125vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tk.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_TIMER_VERSION, 15})
public class C10124t {

    /* JADX INFO: renamed from: a */
    public String f45680a;

    /* JADX INFO: renamed from: dt */
    public final Map<String, C10125vf> f45681dt = new HashMap();

    /* JADX INFO: renamed from: i */
    public C10125vf f45682i;

    /* JADX INFO: renamed from: t */
    public boolean f45683t;

    /* JADX INFO: renamed from: vf */
    public String f45684vf;

    /* JADX INFO: renamed from: w */
    public JSONObject f45685w;

    public C10124t(JSONObject jSONObject) {
        this.f45683t = false;
        String next = jSONObject.keys().next();
        this.f45680a = next;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
        this.f45684vf = jSONObjectOptJSONObject.optString("version");
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("lazyLoad");
        this.f45683t = zOptBoolean;
        if (!zOptBoolean) {
            m49306vf(jSONObjectOptJSONObject);
        } else {
            this.f45685w = jSONObjectOptJSONObject;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m49306vf(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("events");
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            C10125vf c10125vf = new C10125vf(jSONArrayOptJSONArray.optJSONObject(i));
            this.f45681dt.put(c10125vf.m49321vf(), c10125vf);
            if (c10125vf.m49321vf().equals(jSONObject.optString("main"))) {
                this.f45682i = c10125vf;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public C10125vf m49312vf(String str) {
        if (this.f45683t) {
            m49306vf(this.f45685w);
        }
        return this.f45681dt.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, C10125vf> m49314vf() {
        return this.f45681dt;
    }

    /* JADX INFO: renamed from: a */
    public C10125vf m49308a() {
        if (this.f45683t) {
            m49306vf(this.f45685w);
        }
        return this.f45682i;
    }

    /* JADX INFO: renamed from: t */
    public String m49310t() {
        return this.f45680a;
    }

    /* JADX INFO: renamed from: vf */
    public List<C10125vf> m49313vf(C10125vf c10125vf, JSONObject jSONObject, Map<String, Object> map) {
        return m49305vf(jSONObject, map, c10125vf.m49324y());
    }

    /* JADX INFO: renamed from: a */
    public List<C10125vf> m49309a(C10125vf c10125vf, JSONObject jSONObject, Map<String, Object> map) {
        return m49305vf(jSONObject, map, c10125vf.m49317g());
    }

    /* JADX INFO: renamed from: vf */
    private List<C10125vf> m49305vf(JSONObject jSONObject, Map<String, Object> map, List<C10125vf.vf> list) {
        C10125vf c10125vfM49312vf;
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            return arrayList;
        }
        for (C10125vf.vf vfVar : list) {
            if (vfVar != null && (c10125vfM49312vf = m49312vf(vfVar.m49326vf())) != null && m49307vf(vfVar.m49325a(), jSONObject, map)) {
                arrayList.add(c10125vfM49312vf);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m49307vf(String str, JSONObject jSONObject, Map<String, Object> map) {
        if (TextUtils.isEmpty(str) || map == null) {
            return true;
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    jSONObject.put(key, entry.getValue());
                }
            }
            if (str.startsWith("${") && str.endsWith(C3781i.f5608d)) {
                return Boolean.parseBoolean(C8124vf.m36529vf(str.substring(2, str.length() - 1)).m36532vf(jSONObject).toString());
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public List<C10125vf> m49311t(C10125vf c10125vf, JSONObject jSONObject, Map<String, Object> map) {
        List<C10125vf.vf> listM49319mj = c10125vf.m49319mj();
        ArrayList arrayList = new ArrayList();
        for (C10125vf.vf vfVar : listM49319mj) {
            if (vfVar != null && m49307vf(vfVar.m49325a(), jSONObject, map)) {
                arrayList.add(m49312vf(vfVar.m49326vf()));
            }
        }
        return arrayList;
    }
}
