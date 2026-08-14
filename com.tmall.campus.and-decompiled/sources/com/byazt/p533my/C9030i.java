package com.byazt.p533my;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p295cb.C7321l;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p425hx.C8187vf;
import com.byazt.p498ld.C8782a;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.my.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1396, 73})
public class C9030i {
    @Nullable
    /* JADX INFO: renamed from: vf */
    public static JSONObject m42384vf() {
        return C7321l.m30801g().optJSONObject("ad");
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m42385vf(DownloadModel downloadModel) {
        if (downloadModel == null) {
            return null;
        }
        if (downloadModel.isAd()) {
            return C9031ju.m42417vf(C7321l.m30801g(), downloadModel.getDownloadSettings());
        }
        return downloadModel.getDownloadSettings();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C8187vf m42363a(DownloadModel downloadModel) {
        return C8187vf.m37105vf(m42385vf(downloadModel));
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static C8187vf m42383vf(InterfaceC8783vf interfaceC8783vf) {
        if (interfaceC8783vf == null) {
            return C8187vf.m37100t();
        }
        if (interfaceC8783vf.mo40693tn() != 0) {
            return C8187vf.m37102vf(interfaceC8783vf.mo40693tn());
        }
        if (interfaceC8783vf.mo40692t()) {
            return C8187vf.m37105vf(m42384vf());
        }
        if (interfaceC8783vf.mo40683jq() != null) {
            return C8187vf.m37105vf(interfaceC8783vf.mo40683jq());
        }
        return C8187vf.m37100t();
    }

    /* JADX INFO: renamed from: vf */
    public static int m42381vf(@NonNull C8187vf c8187vf) {
        return c8187vf.m37116vf("external_storage_permission_path_type", 0);
    }

    /* JADX INFO: renamed from: t */
    public static int m42375t(@NonNull DownloadModel downloadModel) {
        return m42381vf(m42363a(downloadModel));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42366a(InterfaceC8783vf interfaceC8783vf) {
        return m42383vf(interfaceC8783vf).m37116vf("pause_reserve_on_wifi", 0) == 1 && interfaceC8783vf.mo40676cz();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m42379t(InterfaceC8783vf interfaceC8783vf) {
        return m42383vf(interfaceC8783vf).m37116vf("cancel_pause_optimise_wifi_retain_switch", 0) == 1 && interfaceC8783vf.mo40676cz();
    }

    /* JADX INFO: renamed from: vf */
    public static double m42380vf(int i) {
        return C8187vf.m37102vf(i).m37115vf("clean_min_install_size", 0.0d);
    }

    /* JADX INFO: renamed from: a */
    public static long m42362a(int i) {
        return C8187vf.m37102vf(i).m37117vf("storage_min_size", 0L);
    }

    /* JADX INFO: renamed from: t */
    public static long m42376t(int i) {
        return C8187vf.m37102vf(i).m37117vf("clean_fetch_apk_head_time_out", 800L);
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m42368dt(int i) {
        return C8187vf.m37102vf(i).m37117vf("clean_fetch_apk_switch", 0L) == 1;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m42371i(int i) {
        return C8187vf.m37102vf(i).m37117vf("clean_space_before_download_switch", 0L) == 1;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m42387w(int i) {
        return C8187vf.m37102vf(i).m37116vf("clean_space_switch", 0) == 1;
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m42374mj(int i) {
        return C8187vf.m37102vf(i).m37116vf("clean_app_cache_dir", 0) == 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42365a(C8187vf c8187vf) {
        return c8187vf != null && c8187vf.m37116vf("kllk_need_rename_apk", 0) == 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42364a() {
        return C8187vf.m37100t().m37119vf("fix_notification_anr");
    }

    /* JADX INFO: renamed from: t */
    public static boolean m42377t() {
        return C7321l.m30801g().optInt("is_enable_start_install_again") == 1;
    }

    /* JADX INFO: renamed from: dt */
    public static long m42367dt() {
        long jOptLong = C7321l.m30801g().optLong("start_install_interval");
        if (jOptLong == 0) {
            return 300000L;
        }
        return jOptLong;
    }

    /* JADX INFO: renamed from: i */
    public static long m42370i() {
        long jOptLong = C7321l.m30801g().optLong("next_install_min_interval");
        if (jOptLong == 0) {
            return 10000L;
        }
        return jOptLong;
    }

    /* JADX INFO: renamed from: vf */
    public static int m42382vf(C8782a c8782a) {
        return m42383vf((InterfaceC8783vf) c8782a).m37116vf("ttdownloader_app_install_detect_count", 15);
    }

    /* JADX INFO: renamed from: a */
    public static int m42361a(C8782a c8782a) {
        return m42383vf((InterfaceC8783vf) c8782a).m37116vf("ttdownloader_app_install_detect_interval_ms", 20000);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m42378t(C8782a c8782a) {
        return C7321l.m30801g().optInt("market_install_finish_opt_switch", 0) == 1 || m42383vf((InterfaceC8783vf) c8782a).m37116vf("market_install_finish_opt_switch", 0) == 1;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m42369dt(C8782a c8782a) {
        return C7321l.m30801g().optInt("market_install_finish_opt_broadcast", 0) == 1 || m42383vf((InterfaceC8783vf) c8782a).m37116vf("market_install_finish_opt_broadcast", 0) == 1;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m42372i(C8782a c8782a) {
        return C7321l.m30801g().optInt("market_install_finish_opt_polling_thread", 0) == 1 || m42383vf((InterfaceC8783vf) c8782a).m37116vf("market_install_finish_opt_polling_thread", 0) == 1;
    }

    /* JADX INFO: renamed from: w */
    public static int m42386w(C8782a c8782a) {
        return m42383vf((InterfaceC8783vf) c8782a).m37116vf("app_install_keep_receiver_time_s", 60);
    }

    /* JADX INFO: renamed from: mj */
    public static long m42373mj(C8782a c8782a) {
        return m42383vf((InterfaceC8783vf) c8782a).m37117vf("ttdownloader_app_install_detect_sum_timestamp", 600000L);
    }
}
