package com.byazt.p644rz;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p573ou.C9370t;
import com.byazt.p573ou.C9372w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: renamed from: com.byazt.rz.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 150, 73})
public class C9857i {

    /* JADX INFO: renamed from: dt */
    public boolean f44254dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC9855a f44258i;

    /* JADX INFO: renamed from: mj */
    public Context f44263mj;

    /* JADX INFO: renamed from: t */
    public C9860vf f44265t;

    /* JADX INFO: renamed from: tn */
    public int f44266tn;

    /* JADX INFO: renamed from: y */
    public C9856dt f44269y;

    /* JADX INFO: renamed from: a */
    public long f44252a = 0;

    /* JADX INFO: renamed from: w */
    public boolean f44268w = false;

    /* JADX INFO: renamed from: g */
    public int f44256g = 0;

    /* JADX INFO: renamed from: fo */
    public long f44255fo = 19700101000L;

    /* JADX INFO: renamed from: z */
    public int f44270z = 0;

    /* JADX INFO: renamed from: l */
    public HashMap<String, Integer> f44261l = new HashMap<>();

    /* JADX INFO: renamed from: ju */
    public HashMap<String, Integer> f44260ju = new HashMap<>();

    /* JADX INFO: renamed from: h */
    public int f44257h = 0;

    /* JADX INFO: renamed from: lg */
    public HashMap<String, Integer> f44262lg = new HashMap<>();

    /* JADX INFO: renamed from: qa */
    public HashMap<String, Integer> f44264qa = new HashMap<>();

    /* JADX INFO: renamed from: cz */
    public boolean f44253cz = true;

    /* JADX INFO: renamed from: jq */
    public Map<String, Integer> f44259jq = new HashMap();

    /* JADX INFO: renamed from: vf */
    public Handler f44267vf = new Handler(Looper.getMainLooper()) { // from class: com.byazt.rz.i.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 10000) {
                return;
            }
            C9857i.this.m47359a(message.arg1 != 0);
        }
    };

    /* JADX INFO: renamed from: vf */
    private boolean m47369vf(int i) {
        return i >= 200 && i < 400;
    }

    private C9857i() {
    }

    public C9857i(int i) {
        this.f44266tn = i;
    }

    /* JADX INFO: renamed from: vf */
    public String m47375vf() {
        return "ttnet_tnc_config" + this.f44266tn;
    }

    /* JADX INFO: renamed from: a */
    public C9860vf m47370a() {
        return this.f44265t;
    }

    /* JADX INFO: renamed from: vf */
    public void m47381vf(boolean z) {
        this.f44254dt = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m47380vf(InterfaceC9855a interfaceC9855a) {
        this.f44258i = interfaceC9855a;
    }

    /* JADX INFO: renamed from: t */
    public boolean m47374t() {
        return this.f44254dt;
    }

    /* JADX INFO: renamed from: dt */
    public InterfaceC9855a m47371dt() {
        return this.f44258i;
    }

    /* JADX INFO: renamed from: i */
    public void m47372i() {
        this.f44259jq.clear();
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m47377vf(Context context, boolean z) {
        try {
            if (!this.f44268w) {
                if (context != null) {
                    this.f44263mj = context.getApplicationContext();
                }
                this.f44253cz = z;
                this.f44269y = new C9856dt(context, z, this.f44266tn);
                if (z) {
                    m47363g();
                }
                C9370t.m44279a("TNCManager", "initTnc, isMainProc: " + z + " probeCmd: " + this.f44256g + " probeVersion: " + this.f44255fo);
                this.f44265t = C9858mj.m47384vf().m47386vf(this.f44266tn, this.f44263mj);
                this.f44268w = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m47363g() {
        SharedPreferences sharedPreferencesM42942a = C9151a.m42942a(this.f44263mj, m47375vf(), 0);
        this.f44256g = sharedPreferencesM42942a.getInt("tnc_probe_cmd", 0);
        this.f44255fo = sharedPreferencesM42942a.getLong("tnc_probe_version", 19700101000L);
    }

    /* JADX INFO: renamed from: w */
    public C9859t m47382w() {
        C9856dt c9856dt = this.f44269y;
        if (c9856dt != null) {
            return c9856dt.m47355t();
        }
        return null;
    }

    /* JADX INFO: renamed from: mj */
    public Map<String, String> m47373mj() {
        C9859t c9859tM47382w = m47382w();
        if (c9859tM47382w != null) {
            return c9859tM47382w.f44276dt;
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public C9856dt m47383y() {
        return this.f44269y;
    }

    /* JADX INFO: renamed from: vf */
    public String m47376vf(String str) {
        String protocol;
        URL url;
        if (!TextUtils.isEmpty(str) && !str.contains("/network/get_network") && !str.contains("/get_domains/v4") && !str.contains("/ies/speed")) {
            String host = null;
            try {
                url = new URL(str);
                protocol = url.getProtocol();
            } catch (Throwable th) {
                th = th;
                protocol = null;
            }
            try {
                host = url.getHost();
            } catch (Throwable th2) {
                th = th2;
                C8826qa.m41139vf(th);
            }
            if (!TextUtils.isEmpty(protocol) && (("http".equals(protocol) || "https".equals(protocol)) && !TextUtils.isEmpty(host))) {
                if (m47361dt(host)) {
                    C9370t.m44279a("TNCManager", "handleHostMapping, TNC host faild num over limit: ".concat(String.valueOf(host)));
                    return str;
                }
                Map<String, String> mapM47373mj = m47373mj();
                if (mapM47373mj == null || !mapM47373mj.containsKey(host)) {
                    C9370t.m44279a("TNCManager", "handleHostMapping, nomatch: ".concat(String.valueOf(host)));
                } else {
                    String str2 = mapM47373mj.get(host);
                    if (TextUtils.isEmpty(str2)) {
                        return str;
                    }
                    C9370t.m44279a("TNCManager", "handleHostMapping, match, origin: ".concat(str));
                    String str3 = protocol + "://" + host;
                    String str4 = protocol + "://" + str2;
                    if (str.startsWith(str3)) {
                        str = str.replaceFirst(str3, str4);
                    }
                    C9370t.m44279a("TNCManager", "handleHostMapping, target: ".concat(String.valueOf(str)));
                    return str;
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m47378vf(AbstractC7894h abstractC7894h, AbstractC7901qa abstractC7901qa) {
        URL urlM34968vf;
        if (abstractC7894h == null || abstractC7901qa == null) {
            return;
        }
        if (this.f44253cz) {
            if (C9372w.m44286vf(this.f44263mj)) {
                try {
                    urlM34968vf = abstractC7894h.mo34911a().m34968vf();
                } catch (Exception unused) {
                    urlM34968vf = null;
                }
                if (urlM34968vf == null) {
                    return;
                }
                String protocol = urlM34968vf.getProtocol();
                String host = urlM34968vf.getHost();
                String path = urlM34968vf.getPath();
                String strM47365vf = m47365vf(abstractC7894h);
                int iMo34993t = abstractC7901qa.mo34993t();
                if ("http".equals(protocol) || "https".equals(protocol)) {
                    if (TextUtils.isEmpty(strM47365vf)) {
                        return;
                    }
                    C9370t.m44279a("TNCManager", "onResponse, url: " + protocol + "://" + host + "#" + strM47365vf + "#" + iMo34993t);
                    C9859t c9859tM47382w = m47382w();
                    if (c9859tM47382w != null && c9859tM47382w.f44275a) {
                        m47366vf(abstractC7901qa, host);
                    }
                    if (c9859tM47382w == null) {
                        return;
                    }
                    C9370t.m44279a("TNCManager", "onResponse, url matched: " + protocol + "://" + host + "#" + strM47365vf + "#" + iMo34993t + TextNode.PADDING_TEXT + this.f44270z + "#" + this.f44261l.size() + "#" + this.f44260ju.size() + TextNode.PADDING_TEXT + this.f44257h + "#" + this.f44262lg.size() + "#" + this.f44264qa.size());
                    if (iMo34993t > 0) {
                        if (m47369vf(iMo34993t)) {
                            if (this.f44270z > 0 || this.f44257h > 0) {
                                m47362fo();
                            }
                            m47364t(host);
                            return;
                        }
                        if (!m47360a(iMo34993t)) {
                            this.f44257h++;
                            this.f44262lg.put(path, 0);
                            this.f44264qa.put(strM47365vf, 0);
                            if (this.f44257h >= c9859tM47382w.f44288y && this.f44262lg.size() >= c9859tM47382w.f44278g && this.f44264qa.size() >= c9859tM47382w.f44277fo) {
                                C9370t.m44279a("TNCManager", "onResponse, url doUpdate: " + protocol + "://" + host + "#" + strM47365vf + "#" + iMo34993t);
                                m47368vf(false, 0L);
                                m47362fo();
                            }
                            m47358a(host);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m47365vf(AbstractC7894h abstractC7894h) {
        if (abstractC7894h == null || abstractC7894h.mo34911a() == null || abstractC7894h.mo34911a().m34968vf() == null) {
            return "";
        }
        try {
            return InetAddress.getByName(abstractC7894h.mo34911a().m34968vf().getHost()).getHostAddress();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47358a(String str) {
        Map<String, String> mapM47373mj;
        if (TextUtils.isEmpty(str) || (mapM47373mj = m47373mj()) == null || !mapM47373mj.containsValue(str)) {
            return;
        }
        if (this.f44259jq.get(str) == null) {
            this.f44259jq.put(str, 1);
        } else {
            this.f44259jq.put(str, Integer.valueOf(this.f44259jq.get(str).intValue() + 1));
        }
    }

    /* JADX INFO: renamed from: t */
    private void m47364t(String str) {
        if (!TextUtils.isEmpty(str) && this.f44259jq.containsKey(str)) {
            this.f44259jq.put(str, 0);
        }
    }

    /* JADX INFO: renamed from: dt */
    private boolean m47361dt(String str) {
        Map<String, String> mapM47373mj = m47373mj();
        if (mapM47373mj == null) {
            return false;
        }
        String str2 = mapM47373mj.get(str);
        if (TextUtils.isEmpty(str2) || this.f44259jq.get(str2) == null || this.f44259jq.get(str2).intValue() < 3) {
            return false;
        }
        C9370t.m44279a("TNCManager", "handleHostMapping, TNC host faild num over limit: ".concat(String.valueOf(str)));
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m47379vf(AbstractC7894h abstractC7894h, Exception exc) {
        URL urlM34968vf;
        if (abstractC7894h != null) {
            if (abstractC7894h.mo34911a() != null && exc != null) {
                if (this.f44253cz) {
                    if (C9372w.m44286vf(this.f44263mj)) {
                        try {
                            urlM34968vf = abstractC7894h.mo34911a().m34968vf();
                        } catch (Exception unused) {
                            urlM34968vf = null;
                        }
                        if (urlM34968vf == null) {
                            return;
                        }
                        String protocol = urlM34968vf.getProtocol();
                        String host = urlM34968vf.getHost();
                        String path = urlM34968vf.getPath();
                        String strM47365vf = m47365vf(abstractC7894h);
                        if ("http".equals(protocol) || "https".equals(protocol)) {
                            C9859t c9859tM47382w = m47382w();
                            if (c9859tM47382w == null) {
                                return;
                            }
                            C9370t.m44279a("TNCManager", "onError, url matched: " + protocol + "://" + host + "#" + strM47365vf + "# " + this.f44270z + "#" + this.f44261l.size() + "#" + this.f44260ju.size() + TextNode.PADDING_TEXT + this.f44257h + "#" + this.f44262lg.size() + "#" + this.f44264qa.size());
                            this.f44270z = this.f44270z + 1;
                            this.f44261l.put(path, 0);
                            this.f44260ju.put(strM47365vf, 0);
                            if (this.f44270z >= c9859tM47382w.f44280i && this.f44261l.size() >= c9859tM47382w.f44287w && this.f44260ju.size() >= c9859tM47382w.f44284mj) {
                                C9370t.m44279a("TNCManager", "onError, url doUpate: " + protocol + "://" + host + "#" + strM47365vf);
                                m47368vf(false, 0L);
                                m47362fo();
                            }
                            m47358a(host);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m47366vf(AbstractC7901qa abstractC7901qa, String str) {
        int i;
        long j;
        C9859t c9859tM47382w;
        if (abstractC7901qa != null && this.f44253cz) {
            String strMo34996vf = abstractC7901qa.mo34996vf("tnc-cmd", null);
            if (TextUtils.isEmpty(strMo34996vf)) {
                C9370t.m44279a("TNCManager", "handleTncProbe, no probeProto, ".concat(String.valueOf(str)));
                return;
            }
            String[] strArrSplit = strMo34996vf.split(DinamicConstant.DINAMIC_PREFIX_AT);
            if (strArrSplit == null || strArrSplit.length != 2) {
                C9370t.m44279a("TNCManager", "handleTncProbe, probeProto err, ".concat(String.valueOf(str)));
                return;
            }
            try {
                i = Integer.parseInt(strArrSplit[0]);
                try {
                    j = Long.parseLong(strArrSplit[1]);
                } catch (Throwable th) {
                    th = th;
                    C8826qa.m41139vf(th);
                    C9370t.m44279a("TNCManager", "handleTncProbe, probeProto except, ".concat(String.valueOf(str)));
                    j = 0;
                }
            } catch (Throwable th2) {
                th = th2;
                i = 0;
            }
            C9370t.m44279a("TNCManager", "handleTncProbe, local: " + this.f44256g + DinamicConstant.DINAMIC_PREFIX_AT + this.f44255fo + " svr: " + i + DinamicConstant.DINAMIC_PREFIX_AT + j + TextNode.PADDING_TEXT + str);
            if (j <= this.f44255fo) {
                return;
            }
            this.f44256g = i;
            this.f44255fo = j;
            C9151a.m42942a(this.f44263mj, m47375vf(), 0).edit().putInt("tnc_probe_cmd", i).putLong("tnc_probe_version", j).apply();
            if (this.f44256g != 10000 || (c9859tM47382w = m47382w()) == null) {
                return;
            }
            Random random = new Random(System.currentTimeMillis());
            int i2 = c9859tM47382w.f44282l;
            long jNextInt = i2 > 0 ? ((long) random.nextInt(i2)) * 1000 : 0L;
            C9370t.m44279a("TNCManager", "handleTncProbe, updateConfig delay: " + jNextInt + TextNode.PADDING_TEXT + str);
            m47368vf(true, jNextInt);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m47368vf(boolean z, long j) {
        if (this.f44267vf.hasMessages(10000)) {
            return;
        }
        Message messageObtainMessage = this.f44267vf.obtainMessage();
        messageObtainMessage.what = 10000;
        messageObtainMessage.arg1 = z ? 1 : 0;
        if (j > 0) {
            this.f44267vf.sendMessageDelayed(messageObtainMessage, j);
        } else {
            this.f44267vf.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m47359a(boolean z) {
        C9859t c9859tM47382w = m47382w();
        if (c9859tM47382w == null) {
            return;
        }
        C9370t.m44279a("TNCManager", "doUpdateRemote, ".concat(String.valueOf(z)));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && this.f44252a + (((long) c9859tM47382w.f44289z) * 1000) > jElapsedRealtime) {
            C9370t.m44279a("TNCManager", "doUpdateRemote, time limit");
        } else {
            this.f44252a = jElapsedRealtime;
            C9858mj.m47384vf().m47386vf(this.f44266tn, this.f44263mj).m47409t();
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m47362fo() {
        C9370t.m44279a("TNCManager", "resetTNCControlState");
        this.f44270z = 0;
        this.f44261l.clear();
        this.f44260ju.clear();
        this.f44257h = 0;
        this.f44262lg.clear();
        this.f44264qa.clear();
    }

    /* JADX INFO: renamed from: a */
    private boolean m47360a(int i) {
        if (i < 100 || i >= 1000) {
            return true;
        }
        C9859t c9859tM47382w = m47382w();
        return (c9859tM47382w == null || TextUtils.isEmpty(c9859tM47382w.f44281ju) || !c9859tM47382w.f44281ju.contains(String.valueOf(i))) ? false : true;
    }
}
