package com.baidu.mobads.sdk.internal;

import android.view.ViewGroup;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cy */
/* JADX INFO: loaded from: classes2.dex */
class C5779cy implements InterfaceC5812w {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ int f21520a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ int f21521b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ String f21522c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ C5775cu f21523d;

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17947a(JSONObject jSONObject) {
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17948a(boolean z) {
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: b */
    public void mo17951b(JSONObject jSONObject) {
    }

    public C5779cy(C5775cu c5775cu, int i, int i2, String str) {
        this.f21523d = c5775cu;
        this.f21520a = i;
        this.f21521b = i2;
        this.f21522c = str;
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17943a(ViewGroup viewGroup) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", this.f21523d.m18447e());
        map.put("interstitial_container", viewGroup);
        map.put("entry", Integer.valueOf(this.f21520a));
        map.put("channelId", Integer.valueOf(this.f21521b));
        map.put("novel_id", this.f21522c);
        this.f21523d.m18186a(C5780cz.f21529u, map);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17946a(ViewGroup viewGroup, JSONObject jSONObject) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", this.f21523d.m18447e());
        map.put("interstitial_container", viewGroup);
        map.put("isnight", Boolean.valueOf(this.f21523d.m18448f()));
        map.put("entry", Integer.valueOf(this.f21520a));
        map.put("channelId", Integer.valueOf(this.f21521b));
        map.put("novel_id", this.f21522c);
        map.put("novel_info", jSONObject);
        this.f21523d.m18186a(C5780cz.f21530v, map);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: b */
    public void mo17950b(ViewGroup viewGroup, JSONObject jSONObject) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", this.f21523d.m18447e());
        map.put("banner_container", viewGroup);
        map.put("isnight", Boolean.valueOf(this.f21523d.m18448f()));
        map.put("entry", Integer.valueOf(this.f21520a));
        map.put("channelId", Integer.valueOf(this.f21521b));
        map.put("novel_id", this.f21522c);
        map.put("novel_info", jSONObject);
        this.f21523d.m18186a(C5780cz.f21531w, map);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17945a(ViewGroup viewGroup, ViewGroup viewGroup2, int i) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", this.f21523d.m18447e());
        map.put("banner_container", viewGroup2);
        map.put("interstitial_container", viewGroup);
        map.put("isnight", Boolean.valueOf(this.f21523d.m18448f()));
        map.put("entry", Integer.valueOf(this.f21520a));
        map.put("channelId", Integer.valueOf(this.f21521b));
        map.put("novel_id", this.f21522c);
        map.put("backgroundColor", Integer.valueOf(i));
        this.f21523d.m18186a(C5780cz.f21534z, map);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public JSONObject mo17941a() {
        JSONObject jSONObject = new JSONObject();
        String strM18213i = this.f21523d.m18213i("get_cuid");
        String strM18213i2 = this.f21523d.m18213i("get_oaid");
        try {
            jSONObject.put("cuid", strM18213i);
            jSONObject.put("imei", "");
            jSONObject.put("oaid", strM18213i2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17942a(long j) {
        this.f21523d.f21276k.m18293a("单次阅读器打开时长 = " + j);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: b */
    public void mo17949b(ViewGroup viewGroup) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", viewGroup.getContext());
        map.put("banner_container", viewGroup);
        map.put("entry", Integer.valueOf(this.f21520a));
        map.put("channelId", Integer.valueOf(this.f21521b));
        map.put("novel_id", this.f21522c);
        this.f21523d.m18186a(C5780cz.f21533y, map);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17944a(ViewGroup viewGroup, int i) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", this.f21523d.m18447e());
        map.put("interstitial_container", viewGroup);
        map.put("isnight", Boolean.valueOf(this.f21523d.m18448f()));
        map.put("entry", Integer.valueOf(this.f21520a));
        map.put("channelId", Integer.valueOf(this.f21521b));
        map.put("novel_id", this.f21522c);
        map.put("count_down", Integer.valueOf(i));
        this.f21523d.m18186a(C5780cz.f21524A, map);
    }
}
