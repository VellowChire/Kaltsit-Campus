package com.byazt.p752ws;

import com.byazt.p429ia.AbstractC8214dt;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.bp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 129})
public class C10507bp extends AbstractC8214dt<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f47976vf;

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: dt */
    public void mo37283dt() {
    }

    /* JADX INFO: renamed from: vf */
    public static void m51430vf(C8213cz c8213cz, final C9397gn c9397gn) {
        c8213cz.m37275vf("showAppDetailOrPrivacyDialog", new AbstractC8214dt.a() { // from class: com.byazt.ws.bp.1
            @Override // com.byazt.p429ia.AbstractC8214dt.a
            /* JADX INFO: renamed from: vf */
            public AbstractC8214dt mo37291vf() {
                return new C10507bp(c9397gn);
            }
        });
    }

    public C10507bp(C9397gn c9397gn) {
        this.f47976vf = new WeakReference<>(c9397gn);
    }

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo37287vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C9420y.m44864qa().m44877bp();
        WeakReference<C9397gn> weakReference = this.f47976vf;
        if (weakReference == null) {
            return;
        }
        C9397gn c9397gn = weakReference.get();
        if (c9397gn == null) {
            m37285t();
            return;
        }
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("show_dialog_style");
        if (iOptInt == 1) {
            c9397gn.m44624ww();
        } else if (iOptInt == 2) {
            c9397gn.m44565pw();
        }
    }
}
