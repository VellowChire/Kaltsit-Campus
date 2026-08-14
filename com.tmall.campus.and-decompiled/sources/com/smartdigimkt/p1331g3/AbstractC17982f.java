package com.smartdigimkt.p1331g3;

import com.smartdigimkt.p1300c.AbstractC17571i;
import com.smartdigimkt.p1357l.AbstractC18152a;
import com.smartdigimkt.p1442y4.AbstractC19251o;

/* JADX INFO: renamed from: com.smartdigimkt.g3.f */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17982f {

    /* JADX INFO: renamed from: a */
    public static final String f66535a;

    /* JADX INFO: renamed from: b */
    public static final String f66536b;

    /* JADX INFO: renamed from: c */
    public static final String f66537c;

    /* JADX INFO: renamed from: d */
    public static final String f66538d;

    static {
        StringBuilder sb = new StringBuilder();
        String str = AbstractC19251o.f71020g;
        String strM76523a = AbstractC17571i.m76523a(sb, str, "_verify");
        f66535a = strM76523a;
        String strM77238a = AbstractC18152a.m77238a(str, "_redownload");
        f66536b = strM77238a;
        String strM77238a2 = AbstractC18152a.m77238a(str, "_allow_install_in_bg");
        f66537c = strM77238a2;
        StringBuilder sb2 = new StringBuilder("CREATE TABLE IF NOT EXISTS download_task(unique_id TEXT ,click_id TEXT ,request_id TEXT ,offer_id TEXT ,pkg_name TEXT ,url TEXT ,title TEXT ,deeplink_click_action TEXT ,icon_url TEXT ,deeplink_url TEXT ,file_path TEXT ,placement_id TEXT ,ad_source_id TEXT ,network_firm_id TEXT ,app_name TEXT ,download_failed_scene_list TEXT ,dsp_id TEXT ,action_offer_download_tk TEXT ,app_desc TEXT ,");
        sb2.append(strM76523a);
        sb2.append(" INTEGER ,enable_use_webview_ua INTEGER ,download_type INTEGER ,notification_type INTEGER ,int_open_switch INTEGER ,int_open_time INTEGER ,offer_source_type INTEGER ,part_count INTEGER ,enable_part_download INTEGER ,download_start_timestamp INTEGER ,download_end_timestamp INTEGER ,status INTEGER ,is_upload_installed_agentevent INTEGER ,progress INTEGER ,file_size INTEGER ,");
        sb2.append(strM77238a);
        sb2.append(" INTEGER ,");
        f66538d = AbstractC17571i.m76523a(sb2, strM77238a2, " INTEGER ,offer_cache_time INTEGER ,downloading_scene INTEGER ,recover_download_scene INTEGER)");
    }
}
