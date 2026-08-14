package com.byazt.p752ws;

import com.byazt.ogx.C9285a;
import com.byazt.p412hj.AbstractC8134a;
import com.byazt.p429ia.AbstractC8214dt;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.e */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU})
public class C10512e extends AbstractC8214dt<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f47987vf;

    public C10512e(C9397gn c9397gn) {
        this.f47987vf = new WeakReference<>(c9397gn);
    }

    /* JADX INFO: renamed from: vf */
    public static void m51437vf(C8213cz c8213cz, final C9397gn c9397gn) {
        c8213cz.m37275vf("mallTopbarClick", new AbstractC8214dt.a() { // from class: com.byazt.ws.e.1
            @Override // com.byazt.p429ia.AbstractC8214dt.a
            /* JADX INFO: renamed from: vf */
            public AbstractC8214dt mo37291vf() {
                return new C10512e(c9397gn);
            }
        });
    }

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo37287vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C9420y.m44864qa().m44877bp();
        WeakReference<C9397gn> weakReference = this.f47987vf;
        if (weakReference == null) {
            return;
        }
        if (weakReference.get() == null || jSONObject == null) {
            m37285t();
            return;
        }
        String strOptString = jSONObject.optString("schema");
        if (strOptString.isEmpty()) {
            m37285t();
        } else {
            m51442vf(strOptString, jSONObject.optBoolean("sync_auth", false));
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m51442vf(final String str, boolean z) throws JSONException {
        final JSONObject jSONObject = new JSONObject();
        if (2 == C9285a.m43852vf().m43858i()) {
            m51441vf(str, jSONObject);
            return;
        }
        int iM43865vf = C9285a.m43852vf().m43865vf(new AbstractC8134a() { // from class: com.byazt.ws.e.2
            @Override // com.byazt.p412hj.AbstractC8134a
            /* JADX INFO: renamed from: vf */
            public void mo36630vf(Object obj) {
                if (obj instanceof Map) {
                    Map map = (Map) obj;
                    if (map.containsKey("code")) {
                        Object obj2 = map.get("code");
                        if (obj2 instanceof String) {
                            try {
                                int i = Integer.parseInt((String) obj2);
                                if (i == 1) {
                                    C10512e.this.m51441vf(str, jSONObject);
                                    return;
                                }
                                try {
                                    jSONObject.putOpt("code", Integer.valueOf(i));
                                } catch (JSONException unused) {
                                }
                                C10512e.this.m51436vf(i, "授权失败");
                                C10512e.this.m37286vf(jSONObject);
                                return;
                            } catch (NumberFormatException unused2) {
                            }
                        }
                    }
                }
                try {
                    jSONObject.putOpt("code", -1);
                } catch (JSONException unused3) {
                }
                C10512e.this.m51436vf(-1, "授权失败");
                C10512e.this.m37286vf(jSONObject);
            }
        }, z);
        jSONObject.putOpt("code", Integer.valueOf(iM43865vf));
        if (iM43865vf != 1) {
            m51436vf(iM43865vf, "执行授权失败");
            m37286vf(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51441vf(String str, JSONObject jSONObject) {
        int iM43867vf = C9285a.m43852vf().m43867vf(str);
        try {
            jSONObject.putOpt("code", Integer.valueOf(iM43867vf));
        } catch (JSONException unused) {
        }
        if (iM43867vf != 1) {
            m51436vf(iM43867vf, "schema 解析失败");
        }
        m37286vf(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51436vf(int i, String str) {
        C8826qa.m41121a("MallTopBarClickMethod", "code = " + i + ", msg = " + str);
        C8820mg.m41054vf(C9390c.getContext(), "努力加载中，请稍后再试", 1);
    }

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: dt */
    public void mo37283dt() {
        this.f47987vf = null;
    }
}
