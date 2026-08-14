package com.byazt.uyg;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p418hq.UGFrameLayout;
import com.byazt.p537nb.C9101qa;
import com.byazt.p553nv.AbstractC9253vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1574uc.webview.export.media.MessageID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.uyg.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1989, 16})
public class C10293vf extends AbstractC9253vf {
    public C10293vf(Context context) {
        super(context);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: au, reason: merged with bridge method [inline-methods] */
    public UGFrameLayout mo29260vf() {
        UGFrameLayout uGFrameLayout = new UGFrameLayout(this.f35222a);
        uGFrameLayout.m36831vf(this);
        return uGFrameLayout;
    }

    @Override // com.byazt.p553nv.AbstractC9253vf, com.byazt.p413hl.C8138vf, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
    }

    /* JADX INFO: renamed from: vf */
    public void m50335vf(long j, long j2) {
        C9101qa c9101qa;
        JSONObject jSONObjectM42687t;
        if (!m36731vf(12) || (c9101qa = this.f35233ce.get(12)) == null || (jSONObjectM42687t = c9101qa.m42687t()) == null) {
            return;
        }
        jSONObjectM42687t.optString("type");
        JSONArray jSONArrayOptJSONArray = jSONObjectM42687t.optJSONArray("actions");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("type");
                int iOptInt = jSONObjectOptJSONObject.optInt("progress") * 1000;
                if (iOptInt > j2) {
                    iOptInt = (int) j2;
                }
                if (j == iOptInt && TextUtils.equals(strOptString, MessageID.onShow)) {
                    AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36658a = m36658a(this);
                    String strOptString2 = jSONObjectOptJSONObject.optString("nodeId");
                    if (abstractViewOnTouchListenerC8137tM36658a != null) {
                        abstractViewOnTouchListenerC8137tM36658a.m36670dt(strOptString2).m36660a(0);
                    }
                }
            }
        }
    }
}
