package com.byazt.p278bf;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.mad.C8890a;
import com.byazt.orr.C9361i;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7088k;
import com.byazt.p399gv.C8065dt;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p763xd.C10674z;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11121g;
import com.byazt.p817zn.C11124i;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11144vf;
import com.byazt.uwb.InterfaceC10281mj;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C12938bo;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bf.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 583, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7172g {
    /* JADX INFO: renamed from: vf */
    public static void m29381vf(String str, C7088k c7088k) {
        boolean zM27634mj;
        try {
            if (C9390c.getContext() == null || TextUtils.isEmpty(str) || !(zM27634mj = C7063c.m27634mj(c7088k))) {
                return;
            }
            C7065cz c7065czMo28227h = c7088k.mo28227h();
            if (c7065czMo28227h != null && !TextUtils.isEmpty(c7065czMo28227h.m27665a())) {
                C8826qa.m41125dt("TTDownload-Util", "含有deepLink");
                if (C7063c.m27624dt(c7088k) != 0) {
                    C8826qa.m41125dt("TTDownload-Util", "deepLink过滤 DownConfig.getDownConfigAutoOpen(materialMeta) " + C7063c.m27624dt(c7088k));
                    return;
                }
            }
            if (zM27634mj) {
                if (C8890a.m41309a(str)) {
                    C8826qa.m41125dt("TTDownload-Util", "该app已被激活 pkgName ".concat(String.valueOf(str)));
                } else if (!C7063c.m27643y(c7088k)) {
                    m29367a(c7088k, str);
                } else {
                    m29376vf(C9390c.getContext(), c7088k, str);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m29373vf(C7088k c7088k, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AtomString.ATOM_EXT_background, z);
            if (c7088k != null) {
                jSONObject.put("reqId", c7088k.mo28151cp());
                jSONObject.put(InnoMain.INNO_KEY_CID, c7088k.mo28171dt());
                jSONObject.put("rit", C11136po.m54554vf(c7088k, ""));
            }
            Context context = C9390c.getContext();
            if (context == null) {
                jSONObject.put("message", "context is null");
                C10944h.m53426vf().m53489vf("dl_path_empty", jSONObject, (Throwable) null);
                return "";
            }
            File fileM41305a = C8890a.m41305a(context);
            if (fileM41305a == null) {
                jSONObject.put("message", "file is null");
                C10944h.m53426vf().m53489vf("dl_path_empty", jSONObject, (Throwable) null);
                return "";
            }
            if (!fileM41305a.exists() && !fileM41305a.mkdirs()) {
                jSONObject.put("message", "mkdirs failed");
                C10944h.m53426vf().m53489vf("dl_path_empty", jSONObject, (Throwable) null);
            }
            return fileM41305a.exists() ? fileM41305a.getAbsolutePath() : "";
        } catch (Throwable th) {
            try {
                jSONObject.put("message", "path:".concat(""));
            } catch (JSONException unused) {
            }
            C10944h.m53426vf().m53489vf("dl_path_empty", jSONObject, th);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m29367a(final C7088k c7088k, final String str) {
        final C11144vf c11144vfM44932t;
        if (m29382vf(c7088k) || (c11144vfM44932t = C9420y.m44864qa().m44932t()) == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        c11144vfM44932t.m54669vf(new C11144vf.t() { // from class: com.byazt.bf.g.1
            @Override // com.byazt.p817zn.C11144vf.t, com.byazt.p817zn.C11144vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo29384vf() {
                if (!C11112ab.m54285vf()) {
                    C11144vf c11144vf = c11144vfM44932t;
                    if (c11144vf != null) {
                        c11144vf.m54663t();
                        return;
                    }
                    return;
                }
                if (!C8890a.m41309a(str)) {
                    C7172g.m29366a(c7088k, jCurrentTimeMillis, c11144vfM44932t, str);
                }
                C11144vf c11144vf2 = c11144vfM44932t;
                if (c11144vf2 != null) {
                    c11144vf2.m54663t();
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private static void m29376vf(Context context, final C7088k c7088k, final String str) {
        String strM28041t;
        String str2;
        if (context == null || c7088k == null || m29382vf(c7088k)) {
            return;
        }
        if (c7088k.mo28284lg() == null) {
            strM28041t = "";
        } else {
            strM28041t = c7088k.mo28284lg().m28041t();
        }
        final String str3 = strM28041t;
        if (!TextUtils.isEmpty(str3)) {
            str2 = "安装完成，是否立即打开 ？";
        } else {
            str2 = "应用安装完成，是否立即打开 ？";
        }
        final String str4 = str2;
        final C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
        if (c11144vfM44932t == null) {
            return;
        }
        c11144vfM44932t.m54669vf(new C11144vf.t() { // from class: com.byazt.bf.g.2
            @Override // com.byazt.p817zn.C11144vf.t, com.byazt.p817zn.C11144vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo29384vf() {
                try {
                    if (!C11112ab.m54285vf()) {
                        C11144vf c11144vf = c11144vfM44932t;
                        if (c11144vf != null) {
                            c11144vf.m54663t();
                            return;
                        }
                        return;
                    }
                    if (!C8890a.m41309a(str)) {
                        C7172g.m29368a(c11144vfM44932t, c7088k, str3, str4, str);
                    }
                    C11144vf c11144vf2 = c11144vfM44932t;
                    if (c11144vf2 != null) {
                        c11144vf2.m54663t();
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m29382vf(C7088k c7088k) {
        if (c7088k == null || !m29383vf(m29375vf())) {
            return false;
        }
        int iMo28209g = c7088k.mo28209g();
        String strMo28178e = c7088k.mo28178e();
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        if ((TextUtils.isEmpty(strMo28178e) || iMo28209g != 4) && !interfaceC10751tM44356vf.get("is_landing_page_open_market", false)) {
            return false;
        }
        interfaceC10751tM44356vf.put("is_landing_page_open_market", false);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m29375vf() {
        C10674z c10674zM44357a = C9390c.m44357a();
        if (c10674zM44357a != null && c10674zM44357a.m52278gq() != null) {
            return c10674zM44357a.m52278gq();
        }
        return new JSONObject();
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m29383vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        return jSONObject.optInt("enable_open_app_dialog") == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m29368a(final C11144vf c11144vf, final C7088k c7088k, String str, String str2, final String str3) {
        if (c11144vf != null && C11136po.m54478a(str3)) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            String strMo28171dt = c7088k.mo28171dt();
            C11124i.m54380vf(C9390c.getContext(), strMo28171dt, str, str2, "立即打开", "退出", new C11124i.vf() { // from class: com.byazt.bf.g.3
                @Override // com.byazt.p817zn.C11124i.vf
                /* JADX INFO: renamed from: vf */
                public void mo29387vf() {
                    C7172g.m29372t(c7088k, str3);
                    C11144vf c11144vf2 = c11144vf;
                    if (c11144vf2 != null) {
                        c11144vf2.m54663t();
                    }
                }

                @Override // com.byazt.p817zn.C11124i.vf
                /* JADX INFO: renamed from: a */
                public void mo29385a() {
                    C11144vf c11144vf2 = c11144vf;
                    if (c11144vf2 != null) {
                        c11144vf2.m54663t();
                    }
                }

                @Override // com.byazt.p817zn.C11124i.vf
                /* JADX INFO: renamed from: t */
                public void mo29386t() {
                    C11144vf c11144vf2 = c11144vf;
                    if (c11144vf2 != null) {
                        c11144vf2.m54663t();
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m29374vf(boolean z) {
        String path;
        File fileM41058vf;
        if (z) {
            try {
                if (m29369a()) {
                    path = null;
                } else {
                    File file = new File(C8821mj.m41055a(C9390c.getContext(), false, null), Environment.DIRECTORY_DOWNLOADS);
                    file.mkdirs();
                    path = file.getPath();
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        if (TextUtils.isEmpty(path)) {
            if ("mounted".equals(C8065dt.m36149vf()) && (fileM41058vf = C8821mj.m41058vf(C9390c.getContext(), Environment.DIRECTORY_DOWNLOADS, false, null)) != null) {
                path = fileM41058vf.getPath();
            }
            if (TextUtils.isEmpty(path)) {
                File file2 = new File(C8821mj.m41059vf(C9390c.getContext(), false, null), Environment.DIRECTORY_DOWNLOADS);
                file2.mkdirs();
                path = file2.getPath();
            }
        }
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        C11121g.m54349vf();
        return path;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m29369a() {
        return C9361i.m44241vf().m44248vf(C9390c.getContext(), "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m29372t(C7088k c7088k, String str) {
        if (c7088k == null) {
            return;
        }
        C11136po.m54570vf(C9390c.getContext(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m29366a(C7088k c7088k, long j, C11144vf c11144vf, String str) {
        String strM28041t;
        String str2;
        if (c7088k == null) {
            return;
        }
        if (System.currentTimeMillis() - j >= ((long) C7063c.m27626g(c7088k)) * 1000) {
            if (c7088k.mo28284lg() == null) {
                strM28041t = "";
            } else {
                strM28041t = c7088k.mo28284lg().m28041t();
            }
            if (!TextUtils.isEmpty(strM28041t)) {
                str2 = "安装完成，是否立即打开 ？";
            } else {
                str2 = "应用安装完成，是否立即打开 ？";
            }
            m29368a(c11144vf, c7088k, strM28041t, str2, str);
            return;
        }
        m29372t(c7088k, str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29380vf(Runnable runnable, InterfaceC10281mj interfaceC10281mj) {
        if (interfaceC10281mj == null || runnable == null) {
            return;
        }
        if (C7063c.m27642w(interfaceC10281mj.mo28414u_())) {
            C8075y.m36205vf((Runnable) new AbstractRunnableC10183mj("tt_download_toast") { // from class: com.byazt.bf.g.4
                @Override // java.lang.Runnable
                public void run() {
                    C8820mg.m41054vf(C9390c.getContext(), "即将跳转到应用商店...", 1);
                }
            });
            C9400jq.m44657w().postDelayed(runnable, 500L);
        } else {
            C8075y.m36205vf(runnable);
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m29371t() {
        try {
            Function<SparseArray<Object>, Object> functionM44927po = C9420y.m44864qa().m44927po();
            if (functionM44927po != null) {
                functionM44927po.apply(C9289dt.m43885vf().m43888vf(1).m43890vf(String.class).m43887a());
                return C12938bo.f54297e;
            }
            return C12938bo.f54297e;
        } catch (Exception unused) {
            return C12938bo.f54297e;
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m29370dt() {
        if (C9420y.m44864qa().m44927po() != null) {
            C9420y.m44864qa().m44927po().apply(C9289dt.m43885vf().m43888vf(20).m43890vf(Void.class).m43887a());
        } else {
            C8826qa.m41125dt("TTDownload-Util", "下载SDK 初始化失败 ， bridge = null ！！！");
        }
    }
}
