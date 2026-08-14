package com.byazt.p468js;

import android.text.TextUtils;
import com.byazt.cti.C7427vf;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7105p;
import com.byazt.p468js.C8569g;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9412s;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.DXMsgConstant;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.js.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 700, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8575y {

    /* JADX INFO: renamed from: vf */
    public static volatile C8575y f37991vf;

    /* JADX INFO: renamed from: vf */
    public static C8575y m39660vf() {
        if (f37991vf == null) {
            synchronized (C8575y.class) {
                try {
                    if (f37991vf == null) {
                        f37991vf = new C8575y();
                    }
                } finally {
                }
            }
        }
        return f37991vf;
    }

    private C8575y() {
    }

    /* JADX INFO: renamed from: vf */
    public void m39662vf(final C7088k c7088k, final String str, final boolean z, final boolean z2, final C8569g.vf vfVar) {
        if (c7088k == null || TextUtils.isEmpty(str)) {
            return;
        }
        C7427vf.m31326vf(1);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        new C8569g().m39571vf(new C8569g.vf() { // from class: com.byazt.js.y.1

            /* JADX INFO: renamed from: y */
            public boolean f37999y = false;

            @Override // com.byazt.p468js.C8569g.vf
            /* JADX INFO: renamed from: vf */
            public void mo35768vf(long j) {
                C8569g.vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo35768vf(j);
                }
                m39664vf(false, "resume");
                if (!z) {
                    m39663vf(str, z2);
                }
                C9389a.m44356vf().put("dpl_reject_by_dialog", true);
                C8567dt.m39489vf(c7088k, str, "dpl_popup", System.currentTimeMillis() - jCurrentTimeMillis);
                if (j > C7105p.m28731a()) {
                    C7427vf.m31326vf(2);
                } else {
                    C7427vf.m31326vf(3);
                }
            }

            @Override // com.byazt.p468js.C8569g.vf
            /* JADX INFO: renamed from: vf */
            public void mo35769vf(String str2) {
                C8569g.vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo35769vf(str2);
                }
                m39664vf(false, str2);
            }

            @Override // com.byazt.p468js.C8569g.vf
            /* JADX INFO: renamed from: vf */
            public void mo35770vf(boolean z3) {
                C8569g.vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo35770vf(z3);
                }
                this.f37999y = z3;
                m39664vf(z3, DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX);
                if (!this.f37999y && !z) {
                    m39663vf(str, z2);
                }
                C9389a.m44356vf().put("dpl_reject_by_dialog", false);
            }

            /* JADX INFO: renamed from: vf */
            private void m39663vf(String str2, boolean z3) {
                C7088k c7088k2 = c7088k;
                if (c7088k2 == null || this.f37999y) {
                    return;
                }
                boolean zMo28157cz = c7088k2.mo28157cz();
                C7065cz c7065czMo28227h = c7088k.mo28227h();
                if (c7065czMo28227h == null || c7065czMo28227h.m27676vf()) {
                    return;
                }
                int iM27670t = c7065czMo28227h.m27670t();
                if (zMo28157cz) {
                    return;
                }
                if (iM27670t == 1 || iM27670t == 2) {
                    C9412s.m44725vf(c7088k, str2, z3);
                }
            }

            /* JADX INFO: renamed from: vf */
            private void m39664vf(final boolean z3, final String str2) {
                C10182i.m49728vf(new AbstractRunnableC10183mj("EventData") { // from class: com.byazt.js.y.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (z) {
                            C8567dt.m39468t(c7088k, str, z3 ? "lp_dpl_success" : "lp_dpl_failed");
                            return;
                        }
                        String str3 = z3 ? "dpl_success" : "dpl_failed";
                        HashMap map = new HashMap();
                        boolean zM44954vf = C9420y.m44864qa().m44954vf();
                        map.put("has_focus", Boolean.valueOf(C9420y.m44864qa().m44957vf(true)));
                        map.put("is_background", Boolean.valueOf(zM44954vf));
                        map.put("life", str2);
                        map.put("total_duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                        C8567dt.m39462g(c7088k, str, str3, map);
                        AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                        C7088k c7088k2 = c7088k;
                        if (c7088k2 == null || !z3) {
                            return;
                        }
                        C8575y.m39659a(c7088k2, str);
                    }
                }, 5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m39659a(C7088k c7088k, String str) {
        if (c7088k == null || TextUtils.isEmpty(str)) {
            return;
        }
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        interfaceC10751tM44356vf.put("save_jump_success_time", System.currentTimeMillis());
        JSONObject jSONObjectM28288ll = c7088k.m28288ll();
        if (jSONObjectM28288ll == null) {
            return;
        }
        interfaceC10751tM44356vf.put("save_dpl_success_materialmeta", jSONObjectM28288ll.toString());
        interfaceC10751tM44356vf.put("save_jump_success_ad_tag", str);
    }
}
