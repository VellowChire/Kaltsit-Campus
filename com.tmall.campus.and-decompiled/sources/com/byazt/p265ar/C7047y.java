package com.byazt.p265ar;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ar.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1994, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7047y {

    /* JADX INFO: renamed from: a */
    public float f28731a;

    /* JADX INFO: renamed from: dt */
    public float f28732dt;

    /* JADX INFO: renamed from: fo */
    public List<C7047y> f28733fo;

    /* JADX INFO: renamed from: g */
    public C7042i f28734g;

    /* JADX INFO: renamed from: h */
    public boolean f28735h;

    /* JADX INFO: renamed from: i */
    public float f28736i;

    /* JADX INFO: renamed from: ju */
    public String f28737ju;

    /* JADX INFO: renamed from: l */
    public List<List<C7047y>> f28738l;

    /* JADX INFO: renamed from: mj */
    public float f28740mj;

    /* JADX INFO: renamed from: t */
    public float f28742t;

    /* JADX INFO: renamed from: vf */
    public String f28743vf;

    /* JADX INFO: renamed from: w */
    public float f28744w;

    /* JADX INFO: renamed from: y */
    public float f28745y;

    /* JADX INFO: renamed from: z */
    public C7047y f28746z;

    /* JADX INFO: renamed from: lg */
    public Map<String, String> f28739lg = new HashMap();

    /* JADX INFO: renamed from: qa */
    public Map<Integer, String> f28741qa = new HashMap();

    /* JADX INFO: renamed from: vf */
    public String m27477vf() {
        return this.f28737ju;
    }

    /* JADX INFO: renamed from: vf */
    public void m27482vf(String str) {
        this.f28737ju = str;
    }

    /* JADX INFO: renamed from: a */
    public Map<Integer, String> m27449a() {
        return this.f28741qa;
    }

    /* JADX INFO: renamed from: vf */
    public void m27485vf(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    this.f28741qa.put(Integer.valueOf(jSONObjectOptJSONObject.optInt("id")), jSONObjectOptJSONObject.optString("value"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public String m27473t() {
        return this.f28743vf;
    }

    /* JADX INFO: renamed from: a */
    public void m27451a(String str) {
        this.f28743vf = str;
    }

    /* JADX INFO: renamed from: dt */
    public float m27456dt() {
        return this.f28732dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m27479vf(float f) {
        this.f28732dt = f;
    }

    /* JADX INFO: renamed from: i */
    public float m27462i() {
        return this.f28736i;
    }

    /* JADX INFO: renamed from: a */
    public void m27450a(float f) {
        this.f28736i = f;
    }

    /* JADX INFO: renamed from: w */
    public float m27487w() {
        return this.f28731a;
    }

    /* JADX INFO: renamed from: t */
    public void m27474t(float f) {
        this.f28731a = f;
    }

    /* JADX INFO: renamed from: mj */
    public float m27468mj() {
        return this.f28742t;
    }

    /* JADX INFO: renamed from: dt */
    public void m27457dt(float f) {
        this.f28742t = f;
    }

    /* JADX INFO: renamed from: y */
    public float m27489y() {
        return this.f28744w;
    }

    /* JADX INFO: renamed from: i */
    public void m27463i(float f) {
        this.f28744w = f;
    }

    /* JADX INFO: renamed from: g */
    public float m27460g() {
        return this.f28740mj;
    }

    /* JADX INFO: renamed from: w */
    public void m27488w(float f) {
        this.f28740mj = f;
    }

    /* JADX INFO: renamed from: mj */
    public void m27469mj(float f) {
        this.f28745y = f;
    }

    /* JADX INFO: renamed from: fo */
    public C7042i m27459fo() {
        return this.f28734g;
    }

    /* JADX INFO: renamed from: vf */
    public void m27480vf(C7042i c7042i) {
        this.f28734g = c7042i;
    }

    /* JADX INFO: renamed from: z */
    public List<C7047y> m27490z() {
        return this.f28733fo;
    }

    /* JADX INFO: renamed from: vf */
    public void m27484vf(List<C7047y> list) {
        this.f28733fo = list;
    }

    /* JADX INFO: renamed from: vf */
    public void m27481vf(C7047y c7047y) {
        this.f28746z = c7047y;
    }

    /* JADX INFO: renamed from: l */
    public C7047y m27466l() {
        return this.f28746z;
    }

    /* JADX INFO: renamed from: ju */
    public int m27465ju() {
        C7046w c7046wM27112i = this.f28734g.m27112i();
        return c7046wM27112i.m27442yq() + c7046wM27112i.m27287em();
    }

    /* JADX INFO: renamed from: h */
    public int m27461h() {
        C7046w c7046wM27112i = this.f28734g.m27112i();
        return c7046wM27112i.m27361oi() + c7046wM27112i.m27383sh();
    }

    /* JADX INFO: renamed from: lg */
    public float m27467lg() {
        C7046w c7046wM27112i = this.f28734g.m27112i();
        return m27465ju() + c7046wM27112i.m27340lg() + c7046wM27112i.m27374qa() + (c7046wM27112i.m27336l() * 2.0f);
    }

    /* JADX INFO: renamed from: qa */
    public float m27472qa() {
        C7046w c7046wM27112i = this.f28734g.m27112i();
        return m27461h() + c7046wM27112i.m27267cz() + c7046wM27112i.m27308h() + (c7046wM27112i.m27336l() * 2.0f);
    }

    /* JADX INFO: renamed from: a */
    public void m27452a(List<List<C7047y>> list) {
        this.f28738l = list;
    }

    /* JADX INFO: renamed from: cz */
    public List<List<C7047y>> m27455cz() {
        return this.f28738l;
    }

    /* JADX INFO: renamed from: jq */
    public boolean m27464jq() {
        List<C7047y> list = this.f28733fo;
        return list == null || list.size() <= 0;
    }

    /* JADX INFO: renamed from: tn */
    public boolean m27476tn() {
        return this.f28735h;
    }

    /* JADX INFO: renamed from: vf */
    public void m27486vf(boolean z) {
        this.f28735h = z;
    }

    /* JADX INFO: renamed from: c */
    public Map<String, String> m27453c() {
        return this.f28739lg;
    }

    /* JADX INFO: renamed from: vf */
    public void m27483vf(String str, String str2) {
        this.f28739lg.put(str, str2);
    }

    /* JADX INFO: renamed from: ot */
    public void m27470ot() {
        List<List<C7047y>> list = this.f28738l;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (List<C7047y> list2 : this.f28738l) {
            if (list2 != null && list2.size() > 0) {
                arrayList.add(list2);
            }
        }
        this.f28738l = arrayList;
    }

    /* JADX INFO: renamed from: cp */
    public boolean m27454cp() {
        return TextUtils.equals(this.f28734g.m27112i().m27443yz(), AtomString.ATOM_EXT_flex);
    }

    /* JADX INFO: renamed from: p */
    public String m27471p() {
        return this.f28734g.m27112i().m27367p();
    }

    /* JADX INFO: renamed from: t */
    public void m27475t(String str) {
        this.f28734g.m27112i().m27422w(str);
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.f28743vf + DinamicTokenizer.TokenSQ + ", x=" + this.f28731a + ", y=" + this.f28742t + ", width=" + this.f28744w + ", height=" + this.f28740mj + ", remainWidth=" + this.f28745y + ", rootBrick=" + this.f28734g + ", childrenBrickUnits=" + this.f28733fo + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: e */
    public boolean m27458e() {
        return this.f28734g.m27112i().m27306gq() < 0 || this.f28734g.m27112i().m27357my() < 0 || this.f28734g.m27112i().m27312hz() < 0 || this.f28734g.m27112i().m27307gt() < 0;
    }

    /* JADX INFO: renamed from: vf */
    public String m27478vf(int i) {
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f28734g.getType());
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(this.f28743vf);
        if (this.f28734g.m27112i() != null) {
            sb.append(SymbolExpUtil.SYMBOL_COLON);
            sb.append(this.f28734g.m27112i().m27303gm());
        }
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(i);
        if (this.f28734g.m27112i() != null) {
            sb.append(SymbolExpUtil.SYMBOL_COLON);
            String strM27370po = this.f28734g.m27112i().m27370po();
            strM27370po.hashCode();
            switch (strM27370po) {
                case "9":
                case "16":
                case "29":
                    i2 = 1;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            String strM27370po2 = this.f28734g.m27112i().m27370po();
            strM27370po2.hashCode();
            if (strM27370po2.equals("17") || strM27370po2.equals("18")) {
                i2 = (i2 * 10) + 2;
            }
            String strM27370po3 = this.f28734g.m27112i().m27370po();
            strM27370po3.hashCode();
            switch (strM27370po3) {
                case "0":
                case "5":
                case "10":
                case "12":
                case "13":
                case "20":
                case "22":
                case "24":
                case "29":
                    i2 = (i2 * 10) + 3;
                    break;
            }
            sb.append(i2);
        }
        return sb.toString();
    }
}
