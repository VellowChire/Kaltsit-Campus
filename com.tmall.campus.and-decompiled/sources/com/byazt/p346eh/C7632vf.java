package com.byazt.p346eh;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.cxp.C7461dt;
import com.byazt.mad.C8891dt;
import com.byazt.p364fe.C7763dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11135p;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.volcengine.mobsecBiz.metasec.listener.PglITokenObserver;
import com.volcengine.mobsecBiz.metasec.p1585ml.PglMSConfig;
import com.volcengine.mobsecBiz.metasec.p1585ml.PglMSManager;
import com.volcengine.mobsecBiz.metasec.p1585ml.PglMSManagerUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblv;

/* JADX INFO: renamed from: com.byazt.eh.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_BUFFERING_UPDATE, 16})
public class C7632vf {

    /* JADX INFO: renamed from: g */
    public static volatile C8891dt f32496g = null;

    /* JADX INFO: renamed from: vf */
    public static volatile C7632vf f32497vf = null;

    /* JADX INFO: renamed from: w */
    public static volatile String f32498w = "";

    /* JADX INFO: renamed from: a */
    public PglMSManager f32499a;

    /* JADX INFO: renamed from: dt */
    public final String f32500dt;

    /* JADX INFO: renamed from: i */
    public volatile String f32501i;

    /* JADX INFO: renamed from: mj */
    public final AtomicBoolean f32502mj = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t */
    public volatile boolean f32503t;

    /* JADX INFO: renamed from: y */
    public volatile int f32504y;

    /* JADX INFO: renamed from: dt */
    private static C7632vf m33058dt(String str) {
        if (f32497vf == null) {
            synchronized (C7632vf.class) {
                try {
                    if (f32497vf == null) {
                        f32497vf = new C7632vf(str);
                    }
                } finally {
                }
            }
        }
        return f32497vf;
    }

    /* JADX INFO: renamed from: vf */
    public static C7632vf m33062vf() {
        return f32497vf;
    }

    private C7632vf(String str) {
        this.f32504y = pblv.COLLECT_MODE_DEFAULT;
        String strM44925ot = C9420y.m44864qa().m44925ot();
        C7763dt c7763dtM44880cz = C9420y.m44864qa().m44880cz();
        if (c7763dtM44880cz != null) {
            if (!c7763dtM44880cz.isCanUsePhoneState() || !c7763dtM44880cz.isCanUseWifiState() || !c7763dtM44880cz.isCanUseWriteExternal()) {
                this.f32504y = 290;
            }
            if (!c7763dtM44880cz.isCanUseAndroidId()) {
                this.f32504y = 290;
            }
        }
        this.f32501i = null;
        this.f32500dt = strM44925ot;
        this.f32503t = m33059i(str);
    }

    /* JADX INFO: renamed from: i */
    private boolean m33059i(String str) {
        try {
            Context context = C9390c.getContext();
            PglMSConfig.Builder builder = new PglMSConfig.Builder("1371", this.f32500dt, "THYFfhd167Y/Etj/JFI+OYhGnAsIhCvIXKQbbKuslfRMO6XQmCuZImqOyljyF6dQ900Hy8ecQzUcHu72ks7Xvvncqt7BZjf4VSth/OzZbJlDJqtayy2lcb5mqCQUzE5fIvFXAZkyxl+SRzGnzUojBcyqITZ3bGRvteMi+qu/15oKM3BWY0IDJ9Ry5FUGfzt+FyCqvZI8PFQNAzvZXcWHlJoRXydZUjUbtEy/AFUvusIO1HDx", this.f32504y);
            builder.addDataObserver(new PglITokenObserver() { // from class: com.byazt.eh.vf.1
                @Override // com.volcengine.mobsecBiz.metasec.listener.PglITokenObserver
                public void onTokenLoaded(String str2) {
                    String unused = C7632vf.f32498w = str2;
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    C7461dt.m31667vf().m31717z(str2);
                }
            });
            if (!C9420y.m44864qa().m44919mj()) {
                builder.addAdvanceInfo("kOA1", "1");
            } else if (!C9420y.m44864qa().m44895fo()) {
                builder.setOaid(str);
            }
            if (!C9420y.m44864qa().m44888dt()) {
                builder.addAdvanceInfo("kS1", "1");
            }
            if (!C9420y.m44864qa().m44974z()) {
                builder.addAdvanceInfo("kDisableBlueToothCollection", "1");
            }
            if (!C9420y.m44864qa().m44908ju()) {
                builder.addAdvanceInfo("kDisableIpCollection", "1");
            }
            C7763dt c7763dtM44880cz = C9420y.m44864qa().m44880cz();
            if (c7763dtM44880cz != null && !c7763dtM44880cz.alist()) {
                builder.addAdvanceInfo("kDisableAppListCollection", "1");
                builder.addAdvanceInfo("kDisableImeListCollection", "1");
            }
            PglMSManagerUtils.init(context, builder.setDeviceID(this.f32501i).setClientType(1).build());
            PglMSManagerUtils.initToken("1371");
            m33061t();
            return true;
        } catch (Throwable th) {
            C8826qa.m41122a("MSSdkImpl", "appid 为空，初始化失败！", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m33061t() {
        if (this.f32499a == null) {
            this.f32499a = PglMSManagerUtils.get("1371");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m33067vf(String str) {
        if (this.f32503t) {
            m33061t();
            if (TextUtils.isEmpty(str) || str.equals(this.f32501i) || this.f32499a == null) {
                return;
            }
            this.f32501i = str;
            this.f32499a.setDeviceID(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33065a(String str) {
        if (this.f32503t) {
            m33061t();
            PglMSManager pglMSManager = this.f32499a;
            if (pglMSManager != null) {
                pglMSManager.report(str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m33057a() {
        if (TextUtils.isEmpty(f32498w)) {
            f32498w = C7461dt.m31667vf().m31676cz();
        }
        return f32498w;
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, String> m33066vf(String str, byte[] bArr) {
        if (!this.f32503t) {
            return new HashMap();
        }
        m33061t();
        PglMSManager pglMSManager = this.f32499a;
        if (pglMSManager != null) {
            return pglMSManager.getFeatureHash(str, bArr);
        }
        return new HashMap();
    }

    /* JADX INFO: renamed from: vf */
    public static void m33064vf(C8891dt c8891dt) {
        f32496g = c8891dt;
        m33063vf(true);
    }

    /* JADX INFO: renamed from: vf */
    public static C7632vf m33063vf(boolean z) {
        if (C9420y.m44864qa().m44898g()) {
            if (f32496g != null) {
                if (f32497vf == null) {
                    return m33058dt(C11135p.m54459t(f32496g));
                }
                return f32497vf;
            }
            if (z) {
                return m33058dt("error");
            }
            return null;
        }
        return m33058dt(null);
    }
}
