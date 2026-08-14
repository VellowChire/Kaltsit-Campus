package com.byazt.p628ri;

import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.common.p157m.C4913q;
import com.byazt.p291bw.C7302t;
import com.byazt.p315cx.C7453l;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8156t;
import com.byazt.p420hs.C8157vf;
import com.byazt.p438ik.InterfaceC8368vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p515mb.C8895t;
import com.byazt.p534mz.C9039a;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p551nt.C9221a;
import com.byazt.p551nt.C9223cp;
import com.byazt.p551nt.C9234l;
import com.byazt.p551nt.C9238n;
import com.byazt.p551nt.C9246vf;
import com.byazt.p551nt.C9248ww;
import com.byazt.p622rc.C9709a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10287a;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10338i;
import com.byazt.p809zf.C11065a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ri.vf */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_RES_FINSIH_TIME, 16})
public class C9763vf {

    /* JADX INFO: renamed from: a */
    public int f43903a;

    /* JADX INFO: renamed from: h */
    public AbstractC10288t f43908h;

    /* JADX INFO: renamed from: jq */
    public a f43910jq;

    /* JADX INFO: renamed from: ju */
    public C10105a f43911ju;

    /* JADX INFO: renamed from: lg */
    public long f43913lg;

    /* JADX INFO: renamed from: mj */
    public InterfaceC8368vf f43914mj;

    /* JADX INFO: renamed from: qa */
    public String f43915qa;

    /* JADX INFO: renamed from: t */
    public int f43916t;

    /* JADX INFO: renamed from: dt */
    public boolean f43905dt = false;

    /* JADX INFO: renamed from: i */
    public boolean f43909i = false;

    /* JADX INFO: renamed from: w */
    public long f43918w = -1;

    /* JADX INFO: renamed from: y */
    public boolean f43919y = false;

    /* JADX INFO: renamed from: g */
    public boolean f43907g = false;

    /* JADX INFO: renamed from: fo */
    public boolean f43906fo = true;

    /* JADX INFO: renamed from: z */
    public int f43920z = -1;

    /* JADX INFO: renamed from: l */
    public String f43912l = "";

    /* JADX INFO: renamed from: vf */
    public AtomicInteger f43917vf = new AtomicInteger(1);

    /* JADX INFO: renamed from: cz */
    public final InterfaceC8368vf f43904cz = new InterfaceC8368vf() { // from class: com.byazt.ri.vf.1
        @Override // com.byazt.p438ik.InterfaceC8368vf
        /* JADX INFO: renamed from: vf */
        public boolean mo31518vf() {
            return false;
        }

        @Override // com.byazt.p438ik.InterfaceC8368vf
        /* JADX INFO: renamed from: a */
        public float mo31515a() {
            if (C9763vf.this.f43911ju != null) {
                return C9763vf.this.f43911ju.mo49220td();
            }
            return 0.0f;
        }

        @Override // com.byazt.p438ik.InterfaceC8368vf
        /* JADX INFO: renamed from: t */
        public String mo31517t() {
            return C9763vf.this.f43911ju != null ? C9763vf.this.f43911ju.mo49232ww() : "";
        }

        @Override // com.byazt.p438ik.InterfaceC8368vf
        @DungeonFlag
        /* JADX INFO: renamed from: dt */
        public Map<String, Object> mo31516dt() {
            HashMap map = new HashMap();
            map.put(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, Boolean.TRUE);
            map.put("transId", C9763vf.this.f43915qa);
            map.put("reason", 0);
            map.put("gromoreExtra", (C9763vf.this.f43911ju == null || C9763vf.this.f43911ju.mo49233xj() == null) ? "" : C9763vf.this.f43911ju.mo49233xj().get("gromoreExtra"));
            map.put("errorCode", Integer.valueOf(C9763vf.this.f43920z));
            map.put(MediationConstant.KEY_ERROR_MSG, C9763vf.this.f43912l);
            C7302t c7302tM43532vf = C9234l.m43532vf(C9763vf.this.f43911ju, C9763vf.this.f43908h, true);
            map.put(MediationConstant.KEY_ADN_NAME, c7302tM43532vf != null ? c7302tM43532vf.m30580l() : "");
            map.put("ecpm", c7302tM43532vf != null ? c7302tM43532vf.m30578ju() : "");
            return map;
        }
    };

    /* JADX INFO: renamed from: com.byazt.ri.vf$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo31525vf(InterfaceC8368vf interfaceC8368vf);
    }

    public C9763vf(String str) {
        C9709a c9709aM41518vf;
        C8895t c8895tM36855a = C8155a.m36855a();
        if (c8895tM36855a != null && (c9709aM41518vf = c8895tM36855a.m41518vf(str, 7, 101)) != null) {
            this.f43903a = c9709aM41518vf.m46579bp();
            this.f43916t = c9709aM41518vf.m46625oi();
        }
        if (this.f43903a < 0) {
            this.f43903a = 15000;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m47072vf() {
        boolean z = this.f43916t == 1;
        C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- 判断是否开启了M服务端激励验证： ".concat(String.valueOf(z)));
        return z;
    }

    /* JADX INFO: renamed from: a */
    public void m47065a() {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.ri.vf.2
            @Override // java.lang.Runnable
            public void run() {
                C9763vf.this.f43909i = true;
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m47068t() {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.ri.vf.3
            @Override // java.lang.Runnable
            public void run() {
                C9763vf.this.f43905dt = true;
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m47071vf(C10105a c10105a, AbstractC10288t abstractC10288t) {
        this.f43913lg = System.currentTimeMillis();
        this.f43911ju = c10105a;
        this.f43908h = abstractC10288t;
        if (m47066dt()) {
            C8651a.m40000a("GROMORE_SS_REWARD_VERIFY", "onAdnAdShow:开启了show强校验，先不进行15s逻辑->startPreRequest");
        } else {
            m47060w();
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m47066dt() {
        AbstractC10288t abstractC10288t = this.f43908h;
        if (abstractC10288t != null && abstractC10288t.getMediaExtraInfo() != null) {
            Map<String, Object> mediaExtraInfo = this.f43908h.getMediaExtraInfo();
            if (!m47073vf(mediaExtraInfo.get("isPangle"))) {
                return false;
            }
            Object obj = mediaExtraInfo.get("isRDEnable");
            if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m47073vf(Object obj) {
        if (MediationConstant.ADN_PANGLE.equals(this.f43908h.getAdnName())) {
            return true;
        }
        return (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
    }

    /* JADX INFO: renamed from: vf */
    public void m47069vf(InterfaceC8368vf interfaceC8368vf, AbstractC10288t abstractC10288t) {
        if (m47066dt() && interfaceC8368vf != null && !interfaceC8368vf.mo31518vf()) {
            HashMap map = new HashMap();
            map.put(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, Boolean.TRUE);
            map.put("transId", this.f43915qa);
            map.put("reason", 0);
            C10105a c10105a = this.f43911ju;
            Object obj = "";
            if (c10105a != null && c10105a.mo49233xj() != null) {
                obj = this.f43911ju.mo49233xj().get("gromoreExtra");
            }
            map.put("gromoreExtra", obj);
            map.put("errorCode", Integer.valueOf(C4913q.f15308n));
            map.put(MediationConstant.KEY_ERROR_MSG, "ADN 回调 rewardVerify:false");
            InterfaceC8368vf interfaceC8368vfM31497vf = C7453l.m31497vf(this.f43911ju, interfaceC8368vf, abstractC10288t, map);
            a aVar = this.f43910jq;
            if (aVar == null || this.f43907g) {
                return;
            }
            this.f43907g = true;
            aVar.mo31525vf(interfaceC8368vfM31497vf);
            return;
        }
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.ri.vf.4
            @Override // java.lang.Runnable
            public void run() {
                if (!C9763vf.this.f43905dt) {
                    C9763vf.this.f43919y = true;
                    if (C9763vf.this.f43914mj != null) {
                        if (C9763vf.this.f43910jq == null || C9763vf.this.f43907g) {
                            return;
                        }
                        C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来，已经有结果，直接给开发者回调");
                        C9763vf.this.f43907g = true;
                        C9763vf.this.f43910jq.mo31525vf(C9763vf.this.f43914mj);
                        return;
                    }
                    if (C9763vf.this.f43918w == -1) {
                        C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来，先进来发起请求");
                        C9763vf.this.f43918w = SystemClock.elapsedRealtime();
                        if (C9763vf.this.f43906fo) {
                            C9763vf.this.m47047mj();
                        } else {
                            C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来准备请求，但是不能重试");
                        }
                    } else if (SystemClock.elapsedRealtime() - C9763vf.this.f43918w > 2000) {
                        C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来，后进来但大于2s，发起请求");
                        if (C9763vf.this.f43906fo) {
                            C9763vf.this.m47047mj();
                        } else {
                            C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来准备请求，但是不能重试");
                        }
                    }
                    C8653i.m40031vf(new Runnable() { // from class: com.byazt.ri.vf.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (!C9763vf.this.f43905dt) {
                                if (C9763vf.this.f43910jq == null || C9763vf.this.f43907g) {
                                    return;
                                }
                                C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调兜底进来，给开发者verify回调");
                                C9763vf.this.f43907g = true;
                                C9763vf.this.f43910jq.mo31525vf(C9763vf.this.f43914mj != null ? C9763vf.this.f43914mj : C9763vf.this.f43904cz);
                                return;
                            }
                            C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调兜底进来，已经destroy了, 直接return");
                        }
                    }, C3774b.f5560a);
                    return;
                }
                C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来，已经destroy, 直接return");
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public void m47067i() {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.ri.vf.5
            @Override // java.lang.Runnable
            public void run() {
                if (!C9763vf.this.f43905dt) {
                    if (C9763vf.this.f43914mj != null || C9763vf.this.f43907g) {
                        StringBuilder sb = new StringBuilder("--==-- complete回调进来，已经有响应(");
                        sb.append(C9763vf.this.f43914mj != null);
                        sb.append(")或已经给出开发者回调(");
                        sb.append(C9763vf.this.f43907g);
                        sb.append("), 直接return");
                        C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", sb.toString());
                        return;
                    }
                    if (C9763vf.this.f43918w == -1) {
                        C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来，先进来发起请求");
                        C9763vf.this.f43918w = SystemClock.elapsedRealtime();
                        if (C9763vf.this.f43906fo) {
                            C9763vf.this.m47047mj();
                            return;
                        } else {
                            C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来准备请求，但是不能重试");
                            return;
                        }
                    }
                    if (SystemClock.elapsedRealtime() - C9763vf.this.f43918w > 2000) {
                        C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来，后进来但大于2s，发起请求");
                        if (C9763vf.this.f43906fo) {
                            C9763vf.this.m47047mj();
                            return;
                        } else {
                            C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来准备请求，但是不能重试");
                            return;
                        }
                    }
                    return;
                }
                C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来，已经destroy, 直接return");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    public void m47056vf(C11065a c11065a, boolean z, long j) {
        if (this.f43905dt) {
            return;
        }
        if (c11065a == null) {
            C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify netResponse is null");
            m47053vf(-1, "response is null", z);
            return;
        }
        int iM53974a = c11065a.m53974a();
        if (C9238n.m43560vf(c11065a)) {
            String strM43557vf = C9238n.m43557vf(c11065a.m53988z());
            if (TextUtils.isEmpty(strM43557vf)) {
                C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify data v4 is null");
                m47053vf(iM53974a, "data is empty", z);
                return;
            }
            try {
                this.f43920z = 20000;
                m47057vf(new JSONObject(strM43557vf), z, j);
                return;
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                this.f43920z = 1;
                m47053vf(-1, th.getMessage(), z);
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(c11065a.m53978i());
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString("message");
            this.f43920z = jSONObject.optInt("code");
            this.f43912l = jSONObject.optString("desc");
            int i = this.f43920z;
            if (i == 50001) {
                this.f43906fo = true;
                C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify code: 50001，请求媒体服务端失败，需要重试");
                m47053vf(this.f43920z, this.f43912l, z);
                return;
            }
            if (i != 0 && i != 20000) {
                this.f43906fo = false;
                C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify code: " + this.f43920z + ", msg: " + this.f43912l + "，不能再重试");
                m47053vf(this.f43920z, this.f43912l, z);
                return;
            }
            if (iOptInt < 0 || TextUtils.isEmpty(strOptString)) {
                C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify cypher error or message is null");
                m47053vf(iM53974a, "message is null", z);
                return;
            }
            JSONObject jSONObject2 = null;
            if (iOptInt == 2) {
                String strM43556vf = C9238n.m43556vf(strOptString);
                if (!TextUtils.isEmpty(strM43556vf)) {
                    jSONObject2 = new JSONObject(strM43556vf);
                }
            } else if (iOptInt == 1) {
                String strM43606a = C9246vf.m43606a(strOptString, C9221a.m43480vf());
                if (!TextUtils.isEmpty(strM43606a)) {
                    jSONObject2 = new JSONObject(strM43606a);
                }
            } else if (iOptInt == 0) {
                jSONObject2 = new JSONObject(strOptString);
            }
            m47057vf(jSONObject2, z, j);
        } catch (Throwable th2) {
            m47053vf(-1, th2.getMessage(), z);
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    private void m47057vf(JSONObject jSONObject, boolean z, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jSONObject == null) {
            C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify data is null");
            m47053vf(-1, "data is null", z);
            return;
        }
        C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- data: " + jSONObject.toString());
        final boolean zOptBoolean = jSONObject.optBoolean("is_verify");
        final int iOptInt = jSONObject.optInt("reason");
        final String strOptString = jSONObject.optString("reward_name");
        final int iOptInt2 = jSONObject.optInt("reward_amount");
        this.f43914mj = new InterfaceC8368vf() { // from class: com.byazt.ri.vf.6
            @Override // com.byazt.p438ik.InterfaceC8368vf
            /* JADX INFO: renamed from: vf */
            public boolean mo31518vf() {
                return zOptBoolean;
            }

            @Override // com.byazt.p438ik.InterfaceC8368vf
            /* JADX INFO: renamed from: a */
            public float mo31515a() {
                return iOptInt2;
            }

            @Override // com.byazt.p438ik.InterfaceC8368vf
            /* JADX INFO: renamed from: t */
            public String mo31517t() {
                return strOptString;
            }

            @Override // com.byazt.p438ik.InterfaceC8368vf
            @DungeonFlag
            /* JADX INFO: renamed from: dt */
            public Map<String, Object> mo31516dt() {
                HashMap map = new HashMap();
                map.put(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, Boolean.TRUE);
                map.put("transId", C9763vf.this.f43915qa);
                map.put("reason", Integer.valueOf(iOptInt));
                map.put("gromoreExtra", (C9763vf.this.f43911ju == null || C9763vf.this.f43911ju.mo49233xj() == null) ? "" : C9763vf.this.f43911ju.mo49233xj().get("gromoreExtra"));
                map.put("errorCode", Integer.valueOf(C9763vf.this.f43920z));
                map.put(MediationConstant.KEY_ERROR_MSG, C9763vf.this.f43912l);
                C7302t c7302tM43532vf = C9234l.m43532vf(C9763vf.this.f43911ju, C9763vf.this.f43908h, true);
                map.put(MediationConstant.KEY_ADN_NAME, c7302tM43532vf != null ? c7302tM43532vf.m30580l() : "");
                map.put("ecpm", c7302tM43532vf != null ? c7302tM43532vf.m30578ju() : "");
                return map;
            }
        };
        if (this.f43919y && this.f43910jq != null && !this.f43907g) {
            C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- verify接口请求回来，给开发者verify回调");
            this.f43907g = true;
            this.f43910jq.mo31525vf(this.f43914mj);
        }
        m47058vf(z, jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: vf */
    private void m47058vf(boolean z, long j) {
        C9248ww.m43635vf(z ? "v4Enc_reward" : "v2Enc_reward", true, j, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m47053vf(int i, String str, boolean z) {
        C9248ww.m43635vf(z ? "v4Enc_reward" : "v2Enc_reward", false, 0L, "code = " + i + "，msg = " + str);
    }

    /* JADX INFO: renamed from: w */
    private void m47060w() {
        C8651a.m40000a("GROMORE_SS_REWARD_VERIFY", "startPreRequest:CSJ代码位没有开启show强校验，执行15s逻辑->startPreRequest");
        C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- showListen回调进来，开始计时");
        C8653i.m40031vf(new Runnable() { // from class: com.byazt.ri.vf.7
            @Override // java.lang.Runnable
            public void run() {
                if (C9763vf.this.f43918w != -1 || C9763vf.this.f43905dt || C9763vf.this.f43909i) {
                    C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- showListen计时到时间，已经destroy，或者skip，或者比complete/verify回调还晚，直接return");
                    return;
                }
                C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- showListen计时到时间，发起请求");
                C9763vf.this.m47047mj();
                C8653i.m40031vf(C9763vf.this.new vf(1), C3774b.f5560a);
                C8653i.m40031vf(C9763vf.this.new vf(2), 6000L);
                C8653i.m40031vf(C9763vf.this.new vf(3), 9000L);
            }
        }, this.f43903a);
    }

    /* JADX INFO: renamed from: com.byazt.ri.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_RES_FINSIH_TIME, 303})
    public class vf implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f43940a;

        public vf(int i) {
            this.f43940a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C9763vf.this.f43914mj != null || C9763vf.this.f43907g || !C9763vf.this.f43906fo || C9763vf.this.f43905dt || C9763vf.this.f43909i) {
                return;
            }
            C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide reward verify 进行第" + this.f43940a + "次重试请求");
            C9763vf.this.m47047mj();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    /* JADX INFO: renamed from: mj */
    public void m47047mj() {
        C10338i c10338iM53991a = C9039a.m42502vf().m42503a().m53991a();
        c10338iM53991a.m50510vf(C8156t.m36861dt());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String strM36932y = C8157vf.m36867l().m36932y();
        if (!TextUtils.isEmpty(strM36932y)) {
            c10338iM53991a.m50504a("X-Tt-Env", strM36932y);
            c10338iM53991a.m50504a("x-use-ppe", "1");
        }
        c10338iM53991a.m50504a(RequestParamsUtils.USER_AGENT_KEY, C10287a.f46706vf);
        final boolean z = !C8155a.m36855a().m41484i();
        if (z) {
            c10338iM53991a.m50504a("x-pglcypher", "4");
            c10338iM53991a.m50521vf("application/octet-stream", C9238n.m43549a(m47052vf(true)));
        } else {
            c10338iM53991a.m50519t(m47052vf(false));
        }
        c10338iM53991a.m50520vf(new AbstractC10149vf() { // from class: com.byazt.ri.vf.8
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, final C11065a c11065a) {
                C8653i.m40030vf(new Runnable() { // from class: com.byazt.ri.vf.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                        C9763vf.this.m47056vf(c11065a, z, jCurrentTimeMillis);
                    }
                });
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, final IOException iOException) {
                C8653i.m40030vf(new Runnable() { // from class: com.byazt.ri.vf.8.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C8651a.m40009vf("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify http error: " + iOException.toString());
                        C9763vf.this.m47053vf(-2, "request error" + iOException.getMessage(), z);
                    }
                });
            }
        });
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    private String m47052vf(boolean z) {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, C10287a.m50322a());
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, C10287a.m50323dt());
            jSONObject.put(C3722b.f5206b, C10287a.f46706vf);
            jSONObject.put("try_value", this.f43917vf.getAndIncrement());
            jSONObject.put("network", C9223cp.m43484a());
            jSONObject.put("play_start_ts", this.f43913lg);
            jSONObject.put("play_end_ts", System.currentTimeMillis());
            C10105a c10105a = this.f43911ju;
            jSONObject.put("user_id", c10105a != null ? c10105a.mo49202mg() : "");
            if (TextUtils.isEmpty(this.f43915qa)) {
                string = UUID.randomUUID().toString();
                this.f43915qa = string;
            } else {
                string = this.f43915qa;
            }
            jSONObject.put("trans_id", string);
            C10105a c10105a2 = this.f43911ju;
            jSONObject.put("link_id", c10105a2 != null ? c10105a2.mo49223vf() : "");
            C10105a c10105a3 = this.f43911ju;
            jSONObject.put(MediationConstant.KEY_GM_PRIME_RIT, c10105a3 != null ? c10105a3.mo49178c() : "");
            AbstractC10288t abstractC10288t = this.f43908h;
            jSONObject.put("adn_rit", abstractC10288t != null ? abstractC10288t.getAdNetworkSlotId() : "");
            C10105a c10105a4 = this.f43911ju;
            jSONObject.put("reward_name", c10105a4 != null ? c10105a4.mo49232ww() : "");
            C10105a c10105a5 = this.f43911ju;
            jSONObject.put("reward_amount", c10105a5 != null ? c10105a5.mo49220td() : 0);
            jSONObject.putOpt("rs_info", m47063y());
            C10105a c10105a6 = this.f43911ju;
            jSONObject.put("media_extra", (c10105a6 == null || c10105a6.mo49233xj() == null) ? "" : this.f43911ju.mo49233xj().get("gromoreExtra"));
            C10105a c10105a7 = this.f43911ju;
            if (c10105a7 != null && c10105a7.mo49209ot() != null) {
                jSONObject.put("scenario_id", this.f43911ju.mo49209ot());
            }
            C7302t c7302tM43532vf = C9234l.m43532vf(this.f43911ju, this.f43908h, true);
            jSONObject.put(MediationConstant.EXTRA_ADN_NAME, c7302tM43532vf != null ? c7302tM43532vf.m30580l() : "");
            jSONObject.put("ecpm", c7302tM43532vf != null ? c7302tM43532vf.m30578ju() : "");
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        if (z) {
            return jSONObject.toString();
        }
        return C9238n.m43558vf(jSONObject).toString();
    }

    /* JADX INFO: renamed from: y */
    private Object m47063y() {
        Map<String, Object> mediaExtraInfo;
        AbstractC10288t abstractC10288t = this.f43908h;
        if (abstractC10288t == null || (mediaExtraInfo = abstractC10288t.getMediaExtraInfo()) == null || !mediaExtraInfo.containsKey("rs_info")) {
            return null;
        }
        return mediaExtraInfo.get("rs_info");
    }

    /* JADX INFO: renamed from: vf */
    public void m47070vf(a aVar) {
        this.f43910jq = aVar;
    }
}
