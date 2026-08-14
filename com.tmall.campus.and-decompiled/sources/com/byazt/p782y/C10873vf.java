package com.byazt.p782y;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.anythink.core.common.p119f.C4582g;
import com.anythink.core.common.p119f.C4589n;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p428i.AbstractC8202i;
import com.byazt.p428i.AbstractC8206vf;
import com.byazt.p428i.InterfaceC8201g;
import com.byazt.p428i.InterfaceC8204mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p513m.C8884mj;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.InterfaceC9005cz;
import com.byazt.p535n.AbstractC9069t;
import com.byazt.p535n.InterfaceC9048e;
import com.byazt.p535n.InterfaceC9053h;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p734w.C10386g;
import com.byazt.p803z.DownloadStatus;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.adapter.internal.CommonCode;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.ubixnow.ooooo.o0O0o;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.y.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME, 16})
public class C10873vf {
    /* JADX INFO: renamed from: vf */
    public static void m53042vf(DownloadTask downloadTask, BaseException baseException, int i) {
        if (downloadTask == null) {
            return;
        }
        try {
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            if (downloadInfo == null) {
                return;
            }
            InterfaceC9048e monitorDepend = downloadTask.getMonitorDepend();
            boolean zIsMonitorStatus = DownloadStatus.isMonitorStatus(i);
            if (!zIsMonitorStatus && !(zIsMonitorStatus = m53045vf(downloadInfo.getExtraMonitorStatus(), i)) && monitorDepend != null && (monitorDepend instanceof AbstractC9069t)) {
                zIsMonitorStatus = m53045vf(((AbstractC9069t) monitorDepend).mo33427vf(), i);
            }
            if (zIsMonitorStatus) {
                try {
                    InterfaceC9053h depend = downloadTask.getDepend();
                    if (depend != null) {
                        depend.mo33424vf(downloadInfo, baseException, i);
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
                m53040vf(monitorDepend, downloadInfo, baseException, i);
                m53043vf(C9018t.m42243mj(), downloadInfo, baseException, i);
            }
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m53045vf(int[] iArr, int i) {
        if (iArr != null && iArr.length > 0) {
            for (int i2 : iArr) {
                if (i == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static void m53040vf(InterfaceC9048e interfaceC9048e, DownloadInfo downloadInfo, BaseException baseException, int i) {
        if (interfaceC9048e == null) {
            return;
        }
        try {
            String strMo33425a = interfaceC9048e.mo33425a();
            if (TextUtils.isEmpty(strMo33425a)) {
                strMo33425a = "default";
            }
            JSONObject jSONObjectM53035vf = m53035vf(strMo33425a, downloadInfo, baseException, i);
            if (jSONObjectM53035vf == null) {
                jSONObjectM53035vf = new JSONObject();
            }
            interfaceC9048e.mo33426vf(jSONObjectM53035vf);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53043vf(InterfaceC10871a interfaceC10871a, DownloadInfo downloadInfo, BaseException baseException, int i) {
        if (interfaceC10871a == null || !downloadInfo.isNeedSDKMonitor() || TextUtils.isEmpty(downloadInfo.getMonitorScene())) {
            return;
        }
        try {
            JSONObject jSONObjectM53035vf = m53035vf(downloadInfo.getMonitorScene(), downloadInfo, baseException, i);
            if (jSONObjectM53035vf == null) {
                jSONObjectM53035vf = new JSONObject();
            }
            if (i == -1) {
                jSONObjectM53035vf.put("status", baseException.getErrorCode());
            } else {
                m53036vf(i, jSONObjectM53035vf, downloadInfo);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m53036vf(int i, JSONObject jSONObject, DownloadInfo downloadInfo) throws JSONException {
        String str;
        if (i == -5) {
            str = "download_uncomplete";
        } else if (i == -4) {
            str = "download_cancel";
        } else if (i == -3) {
            double downloadSpeed = downloadInfo.getDownloadSpeed();
            if (downloadSpeed >= 0.0d) {
                jSONObject.put("download_speed", downloadSpeed);
            }
            str = "download_success";
        } else if (i == -2) {
            str = "download_pause";
        } else if (i == 0) {
            str = "download_create";
        } else if (i == 2) {
            str = "download_start";
        } else if (i == 6) {
            str = "download_first_start";
        } else {
            str = "";
        }
        jSONObject.put("status", str);
    }

    /* JADX INFO: renamed from: vf */
    public static String m53034vf(String str) {
        try {
            if (TextUtils.isDigitsOnly(str)) {
                return String.valueOf(Long.valueOf(str).longValue() % 100);
            }
            return "";
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v1, types: [org.json.JSONObject] */
    /* JADX INFO: renamed from: vf */
    private static JSONObject m53035vf(String str, DownloadInfo downloadInfo, BaseException baseException, int i) {
        String strM42124a;
        String strM53034vf;
        String strM42126vf;
        int iM42125t;
        String strM41300vf;
        String lastPathSegment;
        String host;
        String path;
        ?? r1 = 0;
        try {
            ?? jSONObject = new JSONObject();
            try {
                InterfaceC9005cz interfaceC9005czM42304z = C9018t.m42304z();
                if (interfaceC9005czM42304z == null) {
                    strM42124a = "";
                    strM53034vf = strM42124a;
                    strM42126vf = strM53034vf;
                    iM42125t = 0;
                } else {
                    strM42124a = interfaceC9005czM42304z.m42124a();
                    strM53034vf = m53034vf(strM42124a);
                    strM42126vf = interfaceC9005czM42304z.m42126vf();
                    iM42125t = interfaceC9005czM42304z.m42125t();
                }
                if (baseException == null || !(baseException instanceof C8884mj)) {
                    strM41300vf = "";
                } else {
                    strM41300vf = ((C8884mj) baseException).m41300vf();
                }
                jSONObject.put("event_page", str);
                jSONObject.put("app_id", strM42126vf);
                jSONObject.put("device_id", strM42124a);
                jSONObject.put("device_id_postfix", strM53034vf);
                jSONObject.put(CommonCode.MapKey.UPDATE_VERSION, iM42125t);
                jSONObject.put("download_status", i);
                if (downloadInfo != null) {
                    jSONObject.put("setting_tag", C8187vf.m37102vf(downloadInfo.getId()).m37114t("setting_tag"));
                    jSONObject.put("download_id", downloadInfo.getId());
                    jSONObject.put("name", downloadInfo.getName());
                    jSONObject.put("url", downloadInfo.getUrl());
                    jSONObject.put("save_path", downloadInfo.getSavePath());
                    jSONObject.put(MUSMonitor.KEY_DOWNLOAD_TIME, downloadInfo.getDownloadTime());
                    jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
                    jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
                    jSONObject.put("network_quality", downloadInfo.getNetworkQuality());
                    jSONObject.put("only_wifi", downloadInfo.isOnlyWifi() ? 1 : 0);
                    jSONObject.put("need_https_degrade", downloadInfo.isNeedHttpsToHttpRetry() ? 1 : 0);
                    jSONObject.put("https_degrade_retry_used", downloadInfo.isHttpsToHttpRetryUsed() ? 1 : 0);
                    jSONObject.put("md5", downloadInfo.getMd5() == null ? "" : downloadInfo.getMd5());
                    jSONObject.put("chunk_count", downloadInfo.getChunkCount());
                    jSONObject.put("is_force", downloadInfo.isForce() ? 1 : 0);
                    jSONObject.put(C4589n.b.f12144h, downloadInfo.getRetryCount());
                    jSONObject.put("cur_retry_time", downloadInfo.getCurRetryTime());
                    jSONObject.put("need_retry_delay", downloadInfo.isNeedRetryDelay() ? 1 : 0);
                    jSONObject.put("need_reuse_first_connection", downloadInfo.isNeedReuseFirstConnection() ? 1 : 0);
                    jSONObject.put("default_http_service_backup", downloadInfo.isNeedDefaultHttpServiceBackUp() ? 1 : 0);
                    jSONObject.put("retry_delay_status", downloadInfo.getRetryDelayStatus().ordinal());
                    jSONObject.put("backup_url_used", downloadInfo.isBackUpUrlUsed() ? 1 : 0);
                    jSONObject.put("download_byte_error_retry_status", downloadInfo.getByteInvalidRetryStatus().ordinal());
                    jSONObject.put("forbidden_handler_status", downloadInfo.getAsyncHandleStatus().ordinal());
                    jSONObject.put("need_independent_process", downloadInfo.isNeedIndependentProcess() ? 1 : 0);
                    jSONObject.put("head_connection_error_msg", downloadInfo.getHeadConnectionException() != null ? downloadInfo.getHeadConnectionException() : "");
                    jSONObject.put("extra", downloadInfo.getExtra() != null ? downloadInfo.getExtra() : "");
                    jSONObject.put("add_listener_to_same_task", downloadInfo.isAddListenerToSameTask() ? 1 : 0);
                    jSONObject.put("backup_url_count", downloadInfo.getBackUpUrls() != null ? downloadInfo.getBackUpUrls().size() : 0);
                    jSONObject.put("cur_backup_url_index", downloadInfo.getBackUpUrls() != null ? downloadInfo.getCurBackUpUrlIndex() : -1);
                    jSONObject.put("forbidden_urls", downloadInfo.getForbiddenBackupUrls() != null ? downloadInfo.getForbiddenBackupUrls().toString() : "");
                    jSONObject.put("task_id", TextUtils.isEmpty(downloadInfo.getTaskId()) ? "" : downloadInfo.getTaskId());
                    try {
                        String url = downloadInfo.getUrl();
                        if (TextUtils.isEmpty(url)) {
                            lastPathSegment = "";
                            host = lastPathSegment;
                            path = host;
                        } else {
                            Uri uri = Uri.parse(url);
                            host = uri.getHost();
                            path = uri.getPath();
                            lastPathSegment = uri.getLastPathSegment();
                            if (!TextUtils.isEmpty(path) && !TextUtils.isEmpty(lastPathSegment)) {
                                try {
                                    path = path.substring(0, path.length() - lastPathSegment.length());
                                } catch (Throwable th) {
                                    C8826qa.m41139vf(th);
                                }
                            }
                        }
                        jSONObject.put("url_host", host);
                        jSONObject.put("url_path", path);
                        jSONObject.put("url_last_path_segment", lastPathSegment);
                    } catch (Throwable th2) {
                        C8826qa.m41139vf(th2);
                    }
                }
                jSONObject.put("error_code", baseException != null ? baseException.getErrorCode() : 0);
                jSONObject.put(MUSAppMonitor.ERROR_MSG, baseException != null ? baseException.getErrorMessage() : "");
                jSONObject.put("request_log", strM41300vf);
                return jSONObject;
            } catch (JSONException e) {
                e = e;
                r1 = jSONObject;
                C8826qa.m41139vf(e);
                return r1;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003f A[PHI: r8
  0x003f: PHI (r8v8 int) = (r8v0 int), (r8v2 int) binds: [B:12:0x0023, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m53039vf(@Nullable InterfaceC8204mj interfaceC8204mj, String str, String str2, long j, String str3, int i, IOException iOException, DownloadInfo downloadInfo) {
        C8187vf c8187vfM37102vf;
        int iM37116vf;
        String strMo32904i;
        int httpStatusCode;
        if (downloadInfo == null || (iM37116vf = (c8187vfM37102vf = C8187vf.m37102vf(downloadInfo.getId())).m37116vf("monitor_download_connect", 0)) <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        String errorMessage = null;
        int iMo32902a = -1;
        if (interfaceC8204mj != null) {
            try {
                try {
                    iMo32902a = interfaceC8204mj.mo32902a();
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
                strMo32904i = interfaceC8204mj instanceof AbstractC8206vf ? ((AbstractC8206vf) interfaceC8204mj).mo32904i() : null;
            } catch (Throwable th2) {
                C8826qa.m41139vf(th2);
                return;
            }
        }
        String strM41300vf = "";
        if (iMo32902a < 200 || iMo32902a >= 400) {
            if (downloadInfo.getCurRetryTime() != 0 && ((httpStatusCode = downloadInfo.getHttpStatusCode()) < 200 || httpStatusCode >= 400)) {
                return;
            }
            if (iOException != null) {
                if (C7703w.m33510t(C9018t.m42238k())) {
                    try {
                        C7703w.m33544vf((Throwable) iOException, "");
                    } catch (BaseException e) {
                        iMo32902a = e.getErrorCode();
                        errorMessage = e.getErrorMessage();
                        if (e instanceof C8884mj) {
                            strM41300vf = ((C8884mj) e).m41300vf();
                        }
                    }
                } else {
                    iMo32902a = 1049;
                }
            }
        }
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        String path = uri.getPath();
        String lastPathSegment = uri.getLastPathSegment();
        if (!TextUtils.isEmpty(path) && !TextUtils.isEmpty(lastPathSegment)) {
            try {
                path = path.substring(0, path.length() - lastPathSegment.length());
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("setting_tag", c8187vfM37102vf.m37114t("setting_tag"));
            jSONObject.put("url_host", host);
            jSONObject.putOpt("host_ip", str2);
            jSONObject.putOpt("host_real_ip", strMo32904i);
            jSONObject.put("url_path", path);
            jSONObject.put("url_last_path_segment", lastPathSegment);
            jSONObject.put("net_lib", i);
            jSONObject.put("connect_type", str3);
            jSONObject.put(o0O0o.o000o000, iMo32902a);
            jSONObject.put("request_log", strM41300vf);
            if (errorMessage != null) {
                jSONObject.put(MUSAppMonitor.ERROR_MSG, C7703w.m33527vf(errorMessage, c8187vfM37102vf.m37116vf("exception_msg_length", 500)));
            }
            jSONObject.put("connect_time", j);
            jSONObject.put(C4582g.a.f12055g, downloadInfo.getPackageName());
            jSONObject.put("name", downloadInfo.getTitle());
        } catch (JSONException e2) {
            C8826qa.m41139vf(e2);
        }
        if (iM37116vf == 1 || iM37116vf == 3) {
            C9018t.m42243mj();
        }
        if (iM37116vf == 2 || iM37116vf == 3) {
            C9018t.m42247oi().mo42306vf(downloadInfo.getId(), "download_connect", jSONObject);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53037vf(C8187vf c8187vf, DownloadInfo downloadInfo, String str, InterfaceC8201g interfaceC8201g, boolean z, boolean z2, BaseException baseException, long j, long j2, boolean z3, long j3, long j4, long j5, JSONObject jSONObject) {
        m53044vf("download_io", c8187vf.m37110a("monitor_download_io"), c8187vf, downloadInfo, str, null, null, interfaceC8201g, z, z2, baseException, j, j2, z3, j3, j4, j5, null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53038vf(C8187vf c8187vf, DownloadInfo downloadInfo, String str, String str2, String str3, boolean z, InterfaceC8201g interfaceC8201g, BaseException baseException, long j, long j2) {
        m53044vf("segment_io", c8187vf.m37110a("monitor_segment_io"), c8187vf, downloadInfo, str, str2, str3, interfaceC8201g, z, false, baseException, j, j2, false, -1L, -1L, -1L, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX INFO: renamed from: vf */
    private static void m53044vf(String str, int i, C8187vf c8187vf, DownloadInfo downloadInfo, String str2, String str3, String str4, InterfaceC8201g interfaceC8201g, boolean z, boolean z2, BaseException baseException, long j, long j2, boolean z3, long j3, long j4, long j5, JSONObject jSONObject) {
        String str5;
        int i2;
        int i3;
        if (i <= 0 || j2 <= 0) {
            return;
        }
        try {
            Uri uri = Uri.parse(str2);
            String host = uri.getHost();
            String path = uri.getPath();
            String lastPathSegment = uri.getLastPathSegment();
            int errorCode = 0;
            if (!TextUtils.isEmpty(path) && !TextUtils.isEmpty(lastPathSegment)) {
                try {
                    path = path.substring(0, path.length() - lastPathSegment.length());
                } catch (Throwable unused) {
                }
            }
            String errorMessage = null;
            if (z) {
                errorCode = 1;
            } else if (z2) {
                errorCode = 2;
            } else if (baseException != null) {
                errorCode = !C7703w.m33510t(C9018t.m42238k()) ? 1049 : baseException.getErrorCode();
                errorMessage = baseException.getErrorMessage();
            }
            JSONObject jSONObject2 = new JSONObject();
            String strM37251w = "";
            if (interfaceC8201g != null) {
                i3 = !(interfaceC8201g instanceof AbstractC8202i) ? 1 : 0;
                String strMo32907vf = interfaceC8201g.mo32907vf("X-Cache");
                ?? Contains = !TextUtils.isEmpty(strMo32907vf) ? strMo32907vf.toLowerCase().contains("hit") : -1;
                c8187vf.m37116vf("monitor_sla", 1);
                if (interfaceC8201g instanceof AbstractC8206vf) {
                    strM37251w = ((AbstractC8206vf) interfaceC8201g).m37251w();
                }
                i2 = Contains == true ? 1 : 0;
                str5 = errorMessage;
            } else {
                str5 = errorMessage;
                i2 = -1;
                i3 = -1;
            }
            double d = j / 1048576.0d;
            double d2 = j2;
            double nanos = d2 / TimeUnit.SECONDS.toNanos(1L);
            jSONObject2.put("setting_tag", c8187vf.m37114t("setting_tag"));
            jSONObject2.put("url_host", host);
            jSONObject2.putOpt("host_ip", str3);
            jSONObject2.putOpt("host_real_ip", str4);
            jSONObject2.put("url_path", path);
            jSONObject2.put("url_last_path_segment", lastPathSegment);
            jSONObject2.put("net_lib", i3);
            jSONObject2.put("hit_cdn_cache", i2);
            jSONObject2.put(o0O0o.o000o000, errorCode);
            jSONObject2.put("request_log", strM37251w);
            if (str5 != null) {
                jSONObject2.put(MUSAppMonitor.ERROR_MSG, C7703w.m33527vf(str5, c8187vf.m37116vf("exception_msg_length", 500)));
            }
            jSONObject2.put("download_sec", nanos);
            jSONObject2.put("download_mb", d);
            if (nanos > 0.0d) {
                jSONObject2.put("download_speed", d / nanos);
            }
            if (z3) {
                jSONObject2.put("rw_read_time", j3 / d2);
                jSONObject2.put("rw_write_time", j4 / d2);
                jSONObject2.put("rw_sync_time", j5 / d2);
            }
            jSONObject2.put(C4582g.a.f12055g, downloadInfo.getPackageName());
            jSONObject2.put("name", downloadInfo.getTitle());
            if (i == 1 || i == 3) {
                C9018t.m42243mj();
            }
            if (i == 2 || i == 3) {
                C9018t.m42247oi().mo42306vf(downloadInfo.getId(), str, jSONObject2);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53041vf(DownloadInfo downloadInfo, List<C10386g> list) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("segments", C10386g.m50648vf(list));
            jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
            jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
            InterfaceC10872t interfaceC10872tM42247oi = C9018t.m42247oi();
            if (interfaceC10872tM42247oi != null) {
                interfaceC10872tM42247oi.mo42306vf(downloadInfo.getId(), "segments_error", jSONObject);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
