package com.byazt.cxp;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.orr.C9363vf;
import com.byazt.p341eb.C7612a;
import com.byazt.p468js.C8567dt;
import com.byazt.p545nl.C9151a;
import com.byazt.p575oy.C9390c;
import com.byazt.p595pw.C9530i;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10339t;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11146ww;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.p826zx.C11215dt;
import com.byazt.wft.C10436a;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cxp.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 15})
public final class C7463t {

    /* JADX INFO: renamed from: a */
    public static volatile C7463t f31558a;

    /* JADX INFO: renamed from: fo */
    public SharedPreferences f31560fo;

    /* JADX INFO: renamed from: y */
    public volatile boolean f31569y;

    /* JADX INFO: renamed from: vf */
    public AtomicBoolean f31567vf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t */
    public AtomicBoolean f31566t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: dt */
    public AtomicInteger f31559dt = new AtomicInteger(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: i */
    public AtomicInteger f31562i = new AtomicInteger(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: w */
    public volatile String f31568w = null;

    /* JADX INFO: renamed from: mj */
    public AtomicInteger f31565mj = new AtomicInteger(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: g */
    public AtomicInteger f31561g = new AtomicInteger(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: z */
    public AtomicInteger f31570z = new AtomicInteger(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: l */
    public AtomicInteger f31564l = new AtomicInteger(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: ju */
    public AtomicInteger f31563ju = new AtomicInteger(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: vf */
    private boolean m31807vf(int i, int i2) {
        if (i2 == 0) {
            return false;
        }
        if (i2 == 1) {
            return true;
        }
        return i2 == 3 && i != 5;
    }

    private C7463t() {
    }

    /* JADX INFO: renamed from: vf */
    public static C7463t m31802vf() {
        if (f31558a == null) {
            synchronized (C7463t.class) {
                try {
                    if (f31558a == null) {
                        f31558a = new C7463t();
                    }
                } finally {
                }
            }
        }
        return f31558a;
    }

    /* JADX INFO: renamed from: vf */
    public void m31818vf(boolean z) {
        this.f31567vf.set(z);
        if (z) {
            m31805vf("key_support_multiprocess", 1);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m31809a() {
        if (!this.f31569y) {
            this.f31567vf.set(C7612a.m32964vf("sp_bidding_opt_libra", "key_support_multiprocess", 2) == 1);
            this.f31569y = true;
        }
        return this.f31567vf.get();
    }

    /* JADX INFO: renamed from: ju */
    private SharedPreferences m31800ju() {
        return C9151a.m42942a(C9390c.getContext(), "sp_bidding_opt_libra", 0);
    }

    /* JADX INFO: renamed from: t */
    public boolean m31816t() {
        try {
            if (this.f31559dt.get() == Integer.MAX_VALUE) {
                if (this.f31567vf.get()) {
                    this.f31559dt.set(C7612a.m32964vf("sp_bidding_opt_libra", "key_req_body_opt", 1));
                } else {
                    if (this.f31560fo == null) {
                        this.f31560fo = m31800ju();
                    }
                    this.f31559dt.set(this.f31560fo.getInt("key_req_body_opt", 1));
                }
            }
        } catch (Throwable unused) {
        }
        return this.f31559dt.get() == 1;
    }

    /* JADX INFO: renamed from: dt */
    public String m31810dt() {
        try {
            if (TextUtils.isEmpty(this.f31568w)) {
                if (this.f31567vf.get()) {
                    this.f31568w = C7612a.m32956a("sp_bidding_opt_libra", "key_url_ads", "api-access.pangolin-sdk-toutiao.com");
                } else {
                    if (this.f31560fo == null) {
                        this.f31560fo = m31800ju();
                    }
                    this.f31568w = this.f31560fo.getString("key_url_ads", "api-access.pangolin-sdk-toutiao.com");
                }
            }
        } catch (Throwable unused) {
        }
        this.f31568w = TextUtils.isEmpty(this.f31568w) ? "api-access.pangolin-sdk-toutiao.com" : this.f31568w;
        return this.f31568w;
    }

    /* JADX INFO: renamed from: i */
    public int m31813i() {
        try {
            if (this.f31562i.get() == Integer.MAX_VALUE) {
                if (this.f31567vf.get()) {
                    this.f31562i.set(C7612a.m32964vf("sp_bidding_opt_libra", "key_net_queue_limit", 7));
                } else {
                    if (this.f31560fo == null) {
                        this.f31560fo = m31800ju();
                    }
                    this.f31562i.set(this.f31560fo.getInt("key_net_queue_limit", 7));
                }
            }
            return this.f31562i.get();
        } catch (Throwable unused) {
            return 7;
        }
    }

    /* JADX INFO: renamed from: w */
    public int m31820w() {
        try {
            if (this.f31565mj.get() == Integer.MAX_VALUE) {
                if (this.f31567vf.get()) {
                    this.f31565mj.set(C7612a.m32964vf("sp_bidding_opt_libra", "key_network_module", 1));
                } else {
                    if (this.f31560fo == null) {
                        this.f31560fo = m31800ju();
                    }
                    this.f31565mj.set(this.f31560fo.getInt("key_network_module", 1));
                }
            }
            return this.f31565mj.get();
        } catch (Throwable unused) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: mj */
    public int m31815mj() {
        try {
            if (this.f31561g.get() == Integer.MAX_VALUE) {
                if (this.f31567vf.get()) {
                    this.f31561g.set(C7612a.m32964vf("sp_bidding_opt_libra", "key_req_build_opt", 1));
                } else {
                    if (this.f31560fo == null) {
                        this.f31560fo = m31800ju();
                    }
                    this.f31561g.set(this.f31560fo.getInt("key_req_build_opt", 1));
                }
            }
            return this.f31561g.get();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31817vf(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f31563ju.set(jSONObject.optInt("bst_pl_exec_conf", -1));
        }
    }

    /* JADX INFO: renamed from: y */
    public int m31821y() {
        if (this.f31563ju.get() == Integer.MAX_VALUE) {
            this.f31563ju.set(m31812g());
        }
        return this.f31563ju.get();
    }

    /* JADX INFO: renamed from: g */
    public int m31812g() {
        try {
            if (this.f31564l.get() == Integer.MAX_VALUE) {
                if (this.f31560fo == null) {
                    this.f31560fo = m31800ju();
                }
                this.f31564l.set(this.f31560fo.getInt("bst_pl_exec_conf", -1));
                if (this.f31564l.get() >= 0) {
                    return this.f31564l.get();
                }
                this.f31564l.set(this.f31560fo.getInt("_use_pl_", 0));
            }
            return this.f31564l.get();
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: fo */
    public boolean m31811fo() {
        try {
            if (this.f31570z.get() == Integer.MAX_VALUE) {
                if (this.f31567vf.get()) {
                    this.f31570z.set(C7612a.m32964vf("sp_bidding_opt_libra", "boost_save_config", 0));
                } else {
                    if (this.f31560fo == null) {
                        this.f31560fo = m31800ju();
                    }
                    this.f31570z.set(this.f31560fo.getInt("boost_save_config", 0));
                }
            }
            return this.f31570z.get() == 1;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31805vf(String str, int i) {
        try {
            if (this.f31567vf.get()) {
                C7612a.m32969vf("sp_bidding_opt_libra", str, Integer.valueOf(i));
                return;
            }
            if (this.f31560fo == null) {
                this.f31560fo = m31800ju();
            }
            SharedPreferences.Editor editorEdit = this.f31560fo.edit();
            editorEdit.putInt(str, i);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31806vf(String str, String str2) {
        try {
            if (this.f31567vf.get()) {
                C7612a.m32971vf("sp_bidding_opt_libra", str, str2);
                return;
            }
            if (this.f31560fo == null) {
                this.f31560fo = m31800ju();
            }
            SharedPreferences.Editor editorEdit = this.f31560fo.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: z */
    public void m31822z() {
        try {
            C7612a.m32966vf("sp_bidding_opt_libra");
            SharedPreferences.Editor editorEdit = m31800ju().edit();
            editorEdit.clear();
            editorEdit.apply();
            this.f31559dt.set(0);
            this.f31562i.set(7);
            this.f31561g.set(0);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m31803vf(String str) {
        String strM31810dt = m31802vf().m31810dt();
        if (TextUtils.isEmpty(strM31810dt)) {
            return null;
        }
        return String.format("https://%s%s", strM31810dt, str);
    }

    /* JADX INFO: renamed from: a */
    public void m31808a(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("ads_url", "api-access.pangolin-sdk-toutiao.com");
            this.f31568w = strOptString;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
            if (jSONObjectOptJSONObject == null) {
                if (C10096vf.m49113mj()) {
                    return;
                }
                m31806vf("key_url_ads", strOptString);
                return;
            }
            try {
                int iOptInt = jSONObjectOptJSONObject.optInt("network_module", 1);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("if_req_body_opt", 1);
                this.f31559dt.set(iOptInt2);
                int iOptInt3 = jSONObjectOptJSONObject.optInt("net_queue_limit", 7);
                this.f31562i.set(iOptInt3);
                int iOptInt4 = jSONObjectOptJSONObject.optInt("req_build_opt", 0);
                this.f31561g.set(iOptInt4);
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("_use_pl_", false);
                String strOptString2 = jSONObjectOptJSONObject.optString("zeus_sp", "");
                int iOptInt5 = jSONObjectOptJSONObject.optInt("bst_pl_exec_conf", -1);
                int iOptInt6 = jSONObjectOptJSONObject.optInt("boost_save_config", 0);
                this.f31570z.set(iOptInt6);
                long jOptLong = jSONObjectOptJSONObject.optLong("bstlayer_init_delay_time", 0L);
                if (C10096vf.m49113mj()) {
                    return;
                }
                if (this.f31567vf.get()) {
                    try {
                        C7612a.m32969vf("sp_bidding_opt_libra", "key_network_module", Integer.valueOf(iOptInt));
                        C7612a.m32969vf("sp_bidding_opt_libra", "key_req_body_opt", Integer.valueOf(iOptInt2));
                        C7612a.m32969vf("sp_bidding_opt_libra", "key_net_queue_limit", Integer.valueOf(iOptInt3));
                        C7612a.m32969vf("sp_bidding_opt_libra", "key_req_build_opt", Integer.valueOf(iOptInt4));
                        C7612a.m32969vf("sp_bidding_opt_libra", "_use_pl_", Integer.valueOf(zOptBoolean ? 1 : 0));
                        C7612a.m32969vf("sp_bidding_opt_libra", "bst_pl_exec_conf", Integer.valueOf(iOptInt5));
                        C7612a.m32971vf("sp_bidding_opt_libra", "key_url_ads", strOptString);
                        C7612a.m32969vf("sp_bidding_opt_libra", "boost_save_config", Integer.valueOf(iOptInt6));
                        C7612a.m32970vf("sp_bidding_opt_libra", "bstlayer_init_delay_time", Long.valueOf(jOptLong));
                        C7612a.m32971vf("sp_bidding_opt_libra", "zeus_sp", strOptString2);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                try {
                    if (this.f31560fo == null) {
                        this.f31560fo = m31800ju();
                    }
                    SharedPreferences.Editor editorEdit = this.f31560fo.edit();
                    editorEdit.putInt("key_network_module", iOptInt);
                    editorEdit.putInt("key_req_body_opt", iOptInt2);
                    editorEdit.putInt("key_net_queue_limit", iOptInt3);
                    editorEdit.putInt("key_req_build_opt", iOptInt4);
                    editorEdit.putInt("_use_pl_", zOptBoolean ? 1 : 0);
                    editorEdit.putInt("bst_pl_exec_conf", iOptInt5);
                    editorEdit.putString("key_url_ads", strOptString);
                    editorEdit.putInt("boost_save_config", iOptInt6);
                    editorEdit.putLong("bstlayer_init_delay_time", jOptLong);
                    editorEdit.putString("zeus_sp", strOptString2);
                    editorEdit.commit();
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
        }
    }

    /* JADX INFO: renamed from: l */
    public void m31814l() {
        C10182i.m49728vf(new AbstractRunnableC10183mj("advance_init_rb") { // from class: com.byazt.cxp.t.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (C7463t.this.f31566t.get()) {
                        return;
                    }
                    C7463t.this.f31566t.set(true);
                    C7463t.this.m31799h();
                } catch (Throwable unused) {
                }
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m31799h() {
        boolean zM31816t = m31816t();
        if (zM31816t) {
            C11215dt.m55041dt();
            C7461dt.m31667vf();
            C7460a.m31658vf();
        }
        try {
            if (!C10096vf.m49114t()) {
                String strM31803vf = m31803vf("/api/ad/union/ping");
                if (!TextUtils.isEmpty(strM31803vf)) {
                    C10339t c10339tM53994t = C9530i.m45672vf().m45673a().m53994t();
                    c10339tM53994t.m50510vf(strM31803vf);
                    c10339tM53994t.m50524vf(new AbstractC10149vf() { // from class: com.byazt.cxp.t.2
                        @Override // com.byazt.p682tq.AbstractC10149vf
                        /* JADX INFO: renamed from: vf */
                        public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                        }

                        @Override // com.byazt.p682tq.AbstractC10149vf
                        /* JADX INFO: renamed from: vf */
                        public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                        }
                    });
                }
            }
        } catch (Throwable unused) {
        }
        if (zM31816t) {
            DeviceUtils.m54190vf(3, false);
            C7464vf.m31829vf(C9390c.getContext(), 3);
            int i = C8567dt.f37725vf;
            C10436a c10436a = C10436a.f47462vf;
            m31801lg();
            C11146ww.m54684vf(259200000L);
        }
    }

    /* JADX INFO: renamed from: lg */
    private void m31801lg() {
        C9363vf c9363vf = new C9363vf();
        InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
        DeviceUtils.m54189vf(Boolean.valueOf(c9363vf.m44253vf()));
        DeviceUtils.m54172a();
        interfaceC9811ju.getSSID(Boolean.valueOf(c9363vf.m44251a()));
        interfaceC9811ju.getWifiMac(Boolean.valueOf(c9363vf.m44251a()));
        interfaceC9811ju.getImsi(Boolean.valueOf(c9363vf.m44253vf()));
        interfaceC9811ju.getMacAddress(Boolean.valueOf(c9363vf.m44253vf()));
        interfaceC9811ju.getMcc();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m31819vf(int i) {
        if (i <= 0) {
            return false;
        }
        return m31807vf(i, m31815mj());
    }
}
