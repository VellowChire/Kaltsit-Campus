package com.byazt.p538nc;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nc.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, 120})
public class C9116mj extends AbstractC9109dt {

    /* JADX INFO: renamed from: fo */
    public vf f40421fo;

    /* JADX INFO: renamed from: g */
    public final String f40422g;

    /* JADX INFO: renamed from: mj */
    public String f40423mj;

    /* JADX INFO: renamed from: w */
    public List<C9113i> f40424w;

    /* JADX INFO: renamed from: y */
    public final String f40425y;

    /* JADX INFO: renamed from: com.byazt.nc.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 258, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f40427a;

        /* JADX INFO: renamed from: t */
        public String f40428t;

        /* JADX INFO: renamed from: vf */
        public String f40429vf;

        public vf(String str, String str2, String str3) {
            this.f40429vf = str;
            this.f40427a = str2;
            this.f40428t = str3;
        }
    }

    public C9116mj(String str, String str2, String str3, String str4, int i, String str5) {
        super(str, str2, str3, str4, i);
        this.f40425y = MUSMonitor.MODULE_MEASURE_KEY_COUNT;
        this.f40422g = "effective_time";
        this.f40423mj = str5;
        if (!TextUtils.isEmpty(str2)) {
            this.f40421fo = new vf("freq", AtomString.ATOM_EXT_span, C4576a.a.f12003o);
        } else {
            this.f40421fo = new vf("waterfall_show_freq", "waterfall_show_span", "waterfall_show_rule_id");
        }
    }

    /* JADX INFO: renamed from: g */
    public String m42812g() {
        try {
            JSONArray jSONArray = new JSONArray(this.f40423mj);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                jSONObject.put(MUSMonitor.MODULE_MEASURE_KEY_COUNT, 0);
                jSONObject.put("effective_time", C9119w.m42825vf(jSONObject.getLong(this.f40421fo.f40427a)));
            }
            this.f40423mj = jSONArray.toString();
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return this.f40423mj;
    }

    /* JADX INFO: renamed from: fo */
    public String m42811fo() {
        try {
            JSONArray jSONArray = new JSONArray();
            for (C9113i c9113i : m42815z()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(this.f40421fo.f40429vf, c9113i.m42774vf());
                jSONObject.put(this.f40421fo.f40427a, c9113i.m42768a());
                jSONObject.put(this.f40421fo.f40428t, c9113i.m42773t());
                jSONObject.put(MUSMonitor.MODULE_MEASURE_KEY_COUNT, c9113i.m42772i());
                jSONObject.put("effective_time", c9113i.m42771dt());
                jSONArray.put(jSONObject);
            }
            this.f40423mj = jSONArray.toString();
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return this.f40423mj;
    }

    /* JADX INFO: renamed from: z */
    public synchronized List<C9113i> m42815z() {
        C9116mj c9116mjM42788fo;
        List<C9113i> list = this.f40424w;
        if (list != null && list.size() != 0) {
            return this.f40424w;
        }
        this.f40424w = new ArrayList();
        if (this.f40423mj == null && (c9116mjM42788fo = C9114ju.m42779vf().m42788fo(this.f40391vf)) != null) {
            this.f40423mj = c9116mjM42788fo.f40423mj;
        }
        if (TextUtils.isEmpty(this.f40423mj)) {
            return this.f40424w;
        }
        try {
            JSONArray jSONArray = new JSONArray(this.f40423mj);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                C9113i c9113i = new C9113i();
                String string = jSONObject.getString(this.f40421fo.f40428t);
                if (!TextUtils.isEmpty(string)) {
                    c9113i.m42775vf(jSONObject.optInt(this.f40421fo.f40429vf));
                    c9113i.m42776vf(jSONObject.optLong(this.f40421fo.f40427a));
                    c9113i.m42778vf(string);
                    if (jSONObject.has(MUSMonitor.MODULE_MEASURE_KEY_COUNT)) {
                        c9113i.m42769a(jSONObject.optInt(MUSMonitor.MODULE_MEASURE_KEY_COUNT));
                    }
                    if (jSONObject.has("effective_time")) {
                        c9113i.m42770a(jSONObject.optLong("effective_time"));
                    }
                    this.f40424w.add(c9113i);
                }
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        if (this.f40424w.size() > 0) {
            Collections.sort(this.f40424w, new Comparator<C9113i>() { // from class: com.byazt.nc.mj.1
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                public int compare(C9113i c9113i2, C9113i c9113i3) {
                    long jM42768a = c9113i2.m42768a() - c9113i3.m42768a();
                    if (jM42768a == 0) {
                        return 0;
                    }
                    return jM42768a > 0 ? 1 : -1;
                }
            });
        }
        return this.f40424w;
    }

    /* JADX INFO: renamed from: vf */
    public void m42813vf(String str, int i) {
        for (C9113i c9113i : m42815z()) {
            if (TextUtils.equals(c9113i.m42773t(), str)) {
                c9113i.m42769a(i);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42814vf(String str, long j) {
        for (C9113i c9113i : m42815z()) {
            if (TextUtils.equals(c9113i.m42773t(), str)) {
                c9113i.m42770a(j);
                return;
            }
        }
    }

    @Override // com.byazt.p538nc.AbstractC9109dt
    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.f40391vf + DinamicTokenizer.TokenSQ + ", showRulesVersion='" + this.f40390t + DinamicTokenizer.TokenSQ + ", timingMode=" + this.f40389i + DinamicTokenizer.TokenRBR + "IntervalFreqctlBean{freqctlRules=" + this.f40424w + ", freqctlRulesJson='" + this.f40423mj + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
