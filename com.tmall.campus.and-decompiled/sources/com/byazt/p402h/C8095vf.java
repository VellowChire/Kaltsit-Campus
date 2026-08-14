package com.byazt.p402h;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p453j.AbstractC8488vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9006dt;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p620r.C9693dt;
import com.byazt.p620r.C9696t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10090t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.p1574uc.webview.internal.interfaces.IWebViewExtension;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.h.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 417, 16})
public class C8095vf extends AbstractC8488vf {

    /* JADX INFO: renamed from: a */
    public final Context f34981a;

    /* JADX INFO: renamed from: dt */
    public String f34982dt;

    /* JADX INFO: renamed from: i */
    public String f34983i;

    /* JADX INFO: renamed from: t */
    public final Resources f34984t;

    /* JADX INFO: renamed from: w */
    public String f34985w;

    public C8095vf(Context context, int i, String str, String str2, String str3, String str4) {
        super(i, str);
        this.f34983i = str2;
        this.f34982dt = str3;
        this.f34985w = str4;
        Context applicationContext = context.getApplicationContext();
        this.f34981a = applicationContext;
        this.f34984t = applicationContext.getResources();
    }

    @Override // com.byazt.p453j.AbstractC8488vf
    /* JADX INFO: renamed from: vf */
    public void mo36353vf(DownloadInfo downloadInfo) {
        super.mo36353vf(downloadInfo);
        this.f34983i = downloadInfo.getSavePath();
        this.f34982dt = downloadInfo.getName();
        this.f34985w = downloadInfo.getExtra();
    }

    @Override // com.byazt.p453j.AbstractC8488vf
    /* JADX INFO: renamed from: vf */
    public void mo36352vf(BaseException baseException, boolean z) {
        if (this.f34981a == null) {
            return;
        }
        try {
            InterfaceC10090t interfaceC10090tM46314vf = C9693dt.m46296z().m46314vf();
            if (interfaceC10090tM46314vf != null) {
                this.f37391vf = m36350vf(interfaceC10090tM46314vf, baseException, z);
            }
            m38844vf(this.f37391vf);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x020d A[PHI: r6 r21 r22
  0x020d: PHI (r6v14 com.byazt.m.BaseException) = 
  (r6v10 com.byazt.m.BaseException)
  (r6v10 com.byazt.m.BaseException)
  (r6v10 com.byazt.m.BaseException)
  (r6v24 com.byazt.m.BaseException)
 binds: [B:95:0x029f, B:97:0x02a2, B:98:0x02a4, B:66:0x0200] A[DONT_GENERATE, DONT_INLINE]
  0x020d: PHI (r21v8 com.byazt.hx.vf) = (r21v6 com.byazt.hx.vf), (r21v6 com.byazt.hx.vf), (r21v6 com.byazt.hx.vf), (r21v12 com.byazt.hx.vf) binds: [B:95:0x029f, B:97:0x02a2, B:98:0x02a4, B:66:0x0200] A[DONT_GENERATE, DONT_INLINE]
  0x020d: PHI (r22v5 java.lang.Object) = (r22v2 java.lang.Object), (r22v2 java.lang.Object), (r22v2 java.lang.Object), (r22v7 java.lang.Object) binds: [B:95:0x029f, B:97:0x02a2, B:98:0x02a4, B:66:0x0200] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Notification m36350vf(InterfaceC10090t interfaceC10090t, BaseException baseException, boolean z) {
        C8187vf c8187vf;
        boolean z2;
        int i;
        C8095vf c8095vf;
        BaseException baseException2;
        Object obj;
        Object obj2;
        int iM38836i = m38836i();
        int iM46463vf = C9696t.m46463vf(iM38836i);
        if (iM46463vf == 0) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("click_type", Integer.valueOf(iM46463vf));
        int iM38839vf = m38839vf();
        map.put("click_download_id", Integer.valueOf(iM38839vf));
        C8187vf c8187vfM37102vf = C8187vf.m37102vf(iM38839vf);
        long jM38833a = m38833a();
        long jM38838t = m38838t();
        int i2 = jM38838t > 0 ? (int) ((100 * jM38833a) / jM38838t) : 0;
        String strM38835dt = m38835dt();
        int iM37110a = c8187vfM37102vf.m37110a("notification_opt_2");
        map.put("notification_opt_2", Integer.valueOf(iM37110a));
        if (iM37110a != 1) {
            map.put("action_click_btn", "android.ss.intent.action.DOWNLOAD_CLICK_BTN");
        }
        int iM37110a2 = c8187vfM37102vf.m37110a("enable_notification_ui");
        map.put("enable_notification_ui", Integer.valueOf(iM37110a2));
        map.put("show_title", strM38835dt);
        map.put("percent", Integer.valueOf(i2));
        map.put("indeterminate", Boolean.valueOf(z));
        map.put(C4582g.a.f12061m, Integer.valueOf(iM46463vf));
        String strM46302fo = C9693dt.m46296z().m46302fo();
        int i3 = Build.VERSION.SDK_INT;
        if (TextUtils.isEmpty(strM46302fo)) {
            strM46302fo = C9696t.m46475vf(this.f34981a);
        }
        map.put("channel_id", strM46302fo);
        map.put("download_status", Integer.valueOf(iM38836i));
        map.put("first_time", Long.valueOf(m38845w()));
        if (c8187vfM37102vf.m37116vf("set_notification_group", 0) == 1) {
            map.put("notification_group", "com.ss.android.socialbase.APP_DOWNLOADER");
        }
        map.put("csj_enable_target_34", Boolean.valueOf(i3 >= 31 && C8187vf.m37102vf(iM38839vf).m37110a("enable_target_34") > 0));
        if (iM37110a2 > 0) {
            map.put(IWebViewExtension.SNAPSHOT_BUNDLE_KEY_BITMAP, C8094t.m36346vf().m36348vf(iM38839vf));
        }
        if (iM46463vf == 1 || iM46463vf == 4) {
            c8187vf = c8187vfM37102vf;
            z2 = false;
            map.put(C4594s.a.f12188e, C9696t.m46472vf(jM38833a) + "/" + C9696t.m46472vf(jM38838t));
            i = iM46463vf;
            if (i == 1) {
                map.put("download_status", Integer.valueOf(m38836i()));
            }
            c8095vf = this;
            map.put("is_bind_app", Boolean.valueOf(C9696t.m46488vf(c8095vf.f34985w)));
        } else if (iM46463vf == 2) {
            map.put(C4594s.a.f12188e, C9696t.m46472vf(jM38833a) + "/" + C9696t.m46472vf(jM38838t));
            if (iM37110a == 1) {
                map.put("progress_70", Integer.valueOf(c8187vfM37102vf.m37116vf("noti_progress_show_th", 70)));
            }
            map.put("is_bind_app", Boolean.valueOf(C9696t.m46488vf(this.f34985w)));
            if (!C9696t.m46488vf(this.f34985w) && iM37110a2 >= 2) {
                map.put(C4594s.a.f12188e, C9696t.m46474vf(jM38833a, false) + "/" + C9696t.m46474vf(jM38838t, false));
            }
            c8187vf = c8187vfM37102vf;
            z2 = false;
            c8095vf = this;
            i = iM46463vf;
        } else if (iM46463vf == 3) {
            DownloadInfo downloadInfo = Downloader.getInstance(C9018t.m42238k()).getDownloadInfo(iM38839vf);
            int iM38836i2 = m38836i();
            map.put("download_status", Integer.valueOf(iM38836i2));
            if (iM38836i2 == -1 || iM38836i2 == -4) {
                c8187vf = c8187vfM37102vf;
                boolean zM33493g = C7703w.m33493g(baseException);
                boolean zM33568y = C7703w.m33568y(baseException);
                map.put("is_network_error", Boolean.valueOf(zM33493g));
                map.put("is_insufficient_space_error", Boolean.valueOf(zM33568y));
                if (iM37110a2 >= 2 && iM38836i2 == -1 && (zM33493g || zM33568y)) {
                    map.put(C4594s.a.f12188e, C9696t.m46472vf(jM38833a) + "/" + C9696t.m46472vf(jM38838t));
                }
                baseException2 = baseException;
                if (baseException2 != null) {
                    int errorCode = baseException.getErrorCode();
                    obj = C4594s.a.f12188e;
                    if (errorCode == 1006) {
                        map.put("is_error_code_insufficient_space_error", Boolean.TRUE);
                    }
                    if (iM37110a2 >= 2 || iM38836i2 != -1 || !zM33493g) {
                        obj2 = "is_wait_wifi_and_in_net";
                    } else {
                        obj2 = "is_wait_wifi_and_in_net";
                        map.put(obj2, Boolean.valueOf(C7703w.m33477a(baseException2, downloadInfo)));
                    }
                    boolean zM33493g2 = C7703w.m33493g(baseException);
                    boolean zM33568y2 = C7703w.m33568y(baseException);
                    map.put("is_network_error", Boolean.valueOf(zM33493g2));
                    map.put("is_insufficient_space_error", Boolean.valueOf(zM33568y2));
                    if (iM37110a2 >= 2 && iM38836i2 == -1 && (zM33493g2 || zM33568y2)) {
                        boolean zM33477a = C7703w.m33477a(baseException2, downloadInfo);
                        map.put(obj2, Boolean.valueOf(zM33477a));
                        if (zM33477a) {
                            StringBuilder sb = new StringBuilder();
                            z2 = false;
                            sb.append(C9696t.m46474vf(jM38833a, false));
                            sb.append("/");
                            sb.append(C9696t.m46474vf(jM38838t, false));
                            map.put(obj, sb.toString());
                        }
                        c8095vf = this;
                        i = iM46463vf;
                    } else {
                        z2 = false;
                        c8095vf = this;
                        i = iM46463vf;
                    }
                } else {
                    obj = C4594s.a.f12188e;
                }
                if (m36351vf(baseException2, c8187vf, downloadInfo)) {
                    c8187vf = c8187vf;
                    map.put("is_need_show_wait_net_text", Boolean.TRUE);
                    map.put("is_wait_wifi", Boolean.valueOf(downloadInfo != null && downloadInfo.isOnlyWifi()));
                } else {
                    c8187vf = c8187vf;
                }
                if (iM37110a2 >= 2) {
                    obj2 = "is_wait_wifi_and_in_net";
                    boolean zM33493g22 = C7703w.m33493g(baseException);
                    boolean zM33568y22 = C7703w.m33568y(baseException);
                    map.put("is_network_error", Boolean.valueOf(zM33493g22));
                    map.put("is_insufficient_space_error", Boolean.valueOf(zM33568y22));
                    if (iM37110a2 >= 2) {
                        z2 = false;
                        c8095vf = this;
                        i = iM46463vf;
                    }
                }
            } else if (iM38836i2 != -3) {
                c8187vf = c8187vfM37102vf;
                obj = C4594s.a.f12188e;
                obj2 = "is_wait_wifi_and_in_net";
                baseException2 = baseException;
                boolean zM33493g222 = C7703w.m33493g(baseException);
                boolean zM33568y222 = C7703w.m33568y(baseException);
                map.put("is_network_error", Boolean.valueOf(zM33493g222));
                map.put("is_insufficient_space_error", Boolean.valueOf(zM33568y222));
                if (iM37110a2 >= 2) {
                }
            } else {
                map.put(C4594s.a.f12188e, C9696t.m46472vf(jM38838t));
                if (downloadInfo == null || TextUtils.isEmpty(downloadInfo.getMimeType())) {
                    c8187vf = c8187vfM37102vf;
                } else {
                    c8187vf = c8187vfM37102vf;
                    boolean z3 = downloadInfo.getMimeType().equals(AdBaseConstants.MIME_APK);
                    map.put("is_mime_apk", Boolean.valueOf(z3));
                    map.put("is_apk_installed", Boolean.valueOf(C9696t.m46486vf(this.f34981a, downloadInfo, false)));
                    map.put("is_have_notification_click_callback", Boolean.valueOf(C9006dt.m42128vf().m42151ju(iM38839vf) == null));
                    baseException2 = baseException;
                    obj = C4594s.a.f12188e;
                    obj2 = "is_wait_wifi_and_in_net";
                    boolean zM33493g2222 = C7703w.m33493g(baseException);
                    boolean zM33568y2222 = C7703w.m33568y(baseException);
                    map.put("is_network_error", Boolean.valueOf(zM33493g2222));
                    map.put("is_insufficient_space_error", Boolean.valueOf(zM33568y2222));
                    if (iM37110a2 >= 2) {
                    }
                }
                map.put("is_mime_apk", Boolean.valueOf(z3));
                map.put("is_apk_installed", Boolean.valueOf(C9696t.m46486vf(this.f34981a, downloadInfo, false)));
                map.put("is_have_notification_click_callback", Boolean.valueOf(C9006dt.m42128vf().m42151ju(iM38839vf) == null));
                baseException2 = baseException;
                obj = C4594s.a.f12188e;
                obj2 = "is_wait_wifi_and_in_net";
                boolean zM33493g22222 = C7703w.m33493g(baseException);
                boolean zM33568y22222 = C7703w.m33568y(baseException);
                map.put("is_network_error", Boolean.valueOf(zM33493g22222));
                map.put("is_insufficient_space_error", Boolean.valueOf(zM33568y22222));
                if (iM37110a2 >= 2) {
                }
            }
        } else {
            c8187vf = c8187vfM37102vf;
            z2 = false;
            i = iM46463vf;
            c8095vf = this;
        }
        String str = "android.ss.intent.action.DOWNLOAD_CLICK_CONTENT";
        if (i == 1 || i == 4 || i == 2) {
            map.put("action_apa", "android.ss.intent.action.DOWNLOAD_CLICK_CONTENT");
        } else if (i == 3) {
            if (iM38836i != -1 && iM38836i != -4) {
                if (iM38836i == -3) {
                    map.put("auto_cancel", Boolean.valueOf(c8187vf.m37116vf("notification_click_install_auto_cancel", 1) == 0 ? true : z2));
                }
                str = "android.ss.intent.action.DOWNLOAD_OPEN";
            }
            map.put("action_complete", str);
            map.put("action_hide", "android.ss.intent.action.DOWNLOAD_HIDE");
        }
        Notification notification = (Notification) interfaceC10090t.mo46887vf(map).get(RemoteMessageConst.NOTIFICATION);
        c8095vf.f37391vf = notification;
        return notification;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m36351vf(BaseException baseException, C8187vf c8187vf, DownloadInfo downloadInfo) {
        return baseException != null && (baseException.getErrorCode() == 1013 || baseException.getErrorCode() == 1049) && downloadInfo != null && AdBaseConstants.MIME_APK.contains(downloadInfo.getMimeType()) && c8187vf.m37116vf("notification_text_opt", 0) == 1;
    }
}
