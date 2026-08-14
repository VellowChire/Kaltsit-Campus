package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.dc */
/* JADX INFO: loaded from: classes2.dex */
class C5784dc implements InterfaceC5812w {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5780cz f21548a;

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17947a(JSONObject jSONObject) {
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: b */
    public void mo17951b(JSONObject jSONObject) {
    }

    public C5784dc(C5780cz c5780cz) {
        this.f21548a = c5780cz;
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17943a(ViewGroup viewGroup) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", this.f21548a.m18457f());
        map.put("interstitial_container", viewGroup);
        map.put("entry", Integer.valueOf(this.f21548a.f21539G));
        map.put("channelId", Integer.valueOf(this.f21548a.f21540H));
        map.put("novel_id", this.f21548a.f21541I);
        this.f21548a.m18186a(C5780cz.f21529u, map);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17946a(ViewGroup viewGroup, JSONObject jSONObject) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", this.f21548a.m18457f());
        map.put("interstitial_container", viewGroup);
        map.put("isnight", Boolean.valueOf(this.f21548a.m18458g()));
        map.put("entry", Integer.valueOf(this.f21548a.f21539G));
        map.put("channelId", Integer.valueOf(this.f21548a.f21540H));
        map.put("novel_id", this.f21548a.f21541I);
        map.put("novel_info", jSONObject);
        this.f21548a.m18186a(C5780cz.f21530v, map);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: b */
    public void mo17950b(ViewGroup viewGroup, JSONObject jSONObject) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", this.f21548a.m18457f());
        map.put("banner_container", viewGroup);
        map.put("isnight", Boolean.valueOf(this.f21548a.m18458g()));
        map.put("entry", Integer.valueOf(this.f21548a.f21539G));
        map.put("channelId", Integer.valueOf(this.f21548a.f21540H));
        map.put("novel_id", this.f21548a.f21541I);
        map.put("novel_info", jSONObject);
        this.f21548a.m18186a(C5780cz.f21531w, map);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17945a(ViewGroup viewGroup, ViewGroup viewGroup2, int i) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", this.f21548a.m18457f());
        map.put("banner_container", viewGroup2);
        map.put("interstitial_container", viewGroup);
        map.put("isnight", Boolean.valueOf(this.f21548a.m18458g()));
        map.put("entry", Integer.valueOf(this.f21548a.f21539G));
        map.put("channelId", Integer.valueOf(this.f21548a.f21540H));
        map.put("novel_id", this.f21548a.f21541I);
        map.put("backgroundColor", Integer.valueOf(i));
        this.f21548a.m18186a(C5780cz.f21534z, map);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public JSONObject mo17941a() {
        JSONObject jSONObject = new JSONObject();
        String strM18213i = this.f21548a.m18213i("get_cuid");
        String strM18213i2 = this.f21548a.m18213i("get_oaid");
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
        if (this.f21548a.f21542K != null) {
            this.f21548a.f21542K.onReadTime(j);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: b */
    public void mo17949b(ViewGroup viewGroup) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", viewGroup.getContext());
        map.put("banner_container", viewGroup);
        map.put("entry", Integer.valueOf(this.f21548a.f21539G));
        map.put("channelId", Integer.valueOf(this.f21548a.f21540H));
        map.put("novel_id", this.f21548a.f21541I);
        map.put("isnight", Boolean.valueOf(this.f21548a.m18459x()));
        this.f21548a.m18186a(C5780cz.f21533y, map);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17944a(ViewGroup viewGroup, int i) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", this.f21548a.m18457f());
        map.put("interstitial_container", viewGroup);
        map.put("isnight", Boolean.valueOf(this.f21548a.m18458g()));
        map.put("entry", Integer.valueOf(this.f21548a.f21539G));
        map.put("channelId", Integer.valueOf(this.f21548a.f21540H));
        map.put("novel_id", this.f21548a.f21541I);
        map.put("count_down", Integer.valueOf(i));
        this.f21548a.m18186a(C5780cz.f21524A, map);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5812w
    /* JADX INFO: renamed from: a */
    public void mo17948a(boolean z) {
        RelativeLayout relativeLayout;
        if (this.f21548a.f21543L == null || (relativeLayout = (RelativeLayout) this.f21548a.f21543L.get()) == null) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("novel_activity", (Activity) this.f21548a.f21274i);
        map.put("interstitial_container", null);
        map.put("banner_container", relativeLayout);
        map.put("entry", Integer.valueOf(this.f21548a.f21539G));
        map.put("channelId", Integer.valueOf(this.f21548a.f21540H));
        map.put("novel_id", this.f21548a.f21541I);
        map.put("isnight", Boolean.valueOf(this.f21548a.m18459x()));
        this.f21548a.m18186a(C5780cz.f21534z, map);
    }
}
