package com.bykv.p828vk.component.ttvideo.log;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.byazt.p545nl.PluginConstants;
import com.kuaishou.weapon.p887p0.C13009t;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.log.f */
/* JADX INFO: loaded from: classes4.dex */
public class C11344f {

    /* JADX INFO: renamed from: a */
    public long f51859a = -2147483648L;

    /* JADX INFO: renamed from: b */
    public long f51860b = -2147483648L;

    /* JADX INFO: renamed from: c */
    public long f51861c = -2147483648L;

    /* JADX INFO: renamed from: d */
    public long f51862d = -2147483648L;

    /* JADX INFO: renamed from: e */
    public long f51863e = -2147483648L;

    /* JADX INFO: renamed from: f */
    public long f51864f = -2147483648L;

    /* JADX INFO: renamed from: g */
    public int f51865g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h */
    public int f51866h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i */
    public int f51867i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j */
    public int f51868j = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: k */
    public String f51869k = "";

    /* JADX INFO: renamed from: l */
    public String f51870l = "";

    /* JADX INFO: renamed from: m */
    public int f51871m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n */
    public String f51872n = "";

    /* JADX INFO: renamed from: o */
    public String f51873o = "";

    /* JADX INFO: renamed from: p */
    public String f51874p = "";

    /* JADX INFO: renamed from: a */
    public static void m55269a(Map map, String str, int i) {
        if (i != Integer.MIN_VALUE) {
            map.put(str, Integer.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m55270a(Map map, String str, long j) {
        if (j != -2147483648L) {
            map.put(str, Long.valueOf(j));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m55271a(Map map, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m55272a(C11341c c11341c) {
        if (c11341c == null) {
            return null;
        }
        HashMap map = new HashMap();
        m55271a(map, "player_sessionid", this.f51872n);
        m55271a(map, "log_type", "video_playq");
        m55271a(map, PluginConstants.KEY_SDK_VERSION, c11341c.f51836e);
        m55271a(map, C3770a.f5518t, c11341c.f51835d);
        m55271a(map, C13009t.f54763x, c11341c.f51834c);
        m55270a(map, AdvertisementOption.PRIORITY_VALID_TIME, this.f51861c);
        m55270a(map, "vt", this.f51862d);
        m55270a(map, "et", this.f51863e);
        m55270a(map, "lt", this.f51864f);
        m55269a((Map) map, "bc", this.f51865g);
        m55269a((Map) map, BrightRemindSetting.BRIGHT_REMIND, this.f51866h);
        m55269a((Map) map, "vd", c11341c.f51839h);
        m55271a(map, "initial_url", this.f51869k);
        m55271a(map, "init_audio_url", this.f51870l);
        m55269a((Map) map, "watch_dur", this.f51871m);
        m55269a((Map) map, "errt", this.f51867i);
        m55269a((Map) map, "errc", this.f51868j);
        m55270a(map, "ps_t", this.f51859a);
        m55270a(map, "pt_new", this.f51860b);
        m55271a(map, "play_log_id", this.f51873o);
        m55271a(map, "last_sessionid", this.f51874p);
        return new JSONObject((Map<?, ?>) map);
    }
}
