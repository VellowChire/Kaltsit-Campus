package com.byazt.p610qo;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qo.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1422, 88})
public class C9620fo implements InterfaceC9621g {

    /* JADX INFO: renamed from: vf */
    public static final C9620fo f43219vf = new C9620fo();

    /* JADX INFO: renamed from: a */
    public Map<String, Object> f43220a = new ConcurrentHashMap(1);

    @Override // com.byazt.p610qo.InterfaceC9621g
    /* JADX INFO: renamed from: vf */
    public void mo46092vf(String str, Throwable th) {
        C8826qa.m41136vf("AutoService_boost", "onServiceCreateFailed:".concat(String.valueOf(str)));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", str);
            jSONObject.put("msg", "sv cr failed");
        } catch (JSONException unused) {
        }
        C10944h.m53426vf().m53489vf("ats_b", jSONObject, th);
    }

    @Override // com.byazt.p610qo.InterfaceC9621g
    /* JADX INFO: renamed from: vf */
    public void mo46087vf(C9630z c9630z, int i, String str, Throwable th) {
        C8826qa.m41136vf("AutoService_boost", "onServiceProxyCreateFailed:" + c9630z.f43264w + TextNode.PADDING_TEXT + str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", c9630z.f43264w);
            jSONObject.put("msg", str);
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        C10944h.m53426vf().m53489vf("ats_b_proxy", jSONObject, th);
    }

    @Override // com.byazt.p610qo.InterfaceC9621g
    /* JADX INFO: renamed from: vf */
    public void mo46088vf(C9630z c9630z, Object obj, Object obj2, boolean z, JSONObject jSONObject, Throwable th) {
        Map<String, Object> map;
        if (c9630z == null || obj2 == null || (map = this.f43220a) == null) {
            return;
        }
        map.put(c9630z.f43264w, obj2);
    }

    @Override // com.byazt.p610qo.InterfaceC9621g
    /* JADX INFO: renamed from: vf */
    public void mo46090vf(String str, Object obj, int i, int i2) {
        C8826qa.m41136vf("AutoService_boost", "onServiceRegMsgUpdate:" + str + TextNode.PADDING_TEXT + i + TextNode.PADDING_TEXT + i2);
    }

    @Override // com.byazt.p610qo.InterfaceC9621g
    /* JADX INFO: renamed from: vf */
    public void mo46086vf(int i, String str, Throwable th) {
        C8826qa.m41122a("AutoService_boost", "onServiceException:" + str + " , code=" + i, th);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", str);
            jSONObject.put("code", i);
        } catch (JSONException unused) {
        }
        C10944h.m53426vf().m53489vf("ats_b_e", jSONObject, th);
    }

    @Override // com.byazt.p610qo.InterfaceC9621g
    /* JADX INFO: renamed from: vf */
    public void mo46089vf(String str, Object obj, int i) {
        C8826qa.m41136vf("AutoService_boost", "onServiceCreate:" + str + TextNode.PADDING_TEXT + i);
    }

    @Override // com.byazt.p610qo.InterfaceC9621g
    /* JADX INFO: renamed from: vf */
    public void mo46091vf(String str, Object obj, Object obj2, int i, int i2) {
        C8826qa.m41136vf("AutoService_boost", "onServiceUpdate:" + str + " oldVersion=" + i + " newVersion=" + i2);
    }

    @Override // com.byazt.p610qo.InterfaceC9621g
    /* JADX INFO: renamed from: a */
    public void mo46084a(String str, Object obj, Object obj2, int i, int i2) {
        C8826qa.m41136vf("AutoService_boost", "onShareServiceUpdate:" + str + " oldVersion=" + i + " newVersion=" + i2);
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, Object> m46085vf() {
        return this.f43220a;
    }
}
