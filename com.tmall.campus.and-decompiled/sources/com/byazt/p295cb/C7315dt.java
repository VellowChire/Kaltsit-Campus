package com.byazt.p295cb;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.byazt.p295cb.C7319i;
import com.byazt.p424hw.C8174dt;
import com.byazt.p424hw.C8176t;
import com.byazt.p424hw.InterfaceC8175i;
import com.byazt.p428i.InterfaceC8200fo;
import com.byazt.p493kx.C8754g;
import com.byazt.p493kx.C8755i;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p501lh.C8793a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p533my.C9030i;
import com.byazt.p533my.C9031ju;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.HttpHeaderConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cb.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, 71})
public class C7315dt {

    /* JADX INFO: renamed from: a */
    public C8755i f30807a;

    /* JADX INFO: renamed from: vf */
    public Handler f30810vf;

    /* JADX INFO: renamed from: t */
    public AtomicBoolean f30809t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f30808dt = new AtomicBoolean(false);

    public C7315dt(Handler handler) {
        this.f30810vf = handler;
    }

    /* JADX INFO: renamed from: vf */
    public void m30696vf(C8755i c8755i) {
        this.f30807a = c8755i;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m30698vf() {
        return this.f30808dt.get();
    }

    /* JADX INFO: renamed from: vf */
    public void m30697vf(boolean z) {
        this.f30808dt.set(z);
    }

    /* JADX INFO: renamed from: vf */
    public void m30695vf(final int i, final long j, long j2, final C7319i.vf vfVar) {
        this.f30808dt.set(false);
        if (vfVar == null) {
            return;
        }
        if (!C9030i.m42387w(i) || !C9030i.m42371i(i)) {
            vfVar.mo30780vf();
            return;
        }
        long jM42376t = C9030i.m42376t(i);
        this.f30809t.set(false);
        final String downloadUrl = this.f30807a.f38849a.getDownloadUrl();
        C8782a c8782aM40711a = C8759w.m40707vf().m40711a(downloadUrl);
        if (c8782aM40711a == null) {
            C8755i c8755i = this.f30807a;
            c8782aM40711a = new C8782a(c8755i.f38849a, c8755i.f38852t, c8755i.f38850dt, 0);
            C8759w.m40707vf().m40726vf(c8782aM40711a);
        }
        final C8782a c8782a = c8782aM40711a;
        c8782a.m40816i(false);
        if (C7321l.m30805ju() != null) {
            C7321l.m30805ju();
            c8782a.mo40673a();
        }
        C8174dt.m37028vf().m37034vf(c8782a.mo40694vf());
        boolean zM42368dt = C9030i.m42368dt(i);
        if (j2 > 0) {
            m30688vf(i, downloadUrl, j2, c8782a, j, vfVar);
        } else if (zM42368dt) {
            m30692vf(downloadUrl, c8782a, new C7319i.a() { // from class: com.byazt.cb.dt.1
                @Override // com.byazt.p295cb.C7319i.a
                /* JADX INFO: renamed from: vf */
                public void mo30699vf(long j3) throws Throwable {
                    C7315dt.this.m30688vf(i, downloadUrl, j3, c8782a, j, vfVar);
                }
            });
        } else {
            jM42376t = 0;
        }
        this.f30810vf.postDelayed(new Runnable() { // from class: com.byazt.cb.dt.2
            @Override // java.lang.Runnable
            public void run() {
                if (C7315dt.this.f30809t.get()) {
                    return;
                }
                C7315dt.this.f30809t.set(true);
                vfVar.mo30780vf();
            }
        }, jM42376t);
    }

    /* JADX INFO: renamed from: vf */
    private void m30692vf(String str, C8782a c8782a, final C7319i.a aVar) {
        if (aVar == null) {
            return;
        }
        C8793a.m40908vf(str, new InterfaceC8200fo() { // from class: com.byazt.cb.dt.3
            @Override // com.byazt.p428i.InterfaceC8200fo
            /* JADX INFO: renamed from: vf */
            public void mo30700vf(Map<String, String> map) {
                if (C7315dt.this.f30809t.get()) {
                    return;
                }
                C7315dt.this.f30809t.set(true);
                long jM30684vf = C7315dt.this.m30684vf(map);
                if (jM30684vf > 0) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("apk_size", Long.valueOf(jM30684vf));
                        jSONObject.putOpt("available_space", Long.valueOf(C7315dt.m30681dt()));
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                }
                aVar.mo30699vf(jM30684vf);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public long m30684vf(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (HttpHeaderConstant.CONTENT_LENGTH.equalsIgnoreCase(key)) {
                        return Long.parseLong(value);
                    }
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m30688vf(int i, String str, long j, final C8782a c8782a, long j2, final C7319i.vf vfVar) throws Throwable {
        this.f30809t.set(true);
        if (j > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("apk_size", Long.valueOf(j));
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            long jLongValue = (Double.valueOf((C9030i.m42380vf(i) + 1.0d) * j).longValue() + C9030i.m42362a(i)) - j2;
            long jM30681dt = m30681dt();
            if (jM30681dt < jLongValue) {
                m30691vf(c8782a, jSONObject, jLongValue, jM30681dt);
                m30690vf(c8782a);
                long jM30681dt2 = m30681dt();
                if (jM30681dt2 < jLongValue) {
                    c8782a.m40797dt(true);
                    final String strMo40694vf = c8782a.mo40694vf();
                    C8174dt.m37028vf().m37035vf(strMo40694vf, new InterfaceC8175i() { // from class: com.byazt.cb.dt.4
                    });
                    boolean zM30693vf = m30693vf(i, c8782a, str, jLongValue);
                    if (zM30693vf) {
                        c8782a.m40816i(true);
                    }
                    if (zM30693vf) {
                        return;
                    }
                } else {
                    m30680a(c8782a, jSONObject, jM30681dt, jM30681dt2);
                }
            }
        }
        this.f30810vf.post(new Runnable() { // from class: com.byazt.cb.dt.5
            @Override // java.lang.Runnable
            public void run() {
                vfVar.mo30780vf();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private boolean m30693vf(int i, @NonNull C8782a c8782a, String str, long j) {
        if (!C9030i.m42387w(i)) {
            return false;
        }
        if (C7321l.m30805ju() != null) {
            return C7321l.m30805ju().m51624vf(i, str, true, j);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("show_dialog_result", 3);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41983vf("cleanspace_window_show", jSONObject, c8782a);
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30694vf(final DownloadInfo downloadInfo, long j) {
        int id = downloadInfo.getId();
        boolean zM51624vf = false;
        if (!C9030i.m42387w(id)) {
            return false;
        }
        if (C7321l.m30805ju() != null && (zM51624vf = C7321l.m30805ju().m51624vf(id, downloadInfo.getUrl(), false, j))) {
            C8174dt.m37028vf().m37035vf(downloadInfo.getUrl(), new InterfaceC8175i() { // from class: com.byazt.cb.dt.6
            });
        }
        return zM51624vf;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m30686vf(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("clean_space_install_params", str);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30687vf(int i) {
        if (C9030i.m42387w(i) && C7321l.m30805ju() != null && C7321l.m30805ju().m51621a()) {
            C7321l.m30805ju();
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m30679a() {
        if (C7321l.m30805ju() != null) {
            return C7321l.m30805ju().m51623vf();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: vf */
    private static void m30690vf(C8782a c8782a) throws Throwable {
        long jM30681dt = m30681dt();
        if (C7321l.m30805ju() != null) {
            C7321l.m30805ju();
        }
        C8176t.m37037vf();
        C8176t.m37036a();
        if (C9030i.m42374mj(c8782a.mo40693tn())) {
            C8176t.m37038vf(C7321l.getContext());
        }
        long jM30681dt2 = m30681dt();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("quite_clean_size", Long.valueOf(jM30681dt2 - jM30681dt));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41983vf("clean_quite_finish", jSONObject, c8782a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public static long m30681dt() {
        return C9031ju.m42389a(0L);
    }

    /* JADX INFO: renamed from: vf */
    private void m30691vf(C8782a c8782a, JSONObject jSONObject, long j, long j2) {
        try {
            jSONObject.putOpt("available_space", Long.valueOf(j2));
            jSONObject.putOpt("apk_download_need_size", Long.valueOf(j));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41983vf("clean_space_no_enough_for_download", jSONObject, c8782a);
    }

    /* JADX INFO: renamed from: a */
    private void m30680a(C8782a c8782a, JSONObject jSONObject, long j, long j2) {
        c8782a.m40826l("1");
        C8754g.m40667vf().m40669vf(c8782a);
        try {
            jSONObject.putOpt("quite_clean_size", Long.valueOf(j2 - j));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41983vf("cleanspace_download_after_quite_clean", jSONObject, c8782a);
    }
}
