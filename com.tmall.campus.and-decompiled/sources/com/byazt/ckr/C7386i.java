package com.byazt.ckr;

import android.text.TextUtils;
import com.byazt.p323dg.C7504t;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8827r;
import com.byazt.p505ln.C8832w;
import com.byazt.p505ln.C8834y;
import com.byazt.p575oy.C9390c;
import com.byazt.p595pw.C9530i;
import com.byazt.p670ta.C10095a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10336a;
import com.byazt.p809zf.C11065a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.ckr.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, 73})
public class C7386i {

    /* JADX INFO: renamed from: vf */
    public static volatile C7386i f31100vf;

    /* JADX INFO: renamed from: a */
    public String f31101a;

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f31102dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t */
    public String f31103t;

    /* JADX INFO: renamed from: vf */
    public static C7386i m31136vf() {
        if (f31100vf == null) {
            synchronized (C7386i.class) {
                try {
                    if (f31100vf == null) {
                        f31100vf = new C7386i();
                    }
                } finally {
                }
            }
        }
        return f31100vf;
    }

    /* JADX INFO: renamed from: a */
    public void m31139a() {
        new C10095a(131072).m49109vf(new Runnable() { // from class: com.byazt.ckr.i.1
            @Override // java.lang.Runnable
            public void run() {
                C7386i.this.m31134i();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m31142vf(String str) {
        try {
            String strM31141t = m31141t();
            if (TextUtils.isEmpty(str) || str.equalsIgnoreCase(strM31141t)) {
                return;
            }
            new C10095a(262144).m49109vf(new Runnable() { // from class: com.byazt.ckr.i.2
                @Override // java.lang.Runnable
                public void run() {
                    C7386i.this.m31134i();
                }
            });
        } catch (Throwable th) {
            C8826qa.m41125dt("LocalDrawableResCacheManager", "doUpdateWhenSetting reszip failed：" + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: t */
    public String m31141t() {
        String strM52409vi = C9390c.m44357a().m52409vi();
        return TextUtils.isEmpty(strM52409vi) ? "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/3f0fb79faf3171023734d003d2a64219-MjAyNjAxMTg.zip" : strM52409vi;
    }

    /* JADX INFO: renamed from: dt */
    public String m31140dt() {
        String strM31141t = m31141t();
        String str = this.f31101a;
        if (str != null && str.equalsIgnoreCase(strM31141t)) {
            return this.f31103t;
        }
        String strM32100vf = C7504t.m32100vf(strM31141t);
        this.f31103t = strM32100vf;
        this.f31101a = strM31141t;
        return strM32100vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m31134i() {
        try {
            String strM31141t = m31141t();
            if (m31132a(strM31141t)) {
                m31135t(strM31141t);
            }
        } catch (Throwable th) {
            C8826qa.m41125dt("LocalDrawableResCacheManager", "processUpdate reszip failed：" + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m31132a(String str) {
        File[] fileArrListFiles;
        String strM41168a = C8832w.m41168a(str);
        if (TextUtils.isEmpty(strM41168a)) {
            return false;
        }
        File file = new File(C8819lg.m41040vf(C9390c.getContext()), strM41168a);
        return !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0;
    }

    /* JADX INFO: renamed from: t */
    private void m31135t(final String str) {
        if (this.f31102dt.get()) {
            return;
        }
        this.f31102dt.set(true);
        C10182i.m49719a(new AbstractRunnableC10183mj("downloadZip") { // from class: com.byazt.ckr.i.3
            @Override // java.lang.Runnable
            public void run() {
                C7386i.this.m31133dt(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m31133dt(final String str) {
        final String strM41168a = C8832w.m41168a(str);
        if (TextUtils.isEmpty(strM41168a)) {
            return;
        }
        C10336a c10336aM53992dt = C9530i.m45672vf().m45673a().m53992dt();
        c10336aM53992dt.m50510vf(str);
        c10336aM53992dt.m50501vf(C8819lg.m41040vf(C9390c.getContext()).getAbsolutePath(), strM41168a + ".temp");
        c10336aM53992dt.m50500vf(new AbstractC10149vf() { // from class: com.byazt.ckr.i.4
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                C7386i.this.f31102dt.set(false);
                String strM41168a2 = C8832w.m41168a(C7386i.this.m31141t());
                if (TextUtils.isEmpty(strM41168a2) || strM41168a2.equalsIgnoreCase(strM41168a)) {
                    if (c11065a.m53977g() && c11065a.m53987y() != null && c11065a.m53987y().exists()) {
                        try {
                            File fileM41040vf = C8819lg.m41040vf(C9390c.getContext());
                            c11065a.m53987y().getAbsolutePath();
                            File file = new File(fileM41040vf.getAbsolutePath(), strM41168a);
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            C8827r.m41145vf(c11065a.m53987y().getAbsolutePath(), file.getAbsolutePath());
                            File[] fileArrListFiles = fileM41040vf.listFiles();
                            if (fileArrListFiles != null) {
                                for (File file2 : fileArrListFiles) {
                                    if (!strM41168a.equalsIgnoreCase(file2.getName()) || !file2.isDirectory()) {
                                        C8834y.m41185t(file2);
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            C8826qa.m41128t("LocalDrawableResCacheManager", "unzip reszip failed：", th);
                            return;
                        }
                    }
                    C8826qa.m41125dt("LocalDrawableResCacheManager", "download reszip failed 1：" + str);
                }
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                C7386i.this.f31102dt.set(false);
                C8826qa.m41125dt("LocalDrawableResCacheManager", "download resources failed 2：" + str);
            }
        });
    }
}
