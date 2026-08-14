package com.byazt.p637rs;

import com.byazt.gsp.InterfaceC8060vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rs.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 875, 15})
public class C9841t {

    /* JADX INFO: renamed from: a */
    public int f44185a;

    /* JADX INFO: renamed from: dt */
    public int f44186dt;

    /* JADX INFO: renamed from: fo */
    public int f44187fo;

    /* JADX INFO: renamed from: g */
    public String f44188g;

    /* JADX INFO: renamed from: i */
    public boolean f44189i;

    /* JADX INFO: renamed from: mj */
    public JSONArray f44190mj;

    /* JADX INFO: renamed from: t */
    public int f44191t;

    /* JADX INFO: renamed from: vf */
    public String f44192vf;

    /* JADX INFO: renamed from: w */
    public boolean f44193w;

    /* JADX INFO: renamed from: y */
    public boolean f44194y;

    /* JADX INFO: renamed from: z */
    public boolean f44195z;

    private C9841t(String str, int i, int i2, int i3, boolean z, JSONArray jSONArray, boolean z2, InterfaceC8060vf interfaceC8060vf, int i4, boolean z3) {
        this.f44192vf = str;
        this.f44185a = i;
        this.f44191t = i2;
        this.f44186dt = i3;
        this.f44189i = z;
        this.f44190mj = jSONArray;
        this.f44194y = z2;
        this.f44188g = interfaceC8060vf.mo36136y();
        this.f44187fo = i4;
        this.f44195z = z3;
    }

    /* JADX INFO: renamed from: vf */
    public String m47299vf() {
        return this.f44192vf;
    }

    /* JADX INFO: renamed from: a */
    public int m47292a() {
        return this.f44185a;
    }

    /* JADX INFO: renamed from: t */
    public int m47298t() {
        return this.f44191t;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m47293dt() {
        return this.f44189i;
    }

    /* JADX INFO: renamed from: i */
    public boolean m47296i() {
        return this.f44194y;
    }

    /* JADX INFO: renamed from: w */
    public String m47300w() {
        return this.f44188g;
    }

    /* JADX INFO: renamed from: mj */
    public int m47297mj() {
        return this.f44187fo;
    }

    /* JADX INFO: renamed from: y */
    public Map<Integer, Boolean> m47301y() {
        HashMap map = new HashMap();
        for (int i = 0; i < this.f44190mj.length(); i++) {
            try {
                map.put((Integer) this.f44190mj.get(i), Boolean.TRUE);
            } catch (Exception unused) {
            }
        }
        return map;
    }

    public C9841t(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f44192vf = jSONObject.optString("meta_md5");
            this.f44185a = jSONObject.optInt("consume_time");
            this.f44191t = jSONObject.optInt("reduce_time");
            this.f44189i = jSONObject.optBoolean("is_video_completed");
            this.f44190mj = jSONObject.optJSONArray("reward_verify_array");
            this.f44194y = jSONObject.optBoolean("is_mute");
            this.f44188g = jSONObject.optString("play_again_string");
            this.f44187fo = jSONObject.optInt("carousel_type");
            this.f44186dt = jSONObject.optInt("eternal_global_time");
            this.f44195z = jSONObject.optBoolean("first_ad_is_video");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m47295g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("meta_md5", this.f44192vf);
            jSONObject.put("consume_time", this.f44185a);
            jSONObject.put("reduce_time", this.f44191t);
            jSONObject.put("is_video_completed", this.f44189i);
            jSONObject.put("is_user_interacted", this.f44193w);
            jSONObject.put("reward_verify_array", this.f44190mj);
            jSONObject.put("is_mute", this.f44194y);
            jSONObject.put("play_again_string", this.f44188g);
            jSONObject.put("carousel_type", this.f44187fo);
            jSONObject.put("eternal_global_time", this.f44186dt);
            jSONObject.put("first_ad_is_video", this.f44195z);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: fo */
    public int m47294fo() {
        return this.f44186dt;
    }

    /* JADX INFO: renamed from: z */
    public boolean m47302z() {
        return this.f44195z;
    }

    /* JADX INFO: renamed from: com.byazt.rs.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 875, 77})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public int f44196a;

        /* JADX INFO: renamed from: dt */
        public boolean f44197dt;

        /* JADX INFO: renamed from: fo */
        public InterfaceC8060vf f44198fo;

        /* JADX INFO: renamed from: g */
        public boolean f44199g;

        /* JADX INFO: renamed from: i */
        public JSONArray f44200i;

        /* JADX INFO: renamed from: mj */
        public int f44201mj;

        /* JADX INFO: renamed from: t */
        public int f44202t;

        /* JADX INFO: renamed from: vf */
        public String f44203vf;

        /* JADX INFO: renamed from: w */
        public boolean f44204w;

        /* JADX INFO: renamed from: y */
        public int f44205y;

        /* JADX INFO: renamed from: vf */
        public C9841t m47313vf() {
            return new C9841t(this.f44203vf, this.f44196a, this.f44202t, this.f44205y, this.f44197dt, this.f44200i, this.f44204w, this.f44198fo, this.f44201mj, this.f44199g);
        }

        /* JADX INFO: renamed from: vf */
        public vf m47310vf(String str) {
            this.f44203vf = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m47308vf(int i) {
            this.f44196a = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m47303a(int i) {
            this.f44202t = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m47312vf(boolean z) {
            this.f44197dt = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m47311vf(Set<Integer> set) {
            this.f44200i = new JSONArray((Collection<?>) set);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m47304a(boolean z) {
            this.f44204w = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m47309vf(InterfaceC8060vf interfaceC8060vf) {
            this.f44198fo = interfaceC8060vf;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m47306t(int i) {
            this.f44201mj = i;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m47305dt(int i) {
            this.f44205y = i;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m47307t(boolean z) {
            this.f44199g = z;
            return this;
        }
    }
}
