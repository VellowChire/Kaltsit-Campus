package com.byazt.p432ie;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.ali.user.mobile.exception.ErrorCode;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p119f.C4589n;
import com.byazt.p295cb.C7319i;
import com.byazt.p295cb.C7320ju;
import com.byazt.p295cb.C7321l;
import com.byazt.p295cb.C7328z;
import com.byazt.p334dt.C7555a;
import com.byazt.p356et.C7703w;
import com.byazt.p390gk.C7985t;
import com.byazt.p402h.C8093dt;
import com.byazt.p424hw.C8174dt;
import com.byazt.p425hx.C8187vf;
import com.byazt.p428i.C8209z;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p453j.C8487a;
import com.byazt.p493kx.C8753dt;
import com.byazt.p493kx.C8754g;
import com.byazt.p493kx.C8759w;
import com.byazt.p495l.C8763vf;
import com.byazt.p498ld.C8782a;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9030i;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9032l;
import com.byazt.p533my.C9035vf;
import com.byazt.p533my.C9036w;
import com.byazt.p535n.InterfaceC9067r;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p609ql.C9608a;
import com.byazt.p609ql.C9612i;
import com.byazt.p609ql.C9615vf;
import com.byazt.p609ql.C9616w;
import com.byazt.p609ql.InterfaceC9609dt;
import com.byazt.p609ql.InterfaceC9613mj;
import com.byazt.p610qo.C9628w;
import com.byazt.p618qx.InterfaceC9681vf;
import com.byazt.p620r.C9692a;
import com.byazt.p620r.C9696t;
import com.byazt.p620r.C9697vf;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p648sd.C9894y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p712v.C10300vf;
import com.byazt.p756ww.InterfaceC10565fo;
import com.byazt.p757wx.C10587vf;
import com.byazt.p803z.DownloadStatus;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.login4android.qrcode.data.QrCodeData;
import com.ubixnow.ooooo.o0O0o;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ie.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 894, 16})
public class C8276vf implements InterfaceC9681vf, C9692a.t, InterfaceC9067r, C10300vf.vf {

    /* JADX INFO: renamed from: dt */
    public static volatile C8276vf f36392dt = null;

    /* JADX INFO: renamed from: vf */
    public static String f36393vf = "vf";

    /* JADX INFO: renamed from: a */
    public long f36394a;

    /* JADX INFO: renamed from: t */
    public a f36395t;

    private C8276vf() {
        C9692a.m46266vf(this);
        C10300vf.m50370vf().m50379vf(this);
    }

    /* JADX INFO: renamed from: vf */
    public static C8276vf m37786vf() {
        if (f36392dt == null) {
            synchronized (C8276vf.class) {
                try {
                    if (f36392dt == null) {
                        f36392dt = new C8276vf();
                    }
                } finally {
                }
            }
        }
        return f36392dt;
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public static synchronized void m37792vf(DownloadInfo downloadInfo, C8782a c8782a) {
        if (downloadInfo == null) {
            C7985t.m35686vf().m35690vf("onDownloadFinish info null");
            return;
        }
        if (c8782a == null) {
            C7985t.m35686vf().m35690vf("onDownloadFinish nativeModel null");
            return;
        }
        if (c8782a.m40846s() != 1) {
            return;
        }
        C9894y.m47812vf().m47816dt(c8782a);
        String strM37784t = m37784t(downloadInfo, c8782a);
        C8759w.m40707vf().m40713a(downloadInfo.getUrl(), strM37784t);
        Map<Long, C8782a> mapM40722vf = C8759w.m40707vf().m40722vf(downloadInfo.getUrl(), strM37784t);
        c8782a.m40862w(System.currentTimeMillis());
        c8782a.m40813i(2);
        c8782a.m40781a(strM37784t);
        mapM40722vf.put(Long.valueOf(c8782a.mo40673a()), c8782a);
        C8754g.m40667vf().m40670vf(mapM40722vf.values());
        m37791vf(c8782a);
        C7328z.m30896vf().m30901a(c8782a.mo40688ot(), downloadInfo);
        c8782a.m40825l(System.currentTimeMillis());
        C8278y.m37832vf().m37843vf(downloadInfo, strM37784t);
        if (AdBaseConstants.MIME_APK.equals(downloadInfo.getMimeType())) {
            if (C9030i.m42383vf((InterfaceC8783vf) c8782a).m37116vf("enable_app_install_receiver", 1) != 1 && C7321l.m30801g().optInt("enable_app_install_receiver", 1) != 1) {
                C7320ju.m30788vf().m30791vf(c8782a);
            }
            m37786vf().m37794a(downloadInfo, c8782a);
            if (c8782a.m40836mp()) {
                C10587vf.m51665vf().m51670vf(downloadInfo.getId(), c8782a.mo40673a(), c8782a.mo40685l(), strM37784t, downloadInfo.getTitle(), c8782a.mo40677dt(), downloadInfo.getTargetFilePath());
            }
            c8782a.mo40673a();
            c8782a.mo40677dt();
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public synchronized void m37803vf(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (C9031ju.m42391a()) {
            throw new RuntimeException("handleAppInstalled in main thread.");
        }
        final C8782a c8782aM40721vf = C8759w.m40707vf().m40721vf(str);
        if (c8782aM40721vf == null) {
            C8753dt.m40659vf().m40664vf(str);
            return;
        }
        C7319i c7319iM37837vf = C8278y.m37832vf().m37837vf(c8782aM40721vf.mo40694vf());
        if (c7319iM37837vf != null) {
            c7319iM37837vf.m30776w();
        }
        if (c8782aM40721vf.f38961t.get()) {
            return;
        }
        if (C8187vf.m37102vf(c8782aM40721vf.mo40693tn()).m37110a("notification_opt_2") == 1) {
            C8487a.m38822vf().m38832w(c8782aM40721vf.mo40693tn());
        }
        new C9608a().m46045vf(c8782aM40721vf, new InterfaceC9613mj() { // from class: com.byazt.ie.vf.1
            @Override // com.byazt.p609ql.InterfaceC9613mj
            /* JADX INFO: renamed from: vf */
            public void mo37805vf(boolean z) {
                C8763vf.m40734a(C8276vf.f36393vf, "appBackForeground->".concat(String.valueOf(z)));
                if (z) {
                    if (!(C9616w.m46075t(c8782aM40721vf) && C9615vf.m46067vf(str, c8782aM40721vf)) && C9616w.m46070dt(c8782aM40721vf) && c8782aM40721vf.m40783ab() == 4) {
                        C10587vf.m51665vf().m51672vf(c8782aM40721vf);
                        return;
                    }
                    return;
                }
                if (C9615vf.m46067vf(str, c8782aM40721vf) || c8782aM40721vf.m40783ab() != 4) {
                    return;
                }
                C10587vf.m51665vf().m51672vf(c8782aM40721vf);
            }
        }, C9030i.m42383vf((InterfaceC8783vf) c8782aM40721vf).m37116vf("try_applink_delay_after_installed", 0));
        C9894y.m47812vf().m47822w(c8782aM40721vf);
        m37804vf(str, c8782aM40721vf);
        C10587vf.m51665vf().m51668a(str);
        DownloadInfo downloadInfoM37787vf = m37787vf((List<DownloadInfo>) Downloader.getInstance(C7321l.getContext()).getSuccessedDownloadInfosWithMimeType(AdBaseConstants.MIME_APK), str);
        if (downloadInfoM37787vf != null) {
            if (C8187vf.m37102vf(downloadInfoM37787vf.getId()).m37110a("no_hide_notification") != 1) {
                C8487a.m38822vf().m38828vf(downloadInfoM37787vf.getId());
            }
            C8278y.m37832vf().m37836a(downloadInfoM37787vf, str);
            C8174dt.m37030vf(downloadInfoM37787vf);
            return;
        }
        C8278y.m37832vf().m37836a(null, str);
    }

    /* JADX INFO: renamed from: vf */
    public void m37800vf(DownloadInfo downloadInfo, C8782a c8782a, int i) {
        long jMax;
        if (downloadInfo == null || c8782a == null) {
            return;
        }
        m37795dt();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c8782a.m40780a(jCurrentTimeMillis);
        c8782a.m40833mj(C9031ju.m42406vf(Environment.getDataDirectory(), -1L));
        if (i != 2000) {
            jMax = 2000;
        } else {
            long jM37117vf = C8187vf.m37102vf(downloadInfo.getId()).m37117vf("check_install_failed_delay_time", C4559i.l.f11441c);
            if (jM37117vf < 0) {
                return;
            } else {
                jMax = Math.max(jM37117vf, 30000L);
            }
        }
        long j = jMax;
        a aVar = new a(c8782a.mo40673a(), downloadInfo.getId(), jCurrentTimeMillis, i);
        C8273i.m37763vf().m37772vf(aVar, j);
        this.f36395t = aVar;
        C8754g.m40667vf().m40669vf(c8782a);
    }

    /* JADX INFO: renamed from: com.byazt.ie.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 894, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public int f36407a;

        /* JADX INFO: renamed from: dt */
        public int f36408dt;

        /* JADX INFO: renamed from: i */
        public long f36409i;

        /* JADX INFO: renamed from: t */
        public long f36410t;

        /* JADX INFO: renamed from: vf */
        public long f36411vf;

        private a(long j, int i, long j2, int i2) {
            this.f36411vf = j;
            this.f36407a = i;
            this.f36410t = j2;
            this.f36408dt = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m37806a() {
            this.f36409i = System.currentTimeMillis();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (m37809vf()) {
                    C8276vf.m37786vf().m37798vf(this.f36411vf, this.f36407a);
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(21:12|(1:19)(20:16|(0)|21|54|22|23|52|24|(1:26)|29|(1:31)(1:32)|33|(1:36)|37|(1:39)(1:40)|41|(1:43)|44|49|50)|20|21|54|22|23|52|24|(0)|29|(0)(0)|33|(1:36)|37|(0)(0)|41|(0)|44|49|50) */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00b8, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00f4, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00f5, code lost:
        
            r3 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00f7, code lost:
        
            com.byazt.p505ln.C8826qa.m41139vf(r0);
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00ad A[Catch: Exception -> 0x00b8, TryCatch #0 {Exception -> 0x00b8, blocks: (B:24:0x008c, B:26:0x00ad, B:33:0x00c3, B:36:0x00d0, B:41:0x00df, B:44:0x00f0), top: B:52:0x008c }] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00de  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00ee  */
        /* JADX INFO: renamed from: vf */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean m37809vf() {
            DownloadInfo downloadInfo;
            double d;
            JSONObject jSONObject;
            C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(this.f36411vf);
            boolean z = false;
            if (c8782aM40714dt == null || C9031ju.m42393a(c8782aM40714dt) || c8782aM40714dt.f38961t.get() || (downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(c8782aM40714dt.mo40693tn())) == null) {
                return false;
            }
            long jM40800f = c8782aM40714dt.m40800f();
            long jM42405vf = C9031ju.m42405vf(Environment.getDataDirectory());
            long jMin = Math.min(524288000L, jM42405vf / 10);
            long totalBytes = downloadInfo.getTotalBytes();
            double d2 = totalBytes;
            double d3 = jMin + (2.5d * d2);
            if (jM40800f > -1 && totalBytes > -1) {
                d = d2;
                if (jM40800f >= d3) {
                }
                boolean zM46269vf = C9692a.m46269vf(C7321l.getContext());
                JSONObject jSONObject2 = new JSONObject();
                int iM37807vf = m37807vf(z, c8782aM40714dt, downloadInfo, zM46269vf, jSONObject2);
                this.f36408dt = iM37807vf;
                jSONObject = jSONObject2;
                jSONObject.putOpt("fail_status", Integer.valueOf(iM37807vf));
                jSONObject.putOpt("available_space", Long.valueOf(jM40800f / 1048576));
                jSONObject.putOpt("total_space", Long.valueOf(jM42405vf / 1048576));
                if (totalBytes > 0) {
                    jSONObject.putOpt(NativeUnifiedADAppInfoImpl.Keys.PACKAGE_SIZE, Long.valueOf(totalBytes / 1048576));
                }
                jSONObject.putOpt("space_enough", Integer.valueOf(!z ? 1 : 2));
                if (jM40800f > 0 && totalBytes > 0) {
                    jSONObject.put("available_space_ratio", jM40800f / d);
                }
                jSONObject.putOpt("permission_unknown_source_install", Integer.valueOf(!zM46269vf ? 1 : 2));
                jSONObject.put("is_update_download", c8782aM40714dt.m40819jr() ? 1 : 2);
                C8962vf.m41961vf().m41969a("install_failed", jSONObject, c8782aM40714dt);
                return true;
            }
            d = d2;
            z = true;
            boolean zM46269vf2 = C9692a.m46269vf(C7321l.getContext());
            JSONObject jSONObject22 = new JSONObject();
            int iM37807vf2 = m37807vf(z, c8782aM40714dt, downloadInfo, zM46269vf2, jSONObject22);
            this.f36408dt = iM37807vf2;
            jSONObject = jSONObject22;
            jSONObject.putOpt("fail_status", Integer.valueOf(iM37807vf2));
            jSONObject.putOpt("available_space", Long.valueOf(jM40800f / 1048576));
            jSONObject.putOpt("total_space", Long.valueOf(jM42405vf / 1048576));
            if (totalBytes > 0) {
            }
            jSONObject.putOpt("space_enough", Integer.valueOf(!z ? 1 : 2));
            if (jM40800f > 0) {
                jSONObject.put("available_space_ratio", jM40800f / d);
            }
            jSONObject.putOpt("permission_unknown_source_install", Integer.valueOf(!zM46269vf2 ? 1 : 2));
            jSONObject.put("is_update_download", c8782aM40714dt.m40819jr() ? 1 : 2);
            C8962vf.m41961vf().m41969a("install_failed", jSONObject, c8782aM40714dt);
            return true;
        }

        /* JADX INFO: renamed from: vf */
        private int m37807vf(boolean z, C8782a c8782a, DownloadInfo downloadInfo, boolean z2, JSONObject jSONObject) {
            C8187vf c8187vfM37102vf = C8187vf.m37102vf(downloadInfo.getId());
            int i = 1;
            if (c8187vfM37102vf.m37116vf("install_failed_check_ttmd5", 1) == 1) {
                int iCheckMd5Status = downloadInfo.checkMd5Status();
                try {
                    jSONObject.put("ttmd5_status", iCheckMd5Status);
                } catch (Throwable unused) {
                }
                if (!C7703w.m33549vf(iCheckMd5Status)) {
                    return 2005;
                }
            }
            int i2 = this.f36408dt;
            if (i2 != 2000) {
                return i2;
            }
            if (c8187vfM37102vf.m37116vf("install_failed_check_signature", 1) == 1 && C9031ju.m42398i(C7321l.getContext(), c8782a.mo40682i())) {
                if (!C9031ju.m42425vf(C9031ju.m42397g(C7321l.getContext(), downloadInfo.getTargetFilePath()), C9031ju.m42427y(C7321l.getContext(), c8782a.mo40682i()))) {
                    return 2006;
                }
            }
            if (!z) {
                return 2002;
            }
            long j = this.f36409i;
            long j2 = this.f36410t;
            if (j <= j2) {
                return 2000;
            }
            try {
                jSONObject.put("install_time", j - j2);
                if (c8782a.m40831mg() <= this.f36410t) {
                    i = 0;
                }
                jSONObject.put("install_again", i);
            } catch (Throwable unused2) {
            }
            return !z2 ? 2003 : 2004;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m37798vf(final long j, int i) {
        long jM37117vf = C8187vf.m37102vf(i).m37117vf("check_install_finish_hijack_delay_time", QrCodeData.QR_CODE_VALID_PERIOD);
        if (jM37117vf < 0) {
            return;
        }
        C8273i.m37763vf().m37772vf(new Runnable() { // from class: com.byazt.ie.vf.2
            @Override // java.lang.Runnable
            public void run() {
                C8276vf.m37786vf().m37797vf(j);
            }
        }, Math.max(jM37117vf, 300000L));
    }

    /* JADX INFO: renamed from: vf */
    public void m37797vf(long j) {
        C8753dt.vf vfVarM40663vf;
        int iIntValue;
        try {
            C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(j);
            if (c8782aM40714dt != null && !C9031ju.m42393a(c8782aM40714dt) && !c8782aM40714dt.f38961t.get()) {
                Pair<C8753dt.vf, Integer> pairM40661a = C8753dt.m40659vf().m40661a(c8782aM40714dt);
                if (pairM40661a != null) {
                    vfVarM40663vf = (C8753dt.vf) pairM40661a.first;
                    iIntValue = ((Integer) pairM40661a.second).intValue();
                } else {
                    vfVarM40663vf = C8753dt.m40659vf().m40663vf(c8782aM40714dt);
                    iIntValue = -1;
                }
                if (vfVarM40663vf == null) {
                    return;
                }
                C8753dt.m40659vf().m40662a(vfVarM40663vf.f38843vf);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("installed_app_name", vfVarM40663vf.f38840dt);
                jSONObject.put("installed_pkg_name", vfVarM40663vf.f38843vf);
                if (iIntValue != -1) {
                    jSONObject.put("error_code", iIntValue);
                    C9036w.m42453vf(jSONObject, c8782aM40714dt.mo40693tn());
                    C8962vf.m41961vf().m41969a("install_finish_hijack", jSONObject, c8782aM40714dt);
                    return;
                }
                C8962vf.m41961vf().m41969a("install_finish_may_hijack", jSONObject, c8782aM40714dt);
            }
        } catch (Throwable th) {
            C7985t.m35686vf().mo30835vf(th, "trySendInstallFinishHijack");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m37804vf(String str, C8782a c8782a) {
        if (c8782a != null && C9031ju.m42393a(c8782a) && c8782a.f38961t.compareAndSet(false, true)) {
            int i = 4;
            if (c8782a.m40783ab() == 4) {
                InterfaceC10565fo interfaceC10565foM30796cp = C7321l.m30796cp();
                if (interfaceC10565foM30796cp != null) {
                    interfaceC10565foM30796cp.mo46900vf(c8782a.mo40688ot());
                }
            } else {
                i = 3;
            }
            C8962vf.m41961vf().m41981vf(c8782a.mo40679fo(), "install_finish", m37788vf(c8782a, str, i), c8782a);
            C8754g.m40667vf().m40669vf(c8782a);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static DownloadInfo m37787vf(List<DownloadInfo> list, String str) {
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            for (DownloadInfo downloadInfo : list) {
                if (downloadInfo != null) {
                    if (str.equals(downloadInfo.getPackageName())) {
                        return downloadInfo;
                    }
                    if (C9031ju.m42422vf(C7321l.getContext(), downloadInfo.getTargetFilePath(), str)) {
                        return downloadInfo;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m37789vf(JSONObject jSONObject, DownloadInfo downloadInfo) {
        if (jSONObject != null && downloadInfo != null) {
            int i = 1;
            if (C8187vf.m37102vf(downloadInfo.getId()).m37116vf("download_event_opt", 1) == 0) {
                return jSONObject;
            }
            try {
                jSONObject.put("download_id", downloadInfo.getId());
                jSONObject.put("name", downloadInfo.getName());
                jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
                jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
                jSONObject.put("network_quality", downloadInfo.getNetworkQuality());
                jSONObject.put("current_network_quality", C8209z.m37256vf().m37257a().name());
                jSONObject.put("only_wifi", downloadInfo.isOnlyWifi() ? 1 : 0);
                jSONObject.put("need_https_degrade", downloadInfo.isNeedHttpsToHttpRetry() ? 1 : 0);
                jSONObject.put("https_degrade_retry_used", downloadInfo.isHttpsToHttpRetryUsed() ? 1 : 0);
                jSONObject.put("chunk_count", downloadInfo.getChunkCount());
                jSONObject.put(C4589n.b.f12144h, downloadInfo.getRetryCount());
                jSONObject.put("cur_retry_time", downloadInfo.getCurRetryTime());
                jSONObject.put("need_retry_delay", downloadInfo.isNeedRetryDelay() ? 1 : 0);
                jSONObject.put("backup_url_used", downloadInfo.isBackUpUrlUsed() ? 1 : 0);
                jSONObject.put("head_connection_error_msg", downloadInfo.getHeadConnectionException() != null ? downloadInfo.getHeadConnectionException() : "");
                jSONObject.put("need_independent_process", downloadInfo.isNeedIndependentProcess() ? 1 : 0);
                jSONObject.put("total_retry_count", downloadInfo.getTotalRetryCount());
                jSONObject.put("cur_retry_time_in_total", downloadInfo.getCurRetryTimeInTotal());
                jSONObject.put("real_download_time", downloadInfo.getRealDownloadTime());
                jSONObject.put("first_speed_time", downloadInfo.getFirstSpeedTime());
                jSONObject.put("all_connect_time", downloadInfo.getAllConnectTime());
                jSONObject.put("download_prepare_time", downloadInfo.getDownloadPrepareTime());
                jSONObject.put(MUSMonitor.KEY_DOWNLOAD_TIME, downloadInfo.getRealDownloadTime() + downloadInfo.getAllConnectTime() + downloadInfo.getDownloadPrepareTime());
                jSONObject.put("chunk_downgrade_retry_used", downloadInfo.isChunkDowngradeRetryUsed() ? 1 : 0);
                jSONObject.put("need_chunk_downgrade_retry", downloadInfo.isNeedChunkDowngradeRetry() ? 1 : 0);
                jSONObject.put("failed_resume_count", downloadInfo.getFailedResumeCount());
                jSONObject.put("preconnect_level", downloadInfo.getPreconnectLevel());
                jSONObject.put("md5", downloadInfo.getMd5());
                jSONObject.put("expect_file_length", downloadInfo.getExpectFileLength());
                jSONObject.put("retry_schedule_count", downloadInfo.getRetryScheduleCount());
                jSONObject.put("rw_concurrent", downloadInfo.isRwConcurrent() ? 1 : 0);
                double curBytes = downloadInfo.getCurBytes() / 1048576.0d;
                double realDownloadTime = downloadInfo.getRealDownloadTime() / 1000.0d;
                if (curBytes > 0.0d && realDownloadTime > 0.0d) {
                    double d = curBytes / realDownloadTime;
                    try {
                        jSONObject.put("download_speed", d);
                    } catch (Exception unused) {
                    }
                    C8763vf.m40734a(f36393vf, "download speed : " + d + "MB/s");
                }
                try {
                    jSONObject.put("is_download_service_foreground", Downloader.getInstance(C7321l.getContext()).isDownloadServiceForeground(downloadInfo.getId()) ? 1 : 0);
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
                if (downloadInfo.getBackUpUrls() != null) {
                    jSONObject.put("backup_url_count", downloadInfo.getBackUpUrls().size());
                    jSONObject.put("cur_backup_url_index", downloadInfo.getCurBackUpUrlIndex());
                }
                jSONObject.put("clear_space_restart_times", C8174dt.m37028vf().m37031a(downloadInfo.getUrl()));
                jSONObject.put("mime_type", downloadInfo.getMimeType());
                if (!C7703w.m33510t(C7321l.getContext())) {
                    i = 2;
                }
                jSONObject.put("network_available", i);
                jSONObject.put(o0O0o.o000o000, downloadInfo.getHttpStatusCode());
                m37782a(jSONObject, downloadInfo);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m37782a(JSONObject jSONObject, DownloadInfo downloadInfo) {
        if (jSONObject == null || downloadInfo == null || C8187vf.m37102vf(downloadInfo.getId()).m37116vf("download_event_opt", 1) == 0) {
            return jSONObject;
        }
        try {
            long jM42389a = C9031ju.m42389a(0L);
            double d = jM42389a;
            jSONObject.put("available_space", d / 1048576.0d);
            long totalBytes = downloadInfo.getTotalBytes();
            double d2 = totalBytes;
            jSONObject.put("apk_size", d2 / 1048576.0d);
            if (jM42389a > 0 && totalBytes > 0) {
                jSONObject.put("available_space_ratio", d / d2);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m37794a(DownloadInfo downloadInfo, final C8782a c8782a) {
        if (downloadInfo == null || c8782a == null || C8187vf.m37102vf(downloadInfo.getId()).m37116vf("install_finish_check_ttmd5", 1) == 0) {
            return;
        }
        final String targetFilePath = downloadInfo.getTargetFilePath();
        if (TextUtils.isEmpty(targetFilePath)) {
            return;
        }
        C8273i.m37763vf().m37765a(new Runnable() { // from class: com.byazt.ie.vf.3
            @Override // java.lang.Runnable
            public void run() {
                String strM42443vf = C9035vf.m42443vf(targetFilePath);
                if (TextUtils.isEmpty(strM42443vf)) {
                    return;
                }
                C9628w.getKVStore(C7321l.getContext(), "sp_ttdownloader_md5", 0).edit().putString(String.valueOf(c8782a.mo40673a()), strM42443vf).apply();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private static void m37791vf(C8782a c8782a) {
        if (c8782a == null) {
            return;
        }
        String strM40786bp = TextUtils.isEmpty(c8782a.m40786bp()) ? "" : c8782a.m40786bp();
        DownloadInfo downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(c8782a.mo40693tn());
        c8782a.m40826l("");
        C8754g.m40667vf().m40669vf(c8782a);
        JSONObject jSONObjectM37789vf = m37789vf(new JSONObject(), downloadInfo);
        int i = 1;
        try {
            jSONObjectM37789vf.putOpt("finish_reason", strM40786bp);
            jSONObjectM37789vf.putOpt("finish_from_reserve_wifi", Integer.valueOf(downloadInfo.isDownloadFromReserveWifi() ? 1 : 0));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
        C9036w.m42453vf(jSONObjectM37789vf, downloadInfo.getId());
        try {
            jSONObjectM37789vf.put("download_failed_times", c8782aM40720vf.m40798e());
            jSONObjectM37789vf.put("can_show_notification", C8093dt.m36342vf() ? 1 : 2);
            if (downloadInfo.getExpectFileLength() > 0 && downloadInfo.getTotalBytes() > 0) {
                jSONObjectM37789vf.put("file_length_gap", downloadInfo.getExpectFileLength() - downloadInfo.getTotalBytes());
            }
            jSONObjectM37789vf.put("ttmd5_status", downloadInfo.getTTMd5CheckStatus());
            jSONObjectM37789vf.put("has_send_download_failed_finally", c8782aM40720vf.f38925dt.get() ? 1 : 2);
            if (!c8782aM40720vf.m40819jr()) {
                i = 2;
            }
            jSONObjectM37789vf.put("is_update_download", i);
            C9036w.m42450vf(c8782aM40720vf, jSONObjectM37789vf);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        C8962vf.m41961vf().m41969a("download_finish", jSONObjectM37789vf, c8782a);
    }

    /* JADX INFO: renamed from: vf */
    private int m37785vf(C8782a c8782a, DownloadInfo downloadInfo, String str, JSONObject jSONObject) {
        int iM46451a = C9696t.m46451a(C7321l.getContext(), downloadInfo);
        int iM42388a = C9031ju.m42388a(C7321l.getContext(), str);
        if (iM46451a > 0 && iM42388a > 0 && iM46451a != iM42388a) {
            return iM42388a > iM46451a ? ErrorCode.OAUTH_CODE_CANCEL : ErrorCode.SIM_LOGIN_GET_TOKEN_FAIL;
        }
        if (C8187vf.m37102vf(c8782a.mo40693tn()).m37116vf("install_finish_check_ttmd5", 1) != 1) {
            return 3001;
        }
        String string = C9628w.getKVStore(C7321l.getContext(), "sp_ttdownloader_md5", 0).getString(String.valueOf(c8782a.mo40673a()), null);
        if (TextUtils.isEmpty(string) && downloadInfo != null) {
            string = C9035vf.m42443vf(downloadInfo.getTargetFilePath());
        }
        int iM42442vf = C9035vf.m42442vf(string, C9035vf.m42439a(str));
        try {
            jSONObject.put("ttmd5_status", iM42442vf);
        } catch (Throwable unused) {
        }
        if (iM42442vf == 0) {
            return 3000;
        }
        return iM42442vf == 1 ? 3002 : 3001;
    }

    /* JADX INFO: renamed from: t */
    public static String m37784t(@NonNull DownloadInfo downloadInfo, @NonNull C8782a c8782a) {
        File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
        String str = null;
        if (file.exists()) {
            try {
                PackageInfo packageArchiveInfo = C7321l.getContext().getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), C9696t.m46462vf());
                if (packageArchiveInfo != null) {
                    str = packageArchiveInfo.packageName;
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        if (!TextUtils.isEmpty(str) && !str.equals(downloadInfo.getPackageName())) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("real_package_name", str);
                jSONObject.put("input_package_name", downloadInfo.getPackageName());
            } catch (JSONException e2) {
                C8826qa.m41139vf(e2);
            }
            C8962vf.m41961vf().m41981vf(C7555a.AD_TAG_FEED, "package_name_error", jSONObject, c8782a);
            return str;
        }
        return downloadInfo.getPackageName();
    }

    @Override // com.byazt.p712v.C10300vf.vf
    /* JADX INFO: renamed from: a */
    public void mo32766a() {
        C8763vf.m40734a(f36393vf, "onAppForeground()");
        m37795dt();
        mo37796vf(5);
    }

    @Override // com.byazt.p712v.C10300vf.vf
    /* JADX INFO: renamed from: t */
    public void mo32769t() {
        C8763vf.m40734a(f36393vf, "onAppBackground()");
        mo37796vf(6);
    }

    /* JADX INFO: renamed from: dt */
    public synchronized void m37795dt() {
        a aVar = this.f36395t;
        if (aVar != null) {
            aVar.m37806a();
            this.f36395t = null;
        }
    }

    @Override // com.byazt.p618qx.InterfaceC9681vf
    /* JADX INFO: renamed from: vf */
    public void mo37796vf(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f36394a < C4559i.l.f11441c) {
            return;
        }
        C8273i.m37763vf().m37772vf(new vf(i), this.f36394a > 0 ? 2000L : 8000L);
        this.f36394a = jCurrentTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public void m37793vf(@NonNull ConcurrentHashMap<Long, C8782a> concurrentHashMap, int i) {
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (C8782a c8782a : concurrentHashMap.values()) {
            if (c8782a.f38961t.get()) {
                if (jCurrentTimeMillis - c8782a.m40867xj() >= C8187vf.m37102vf(c8782a.mo40693tn()).m37116vf("start_event_expire_hours", 168) * BaseConstants.Time.HOUR) {
                    arrayList.add(Long.valueOf(c8782a.mo40673a()));
                }
            } else if (c8782a.m40846s() == 1) {
                if (m37780a(c8782a) <= 0 && jCurrentTimeMillis - c8782a.m40867xj() >= C8187vf.m37102vf(c8782a.mo40693tn()).m37116vf("start_event_expire_hours", 168) * BaseConstants.Time.HOUR) {
                    arrayList.add(Long.valueOf(c8782a.mo40673a()));
                }
            } else if (c8782a.m40846s() == 2) {
                if (!c8782a.m40855u()) {
                    if (C9031ju.m42393a(c8782a)) {
                        if (c8782a.m40783ab() == 4) {
                            i = c8782a.m40783ab();
                            InterfaceC10565fo interfaceC10565foM30796cp = C7321l.m30796cp();
                            if (interfaceC10565foM30796cp != null) {
                                interfaceC10565foM30796cp.mo46900vf(c8782a.mo40688ot());
                            }
                        }
                        c8782a.m40805fo(false);
                        C8962vf.m41961vf().m41984vf(m37788vf(c8782a, c8782a.mo40682i(), i), c8782a);
                        arrayList.add(Long.valueOf(c8782a.mo40673a()));
                        C8174dt.m37029vf(c8782a);
                    } else if (c8782a.m40855u() && c8782a.m40783ab() == 4 && i == 1 && !C9031ju.m42393a(c8782a)) {
                        C9032l.m42428vf().m42430vf(f36393vf, "trySendAndRefreshAdEvent", "命中兜底逻辑,尝试对广播监听执行冷启兜底逻辑");
                        C8272g.m37756vf().m37759vf(c8782a);
                    } else if (jCurrentTimeMillis - c8782a.m40867xj() >= C8187vf.m37102vf(c8782a.mo40693tn()).m37116vf("finish_event_expire_hours", 168) * BaseConstants.Time.HOUR) {
                        arrayList.add(Long.valueOf(c8782a.mo40673a()));
                    } else if (TextUtils.isEmpty(c8782a.mo40682i())) {
                        arrayList.add(Long.valueOf(c8782a.mo40673a()));
                    }
                }
            } else {
                arrayList.add(Long.valueOf(c8782a.mo40673a()));
            }
        }
        C8759w.m40707vf().m40727vf(arrayList);
    }

    @Override // com.byazt.p620r.C9692a.t
    /* JADX INFO: renamed from: vf */
    public void mo37801vf(DownloadInfo downloadInfo, C9697vf c9697vf) {
        JSONObject jSONObjectM37781a;
        if (downloadInfo == null || c9697vf == null) {
            return;
        }
        JSONArray jSONArrayM37113i = C8187vf.m37102vf(downloadInfo.getId()).m37113i("ah_report_config");
        if (c9697vf.f43572a != 0) {
            downloadInfo.getTempCacheData().remove(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        }
        if (jSONArrayM37113i == null || (jSONObjectM37781a = m37781a(downloadInfo, c9697vf)) == null) {
            return;
        }
        downloadInfo.getTempCacheData().put("ah_ext_json", jSONObjectM37781a);
    }

    @Override // com.byazt.p535n.InterfaceC9067r
    /* JADX INFO: renamed from: vf */
    public void mo37802vf(@Nullable final DownloadInfo downloadInfo, @Nullable String str) {
        if (downloadInfo == null) {
            C7985t.m35686vf().m35690vf("info is null");
        } else if ((C8187vf.m37104vf(downloadInfo).m37110a("check_applink_mode") & 2) != 0) {
            final JSONObject jSONObject = (JSONObject) downloadInfo.getTempCacheData().get("ah_ext_json");
            C9612i.m46050vf().m46051a(new InterfaceC9609dt() { // from class: com.byazt.ie.vf.4
                @Override // com.byazt.p609ql.InterfaceC9609dt
                /* JADX INFO: renamed from: vf */
                public void mo30851vf(boolean z) {
                    if (!z) {
                        Intent intent = (Intent) downloadInfo.getTempCacheData().get(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                        if (intent == null) {
                            C9031ju.m42418vf(jSONObject, LiveConfigKey.BACKUP, (Object) 2);
                        } else {
                            downloadInfo.getTempCacheData().remove(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                            C9696t.m46467vf(C7321l.getContext(), intent);
                            C9031ju.m42418vf(jSONObject, LiveConfigKey.BACKUP, (Object) 1);
                        }
                    }
                    C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
                    if (c8782aM40720vf != null) {
                        C8962vf.m41961vf().m41983vf(z ? "installer_delay_success" : "installer_delay_failed", jSONObject, c8782aM40720vf);
                    } else {
                        C7985t.m35686vf().m35688a("ah nativeModel=null");
                    }
                    if (z) {
                        C7321l.m30809ot().mo30836vf(C7321l.getContext(), null, null, null, null, 1);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private int m37780a(C8782a c8782a) {
        int realStatus;
        double dM37115vf = C8187vf.m37102vf(c8782a.mo40693tn()).m37115vf("download_failed_finally_hours", 48.0d);
        if (dM37115vf <= 0.0d) {
            return -1;
        }
        if (System.currentTimeMillis() - c8782a.m40867xj() < dM37115vf * 60.0d * 60.0d * 1000.0d) {
            return 1;
        }
        if (c8782a.f38925dt.get()) {
            return 0;
        }
        DownloadInfo downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(c8782a.mo40693tn());
        if (downloadInfo == null || (realStatus = downloadInfo.getRealStatus()) == -3 || realStatus == -4) {
            return -1;
        }
        if (!DownloadStatus.isDownloading(realStatus) && c8782a.f38925dt.compareAndSet(false, true)) {
            try {
                JSONObject jSONObject = new JSONObject();
                m37789vf(jSONObject, downloadInfo);
                jSONObject.putOpt("download_status", Integer.valueOf(realStatus));
                jSONObject.putOpt("fail_status", Integer.valueOf(c8782a.m40837n()));
                jSONObject.putOpt("fail_msg", c8782a.m40845r());
                jSONObject.put("download_failed_times", c8782a.m40798e());
                if (downloadInfo.getTotalBytes() > 0) {
                    jSONObject.put("download_percent", downloadInfo.getCurBytes() / downloadInfo.getTotalBytes());
                }
                jSONObject.put("is_update_download", c8782a.m40819jr() ? 1 : 2);
                C8962vf.m41961vf().m41981vf(c8782a.mo40679fo(), "download_failed_finally", jSONObject, c8782a);
                C8754g.m40667vf().m40669vf(c8782a);
                return 0;
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m37781a(@NonNull DownloadInfo downloadInfo, C9697vf c9697vf) {
        C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
        if (c8782aM40720vf == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        c9697vf.m46493vf(jSONObject);
        try {
            jSONObject.put("download_id", downloadInfo.getId());
            jSONObject.put("name", downloadInfo.getName());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        C9036w.m42453vf(jSONObject, downloadInfo.getId());
        C8962vf.m41961vf().m41981vf(C7555a.AD_TAG_FEED, "ah_result", jSONObject, c8782aM40720vf);
        return jSONObject;
    }

    /* JADX INFO: renamed from: com.byazt.ie.vf$vf */
    @WorkerThread
    @InterfaceC10114vf(m49241vf = {0, 1, 894, 303})
    public class vf implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f36412a;

        public vf(int i) {
            this.f36412a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C8759w.m40707vf().m40712a();
                ConcurrentHashMap<Long, C8782a> concurrentHashMapM40717t = C8759w.m40707vf().m40717t();
                if (concurrentHashMapM40717t == null || concurrentHashMapM40717t.isEmpty()) {
                    return;
                }
                C8276vf.this.m37793vf(concurrentHashMapM40717t, this.f36412a);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m37788vf(C8782a c8782a, String str, int i) {
        C9697vf c9697vfM46490vf;
        JSONObject jSONObject = new JSONObject();
        try {
            DownloadInfo downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(c8782a.mo40693tn());
            jSONObject.putOpt("scene", Integer.valueOf(i));
            C9036w.m42453vf(jSONObject, c8782a.mo40693tn());
            C9036w.m42450vf(c8782a, jSONObject);
            jSONObject.put("is_update_download", c8782a.m40819jr() ? 1 : 2);
            jSONObject.put("install_after_back_app", c8782a.m40868xp() ? 1 : 2);
            jSONObject.putOpt("clean_space_install_params", c8782a.m40847sh() ? "1" : "2");
            if (downloadInfo != null) {
                m37789vf(jSONObject, downloadInfo);
                try {
                    jSONObject.put("uninstall_resume_count", downloadInfo.getUninstallResumeCount());
                    if (c8782a.m40831mg() > 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - c8782a.m40831mg();
                        jSONObject.put("install_time", jCurrentTimeMillis);
                        if (jCurrentTimeMillis > C8187vf.m37102vf(downloadInfo.getId()).m37117vf("check_install_finish_expired_duration", 86400000L)) {
                            jSONObject.put("install_expired", 1);
                        } else {
                            jSONObject.put("install_expired", 0);
                        }
                    }
                } catch (Throwable unused) {
                }
                String strM33525vf = C7703w.m33525vf(downloadInfo.getTempCacheData().get("ah_attempt"), (String) null);
                if (!TextUtils.isEmpty(strM33525vf) && (c9697vfM46490vf = C9697vf.m46490vf(strM33525vf)) != null) {
                    c9697vfM46490vf.m46493vf(jSONObject);
                }
            }
            int iM37785vf = m37785vf(c8782a, downloadInfo, str, jSONObject);
            jSONObject.put("fail_status", iM37785vf);
            if (iM37785vf == 3000) {
                jSONObject.put("hijack", 2);
            } else if (iM37785vf == 3001) {
                jSONObject.put("hijack", 0);
            } else {
                jSONObject.put("hijack", 1);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public void m37799vf(DownloadInfo downloadInfo, long j, long j2, long j3, long j4, long j5, boolean z) {
        C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
        if (c8782aM40720vf == null) {
            C7985t.m35686vf().m35690vf("trySendClearSpaceEvent nativeModel null");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("space_before", Double.valueOf(j / 1048576.0d));
            jSONObject.putOpt("space_cleaned", Double.valueOf((j2 - j) / 1048576.0d));
            jSONObject.putOpt("clean_up_time_cost", Long.valueOf(j4));
            jSONObject.putOpt("is_download_restarted", Integer.valueOf(z ? 1 : 0));
            jSONObject.putOpt("byte_required", Long.valueOf(j3));
            jSONObject.putOpt("byte_required_after", Double.valueOf((j3 - j2) / 1048576.0d));
            jSONObject.putOpt("clear_sleep_time", Long.valueOf(j5));
            C9036w.m42448t(downloadInfo, jSONObject);
            C8962vf.m41961vf().m41983vf("cleanup", jSONObject, c8782aM40720vf);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }
}
