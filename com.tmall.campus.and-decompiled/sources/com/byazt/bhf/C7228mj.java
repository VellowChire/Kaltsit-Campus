package com.byazt.bhf;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.ezd.C7726a;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7101oi;
import com.byazt.p271az.C7102or;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p704uq.C10255dt;
import com.byazt.p704uq.C10256g;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10261w;
import com.byazt.p704uq.C10262y;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.xft.C10710vf;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bhf.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 120})
public class C7228mj {

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f30191vf = false;

    /* JADX INFO: renamed from: vf */
    public static void m29652vf(Context context, C7102or c7102or, C7088k c7088k, boolean z, long j) {
        if (context == null || c7088k == null || c7102or == null || !C9390c.m44357a().m52238da()) {
            return;
        }
        boolean z2 = c7102or.m28645dt() == 1;
        boolean z3 = c7102or.m28699y() == 1;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("splash_load_type", c7102or.m28687vf());
            jSONObject.put("server_load_type", c7102or.m28635a());
            jSONObject.put("tmax_type", c7102or.m28679s());
            if (z) {
                jSONObject.put("splash_final_type", "cache_ad");
            } else {
                jSONObject.put("splash_final_type", "real_time_ad");
            }
            jSONObject.put("active_type", c7102or.m28680t());
            jSONObject.put("splash_creative_type", c7102or.m28645dt());
            if (c7102or.m28674p() > 0) {
                if (c7102or.m28674p() == 22) {
                    jSONObject.put("check_cloud_error_code", c7102or.m28701yz());
                }
                jSONObject.put("splash_get_cache_error_code", c7102or.m28674p());
            }
            if (z2) {
                if (z3) {
                    jSONObject.put("cache_image_duration", c7102or.m28668mj());
                } else {
                    jSONObject.put("download_image_duration", c7102or.m28694w());
                    jSONObject.put("download_client_start_time", c7102or.m28676qa());
                    jSONObject.put("download_net_time", c7102or.m28643cz());
                    jSONObject.put("download_client_end_time", c7102or.m28659jq());
                    jSONObject.put("img_conttype", c7102or.m28684td());
                    jSONObject.put("img_net_bframe_time", c7102or.m28667mg());
                    jSONObject.put("img_net_aframe_time", c7102or.m28653gn());
                }
                if (!z) {
                    jSONObject.put("client_start_time", c7102or.m28663l());
                    jSONObject.put("network_time", c7102or.m28661ju());
                    jSONObject.put("sever_time", c7102or.m28654h());
                    jSONObject.put("client_end_time", c7102or.m28665lg());
                }
                jSONObject.put("load_duration", c7102or.m28656i());
                jSONObject.put("image_resolution", c7102or.m28649fo());
                jSONObject.put("image_cachetype", c7102or.m28699y());
                jSONObject.put("image_size", c7102or.m28651g());
            }
            if (c7102or.m28648e() > 0) {
                jSONObject.put("real_user_duration", j - c7102or.m28648e());
            }
            jSONObject.put("sdk_parallel_load", 1);
            jSONObject.put("switch_thread_time", c7102or.m28675pw());
            jSONObject.put("on_call_back_time", c7102or.m28697ww());
            jSONObject.put("load_suc_time", c7102or.m28671n());
            jSONObject.put("is_boost", C10096vf.m49112i());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C8567dt.m39491vf(c7088k, "splash_ad", "splash_ad_loadtime", j - c7102or.m28640c(), jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29656vf(C7102or c7102or) {
        if (c7102or == null) {
            return;
        }
        c7102or.m28690vf(System.currentTimeMillis() - c7102or.m28640c());
    }

    /* JADX INFO: renamed from: vf */
    public static void m29659vf(C7102or c7102or, C7102or c7102or2) {
        if (c7102or == null || c7102or2 == null) {
            return;
        }
        c7102or.m28664l(System.currentTimeMillis());
        c7102or2.m28664l(System.currentTimeMillis());
        if (C9400jq.f41843t.get()) {
            c7102or.m28681t(0);
            c7102or2.m28681t(0);
            C9400jq.f41843t.set(false);
        } else {
            c7102or.m28681t(1);
            c7102or2.m28681t(1);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m29658vf(C7102or c7102or, long j) {
        if (c7102or == null) {
            return;
        }
        c7102or.m28637a(j);
    }

    /* JADX INFO: renamed from: a */
    public static void m29647a(C7102or c7102or, long j) {
        if (c7102or == null) {
            return;
        }
        c7102or.m28682t(j);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29663vf(C7102or c7102or, C10262y c10262y) {
        if (c7102or == null || c10262y == null) {
            return;
        }
        if (c10262y.m50235i()) {
            c7102or.m28646dt(2);
        } else {
            c7102or.m28646dt(1);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m29667vf(C7102or c7102or, boolean z) {
        if (c7102or == null) {
            return;
        }
        if (z) {
            c7102or.m28657i(1);
        } else {
            c7102or.m28657i(2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m29661vf(C7102or c7102or, C7726a c7726a, Map<String, String> map) {
        if (c7726a == null || c7102or == null) {
            return;
        }
        int iM33743a = c7726a.m33743a();
        if (c7102or.m28651g() == 0.0d) {
            c7102or.m28688vf(iM33743a / 1024.0f);
        }
        Bitmap bitmapM33747vf = c7726a.m33747vf();
        if (bitmapM33747vf != null && TextUtils.isEmpty(c7102or.m28649fo())) {
            c7102or.m28691vf(bitmapM33747vf.getWidth() + "X" + bitmapM33747vf.getHeight());
        }
        if (map == null || map.size() <= 0 || c7102or.m28702z() != null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    jSONObject.put(str, map.get(str));
                } catch (Exception unused) {
                }
            }
        }
        c7102or.m28692vf(jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29662vf(C7102or c7102or, C10261w c10261w) {
        if (c7102or == null || c10261w == null) {
            return;
        }
        long jM50222w = c10261w.m50222w();
        long jM50223y = c10261w.m50223y();
        long jM50220mj = c10261w.m50220mj();
        long jM50217g = c10261w.m50217g();
        c7102or.m28647dt(jM50222w);
        c7102or.m28658i(jM50220mj);
        c7102or.m28696w(jM50223y);
        c7102or.m28670mj(jM50217g);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29653vf(C7088k c7088k, C7102or c7102or, C10262y c10262y) {
        if (c7088k == null || c7102or == null || c10262y == null || c10262y.m50235i() || c7102or.m28699y() == 1 || !C9390c.m44357a().m52238da()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("image_size", c7102or.m28651g());
            jSONObject.put("image_resolution", c7102or.m28649fo());
            jSONObject.put("download_client_start_time", c7102or.m28676qa());
            jSONObject.put("download_net_time", c7102or.m28643cz());
            jSONObject.put("download_client_end_time", c7102or.m28659jq());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C8567dt.m39491vf(c7088k, "splash_ad", "download_image_duration", System.currentTimeMillis() - c7102or.m28685tn(), jSONObject);
    }

    /* JADX INFO: renamed from: t */
    public static void m29649t(C7102or c7102or, long j) {
        if (c7102or == null) {
            return;
        }
        c7102or.m28703z(j);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29664vf(C7102or c7102or, C10262y c10262y, long j) {
        if (c7102or == null || c10262y == null) {
            return;
        }
        long jM50239mj = c10262y.m50239mj();
        c7102or.m28650fo(j - jM50239mj);
        c7102or.m28641c(c10262y.m50248y() - jM50239mj);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29670vf(boolean z, C7088k c7088k, C7762a c7762a, final C10258mj c10258mj) {
        if (c7762a == null || c10258mj == null) {
            return;
        }
        final C10935a c10935aM29650vf = m29650vf(c7762a, z ? 4 : 3, c7088k);
        if (c10935aM29650vf == null) {
            return;
        }
        C10944h.m53426vf().m53456t(new InterfaceC7545vf() { // from class: com.byazt.bhf.mj.1
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                int iM50194mj;
                int iM50190dt;
                JSONObject jSONObject = new JSONObject();
                C10258mj c10258mj2 = c10258mj;
                if (c10258mj2 != null) {
                    iM50194mj = c10258mj2.m50194mj();
                    iM50190dt = c10258mj.m50190dt();
                } else {
                    iM50194mj = 1;
                    iM50190dt = -1;
                }
                try {
                    jSONObject.put("if_have_cache", iM50194mj);
                    jSONObject.put("if_have_rt_ads", iM50190dt);
                } catch (Throwable unused) {
                }
                return c10935aM29650vf.m53378a(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private static C10935a m29650vf(C7762a c7762a, int i, C7088k c7088k) {
        String strMo28171dt;
        String strM54522mj;
        String strMo28488w_;
        if (c7088k != null) {
            strMo28171dt = c7088k.mo28171dt();
            strMo28488w_ = c7088k.mo28488w_();
            strM54522mj = C11136po.m54533qa(c7088k);
        } else {
            strMo28171dt = null;
            strM54522mj = null;
            strMo28488w_ = null;
        }
        if (TextUtils.isEmpty(strM54522mj)) {
            strM54522mj = C11136po.m54522mj();
        }
        C10935a c10935aM53393t = C10935a.m53374a().m53399w(strM54522mj).m53395vf(i).m53393t(c7762a.mo28810dt());
        if (strMo28171dt != null) {
            c10935aM53393t.m53379dt(strMo28171dt);
        }
        if (strMo28488w_ != null) {
            c10935aM53393t.m53401y(strMo28488w_);
        }
        return c10935aM53393t;
    }

    /* JADX INFO: renamed from: vf */
    public static void m29668vf(final C7762a c7762a, final long j) {
        if (c7762a == null) {
            return;
        }
        C10944h.m53426vf().m53477vf(new InterfaceC7545vf() { // from class: com.byazt.bhf.mj.2
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("publisher_timeout_control", j);
                } catch (Throwable unused) {
                }
                return C10935a.m53374a().m53395vf(3).m53393t(c7762a.mo28810dt()).m53399w(C11136po.m54522mj()).m53378a(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m29665vf(C7102or c7102or, C10262y c10262y, long j, C7088k c7088k) {
        if (c10262y == null || c7102or == null || c7088k == null) {
            return;
        }
        if (!c10262y.m50235i()) {
            C7232y.m29835vf(j, false, true, c7088k, 0L, "loadSuccess");
            if (!c10262y.m50247w()) {
                m29658vf(c7102or, SystemClock.elapsedRealtime() - j);
                C8567dt.m39486vf(c7088k, "splash_ad", SystemClock.elapsedRealtime() - j);
            } else {
                m29647a(c7102or, SystemClock.elapsedRealtime() - j);
            }
        }
        m29667vf(c7102or, c10262y.m50247w());
        m29661vf(c7102or, c10262y.m50227dt(), c10262y.m50231g());
        m29664vf(c7102or, c10262y, System.currentTimeMillis());
        m29666vf(c7102or, c10262y.m50236ju());
    }

    /* JADX INFO: renamed from: vf */
    public static void m29666vf(C7102or c7102or, String str) {
        if (c7102or == null) {
            return;
        }
        c7102or.m28638a(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29671vf(boolean z, C7088k c7088k, C7762a c7762a, final boolean z2, final boolean z3) {
        if (c7088k == null || c7762a == null) {
            return;
        }
        final C10935a c10935aM29650vf = m29650vf(c7762a, z ? 4 : 3, c7088k);
        if (c10935aM29650vf == null) {
            return;
        }
        C10944h.m53426vf().m53440a(new InterfaceC7545vf() { // from class: com.byazt.bhf.mj.3
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (!z3) {
                        jSONObject.put("image_CacheType", z2 ? 1 : 2);
                    }
                } catch (Throwable unused) {
                }
                return c10935aM29650vf.m53378a(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m29669vf(boolean z, C7088k c7088k, C7762a c7762a) {
        if (c7088k == null || c7762a == null) {
            return;
        }
        final C10935a c10935aM29650vf = m29650vf(c7762a, z ? 4 : 3, c7088k);
        if (c10935aM29650vf == null) {
            return;
        }
        C10944h.m53426vf().m53446dt(new InterfaceC7545vf() { // from class: com.byazt.bhf.mj.4
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return c10935aM29650vf;
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m29654vf(C7088k c7088k, C10255dt c10255dt) {
        if (c10255dt == null || c7088k == null || !C9390c.m44357a().m52238da()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_control", c10255dt.m50174vf());
            jSONObject.put("render_sequence", c10255dt.m50160a());
            jSONObject.put("real_render_sequence", c10255dt.m50171t());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C8567dt.m39454a(c7088k, "splash_ad", "splash_render_duration", c10255dt.m50178w(), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m29646a(C7088k c7088k, C10255dt c10255dt) {
        if (c7088k == null || c10255dt == null || !C9390c.m44357a().m52238da()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_material_duration", c10255dt.m50163dt());
            jSONObject.put("load_resource_duration", c10255dt.m50168i());
            jSONObject.put("render_duration", c10255dt.m50178w());
            jSONObject.put("ren_seq", c10255dt.m50160a());
            jSONObject.put("real_ren_seq", c10255dt.m50171t());
            jSONObject.put("final_t", c10255dt.m50179y() ? "cache_ad" : "real_time_ad");
            jSONObject.put("load_t", c10255dt.m50167g());
            jSONObject.put("meta_load_Optimization", c7088k.m28489we());
            jSONObject.put("serial_render", c10255dt.m50166fo());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C8567dt.m39469t(c7088k, "splash_ad", "splash_total_duration", c10255dt.m50170mj(), jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29655vf(C7088k c7088k, C10255dt c10255dt, C10256g c10256g) {
        if (c7088k == null || c10256g == null) {
            return;
        }
        if (C7084if.m28061vf(c7088k) == 1) {
            C10710vf.m52546vf("Splash_FullLink", "自渲染 ");
            c10255dt.m50172t(99);
        } else if (c10256g.m50180a()) {
            C10710vf.m52546vf("Splash_FullLink", "模版兜底 ");
            c10255dt.m50172t(99);
        } else {
            int iM28049a = C7084if.m28049a(c7088k);
            C10710vf.m52546vf("Splash_FullLink", "模版渲染 ".concat(String.valueOf(iM28049a)));
            c10255dt.m50172t(iM28049a);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m29648dt(C7102or c7102or, long j) {
        if (c7102or != null) {
            c7102or.m28677qa(System.currentTimeMillis() - j);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m29660vf(C7102or c7102or, C7102or c7102or2, C7101oi c7101oi, int i, int i2) {
        if (c7102or == null || c7102or2 == null) {
            return;
        }
        c7102or.m28689vf(i);
        c7102or.m28636a(i2);
        c7102or.m28666lg(c7101oi.f29432g);
        c7102or2.m28689vf(i);
        c7102or2.m28636a(i2);
        c7102or2.m28666lg(c7101oi.f29432g);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29657vf(C7102or c7102or, int i) {
        if (c7102or == null || c7102or.m28679s() >= i) {
            return;
        }
        c7102or.m28669mj(i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29651vf(int i, C7088k c7088k, String str, int i2) {
        if (i == 2) {
            if (f30191vf) {
                return;
            } else {
                f30191vf = true;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C4576a.a.f11990b, i);
            if (i == 1) {
                jSONObject.put("show_cnt", i2);
            }
            C8567dt.m39461dt(c7088k, str, jSONObject);
        } catch (JSONException unused) {
        }
    }
}
