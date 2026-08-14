package com.byazt.p427hz;

import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.p610qo.C9619dt;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p634rp.InterfaceC9813lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hz.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_TIMEOUT, 73})
public class C8193i implements InterfaceC8191a {

    /* JADX INFO: renamed from: ot */
    public static final AtomicInteger f35745ot = new AtomicInteger();

    /* JADX INFO: renamed from: a */
    public JSONArray f35746a;

    /* JADX INFO: renamed from: c */
    public int f35747c;

    /* JADX INFO: renamed from: cp */
    public int f35748cp;

    /* JADX INFO: renamed from: cz */
    public int f35749cz;

    /* JADX INFO: renamed from: dt */
    public String f35750dt;

    /* JADX INFO: renamed from: e */
    public int f35751e;

    /* JADX INFO: renamed from: fo */
    public double f35752fo;

    /* JADX INFO: renamed from: g */
    public String f35753g;

    /* JADX INFO: renamed from: h */
    public long f35754h;

    /* JADX INFO: renamed from: i */
    public String f35755i;

    /* JADX INFO: renamed from: jq */
    public boolean f35756jq;

    /* JADX INFO: renamed from: ju */
    public long f35757ju;

    /* JADX INFO: renamed from: l */
    public long f35758l;

    /* JADX INFO: renamed from: lg */
    public int f35759lg;

    /* JADX INFO: renamed from: mj */
    public String f35760mj;

    /* JADX INFO: renamed from: p */
    public String f35761p;

    /* JADX INFO: renamed from: pw */
    public JSONObject f35762pw;

    /* JADX INFO: renamed from: qa */
    public int f35763qa;

    /* JADX INFO: renamed from: t */
    public String f35764t;

    /* JADX INFO: renamed from: tn */
    public String f35765tn;

    /* JADX INFO: renamed from: vf */
    public StringBuilder f35766vf;

    /* JADX INFO: renamed from: w */
    public int f35767w;

    /* JADX INFO: renamed from: y */
    public StringBuilder f35768y;

    /* JADX INFO: renamed from: z */
    public double f35769z;

    private C8193i() {
        this.f35766vf = new StringBuilder();
        this.f35746a = new JSONArray();
        this.f35749cz = -8888;
        this.f35756jq = false;
        this.f35747c = -8888;
        this.f35748cp = 0;
        this.f35751e = -1;
        this.f35748cp = f35745ot.addAndGet(1);
    }

    private C8193i(vf vfVar) {
        this.f35766vf = new StringBuilder();
        this.f35746a = new JSONArray();
        this.f35749cz = -8888;
        this.f35756jq = false;
        this.f35747c = -8888;
        this.f35748cp = 0;
        this.f35751e = -1;
        this.f35764t = vfVar.f35770a;
        this.f35750dt = vfVar.f35777t;
        this.f35755i = vfVar.f35771dt;
        this.f35767w = vfVar.f35774i;
        this.f35759lg = vfVar.f35780y;
        this.f35751e = vfVar.f35773g;
        this.f35754h = vfVar.f35779w;
        this.f35763qa = vfVar.f35776mj;
        this.f35752fo = vfVar.f35772fo;
        this.f35761p = vfVar.f35778vf;
        this.f35762pw = vfVar.f35775l;
        String str = vfVar.f35781z;
        this.f35768y = new StringBuilder(TextUtils.isEmpty(str) ? "" : str);
        this.f35748cp = f35745ot.addAndGet(1);
    }

    @Override // com.byazt.p427hz.InterfaceC8191a
    /* JADX INFO: renamed from: a */
    public void mo37185a(String str) {
        int iIndexOf = this.f35768y.indexOf(str);
        if (TextUtils.isEmpty(this.f35768y)) {
            this.f35768y.append(str);
        } else if (iIndexOf == -1) {
            StringBuilder sb = this.f35768y;
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(str);
        }
    }

    @Override // com.byazt.p427hz.InterfaceC8191a
    /* JADX INFO: renamed from: vf */
    public void mo37187vf(int i, int i2, String str) {
        this.f35749cz = i;
        this.f35747c = i2;
        this.f35765tn = str;
    }

    @Override // com.byazt.p427hz.InterfaceC8191a
    /* JADX INFO: renamed from: vf */
    public JSONObject mo37186vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rit", this.f35755i);
            jSONObject.put(InnoMain.INNO_KEY_CID, this.f35750dt);
            jSONObject.put("adtype", this.f35767w);
            jSONObject.put("req_id", this.f35764t);
            jSONObject.put("duration", this.f35760mj);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m37190a() {
        JSONObject jSONObject = this.f35762pw;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("session_id", this.f35768y.toString());
            jSONObject.put("node_line", this.f35766vf.toString());
            jSONObject.put("node_line_detail", this.f35746a.toString());
            jSONObject.put(C4594s.a.f12185b, this.f35753g);
            jSONObject.put("video_duration", this.f35752fo);
            jSONObject.put("video_size", this.f35769z);
            jSONObject.put("start_duration", this.f35757ju - this.f35758l);
            jSONObject.put("play_duration", SystemClock.elapsedRealtime() - this.f35758l);
            jSONObject.put("play_cache_size", this.f35754h);
            jSONObject.put("play_type", this.f35759lg);
            jSONObject.put("player_type", this.f35763qa);
            jSONObject.put("video_index", this.f35748cp);
            jSONObject.put("is_audio", this.f35756jq ? 1 : 0);
            jSONObject.put("dynamic_join_type", this.f35751e);
            int i = this.f35749cz;
            if (i != -8888) {
                jSONObject.put("error_code", i);
            }
            jSONObject.put(MUSAppMonitor.ERROR_MSG, this.f35765tn);
            int i2 = this.f35747c;
            if (i2 != -8888) {
                jSONObject.put("extra_error_code", i2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // com.byazt.p427hz.InterfaceC8191a
    /* JADX INFO: renamed from: vf */
    public void mo37189vf(String str) {
        this.f35766vf.append(str);
        String strM37191t = m37191t(str);
        JSONObject jSONObject = new JSONObject();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (TextUtils.equals("0505", str)) {
            this.f35758l = jElapsedRealtime;
        } else if (TextUtils.equals("0506", str)) {
            this.f35757ju = jElapsedRealtime;
        }
        try {
            jSONObject.putOpt("type", strM37191t);
            jSONObject.putOpt(TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(System.currentTimeMillis()));
        } catch (Exception unused) {
        }
        this.f35746a.put(jSONObject);
    }

    @Override // com.byazt.p427hz.InterfaceC8191a
    /* JADX INFO: renamed from: vf */
    public void mo37188vf(long j, InterfaceC9639ju interfaceC9639ju) {
        InterfaceC9813lg interfaceC9813lg = (InterfaceC9813lg) C9619dt.getService("event");
        if (interfaceC9813lg == null || interfaceC9639ju == null) {
            return;
        }
        this.f35769z = interfaceC9639ju.getVideoSize();
        this.f35756jq = interfaceC9639ju.isAudio();
        this.f35760mj = String.valueOf(j);
        this.f35753g = interfaceC9639ju.getUrl();
        interfaceC9813lg.onStatsEvent(this.f35761p, mo37186vf(), m37190a());
    }

    /* JADX INFO: renamed from: t */
    public String m37191t(String str) {
        if (TextUtils.isEmpty(str)) {
            return "unknown";
        }
        str.hashCode();
        switch (str) {
        }
        return "unknown";
    }

    /* JADX INFO: renamed from: com.byazt.hz.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_TIMEOUT, 304})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f35770a;

        /* JADX INFO: renamed from: dt */
        public String f35771dt;

        /* JADX INFO: renamed from: fo */
        public double f35772fo;

        /* JADX INFO: renamed from: i */
        public int f35774i;

        /* JADX INFO: renamed from: l */
        public JSONObject f35775l;

        /* JADX INFO: renamed from: mj */
        public int f35776mj;

        /* JADX INFO: renamed from: t */
        public String f35777t;

        /* JADX INFO: renamed from: vf */
        public String f35778vf;

        /* JADX INFO: renamed from: w */
        public long f35779w;

        /* JADX INFO: renamed from: y */
        public int f35780y;

        /* JADX INFO: renamed from: g */
        public int f35773g = -1;

        /* JADX INFO: renamed from: z */
        public String f35781z = "";

        /* JADX INFO: renamed from: vf */
        public vf m37213vf(String str) {
            this.f35778vf = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37210vf(double d) {
            this.f35772fo = d;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m37205a(String str) {
            this.f35777t = str;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m37209t(String str) {
            this.f35770a = str;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m37207dt(String str) {
            this.f35771dt = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37211vf(int i) {
            this.f35774i = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37212vf(long j) {
            this.f35779w = j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m37204a(int i) {
            this.f35776mj = i;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m37208t(int i) {
            this.f35780y = i;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m37206dt(int i) {
            this.f35773g = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37214vf(JSONObject jSONObject) {
            this.f35775l = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C8193i m37215vf() {
            return new C8193i(this);
        }
    }
}
