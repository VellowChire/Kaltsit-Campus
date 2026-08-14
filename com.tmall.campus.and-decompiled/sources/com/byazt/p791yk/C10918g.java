package com.byazt.p791yk;

import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.byazt.lzt.InterfaceC8878vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7875fo;
import com.byazt.p376ft.InterfaceC7883z;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p530mv.C8998vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.pto.C9521a;
import com.byazt.pto.C9525vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.byazt.yk.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1012, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10918g implements InterfaceC7883z {

    /* JADX INFO: renamed from: a */
    public static final Handler f49548a = new Handler(C8653i.m40016a());

    /* JADX INFO: renamed from: t */
    public static final Runnable f49549t = new Runnable() { // from class: com.byazt.yk.g.2
        @Override // java.lang.Runnable
        public void run() {
            C8651a.m40009vf("TMe", "--==--- upload event routine");
            C8998vf.m42106t("csj_mediation");
            C10918g.m53263a();
        }
    };

    /* JADX INFO: renamed from: vf */
    public InterfaceC8878vf<C10922vf> f49550vf;

    @Override // com.byazt.p376ft.InterfaceC7883z
    /* JADX INFO: renamed from: vf */
    public void mo34858vf(final List<InterfaceC7873a> list, @Nullable final InterfaceC7875fo interfaceC7875fo) {
        if (list != null && list.size() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            final ArrayList arrayList = new ArrayList();
            int i = 0;
            JSONObject jSONObject = null;
            for (InterfaceC7873a interfaceC7873a : list) {
                JSONObject jSONObjectMo34749mj = interfaceC7873a.mo34749mj();
                byte bMo34748i = interfaceC7873a.mo34748i();
                byte bMo34745dt = interfaceC7873a.mo34745dt();
                if (bMo34748i == 2 && bMo34745dt == 3) {
                    m53264a(jSONObjectMo34749mj, list.size(), jCurrentTimeMillis, i, jSONObject);
                    arrayList.add(new C10920mj(interfaceC7873a.mo34750t(), jSONObjectMo34749mj));
                } else {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("not_v3", jSONObjectMo34749mj);
                        jSONObject2.putOpt("batchId", Long.valueOf(jCurrentTimeMillis));
                        jSONObject2.putOpt("batchIndex", Integer.valueOf(i));
                    } catch (Throwable unused) {
                    }
                }
                i++;
                jSONObject = jSONObjectMo34749mj;
            }
            if (arrayList.size() > 0) {
                C8653i.m40023mj().execute(new Runnable() { // from class: com.byazt.yk.g.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C10919i c10919iM53266vf = C10918g.this.m53266vf(arrayList);
                        if (interfaceC7875fo == null || c10919iM53266vf == null) {
                            return;
                        }
                        C9521a c9521a = new C9521a(c10919iM53266vf.f49558vf, c10919iM53266vf.f49555a, c10919iM53266vf.f49557t, c10919iM53266vf.f49556dt, "");
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new C9525vf(c9521a, list));
                        interfaceC7875fo.mo34780vf(arrayList2);
                        if (c10919iM53266vf.f49558vf) {
                            C10918g.m53263a();
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m53263a() {
        Handler handler = f49548a;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(f49549t, C8155a.m36855a().m41504po());
    }

    /* JADX INFO: renamed from: vf */
    private void m53268vf(JSONObject jSONObject, int i, long j, int i2, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString("event_extra");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(strOptString);
                jSONObject3.putOpt("size", Integer.valueOf(i));
                jSONObject3.putOpt("batchId", Long.valueOf(j));
                jSONObject3.putOpt("batchIndex", Integer.valueOf(i2));
                jSONObject3.putOpt("preEventId", jSONObject2 != null ? jSONObject2.optString(UTDataCollectorNodeColumn.EVENT_ID) : BiddingConst.ADN_ID.OTHER);
                jSONObject.put("event_extra", jSONObject3.toString());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53264a(JSONObject jSONObject, int i, long j, int i2, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                if (jSONObjectOptJSONObject != null) {
                    m53268vf(jSONObjectOptJSONObject, i, j, i2, jSONObject2 != null ? jSONObject2.optJSONObject("params") : null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public C10919i m53266vf(List<C10922vf> list) {
        try {
            if (this.f49550vf == null) {
                this.f49550vf = C8155a.m36856vf();
            }
        } catch (Exception unused) {
        }
        InterfaceC8878vf<C10922vf> interfaceC8878vf = this.f49550vf;
        if (interfaceC8878vf == null) {
            return null;
        }
        return interfaceC8878vf.mo41291vf(list);
    }
}
