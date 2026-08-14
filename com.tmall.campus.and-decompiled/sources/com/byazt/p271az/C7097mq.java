package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.mq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 778})
public class C7097mq extends AbstractC7087ju {

    /* JADX INFO: renamed from: a */
    public int f29403a;

    /* JADX INFO: renamed from: dt */
    public String f29404dt;

    /* JADX INFO: renamed from: fo */
    public int f29405fo;

    /* JADX INFO: renamed from: g */
    public int f29406g;

    /* JADX INFO: renamed from: h */
    public int f29407h;

    /* JADX INFO: renamed from: i */
    public String f29408i;

    /* JADX INFO: renamed from: ju */
    public int f29409ju;

    /* JADX INFO: renamed from: l */
    public int f29410l;

    /* JADX INFO: renamed from: lg */
    public Map<String, C7097mq> f29411lg;

    /* JADX INFO: renamed from: mj */
    public int f29412mj;

    /* JADX INFO: renamed from: t */
    public int f29413t;

    /* JADX INFO: renamed from: w */
    public String f29414w;

    /* JADX INFO: renamed from: y */
    public int f29415y;

    /* JADX INFO: renamed from: z */
    public int f29416z;

    public C7097mq(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            return;
        }
        this.f29403a = jSONObject.optInt("render_sequence");
        this.f29413t = jSONObject.optInt("displayAreaAndroid");
        this.f29404dt = jSONObject.optString("ugen_md5");
        this.f29408i = jSONObject.optString("ugen_id");
        this.f29414w = jSONObject.optString("ugen_url");
        this.f29416z = jSONObject.optInt("if_stay_top", 0);
        this.f29412mj = jSONObject.optInt("need_backup_convert_area", 0);
        this.f29415y = jSONObject.optInt("min_height", 0);
        this.f29406g = jSONObject.optInt("min_width", 0);
        this.f29405fo = jSONObject.optInt("min_ratio", 0);
        this.f29410l = jSONObject.optInt(Constants.KEY_MODE);
        this.f29409ju = jSONObject.optInt("render_control", 0);
        this.f29407h = jSONObject.optInt("creative_type", 0);
        this.f29168vf = i;
        m28604vf(jSONObject.optJSONObject(WeexContainerFragment.KEY_CONFIG));
    }

    /* JADX INFO: renamed from: vf */
    private void m28604vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f29411lg = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject != null) {
                this.f29411lg.put(next, new C7097mq(jSONObjectOptJSONObject, 5));
            }
        }
    }

    @Override // com.byazt.p271az.AbstractC7087ju
    /* JADX INFO: renamed from: t */
    public int mo28099t() {
        return this.f29403a;
    }

    @Override // com.byazt.p271az.AbstractC7087ju
    /* JADX INFO: renamed from: dt */
    public int mo28097dt() {
        return this.f29413t;
    }

    /* JADX INFO: renamed from: w */
    public int m28610w() {
        return this.f29416z;
    }

    /* JADX INFO: renamed from: mj */
    public int m28608mj() {
        return this.f29410l;
    }

    /* JADX INFO: renamed from: y */
    public int m28611y() {
        return this.f29409ju;
    }

    /* JADX INFO: renamed from: g */
    public String m28606g() {
        return this.f29404dt;
    }

    @Override // com.byazt.p271az.AbstractC7087ju
    /* JADX INFO: renamed from: i */
    public String mo28098i() {
        return this.f29408i;
    }

    /* JADX INFO: renamed from: fo */
    public String m28605fo() {
        return this.f29414w;
    }

    /* JADX INFO: renamed from: z */
    public boolean m28612z() {
        return this.f29412mj == 1;
    }

    /* JADX INFO: renamed from: l */
    public boolean m28607l() {
        return !TextUtils.isEmpty(this.f29414w);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m28609vf(int i, int i2) {
        int iM54235dt = C11112ab.m54235dt(C9390c.getContext(), i);
        int iM54235dt2 = C11112ab.m54235dt(C9390c.getContext(), i2);
        int i3 = this.f29406g;
        if (i3 != 0 && iM54235dt < i3) {
            return false;
        }
        int i4 = this.f29415y;
        if (i4 == 0 || iM54235dt2 >= i4) {
            return iM54235dt == 0 || iM54235dt2 == 0 || ((float) iM54235dt2) / ((float) iM54235dt) >= ((float) this.f29405fo);
        }
        return false;
    }
}
