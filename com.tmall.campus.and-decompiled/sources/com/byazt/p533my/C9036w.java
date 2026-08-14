package com.byazt.p533my;

import androidx.annotation.NonNull;
import com.byazt.p295cb.C7321l;
import com.byazt.p356et.C7703w;
import com.byazt.p360f.C7733dt;
import com.byazt.p360f.C7734i;
import com.byazt.p360f.C7736vf;
import com.byazt.p402h.C8093dt;
import com.byazt.p425hx.C8187vf;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p493kx.C8754g;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p620r.C9692a;
import com.byazt.p620r.C9698w;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.my.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1396, 80})
public class C9036w {
    /* JADX INFO: renamed from: vf */
    public static void m42451vf(DownloadInfo downloadInfo, JSONObject jSONObject) {
        try {
            m42448t(downloadInfo, jSONObject);
            C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
            if (c8782aM40720vf == null) {
                return;
            }
            jSONObject.put("is_update_download", c8782aM40720vf.m40819jr() ? 1 : 2);
            m42450vf(c8782aM40720vf, jSONObject);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42447a(DownloadInfo downloadInfo, JSONObject jSONObject) {
        C8782a c8782aM40720vf;
        if (jSONObject == null || (c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo)) == null) {
            return;
        }
        try {
            m42448t(downloadInfo, jSONObject);
            jSONObject.putOpt("time_after_click", Long.valueOf(System.currentTimeMillis() - c8782aM40720vf.m40799em()));
            jSONObject.putOpt("click_download_size", Long.valueOf(c8782aM40720vf.m40817if()));
            jSONObject.putOpt("download_length", Long.valueOf(downloadInfo.getCurBytes()));
            jSONObject.putOpt("download_apk_size", Long.valueOf(downloadInfo.getTotalBytes()));
            c8782aM40720vf.m40853td();
            C8754g.m40667vf().m40669vf(c8782aM40720vf);
            jSONObject.put("click_pause_times", c8782aM40720vf.m40865ww());
            long totalBytes = downloadInfo.getTotalBytes();
            long curBytes = downloadInfo.getCurBytes();
            jSONObject.put("download_percent", (curBytes < 0 || totalBytes <= 0) ? 0.0d : curBytes / totalBytes);
            jSONObject.put("download_status", downloadInfo.getRealStatus());
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jM40867xj = c8782aM40720vf.m40867xj();
            if (jM40867xj > 0) {
                jSONObject.put("time_from_start_download", jCurrentTimeMillis - jM40867xj);
            }
            long jM40875yz = c8782aM40720vf.m40875yz();
            if (jM40875yz > 0) {
                jSONObject.put("time_from_download_resume", jCurrentTimeMillis - jM40875yz);
            }
            jSONObject.putOpt("fail_status", Integer.valueOf(c8782aM40720vf.m40837n()));
            jSONObject.putOpt("fail_msg", c8782aM40720vf.m40845r());
            jSONObject.put("download_failed_times", c8782aM40720vf.m40798e());
            jSONObject.put("can_show_notification", C8093dt.m36342vf() ? 1 : 2);
            jSONObject.put("first_speed_time", downloadInfo.getFirstSpeedTime());
            jSONObject.put("all_connect_time", downloadInfo.getAllConnectTime());
            jSONObject.put("download_prepare_time", downloadInfo.getDownloadPrepareTime());
            jSONObject.put(MUSMonitor.KEY_DOWNLOAD_TIME, downloadInfo.getRealDownloadTime() + downloadInfo.getAllConnectTime() + downloadInfo.getDownloadPrepareTime());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m42448t(DownloadInfo downloadInfo, JSONObject jSONObject) {
        if (downloadInfo != null) {
            try {
                jSONObject.putOpt("total_bytes", Long.valueOf(downloadInfo.getTotalBytes()));
                jSONObject.putOpt("cur_bytes", Long.valueOf(downloadInfo.getCurBytes()));
                jSONObject.putOpt("chunk_count", Integer.valueOf(downloadInfo.getChunkCount()));
                jSONObject.putOpt("app_name", downloadInfo.getTitle());
                jSONObject.putOpt("network_quality", downloadInfo.getNetworkQuality());
                jSONObject.putOpt("save_path", downloadInfo.getSavePath());
                jSONObject.putOpt("file_name", downloadInfo.getName());
                jSONObject.putOpt("download_status", Integer.valueOf(downloadInfo.getRealStatus()));
                C8782a c8782aM40719vf = C8759w.m40707vf().m40719vf(downloadInfo.getId());
                if (c8782aM40719vf != null) {
                    jSONObject.putOpt("click_download_time", Long.valueOf(c8782aM40719vf.m40799em()));
                    jSONObject.putOpt("click_download_size", Long.valueOf(c8782aM40719vf.m40817if()));
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return;
            }
        }
        jSONObject.putOpt("permission_notification", Integer.valueOf(C8093dt.m36342vf() ? 1 : 2));
        jSONObject.putOpt("network_available", Integer.valueOf(C7703w.m33510t(C7321l.getContext()) ? 1 : 2));
        jSONObject.putOpt("network_is_wifi", Integer.valueOf(C7703w.m33475a(C7321l.getContext()) ? 1 : 2));
    }

    /* JADX INFO: renamed from: vf */
    public static void m42450vf(C8782a c8782a, JSONObject jSONObject) {
        if (jSONObject == null || c8782a == null) {
            return;
        }
        try {
            jSONObject.put("is_patch_apply_handled", c8782a.m40838o() ? 1 : 0);
            jSONObject.put("origin_mime_type", c8782a.m40785b());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42453vf(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            return;
        }
        JSONArray jSONArrayM37113i = C8187vf.m37102vf(i).m37113i("ah_report_config");
        if (jSONArrayM37113i != null) {
            for (int i2 = 0; i2 < jSONArrayM37113i.length(); i2++) {
                try {
                    String string = jSONArrayM37113i.getString(i2);
                    C9698w.vf vfVarM33807vf = C7736vf.m33807vf(string);
                    if (vfVarM33807vf != null) {
                        jSONObject.put(string.replaceAll("\\.", "_"), vfVarM33807vf.m46511w() + "_" + vfVarM33807vf.m46503mj());
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        }
        try {
            jSONObject.put("is_unknown_source_enabled", C9692a.m46269vf(C9018t.m42238k()) ? 1 : 2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m42449vf(@NonNull JSONObject jSONObject, InterfaceC8783vf interfaceC8783vf) {
        C9031ju.m42418vf(jSONObject, AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, C9031ju.m42414vf(interfaceC8783vf.mo40695w(), "open_url_not_exist"));
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m42446a(@NonNull JSONObject jSONObject, InterfaceC8783vf interfaceC8783vf) {
        C9031ju.m42418vf(jSONObject, C7734i.m33783fo().replaceAll("\\.", "_") + " versionCode", Integer.valueOf(C9031ju.m42388a(C7321l.getContext(), C7734i.m33783fo())));
        C9031ju.m42418vf(jSONObject, C7734i.m33783fo().replaceAll("\\.", "_") + " versionName", C9031ju.m42400t(C7321l.getContext(), C7734i.m33783fo()));
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42452vf(@NonNull JSONObject jSONObject) {
        try {
            jSONObject.putOpt("harmony_api_version", C7733dt.m33773vf());
            jSONObject.putOpt("harmony_release_type", C7733dt.m33771t());
            jSONObject.putOpt("harmony_build_version", C7733dt.m33767dt());
            jSONObject.putOpt("pure_mode", Integer.valueOf(C7733dt.m33776vf(C7321l.getContext()) ? 1 : 2));
            jSONObject.putOpt("pure_mode_enable", Integer.valueOf(C7733dt.m33768i() ? 1 : 2));
            jSONObject.putOpt("harmony_version", C7733dt.m33763a());
            jSONObject.putOpt("pure_enhanced_mode", Integer.valueOf(C7733dt.m33764a(C7321l.getContext()) ? 1 : 2));
            jSONObject.putOpt("pure_enhanced_mode_enable", Integer.valueOf(C7733dt.m33777w() ? 1 : 2));
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }
}
