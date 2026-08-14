package com.byazt.p572os;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.byazt.p326dk.C7520a;
import com.byazt.p397gs.C8057vf;
import com.byazt.p404hb.AbstractC8106t;
import com.byazt.p404hb.C8103dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8832w;
import com.byazt.p505ln.C8834y;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p615qt.C9665i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p823zt.C11194fo;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.os.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SPADE, 63})
public class C9365a extends AbstractC8106t {

    /* JADX INFO: renamed from: i */
    public static AtomicReference<C7520a> f41532i = new AtomicReference<>(null);

    /* JADX INFO: renamed from: t */
    public static volatile File f41533t;

    /* JADX INFO: renamed from: vf */
    public static volatile C9365a f41534vf;

    /* JADX INFO: renamed from: a */
    public AtomicBoolean f41535a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f41536dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public static C9365a m44260a() {
        if (f41534vf == null) {
            synchronized (C9365a.class) {
                try {
                    if (f41534vf == null) {
                        f41534vf = new C9365a();
                    }
                } finally {
                }
            }
        }
        return f41534vf;
    }

    /* JADX INFO: renamed from: t */
    public void m44267t() {
        C10182i.m49727vf(new AbstractRunnableC10183mj("enginecache-init") { // from class: com.byazt.os.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C9365a.this.m44262g();
                    C9365a.this.m44266mj();
                    C9365a.this.m44264dt();
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m44262g() {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            if (f41532i.get() != null) {
                return;
            }
            File file = new File(mo36412vf(), "package_ugen_temp.json");
            long length = file.length();
            Long lValueOf = Long.valueOf(length);
            if (length > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[lValueOf.intValue()];
                fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.read(bArr);
                    f41532i.set(C7520a.m32179a(new JSONObject(new String(bArr, SymbolExpUtil.CHARSET_UTF8))));
                    fileInputStream2 = fileInputStream;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                    return;
                } catch (IOException e) {
                    C8826qa.m41139vf(e);
                    return;
                }
            }
            return;
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
        }
        try {
            C8826qa.m41128t("PlayComponentEngineCacheManager", "version init error", th);
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e2) {
                    C8826qa.m41139vf(e2);
                }
            }
        } catch (Throwable th4) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e3) {
                    C8826qa.m41139vf(e3);
                }
            }
            throw th4;
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m44264dt() {
        try {
            if (this.f41535a.get()) {
                return;
            }
            boolean z = true;
            this.f41535a.set(true);
            C7520a c7520a = new C7520a(C9390c.m44358vf().mo44451vf(2));
            C7520a c7520a2 = f41532i.get();
            if (!c7520a.mo32181w()) {
                this.f41535a.set(false);
                return;
            }
            if (!AbstractC8106t.m36437vf(c7520a2, c7520a.m36084t())) {
                this.f41535a.set(false);
                return;
            }
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.os.a.2
                @Override // java.lang.Runnable
                public void run() {
                    C9665i.m46183vf().m46186a();
                }
            });
            List<C8057vf.vf> listM36441a = m36441a(c7520a, c7520a2);
            if (listM36441a == null) {
                z = false;
            }
            if (listM36441a == null) {
                this.f41535a.set(false);
            }
            if (z && m36448vf(c7520a.getResources())) {
                f41532i.set(c7520a);
                AbstractC8106t.m36436vf(mo36412vf(), f41532i.get(), "package_ugen_temp.json");
                m36442a(listM36441a);
            }
            m44266mj();
            this.f41535a.set(false);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public void m44265i() {
        AbstractC8106t.m36434a(mo36412vf(), f41532i.get(), "package_ugen_temp.json");
        f41532i.set(null);
    }

    /* JADX INFO: renamed from: w */
    public void m44269w() {
        try {
            m44265i();
            File fileMo36412vf = mo36412vf();
            if (fileMo36412vf == null || !fileMo36412vf.exists()) {
                return;
            }
            if (fileMo36412vf.getParentFile() != null) {
                C8834y.m41185t(fileMo36412vf.getParentFile());
            } else {
                C8834y.m41185t(fileMo36412vf);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m44266mj() {
        C7520a c7520a = f41532i.get();
        if (c7520a == null || !c7520a.mo32181w()) {
            return;
        }
        boolean zM36448vf = m36448vf(c7520a.getResources());
        if (!zM36448vf) {
            m44265i();
        }
        this.f41536dt.set(zM36448vf);
    }

    /* JADX INFO: renamed from: y */
    public boolean m44270y() {
        AtomicBoolean atomicBoolean = this.f41536dt;
        return atomicBoolean != null && atomicBoolean.get();
    }

    @Override // com.byazt.p404hb.AbstractC8106t
    /* JADX INFO: renamed from: vf */
    public File mo36412vf() {
        if (f41533t == null) {
            try {
                File file = new File(new File(C8103dt.m36403vf(), "tt_ugen_pkg"), "engine");
                file.mkdirs();
                f41533t = file;
            } catch (Throwable th) {
                C8826qa.m41128t("PlayComponentEngineCacheManager", "ge", th);
            }
        }
        return f41533t;
    }

    /* JADX INFO: renamed from: vf */
    public WebResourceResponse m44268vf(WebView webView, C11194fo.vf vfVar, String str) {
        File fileM44261a;
        try {
            if (TextUtils.isEmpty(str) || vfVar == C11194fo.vf.IMAGE || (fileM44261a = m44261a(str)) == null) {
                return null;
            }
            return new WebResourceResponse(vfVar.getType(), SymbolExpUtil.CHARSET_UTF8, new FileInputStream(fileM44261a));
        } catch (Throwable th) {
            C8826qa.m41128t("PlayComponentEngineCacheManager", "grwe", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private File m44261a(String str) {
        C7520a c7520a;
        if (!m44270y() || (c7520a = f41532i.get()) == null) {
            return null;
        }
        for (C8057vf.vf vfVar : c7520a.getResources()) {
            if (vfVar.m36100vf() != null && vfVar.m36100vf().equals(str)) {
                File file = new File(mo36412vf(), C8832w.m41168a(vfVar.m36100vf()));
                String strM41169vf = C8832w.m41169vf(file);
                if (vfVar.m36097a() == null || !vfVar.m36097a().equals(strM41169vf)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }
}
