package com.byazt.p259aj;

import android.text.TextUtils;
import com.byazt.p295cb.C7321l;
import com.byazt.p528ms.C8991a;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.aj.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME, 15})
public class C6985t {

    /* JADX INFO: renamed from: a */
    public final String f28268a;

    /* JADX INFO: renamed from: dt */
    public final boolean f28269dt;

    /* JADX INFO: renamed from: fo */
    public final List<String> f28270fo;

    /* JADX INFO: renamed from: g */
    public final JSONObject f28271g;

    /* JADX INFO: renamed from: h */
    public final boolean f28272h;

    /* JADX INFO: renamed from: i */
    public final long f28273i;

    /* JADX INFO: renamed from: ju */
    public final String f28274ju;

    /* JADX INFO: renamed from: l */
    public final Object f28275l;

    /* JADX INFO: renamed from: lg */
    public final String f28276lg;

    /* JADX INFO: renamed from: mj */
    public final long f28277mj;

    /* JADX INFO: renamed from: qa */
    public final JSONObject f28278qa;

    /* JADX INFO: renamed from: t */
    public final String f28279t;

    /* JADX INFO: renamed from: vf */
    public String f28280vf;

    /* JADX INFO: renamed from: w */
    public final String f28281w;

    /* JADX INFO: renamed from: y */
    public final JSONObject f28282y;

    /* JADX INFO: renamed from: z */
    public final int f28283z;

    public C6985t(vf vfVar) {
        this.f28280vf = vfVar.f28297vf;
        this.f28268a = vfVar.f28284a;
        this.f28279t = vfVar.f28296t;
        this.f28269dt = vfVar.f28286dt;
        this.f28273i = vfVar.f28290i;
        this.f28281w = vfVar.f28298w;
        this.f28277mj = vfVar.f28294mj;
        this.f28282y = vfVar.f28299y;
        this.f28271g = vfVar.f28288g;
        this.f28270fo = vfVar.f28300z;
        this.f28283z = vfVar.f28292l;
        this.f28275l = vfVar.f28291ju;
        this.f28272h = vfVar.f28293lg;
        this.f28276lg = vfVar.f28295qa;
        this.f28278qa = vfVar.f28285cz;
        this.f28274ju = vfVar.f28289h;
    }

    /* JADX INFO: renamed from: com.byazt.aj.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME, 77})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f28284a;

        /* JADX INFO: renamed from: cz */
        public JSONObject f28285cz;

        /* JADX INFO: renamed from: fo */
        public Map<String, Object> f28287fo;

        /* JADX INFO: renamed from: g */
        public JSONObject f28288g;

        /* JADX INFO: renamed from: h */
        public String f28289h;

        /* JADX INFO: renamed from: i */
        public long f28290i;

        /* JADX INFO: renamed from: ju */
        public Object f28291ju;

        /* JADX INFO: renamed from: l */
        public int f28292l;

        /* JADX INFO: renamed from: mj */
        public long f28294mj;

        /* JADX INFO: renamed from: qa */
        public String f28295qa;

        /* JADX INFO: renamed from: t */
        public String f28296t;

        /* JADX INFO: renamed from: vf */
        public String f28297vf;

        /* JADX INFO: renamed from: w */
        public String f28298w;

        /* JADX INFO: renamed from: y */
        public JSONObject f28299y;

        /* JADX INFO: renamed from: z */
        public List<String> f28300z;

        /* JADX INFO: renamed from: dt */
        public boolean f28286dt = false;

        /* JADX INFO: renamed from: lg */
        public boolean f28293lg = false;

        /* JADX INFO: renamed from: vf */
        public vf m26811vf(boolean z) {
            this.f28293lg = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26808vf(String str) {
            this.f28284a = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m26800a(String str) {
            this.f28296t = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26806vf(long j) {
            this.f28290i = j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m26799a(long j) {
            this.f28294mj = j;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m26804t(String str) {
            this.f28298w = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m26802a(boolean z) {
            this.f28286dt = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26810vf(JSONObject jSONObject) {
            this.f28299y = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m26801a(JSONObject jSONObject) {
            this.f28288g = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26809vf(List<String> list) {
            this.f28300z = list;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26805vf(int i) {
            this.f28292l = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26807vf(Object obj) {
            this.f28291ju = obj;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m26803dt(String str) {
            this.f28289h = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C6985t m26812vf() {
            if (TextUtils.isEmpty(this.f28297vf)) {
                this.f28297vf = BaseConstants.CATEGORY_UMENG;
            }
            JSONObject jSONObject = new JSONObject();
            if (this.f28299y == null) {
                this.f28299y = new JSONObject();
            }
            try {
                Map<String, Object> map = this.f28287fo;
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : this.f28287fo.entrySet()) {
                        if (!this.f28299y.has(entry.getKey())) {
                            this.f28299y.putOpt(entry.getKey(), entry.getValue());
                        }
                    }
                }
                if (this.f28293lg) {
                    this.f28295qa = this.f28296t;
                    JSONObject jSONObject2 = new JSONObject();
                    this.f28285cz = jSONObject2;
                    if (this.f28286dt) {
                        jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, this.f28299y.toString());
                    } else {
                        Iterator<String> itKeys = this.f28299y.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            this.f28285cz.put(next, this.f28299y.get(next));
                        }
                    }
                    this.f28285cz.put("category", this.f28297vf);
                    this.f28285cz.put("tag", this.f28284a);
                    this.f28285cz.put("value", this.f28290i);
                    this.f28285cz.put("ext_value", this.f28294mj);
                    if (!TextUtils.isEmpty(this.f28289h)) {
                        this.f28285cz.put("refer", this.f28289h);
                    }
                    JSONObject jSONObject3 = this.f28288g;
                    if (jSONObject3 != null) {
                        this.f28285cz = C8991a.m42083vf(jSONObject3, this.f28285cz);
                    }
                    if (this.f28286dt) {
                        if (!this.f28285cz.has("log_extra") && !TextUtils.isEmpty(this.f28298w)) {
                            this.f28285cz.put("log_extra", this.f28298w);
                        }
                        this.f28285cz.put(BaseConstants.EVENT_LABEL_IS_AD_EVENT, "1");
                    }
                }
                if (this.f28286dt) {
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, this.f28299y.toString());
                    if (!jSONObject.has("log_extra") && !TextUtils.isEmpty(this.f28298w)) {
                        jSONObject.put("log_extra", this.f28298w);
                    }
                    jSONObject.put(BaseConstants.EVENT_LABEL_IS_AD_EVENT, "1");
                } else {
                    jSONObject.put("extra", this.f28299y);
                }
                if (!TextUtils.isEmpty(this.f28289h)) {
                    jSONObject.putOpt("refer", this.f28289h);
                }
                JSONObject jSONObject4 = this.f28288g;
                if (jSONObject4 != null) {
                    jSONObject = C8991a.m42083vf(jSONObject4, jSONObject);
                }
                this.f28299y = jSONObject;
            } catch (Exception e) {
                C7321l.m30795c().mo30835vf(e, "DownloadEventModel build");
            }
            return new C6985t(this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m26779vf() {
        return this.f28280vf;
    }

    /* JADX INFO: renamed from: a */
    public String m26768a() {
        return this.f28268a;
    }

    /* JADX INFO: renamed from: t */
    public String m26778t() {
        return this.f28279t;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m26769dt() {
        return this.f28269dt;
    }

    /* JADX INFO: renamed from: i */
    public long m26773i() {
        return this.f28273i;
    }

    /* JADX INFO: renamed from: w */
    public String m26780w() {
        return this.f28281w;
    }

    /* JADX INFO: renamed from: mj */
    public long m26777mj() {
        return this.f28277mj;
    }

    /* JADX INFO: renamed from: y */
    public JSONObject m26781y() {
        return this.f28282y;
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m26771g() {
        return this.f28271g;
    }

    /* JADX INFO: renamed from: fo */
    public List<String> m26770fo() {
        return this.f28270fo;
    }

    /* JADX INFO: renamed from: z */
    public int m26782z() {
        return this.f28283z;
    }

    /* JADX INFO: renamed from: l */
    public Object m26775l() {
        return this.f28275l;
    }

    /* JADX INFO: renamed from: ju */
    public boolean m26774ju() {
        return this.f28272h;
    }

    /* JADX INFO: renamed from: h */
    public String m26772h() {
        return this.f28276lg;
    }

    /* JADX INFO: renamed from: lg */
    public JSONObject m26776lg() {
        return this.f28278qa;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("category: ");
        sb.append(this.f28280vf);
        sb.append("\ttag: ");
        sb.append(this.f28268a);
        sb.append("\tlabel: ");
        sb.append(this.f28279t);
        sb.append("\nisAd: ");
        sb.append(this.f28269dt);
        sb.append("\tadId: ");
        sb.append(this.f28273i);
        sb.append("\tlogExtra: ");
        sb.append(this.f28281w);
        sb.append("\textValue: ");
        sb.append(this.f28277mj);
        sb.append("\nextJson: ");
        sb.append(this.f28282y);
        sb.append("\nparamsJson: ");
        sb.append(this.f28271g);
        sb.append("\nclickTrackUrl: ");
        List<String> list = this.f28270fo;
        sb.append(list != null ? list.toString() : "");
        sb.append("\teventSource: ");
        sb.append(this.f28283z);
        sb.append("\textraObject: ");
        Object obj = this.f28275l;
        sb.append(obj != null ? obj.toString() : "");
        sb.append("\nisV3: ");
        sb.append(this.f28272h);
        sb.append("\tV3EventName: ");
        sb.append(this.f28276lg);
        sb.append("\tV3EventParams: ");
        JSONObject jSONObject = this.f28278qa;
        sb.append(jSONObject != null ? jSONObject.toString() : "");
        return sb.toString();
    }
}
