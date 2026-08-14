package p007cj.mobile;

import android.net.Uri;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _cj {

    /* JADX INFO: renamed from: _a */
    public String f553_a;

    /* JADX INFO: renamed from: _b */
    public String f554_b;

    /* JADX INFO: renamed from: _c */
    public boolean f555_c;

    /* JADX INFO: renamed from: _d */
    public int f556_d;

    /* JADX INFO: renamed from: _e */
    public int f557_e;

    /* JADX INFO: renamed from: _f */
    public int f558_f;

    /* JADX INFO: renamed from: _g */
    public long f559_g;

    /* JADX INFO: renamed from: _h */
    public int f560_h;

    /* JADX INFO: renamed from: _y */
    public boolean f577_y;

    /* JADX INFO: renamed from: _i */
    public LinkedHashMap f561_i = new LinkedHashMap();

    /* JADX INFO: renamed from: _j */
    public LinkedHashMap f562_j = new LinkedHashMap();

    /* JADX INFO: renamed from: _w */
    public LinkedHashSet f575_w = new LinkedHashSet();

    /* JADX INFO: renamed from: _x */
    public HashMap f576_x = new HashMap();

    /* JADX INFO: renamed from: _k */
    public Set<String> f563_k = new LinkedHashSet();

    /* JADX INFO: renamed from: _l */
    public Set<String> f564_l = new LinkedHashSet();

    /* JADX INFO: renamed from: _m */
    public Set<String> f565_m = new LinkedHashSet();

    /* JADX INFO: renamed from: _n */
    public Set<String> f566_n = new LinkedHashSet();

    /* JADX INFO: renamed from: _o */
    public Set<String> f567_o = new LinkedHashSet();

    /* JADX INFO: renamed from: _p */
    public Set<String> f568_p = new LinkedHashSet();

    /* JADX INFO: renamed from: _q */
    public Set<String> f569_q = new LinkedHashSet();

    /* JADX INFO: renamed from: _r */
    public Set<String> f570_r = new LinkedHashSet();

    /* JADX INFO: renamed from: _s */
    public Set<String> f571_s = new LinkedHashSet();

    /* JADX INFO: renamed from: _t */
    public Set<String> f572_t = new LinkedHashSet();

    /* JADX INFO: renamed from: _u */
    public Set<String> f573_u = new LinkedHashSet();

    /* JADX INFO: renamed from: _v */
    public LinkedHashSet f574_v = new LinkedHashSet();

    /* JADX INFO: renamed from: _a */
    public final void m520_a(JSONObject jSONObject, _ck _ckVar) {
        JSONArray jSONArrayNames;
        try {
            this.f553_a = jSONObject.optString("slotId");
            this.f554_b = jSONObject.optString("interactionAdvUrl");
            this.f555_c = jSONObject.optBoolean("isConcurrent");
            this.f556_d = jSONObject.optInt("priorityPolicy", 0);
            this.f557_e = jSONObject.optInt("policyFrequency", 0);
            this.f558_f = jSONObject.optInt("priorityPolicyPacingTargetV2");
            this.f559_g = jSONObject.optLong("creativeAliveDuration");
            this.f560_h = jSONObject.optInt("bidCreativeQuantity");
            this.f577_y = jSONObject.optBoolean("twicePrompt");
            String str = this.f554_b;
            if (str != null) {
                try {
                    this.f554_b = Uri.parse(str).buildUpon().appendQueryParameter("slotId", this.f553_a).build().toString();
                } catch (Exception unused) {
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("whitelist");
            this.f561_i.clear();
            if (_ckVar.f610_n == null) {
                _ckVar.f610_n = new LinkedHashMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(_ckVar.f610_n);
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    if (jSONObject2 != null) {
                        _aw _awVarM424_a = new _aw().m424_a(jSONObject2);
                        if (_awVarM424_a.m425_a()) {
                            linkedHashMap.put(_awVarM424_a.f322_b, _awVarM424_a);
                        }
                    }
                }
            }
            this.f561_i.putAll(linkedHashMap);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("blockPacket");
            this.f562_j.clear();
            if (_ckVar.f611_o == null) {
                _ckVar.f611_o = new LinkedHashMap();
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(_ckVar.f611_o);
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i2);
                    if (jSONObject3 != null) {
                        _aw _awVarM424_a2 = new _aw().m424_a(jSONObject3);
                        if (_awVarM424_a2.m425_a()) {
                            linkedHashMap2.put(_awVarM424_a2.f322_b, _awVarM424_a2);
                        }
                    }
                }
            }
            this.f562_j.putAll(linkedHashMap2);
            Set<String> hashSet = _ckVar.f583_F;
            if (hashSet == null) {
                hashSet = new HashSet<>();
            }
            this.f568_p = hashSet;
            Set<String> hashSet2 = _ckVar.f582_E;
            if (hashSet2 == null) {
                hashSet2 = new HashSet<>();
            }
            this.f567_o = hashSet2;
            Set<String> hashSet3 = _ckVar.f622_z;
            if (hashSet3 == null) {
                hashSet3 = new HashSet<>();
            }
            this.f563_k = hashSet3;
            Set<String> hashSet4 = _ckVar.f579_B;
            if (hashSet4 == null) {
                hashSet4 = new HashSet<>();
            }
            this.f565_m = hashSet4;
            Set<String> hashSet5 = _ckVar.f584_G;
            if (hashSet5 == null) {
                hashSet5 = new HashSet<>();
            }
            this.f569_q = hashSet5;
            Set<String> hashSet6 = _ckVar.f581_D;
            if (hashSet6 == null) {
                hashSet6 = new HashSet<>();
            }
            this.f566_n = hashSet6;
            Set<String> hashSet7 = _ckVar.f578_A;
            if (hashSet7 == null) {
                hashSet7 = new HashSet<>();
            }
            this.f564_l = hashSet7;
            Set<String> hashSet8 = _ckVar.f585_H;
            if (hashSet8 == null) {
                hashSet8 = new HashSet<>();
            }
            this.f570_r = hashSet8;
            Set<String> hashSet9 = _ckVar.f586_I;
            if (hashSet9 == null) {
                hashSet9 = new HashSet<>();
            }
            this.f571_s = hashSet9;
            Set<String> hashSet10 = _ckVar.f587_J;
            if (hashSet10 == null) {
                hashSet10 = new HashSet<>();
            }
            this.f572_t = hashSet10;
            Set<String> hashSet11 = _ckVar.f588_K;
            if (hashSet11 == null) {
                hashSet11 = new HashSet<>();
            }
            this.f573_u = hashSet11;
            JSONArray jSONArray = jSONObject.getJSONArray("slotBidding");
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                _ci _ciVar = new _ci();
                if (!_ciVar.m511_a(jSONObjectOptJSONObject, this, _ckVar)) {
                    return;
                }
                if (!_ciVar.f542_p) {
                    _ciVar.f527_a = this.f553_a;
                    this.f575_w.add(_ciVar);
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("slotBiddingV2");
            if (jSONObjectOptJSONObject2 == null || (jSONArrayNames = jSONObjectOptJSONObject2.names()) == null || jSONArrayNames.length() <= 0) {
                return;
            }
            int length = jSONArrayNames.length();
            for (int i4 = 0; i4 < length; i4++) {
                int iOptInt = jSONArrayNames.optInt(i4);
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray(String.valueOf(iOptInt));
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    LinkedList linkedList = new LinkedList();
                    for (int i5 = 0; i5 < jSONArrayOptJSONArray3.length(); i5++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i5);
                        _ci _ciVar2 = new _ci();
                        if (!_ciVar2.m511_a(jSONObjectOptJSONObject3, this, _ckVar)) {
                            return;
                        }
                        if (!_ciVar2.f542_p) {
                            _ciVar2.f527_a = this.f553_a;
                            linkedList.add(_ciVar2);
                        }
                    }
                    this.f576_x.put(Integer.valueOf(iOptInt), linkedList);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            Logger.m1205e("parse DispatchPolicySlotItem error: " + e.getMessage());
        }
    }
}
