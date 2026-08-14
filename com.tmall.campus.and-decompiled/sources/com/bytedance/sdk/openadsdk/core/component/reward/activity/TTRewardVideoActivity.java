package com.bytedance.sdk.openadsdk.core.component.reward.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.byazt.ckr.C7389w;
import com.byazt.dif.C7519vf;
import com.byazt.kql.C8687mj;
import com.byazt.mad.C8890a;
import com.byazt.mcc.C8906vf;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7110s;
import com.byazt.p271az.C7115tn;
import com.byazt.p271az.C7116u;
import com.byazt.p271az.C7127yq;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p339dz.C7589i;
import com.byazt.p376ft.InterfaceC7879t;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p487kp.C8677i;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p530mv.C8998vf;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9394e;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11117e;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.component.sdk.annotation.HungeonFlag;
import com.taobao.login4android.constants.LoginConstants;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {

    /* JADX INFO: renamed from: d */
    private String f52237d;

    /* JADX INFO: renamed from: dh */
    private String f52239dh;

    /* JADX INFO: renamed from: gq */
    private InterfaceC7879t f52240gq;

    /* JADX INFO: renamed from: hz */
    private String f52242hz;

    /* JADX INFO: renamed from: kn */
    private int f52243kn;

    /* JADX INFO: renamed from: or */
    private String f52245or;

    /* JADX INFO: renamed from: xp */
    private final int f52248xp = 10111;

    /* JADX INFO: renamed from: tc */
    private final int f52246tc = 10112;

    /* JADX INFO: renamed from: dg */
    private final int f52238dg = 10113;

    /* JADX INFO: renamed from: ls */
    private final int f52244ls = 10114;

    /* JADX INFO: renamed from: x */
    private final int f52247x = 10115;

    /* JADX INFO: renamed from: yf */
    private final int f52249yf = 10116;

    /* JADX INFO: renamed from: gt */
    private final AtomicBoolean f52241gt = new AtomicBoolean();

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: ww */
    public boolean mo35951ww() {
        return true;
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (C7116u.m28873cz(this.f37357fj)) {
            this.f34669mp.m30459t(C7389w.f31114a);
            C7389w.f31117t = false;
            C7389w.f31114a = 0;
            C7389w.f31118vf = this.f34669mp.m30442f();
            mo35925t(0);
        }
        if (C7116u.m28894tn(this.f37357fj) && C7389w.f31115dt) {
            m55615gt();
            mo35880dt(4);
        }
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: vf */
    public String mo35932vf() {
        return this.f52242hz;
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: dt */
    public void mo35879dt() {
        InterfaceC7879t interfaceC7879t = new InterfaceC7879t() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.1
            @Override // com.byazt.p376ft.InterfaceC7879t
            /* JADX INFO: renamed from: vf */
            public void mo34809vf(String str, String str2) {
                if (TTRewardVideoActivity.this.f37357fj != null) {
                    String strMo28151cp = TTRewardVideoActivity.this.f37357fj.mo28151cp();
                    if (TextUtils.equals("show", str) && TextUtils.equals(str2, strMo28151cp)) {
                        TTRewardVideoActivity.this.f52241gt.set(true);
                    }
                }
            }
        };
        this.f52240gq = interfaceC7879t;
        C8998vf.m42110vf(interfaceC7879t);
        super.mo35879dt();
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: vf */
    public void mo35940vf(Intent intent) {
        super.mo35940vf(intent);
        if (intent == null) {
            return;
        }
        this.f52237d = intent.getStringExtra("media_extra");
        this.f52245or = intent.getStringExtra("user_id");
        this.f52239dh = intent.getStringExtra("reward_name");
        this.f52242hz = intent.getStringExtra("userData");
        this.f52243kn = intent.getIntExtra("reward_amount", 0);
        this.f34641dd.mo36133vf(intent.getBooleanExtra("is_play_again", false));
        this.f34641dd.mo36131vf(intent.getIntExtra("play_again_count", 0));
        this.f34641dd.mo36123a(intent.getBooleanExtra("custom_play_again", false));
        this.f34641dd.mo36121a(intent.getIntExtra("source_rit_id", 0));
        this.f34641dd.mo36132vf(intent.getStringExtra("reward_again_name"));
        this.f34641dd.mo36122a(intent.getStringExtra("reward_again_amount"));
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: vf */
    public boolean mo35947vf(Bundle bundle) {
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        interfaceC10751tM44356vf.put("is_reward_deep_link_to_live", false);
        interfaceC10751tM44356vf.put("click_to_live_duration", System.currentTimeMillis());
        return super.mo35947vf(bundle);
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: c */
    public void mo35873c() {
        super.mo35873c();
        m55627yf();
    }

    /* JADX INFO: renamed from: yf */
    public void m55627yf() {
        if (C7110s.m28771a(mo35951ww(), this.f37357fj, true)) {
            if (this.f34633au.mo47282vf() > this.f34669mp.m30435ab()) {
                this.f34633au.mo47288vf(false);
            }
            int iMax = Math.max(this.f34669mp.m30469w(true) - this.f34633au.mo47282vf(), 0);
            int iM30469w = this.f34669mp.m30469w(false) - this.f34633au.mo47282vf();
            if (this.f34669mp.mo30328y(false)) {
                iM30469w = Math.max(0, iM30469w - iMax);
            }
            if (this.f34644dt.containsKey(0)) {
                iMax = 999;
                iM30469w = 999;
            }
            m35960z(iM30469w);
            m35903l(iMax);
            if (this.f34644dt.containsKey(0)) {
                m55620t(0, true);
            }
            m35906ls();
        }
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: mg */
    public int mo35908mg() {
        if (this.f52243kn != 0 && !TextUtils.isEmpty(this.f52239dh)) {
            return this.f52243kn;
        }
        if (C7116u.m28866a(this.f37357fj) == 0 || TextUtils.isEmpty(C7116u.m28897vf(this.f37357fj))) {
            return 0;
        }
        return C7116u.m28866a(this.f37357fj);
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: gn */
    public String mo35890gn() {
        if (this.f52243kn != 0 && !TextUtils.isEmpty(this.f52239dh)) {
            return this.f52239dh;
        }
        if (C7116u.m28866a(this.f37357fj) != 0 && !TextUtils.isEmpty(C7116u.m28897vf(this.f37357fj))) {
            return C7116u.m28897vf(this.f37357fj);
        }
        return "";
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: n */
    public String mo35912n() {
        if (this.f34641dd.mo36134vf() && !TextUtils.isEmpty(this.f34641dd.mo36127mj()) && !TextUtils.isEmpty(this.f34641dd.mo36135w())) {
            return this.f34641dd.mo36127mj();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(mo35908mg());
        return sb.toString();
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: r */
    public String mo35921r() {
        if (this.f34641dd.mo36134vf() && !TextUtils.isEmpty(this.f34641dd.mo36127mj()) && !TextUtils.isEmpty(this.f34641dd.mo36135w())) {
            return this.f34641dd.mo36135w();
        }
        return mo35890gn();
    }

    /* JADX INFO: renamed from: or */
    private void m55618or() {
        C8677i c8677i;
        if (C7116u.m28885mj(this.f37357fj) && this.f34696xj.m32622c() >= C7116u.m28876fo(this.f37357fj)) {
            if (this.f34669mp.m30452mj() && (c8677i = this.f34667mg) != null && c8677i.m40174g() == 0) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("toast_text", C7116u.m28877g(this.f37357fj));
                    this.f34667mg.m40192vf(LoginConstants.SHOW_TOAST, jSONObject);
                    return;
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                    return;
                }
            }
            C11112ab.m54268vf(this.f34647f, C7116u.m28877g(this.f37357fj), 0);
        }
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: oi */
    public void mo35914oi() {
        super.mo35914oi();
        if (C7116u.m28873cz(this.f37357fj) || this.f34682r.m32474gn() || C7115tn.m28849dt(this.f37357fj)) {
            return;
        }
        if (this.f34696xj.m32640n()) {
            this.f34672n.m32556vf(false, null, null, true, true);
            return;
        }
        int iM30469w = this.f34669mp.m30469w(true);
        int iM30469w2 = this.f34669mp.m30469w(C7110s.m28771a(mo35951ww(), this.f37357fj, true));
        String str = "已领取奖励";
        if (m55626d() || this.f34669mp.mo30447jq()) {
            C7589i c7589i = this.f34672n;
            if (iM30469w2 > 0) {
                str = iM30469w2 + "s";
            }
            c7589i.m32556vf(false, str, "跳过", false, true);
        } else {
            C7589i c7589i2 = this.f34672n;
            if (iM30469w2 > 0) {
                str = iM30469w2 + "s";
            }
            c7589i2.m32556vf(false, str, null, false, false);
        }
        this.f34669mp.m30434a(iM30469w);
    }

    /* JADX INFO: renamed from: d */
    public boolean m55626d() {
        return Math.round(((float) (this.f34696xj.m32637mg() + (((long) this.f34669mp.m30471yq()) * 1000))) / 1000.0f) >= this.f34669mp.m30441em();
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    @HungeonFlag
    @DungeonFlag
    /* JADX INFO: renamed from: t */
    public void mo35925t(int i) {
        if (i != 0) {
            mo35880dt(i);
            return;
        }
        if (this.f34669mp.m30435ab() > 0) {
            return;
        }
        if ((!C7116u.m28893td(this.f37357fj) || this.f34692w.get()) && this.f34669mp.mo30379s()) {
            mo35880dt(i);
        }
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    @HungeonFlag
    @DungeonFlag
    /* JADX INFO: renamed from: dt */
    public void mo35880dt(final int i) {
        if (!this.f34681qa.getAndSet(true)) {
            this.f34641dd.mo36125dt();
        }
        if (this.f34644dt.containsKey(Integer.valueOf(i))) {
            return;
        }
        this.f34644dt.put(Integer.valueOf(i), Boolean.TRUE);
        this.f34632ab.m32566t();
        boolean z = !C7116u.m28888pw(this.f37357fj);
        final int iMo35908mg = mo35908mg();
        final String strMo35890gn = mo35890gn();
        int iM55616hz = m55616hz();
        boolean z2 = iM55616hz == 0;
        C8826qa.m41136vf("GROMORE_SS_REWARD_VERIFY", "sh ——》 isValid: " + z2 + ", direct: " + z + ", errCode: " + iM55616hz);
        if (!z2 || z) {
            m55621t(m55622vf(i, z2, iM55616hz, "reward failed", iMo35908mg, strMo35890gn, false));
            m55620t(i, z2);
        } else {
            m55620t(i, true);
            C9390c.m44358vf().mo44465vf(m55611a(i, true), new InterfaceC9408p.i() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.2
                @Override // com.byazt.p575oy.InterfaceC9408p.i
                /* JADX INFO: renamed from: vf */
                public void mo44701vf(int i2, String str) {
                    TTRewardVideoActivity.this.m55621t(TTRewardVideoActivity.this.m55622vf(i, false, i2, str, iMo35908mg, strMo35890gn, false));
                }

                @Override // com.byazt.p575oy.InterfaceC9408p.i
                /* JADX INFO: renamed from: vf */
                public void mo44702vf(C9394e.dt dtVar) {
                    int iM27741vf = dtVar.f41728t.m27741vf();
                    String strM27738a = dtVar.f41728t.m27738a();
                    TTRewardVideoActivity.this.m55621t(dtVar.f41727a ? TTRewardVideoActivity.this.m55622vf(i, true, 10111, "reward failed", iM27741vf, strM27738a, true) : TTRewardVideoActivity.this.m55622vf(i, false, 10112, "server refuse", iM27741vf, strM27738a, true));
                }
            });
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: a */
    private JSONObject m55611a(int i, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oversea_version_type", 0);
            jSONObject.put("reward_name", mo35890gn());
            jSONObject.put("reward_amount", mo35908mg());
            jSONObject.put("network", C8816jq.m41020t(C9390c.getContext()));
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, C9414td.f41932i);
            jSONObject.put(C3722b.f5206b, ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getWebViewUA(false));
            jSONObject.put("extra", this.f37357fj.mo28351q_());
            jSONObject.put("media_extra", this.f52237d);
            jSONObject.put("video_duration", this.f34696xj.m32650td());
            jSONObject.put("play_start_ts", this.f34701yq);
            jSONObject.put("play_end_ts", System.currentTimeMillis() / 1000);
            jSONObject.put("duration", this.f34696xj.m32622c());
            jSONObject.put("user_id", this.f52245or);
            jSONObject.put("trans_id", UUID.randomUUID().toString().replace("-", ""));
            jSONObject.put("reward_type", i);
            jSONObject.putOpt("rs_info", m55613dh());
            if (C7116u.m28874dt(this.f37357fj)) {
                jSONObject.put("show_result", z ? 1 : 0);
            }
            C8890a.m41316vf(jSONObject);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: dh */
    private Object m55613dh() {
        Map<String, Object> mapM28372rm;
        C7088k c7088k = this.f37357fj;
        if (c7088k == null || (mapM28372rm = c7088k.m28372rm()) == null || !mapM28372rm.containsKey("rs_info")) {
            return null;
        }
        return mapM28372rm.get("rs_info");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    public Bundle m55622vf(int i, boolean z, int i2, String str, int i3, String str2, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("callback_extra_key_reward_valid", z);
        bundle.putInt("callback_extra_key_reward_type", i);
        bundle.putInt("callback_extra_key_reward_amount", i3);
        bundle.putString("callback_extra_key_reward_name", str2);
        bundle.putFloat("callback_extra_key_reward_propose", C7116u.m28895vf(this.f37357fj, i));
        bundle.putBoolean("callback_extra_key_is_server_verify", z2);
        if (!z) {
            bundle.putInt("callback_extra_key_error_code", i2);
            bundle.putString("callback_extra_key_error_msg", str);
        }
        if (i == 0 && C7116u.m28885mj(this.f37357fj) && this.f34696xj.m32622c() >= C7116u.m28876fo(this.f37357fj)) {
            bundle.putBoolean("callback_extra_key_video_complete_reward", true);
        }
        return bundle;
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: y */
    public void mo35956y(int i) {
        if (!this.f34644dt.containsKey(0)) {
            this.f34631a.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    C8820mg.m41054vf(TTRewardVideoActivity.this.f34647f, "当前不满足条件，下次记得看完视频哦～", 1);
                }
            });
        } else if (C7086jr.m28091vf(this.f37357fj)) {
            this.f34631a.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.4
                @Override // java.lang.Runnable
                public void run() {
                    C8820mg.m41054vf(TTRewardVideoActivity.this.f34647f, "非常抱歉，当前不支持再看一个", 1);
                }
            });
        } else {
            this.f34641dd.mo36130t(i);
        }
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: a */
    public void mo35861a() {
        if (!this.f34633au.mo47279i() && this.f34644dt.containsKey(0) && this.f34641dd.mo36130t(2)) {
            return;
        }
        super.mo35861a();
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: td */
    public void mo35929td() {
        if (this.f34685t.getAndSet(true) || this.f34641dd.mo36134vf()) {
            return;
        }
        C8906vf c8906vf = this.f34634b;
        if ((c8906vf == null || !c8906vf.m41581t()) && !C7110s.m28771a(mo35951ww(), this.f37357fj, true)) {
            mo35944vf("onAdClose", (Bundle) null);
        }
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity, com.byazt.p452iz.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        InterfaceC7879t interfaceC7879t;
        super.onDestroy();
        this.f34641dd.mo36128t();
        List<InterfaceC7879t> listM42108vf = C8998vf.m42108vf();
        if (listM42108vf == null || listM42108vf.size() == 0 || (interfaceC7879t = this.f52240gq) == null) {
            return;
        }
        listM42108vf.remove(interfaceC7879t);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo35927t(boolean z) {
        int i;
        if (!this.f34678p) {
            i = z ? 0 : -1;
        } else if (C9390c.m44357a().m52335ni() == 1) {
            i = 2000;
        }
        int i2 = this.f34641dd.mo36134vf() ? -1 : i;
        if (i2 < 0 || this.f34636c.get()) {
            return;
        }
        if (i2 == 0) {
            if (this.f34636c.getAndSet(true)) {
                return;
            }
            C8687mj.m40272vf().m40283vf(this.f37357fj, String.valueOf(this.f34661k));
            return;
        }
        this.f34631a.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.5
            @Override // java.lang.Runnable
            public void run() {
                if (TTRewardVideoActivity.this.f34636c.getAndSet(true)) {
                    return;
                }
                C8687mj.m40272vf().m40283vf(TTRewardVideoActivity.this.f37357fj, String.valueOf(TTRewardVideoActivity.this.f34661k));
            }
        }, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m55621t(Bundle bundle) {
        int i = bundle.getInt("callback_extra_key_reward_type");
        if (i == 0) {
            m55612a("onRewardVerify", bundle);
        }
        m55612a("onRewardArrived", bundle);
        this.f34632ab.m32569vf(bundle);
        this.f34669mp.mo30367vf(i);
    }

    /* JADX INFO: renamed from: a */
    private void m55612a(String str, Bundle bundle) {
        C7519vf.m32175vf(0, this.f34641dd.mo36134vf() ? C7127yq.m29113vf(this.f34635bp) : this.f34635bp, str, bundle);
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: vf */
    public void mo35944vf(String str, Bundle bundle) {
        m55612a(str, bundle);
    }

    /* JADX INFO: renamed from: kn */
    private boolean m55617kn() {
        if (TextUtils.isEmpty(this.f37357fj.mo28151cp())) {
            return false;
        }
        return this.f52241gt.get();
    }

    @DungeonFlag
    /* JADX INFO: renamed from: hz */
    private int m55616hz() {
        final int i = 0;
        if (C7116u.m28874dt(this.f37357fj)) {
            if (this.f34654h.get()) {
                i = 10116;
            } else if (!m55617kn()) {
                i = 10111;
            }
        }
        if (C9390c.m44357a().m52336nn() == 0) {
            return i;
        }
        boolean zM54335y = C11117e.m54335y();
        int iM54323vf = C11117e.m54323vf(this.f37357fj.m28273kl() + "_" + this.f37357fj.m28527yu());
        if (zM54335y) {
            i = 10115;
        } else if (iM54323vf == C11117e.f50970a) {
            i = 10114;
        } else if (iM54323vf == C11117e.f50973t) {
            i = 10113;
        }
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.6
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a<C10935a> c10935aM53374a = C10935a.m53374a();
                c10935aM53374a.m53397vf("armor_reward");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errorCode", i);
                c10935aM53374a.m53378a(jSONObject.toString());
                return c10935aM53374a;
            }
        }, "armor_reward");
        return i;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.f34682r.m32513xj()) {
            return;
        }
        this.f34669mp.mo30368vf(i, i2, intent);
    }

    /* JADX INFO: renamed from: t */
    private void m55620t(int i, boolean z) {
        if (i == 0) {
            this.f34667mg.m40175h();
            this.f34679po.m32522a(z);
            m55618or();
        }
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: e */
    public boolean mo35882e() {
        return super.mo35882e() || this.f34641dd.mo36126i();
    }

    /* JADX INFO: renamed from: gt */
    private void m55615gt() {
        this.f34667mg.m40192vf("cancelClickLandingRewardTip", (JSONObject) null);
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: yz */
    public boolean mo35958yz() {
        return this.f34641dd.mo36134vf() || this.f34633au.mo47277dt();
    }
}
