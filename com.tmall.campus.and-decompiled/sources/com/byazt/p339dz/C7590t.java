package com.byazt.p339dz;

import android.os.Bundle;
import android.view.View;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7077g;
import com.byazt.p271az.C7088k;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8570i;
import com.byazt.p468js.C8573vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11112ab;
import com.byazt.wwl.C10582vf;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.dz.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 153, 15})
public class C7590t {

    /* JADX INFO: renamed from: a */
    public C7088k f32285a;

    /* JADX INFO: renamed from: dt */
    public boolean f32286dt = false;

    /* JADX INFO: renamed from: i */
    public View f32287i;

    /* JADX INFO: renamed from: t */
    public String f32288t;

    /* JADX INFO: renamed from: vf */
    public final TTBaseVideoActivity f32289vf;

    /* JADX INFO: renamed from: w */
    public C8570i f32290w;

    public C7590t(TTBaseVideoActivity tTBaseVideoActivity) {
        this.f32289vf = tTBaseVideoActivity;
    }

    /* JADX INFO: renamed from: vf */
    public void m32571vf(C7088k c7088k, String str, View view) {
        if (this.f32286dt) {
            return;
        }
        this.f32286dt = true;
        this.f32285a = c7088k;
        this.f32288t = str;
        this.f32287i = view;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m32567vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            if (this.f32289vf.m35871b() != null) {
                jSONObject.put("reward_full_scene_type", this.f32289vf.m35871b().mo30347n());
                this.f32289vf.m35871b().mo30355vf(jSONObject);
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public void m32574vf(Map<String, Object> map) {
        if (map == null || this.f32289vf.m35871b() == null) {
            return;
        }
        map.put("reward_full_scene_type", Integer.valueOf(this.f32289vf.m35871b().mo30347n()));
        this.f32289vf.m35871b().mo30354vf(map);
    }

    /* JADX INFO: renamed from: vf */
    public void m32568vf() {
        final JSONObject jSONObjectM32567vf = m32567vf(new JSONObject());
        C8567dt.m39492vf(this.f32285a, this.f32288t, "skip", new InterfaceC10342vf() { // from class: com.byazt.dz.t.1
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                C10582vf.m51640vf(jSONObjectM32567vf, C7590t.this.f32285a);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObjectM32567vf);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m32563a() {
        final JSONObject jSONObjectM32567vf = m32567vf(new JSONObject());
        C8567dt.m39492vf(this.f32285a, this.f32288t, "skip_endcard", new InterfaceC10342vf() { // from class: com.byazt.dz.t.2
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                C10582vf.m51640vf(jSONObjectM32567vf, C7590t.this.f32285a);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObjectM32567vf);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m32566t() {
        final JSONObject jSONObjectM32567vf = m32567vf(new JSONObject());
        C8567dt.m39492vf(this.f32285a, this.f32288t, "reward_arrived_begin", new InterfaceC10342vf() { // from class: com.byazt.dz.t.3
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                C10582vf.m51640vf(jSONObjectM32567vf, C7590t.this.f32285a);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObjectM32567vf);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m32569vf(Bundle bundle) {
        int i = bundle.getInt("callback_extra_key_reward_type");
        boolean z = bundle.getBoolean("callback_extra_key_reward_valid");
        int i2 = bundle.getInt("callback_extra_key_error_code");
        String string = bundle.getString("callback_extra_key_error_msg");
        boolean z2 = bundle.getBoolean("callback_extra_key_is_server_verify");
        String str = z ? "reward_arrived_success" : "reward_arrived_failed";
        final JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("isRewardVerify", z);
            jSONObject2.put("isServerCallback", z2);
            jSONObject2.put(MediationConstant.KEY_REWARD_TYPE, i);
            jSONObject2.put("errorCode", i2);
            jSONObject2.put(MediationConstant.KEY_ERROR_MSG, string);
            jSONObject.put("reward_data_bundle", jSONObject2);
        } catch (Exception e) {
            C8826qa.m41125dt("RewardFullEventManager", e.getMessage());
        }
        C8567dt.m39492vf(this.f32285a, this.f32288t, str, new InterfaceC10342vf() { // from class: com.byazt.dz.t.4
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject3) throws JSONException {
                C10582vf.m51640vf(jSONObject, C7590t.this.f32285a);
                jSONObject3.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, C7590t.this.m32567vf(jSONObject));
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m32572vf(String str, int i, String str2) {
        final JSONObject jSONObjectM32567vf = m32567vf(new JSONObject());
        try {
            jSONObjectM32567vf.put("dialog_type", i);
            jSONObjectM32567vf.put("template_url", str2);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C8567dt.m39492vf(this.f32285a, this.f32288t, str, new InterfaceC10342vf() { // from class: com.byazt.dz.t.5
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                C10582vf.m51640vf(jSONObjectM32567vf, C7590t.this.f32285a);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, C7590t.this.m32567vf(jSONObjectM32567vf));
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m32575vf(boolean z, int i, long j) {
        new C8573vf.vf().m39622i(this.f32285a.mo28171dt()).m39625vf(this.f32288t).m39620a(z ? "scroll_up" : "scroll_down").m39621dt(this.f32285a.mo28488w_()).m39627vf(new vf(i, j, m32567vf(new JSONObject())));
    }

    /* JADX INFO: renamed from: com.byazt.dz.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 153, 77})
    public static class vf implements InterfaceC10342vf {

        /* JADX INFO: renamed from: a */
        public final long f32301a;

        /* JADX INFO: renamed from: t */
        public final JSONObject f32302t;

        /* JADX INFO: renamed from: vf */
        public final int f32303vf;

        public vf(int i, long j, JSONObject jSONObject) {
            this.f32303vf = i;
            this.f32301a = j;
            this.f32302t = jSONObject;
        }

        @Override // com.byazt.p721vl.InterfaceC10342vf
        public void onSend(JSONObject jSONObject) throws JSONException {
            JSONObject jSONObject2 = this.f32302t;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put("group_pos", this.f32303vf);
            jSONObject2.put("duration", this.f32301a);
            jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32570vf(View view, C7076fo c7076fo) {
        try {
            m32559a(view, c7076fo);
        } catch (Exception e) {
            C8826qa.m41125dt("RewardFullEventManager", "onClickReport error :" + e.getMessage());
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: a */
    private void m32559a(View view, C7076fo c7076fo) {
        if (view == null) {
            return;
        }
        if (view.getId() == 2114387609) {
            m32573vf("click_play_star_level", (JSONObject) null);
        } else if (view.getId() == 2114387630) {
            m32573vf("click_play_star_nums", (JSONObject) null);
        } else if (view.getId() == 2114387875) {
            m32573vf("click_play_source", (JSONObject) null);
        } else if (view.getId() == 2114387793) {
            m32573vf("click_play_logo", (JSONObject) null);
        } else if (view.getId() == 2114387649 || view.getId() == 2114387925 || view.getId() == 2114387964) {
            m32573vf("click_start_play_bar", m32564dt());
        } else if (view.getId() == 2114387642) {
            m32573vf("click_video", m32564dt());
        } else if (view.getId() == 2114387864) {
            m32573vf("fallback_endcard_click", m32564dt());
        }
        m32560t(view, c7076fo);
    }

    @DungeonFlag
    /* JADX INFO: renamed from: t */
    private void m32560t(View view, C7076fo c7076fo) {
        if (m32562w() || this.f32285a == null || view == null) {
            return;
        }
        if (view.getId() == 2114387609 || view.getId() == 2114387630 || view.getId() == 2114387875 || view.getId() == 2114387793 || view.getId() == 2114387649 || view.getId() == 2114387925 || view.getId() == 2114387964 || view.getId() == 2114387830 || view.getId() == 2114387642 || view.getId() == 2114387864) {
            int displayDpi = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDisplayDpi();
            C8567dt.m39506vf("click_other", this.f32285a, new C7077g.vf().m27957w(c7076fo.m27862cz()).m27940i(c7076fo.m27873jq()).m27935dt(c7076fo.m27887tn()).m27944t(c7076fo.m27860c()).m27932a(System.currentTimeMillis()).m27951vf(0L).m27934a(C11112ab.m54287vf(this.f32287i)).m27955vf(C11112ab.m54287vf((View) null)).m27947t(C11112ab.m54260t(this.f32287i)).m27938dt(C11112ab.m54260t((View) null)).m27936dt(c7076fo.m27871i()).m27941i(c7076fo.m27897w()).m27958w(c7076fo.m27877mj()).m27952vf(c7076fo.m27874ju()).m27945t(C9420y.m44864qa().m44872a() ? 1 : 2).m27931a(displayDpi).m27949vf(C11112ab.m54288w(C9390c.getContext())).m27930a(C11112ab.m54251mj(C9390c.getContext())).m27950vf(C10635y.m51835a(this.f32285a)).m27956vf(), this.f32288t, true, this.f32289vf.m35901k(), -1, false, c7076fo.m27896vf());
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: dt */
    public JSONObject m32564dt() {
        try {
            long jM32631h = this.f32289vf.m35895if().m32631h();
            int iM32636lg = this.f32289vf.m35895if().m32636lg();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", jM32631h);
                jSONObject.put("percent", iM32636lg);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32573vf(String str, JSONObject jSONObject) {
        C7088k c7088k = this.f32285a;
        String str2 = this.f32288t;
        if (!this.f32289vf.mo35951ww()) {
            jSONObject = null;
        }
        C8567dt.m39496vf(c7088k, str2, str, jSONObject);
    }

    /* JADX INFO: renamed from: w */
    private boolean m32562w() {
        C7088k c7088k = this.f32285a;
        return c7088k == null || C7063c.m27644z(c7088k) != 1;
    }

    /* JADX INFO: renamed from: i */
    public C8570i m32565i() {
        if (this.f32290w == null) {
            this.f32290w = new C8570i(this.f32285a, this.f32288t);
        }
        return this.f32290w;
    }
}
