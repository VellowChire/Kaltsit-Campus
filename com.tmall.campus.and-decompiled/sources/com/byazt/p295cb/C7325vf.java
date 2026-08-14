package com.byazt.p295cb;

import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.byazt.p334dt.C7555a;
import com.byazt.p356et.C7697fo;
import com.byazt.p356et.C7703w;
import com.byazt.p360f.C7734i;
import com.byazt.p425hx.C8187vf;
import com.byazt.p493kx.C8758vf;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p513m.BaseException;
import com.byazt.p526mq.C8962vf;
import com.byazt.p533my.C9030i;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.HandlerC9029h;
import com.byazt.p620r.C9693dt;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p757wx.C10587vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cb.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, 16})
public class C7325vf implements HandlerC9029h.vf {

    /* JADX INFO: renamed from: a */
    public static C7325vf f30914a = null;

    /* JADX INFO: renamed from: vf */
    public static final String f30915vf = "vf";

    /* JADX INFO: renamed from: dt */
    public long f30916dt;

    /* JADX INFO: renamed from: t */
    public HandlerC9029h f30917t = new HandlerC9029h(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: vf */
    public static C7325vf m30852vf() {
        if (f30914a == null) {
            synchronized (C7325vf.class) {
                try {
                    if (f30914a == null) {
                        f30914a = new C7325vf();
                    }
                } finally {
                }
            }
        }
        return f30914a;
    }

    private C7325vf() {
    }

    /* JADX INFO: renamed from: vf */
    public void m30854vf(@NonNull DownloadInfo downloadInfo, long j, long j2, String str, String str2, String str3, String str4) {
        int i;
        C8758vf c8758vf = new C8758vf(downloadInfo.getId(), j, j2, str, str2, str3, str4);
        if (C8187vf.m37102vf(downloadInfo.getId()).m37116vf("back_miui_silent_install", 1) == 0 && ((C7734i.m33788ju() || C7734i.m33785h()) && C7697fo.m33342vf(C7321l.getContext(), "com.miui.securitycore", "com.miui.enterprise.service.EntInstallService"))) {
            if (C7703w.m33559vf(downloadInfo.getTempCacheData().get("extra_silent_install_succeed"), false)) {
                Message messageObtainMessage = this.f30917t.obtainMessage(200, c8758vf);
                messageObtainMessage.arg1 = 2;
                this.f30917t.sendMessageDelayed(messageObtainMessage, r1.m37116vf("check_silent_install_interval", 60000));
                return;
            }
            C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(c8758vf.f38866a);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ttdownloader_type", "miui_silent_install");
                jSONObject.put("ttdownloader_message", "miui_silent_install_failed: has not started service");
                i = 5;
            } catch (Exception unused) {
                i = -1;
            }
            C7321l.m30830w().mo30834vf(null, new BaseException(i, jSONObject.toString()), i);
            C8962vf.m41961vf().m41981vf(C7555a.AD_TAG_FEED, "ah_result", jSONObject, c8782aM40714dt);
        }
        if (C9030i.m42377t()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f30916dt;
            long jM42367dt = C9030i.m42367dt();
            if (jCurrentTimeMillis < C9030i.m42370i()) {
                long jM42370i = C9030i.m42370i() - jCurrentTimeMillis;
                jM42367dt += jM42370i;
                this.f30916dt = System.currentTimeMillis() + jM42370i;
            } else {
                this.f30916dt = System.currentTimeMillis();
            }
            HandlerC9029h handlerC9029h = this.f30917t;
            handlerC9029h.sendMessageDelayed(handlerC9029h.obtainMessage(200, c8758vf), jM42367dt);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m30853vf(C8758vf c8758vf, int i) {
        int i2;
        if (C7321l.m30806l() == null || C7321l.m30806l().mo46885vf() || c8758vf == null) {
            return;
        }
        if (2 == i) {
            C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(c8758vf.f38866a);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ttdownloader_type", "miui_silent_install");
                if (C9031ju.m42398i(C7321l.getContext(), c8758vf.f38867dt)) {
                    jSONObject.put("ttdownloader_message", "miui_silent_install_succeed");
                    i2 = 4;
                } else {
                    jSONObject.put("ttdownloader_message", "miui_silent_install_failed: has started service");
                    i2 = 5;
                }
            } catch (Exception unused) {
                i2 = -1;
            }
            C7321l.m30830w().mo30834vf(null, new BaseException(i2, jSONObject.toString()), i2);
            C8962vf.m41961vf().m41981vf(C7555a.AD_TAG_FEED, "ah_result", jSONObject, c8782aM40714dt);
        }
        if (C9031ju.m42398i(C7321l.getContext(), c8758vf.f38867dt)) {
            C8962vf.m41961vf().m41967a("delayinstall_installed", c8758vf.f38866a);
            return;
        }
        if (!C9031ju.m42424vf(c8758vf.f38869mj)) {
            C8962vf.m41961vf().m41967a("delayinstall_file_lost", c8758vf.f38866a);
        } else if (C10587vf.m51665vf().m51674vf(c8758vf.f38867dt)) {
            C8962vf.m41961vf().m41967a("delayinstall_conflict_with_back_dialog", c8758vf.f38866a);
        } else {
            C8962vf.m41961vf().m41967a("delayinstall_install_start", c8758vf.f38866a);
            C9693dt.m46295vf(C7321l.getContext(), (int) c8758vf.f38871vf);
        }
    }

    @Override // com.byazt.p533my.HandlerC9029h.vf
    /* JADX INFO: renamed from: vf */
    public void mo30772vf(Message message) {
        if (message.what != 200) {
            return;
        }
        m30853vf((C8758vf) message.obj, message.arg1);
    }
}
