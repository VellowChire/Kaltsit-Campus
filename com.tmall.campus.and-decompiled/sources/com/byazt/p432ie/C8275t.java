package com.byazt.p432ie;

import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.byazt.p295cb.C7315dt;
import com.byazt.p295cb.C7321l;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p356et.C7703w;
import com.byazt.p424hw.RunnableC8173a;
import com.byazt.p425hx.C8187vf;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p513m.BaseException;
import com.byazt.p526mq.C8962vf;
import com.byazt.p533my.C9030i;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9036w;
import com.byazt.p533my.C9038z;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10083g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p712v.C10300vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ie.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 894, 15})
public class C8275t implements InterfaceC10083g {

    /* JADX INFO: renamed from: vf */
    public static String f36380vf = "t";

    /* JADX INFO: renamed from: a */
    public Handler f36381a = new Handler(Looper.getMainLooper());

    @Override // com.byazt.p669t.InterfaceC10083g
    /* JADX INFO: renamed from: vf */
    public void mo30834vf(DownloadInfo downloadInfo, BaseException baseException, int i) {
        BaseException baseException2;
        final DownloadModel downloadModelM40718vf;
        if (downloadInfo == null) {
            return;
        }
        if (i == -1 && baseException != null) {
            JSONObject jSONObject = new JSONObject();
            C9036w.m42448t(downloadInfo, jSONObject);
            C8276vf.m37789vf(jSONObject, downloadInfo);
            C9038z.m42500vf("download_failed", jSONObject.toString());
        }
        C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
        if (c8782aM40720vf == null) {
            return;
        }
        try {
            if (i != -1) {
                if (i == -3) {
                    C8276vf.m37792vf(downloadInfo, c8782aM40720vf);
                    return;
                }
                if (i == 2001) {
                    C8276vf.m37786vf().m37800vf(downloadInfo, c8782aM40720vf, 2001);
                    return;
                } else {
                    if (i == 11) {
                        C8276vf.m37786vf().m37800vf(downloadInfo, c8782aM40720vf, 2000);
                        if (c8782aM40720vf.m40874yq()) {
                            return;
                        }
                        m37779vf(downloadInfo, c8782aM40720vf);
                        return;
                    }
                    return;
                }
            }
            if (baseException != null) {
                if (C8187vf.m37102vf(downloadInfo.getId()).m37116vf("toast_without_network", 0) == 1 && baseException.getErrorCode() == 1049) {
                    this.f36381a.post(new Runnable() { // from class: com.byazt.ie.t.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C7321l.m30812t().mo39044vf(5, C7321l.getContext(), null, "无网络，请检查网络设置", null, 0);
                        }
                    });
                }
                if (C7703w.m33568y(baseException)) {
                    if (C7321l.m30805ju() != null) {
                        C7321l.m30805ju();
                        c8782aM40720vf.mo40673a();
                    }
                    C8962vf.m41961vf().m41979vf("download_failed_for_space", c8782aM40720vf);
                    if (!c8782aM40720vf.m40839oi()) {
                        C8962vf.m41961vf().m41979vf("download_can_restart", c8782aM40720vf);
                        m37778vf(downloadInfo);
                    }
                    if ((C7321l.m30805ju() == null || !C7321l.m30805ju().m51622t()) && (downloadModelM40718vf = C8759w.m40707vf().m40718vf(c8782aM40720vf.mo40673a())) != null && downloadModelM40718vf.isShowToast()) {
                        final C8187vf c8187vfM37102vf = C8187vf.m37102vf(downloadInfo.getId());
                        if (c8187vfM37102vf.m37116vf("show_no_enough_space_toast", 0) == 1) {
                            this.f36381a.post(new Runnable() { // from class: com.byazt.ie.t.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    C7321l.m30812t().mo39044vf(2, C7321l.getContext(), downloadModelM40718vf, c8187vfM37102vf.m37118vf("no_enough_space_toast_text", "您的存储空间不足，请清理后再试"), null, 0);
                                }
                            });
                        }
                    }
                }
                baseException2 = new BaseException(baseException.getErrorCode(), C9031ju.m42413vf(baseException.getMessage(), C7321l.m30801g().optInt("exception_msg_length", 500)));
            } else {
                baseException2 = null;
            }
            C8962vf.m41961vf().m41966a(downloadInfo, baseException2);
            C8278y.m37832vf().m37842vf(downloadInfo, baseException, "");
        } catch (Exception e) {
            C7321l.m30795c().mo30835vf(e, "onAppDownloadMonitorSend");
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m37779vf(final DownloadInfo downloadInfo, final C8782a c8782a) {
        final long jM42406vf = C9031ju.m42406vf(Environment.getDataDirectory(), -1L);
        long jMin = Math.min(524288000L, C9031ju.m42405vf(Environment.getDataDirectory()) / 10);
        final long totalBytes = downloadInfo.getTotalBytes();
        final double d = (totalBytes * 2.5d) + jMin;
        if (jM42406vf > -1 && totalBytes > -1) {
            double d2 = jM42406vf;
            if (d2 < d && d - d2 > C7315dt.m30679a()) {
                C7315dt.m30687vf(downloadInfo.getId());
            }
        }
        C10300vf.m50370vf().m50379vf(new C10300vf.vf() { // from class: com.byazt.ie.t.3
            @Override // com.byazt.p712v.C10300vf.vf
            /* JADX INFO: renamed from: t */
            public void mo32769t() {
            }

            @Override // com.byazt.p712v.C10300vf.vf
            /* JADX INFO: renamed from: a */
            public void mo32766a() {
                if (!C9031ju.m42393a(c8782a)) {
                    long j = jM42406vf;
                    if (j <= -1 || totalBytes <= -1 || j >= d) {
                        return;
                    }
                    C8962vf.m41961vf().m41983vf("clean_space_install", C7315dt.m30686vf("install_no_enough_space"), c8782a);
                    if (C7315dt.m30694vf(downloadInfo, ((long) d) - jM42406vf)) {
                        C10300vf.m50370vf().m50374a(this);
                        c8782a.m40835mj(true);
                        return;
                    }
                    return;
                }
                C10300vf.m50370vf().m50374a(this);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m37778vf(@NonNull DownloadInfo downloadInfo) {
        if (C9030i.m42387w(downloadInfo.getId())) {
            C8273i.m37763vf().m37765a(new RunnableC8173a(downloadInfo));
        }
    }
}
