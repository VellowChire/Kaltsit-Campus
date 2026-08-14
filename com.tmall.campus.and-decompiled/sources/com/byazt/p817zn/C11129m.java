package com.byazt.p817zn;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.byazt.p271az.C7078gn;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8827r;
import com.byazt.p505ln.C8832w;
import com.byazt.p505ln.C8834y;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p595pw.C9530i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10336a;
import com.byazt.p809zf.C11065a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.zn.m */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, MediaPlayer.MEDIA_PLAYER_OPTION_FEED_PACKET_UNTIL_EMPTY})
public class C11129m {

    /* JADX INFO: renamed from: vf */
    public static volatile C11129m f51030vf;

    /* JADX INFO: renamed from: a */
    public String f51031a;

    /* JADX INFO: renamed from: t */
    public final Set<String> f51032t = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: vf */
    public static C11129m m54413vf() {
        if (f51030vf == null) {
            synchronized (C11129m.class) {
                try {
                    if (f51030vf == null) {
                        f51030vf = new C11129m();
                    }
                } finally {
                }
            }
        }
        return f51030vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m54422vf(Set<C7078gn.t> set, C7078gn.vf vfVar) {
        m54418a(set, vfVar);
        Iterator<C7078gn.t> it = set.iterator();
        while (it.hasNext()) {
            m54416vf(it.next(), vfVar);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m54416vf(final C7078gn.t tVar, final C7078gn.vf vfVar) {
        File[] fileArrListFiles;
        C7078gn.t tVarM54409a;
        C7078gn.dt dtVarM27980t = tVar.m27980t();
        if (dtVarM27980t == null) {
            return;
        }
        final String strM27974vf = dtVarM27980t.m27974vf();
        if (this.f51032t.contains(strM27974vf)) {
            return;
        }
        File file = new File(m54410a());
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    String name = file2.getName();
                    String strSubstring = name.substring(0, name.indexOf("$"));
                    String strSubstring2 = name.substring(name.indexOf("$") + 1);
                    if (!strSubstring.equals(tVar.m27981vf())) {
                        continue;
                    } else {
                        if (strSubstring2.equals(C8832w.m41168a(dtVarM27980t.m27971a()))) {
                            return;
                        }
                        C8834y.m41185t(file2);
                        if (vfVar != null && (tVarM54409a = m54409a(tVar.m27981vf())) != null) {
                            vfVar.mo27982a(tVarM54409a);
                        }
                    }
                }
            }
        }
        this.f51032t.add(strM27974vf);
        File file3 = new File(m54410a(), C8832w.m41168a(strM27974vf));
        C10336a c10336aM53992dt = C9530i.m45672vf().m45673a().m53992dt();
        c10336aM53992dt.m50510vf(strM27974vf);
        c10336aM53992dt.m50501vf(file3.getParent(), file3.getName());
        c10336aM53992dt.m50500vf(new AbstractC10149vf() { // from class: com.byazt.zn.m.1
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, final C11065a c11065a) {
                C11129m.this.f51032t.remove(strM27974vf);
                if (c11065a.m53977g() && c11065a.m53987y() != null && c11065a.m53987y().exists()) {
                    C10182i.m49728vf(new AbstractRunnableC10183mj("downloadZip") { // from class: com.byazt.zn.m.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                String absolutePath = c11065a.m53987y().getAbsolutePath();
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                C8827r.m41145vf(absolutePath, C11129m.this.m54412t(tVar.m27978dt()));
                                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                C7078gn.vf vfVar2 = vfVar;
                                if (vfVar2 != null) {
                                    vfVar2.mo27983vf(tVar);
                                }
                            } catch (Throwable th) {
                                StringBuilder sb = new StringBuilder("unzip web resources failed：");
                                AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                                sb.append(C11129m.this.m54412t(tVar.m27978dt()));
                                C8826qa.m41128t("WebCacheResourceManager", sb.toString(), th);
                            }
                            try {
                                c11065a.m53987y().delete();
                            } catch (Throwable unused) {
                            }
                        }
                    }, 5);
                    return;
                }
                C8826qa.m41125dt("WebCacheResourceManager", "download resources failed 1：" + strM27974vf);
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                C11129m.this.f51032t.remove(strM27974vf);
                C8826qa.m41125dt("WebCacheResourceManager", "download resources failed 2：" + strM27974vf);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m54417vf(File file) {
        m54411a(file);
        try {
            C9420y.m44864qa().m44874ab().m53223vf(file);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m54411a(File file) {
        try {
            if (file.exists()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (file.setLastModified(jCurrentTimeMillis)) {
                    return;
                }
                file.renameTo(file);
                if (file.lastModified() < jCurrentTimeMillis) {
                    C8826qa.m41121a("WebCacheResourceManager", "Last modified date " + new Date(file.lastModified()) + " is not set for file " + file.getAbsolutePath());
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public String m54412t(String str) {
        File file = new File(m54410a(), str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: a */
    private String m54410a() {
        if (TextUtils.isEmpty(this.f51031a)) {
            try {
                File file = new File(C8821mj.m41055a(C9390c.getContext(), false, null), "tt_web_resource");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.f51031a = file.getAbsolutePath();
            } catch (Throwable th) {
                C8826qa.m41125dt("WebCacheResourceManager", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.f51031a;
    }

    /* JADX INFO: renamed from: vf */
    public Set<C7078gn.t> m54420vf(String str) {
        if (!C7078gn.f29073vf || C7078gn.m27964vf().isEmpty()) {
            return null;
        }
        HashSet hashSet = new HashSet();
        try {
            String path = new URL(str).getPath();
            if (path != null && !path.isEmpty()) {
                for (C7078gn.t tVar : C7078gn.m27964vf()) {
                    if (path.contains(tVar.m27977a())) {
                        hashSet.add(tVar);
                    }
                }
                return hashSet;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public WebResourceResponse m54419vf(WebResourceResponse webResourceResponse, String str, Set<C7078gn.t> set, Map<String, vf> map) {
        vf vfVar;
        C7078gn.dt dtVarM27980t;
        try {
            String path = new URL(str).getPath();
            if (map != null) {
                vfVar = map.get(path);
                if (vfVar == null) {
                    vfVar = new vf(path);
                    map.put(path, vfVar);
                }
            } else {
                vfVar = new vf(path);
            }
            String strM27970vf = "text/html";
            for (C7078gn.t tVar : set) {
                File file = new File(m54412t(tVar.m27978dt()), path.substring(path.indexOf(tVar.m27977a())).replace(tVar.m27977a(), ""));
                if (file.exists()) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    if (webResourceResponse == null && (dtVarM27980t = tVar.m27980t()) != null) {
                        Iterator<C7078gn.a> it = dtVarM27980t.m27973t().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C7078gn.a next = it.next();
                            if (TextUtils.equals(next.m27968a(), file.getName())) {
                                strM27970vf = next.m27970vf();
                                break;
                            }
                        }
                        WebResourceResponse webResourceResponse2 = new WebResourceResponse(strM27970vf, SymbolExpUtil.CHARSET_UTF8, fileInputStream);
                        try {
                            vfVar.m54427vf();
                            webResourceResponse = webResourceResponse2;
                        } catch (Exception unused) {
                            return webResourceResponse2;
                        }
                    }
                    webResourceResponse.setData(fileInputStream);
                    m54417vf(new File(m54412t(tVar.m27978dt())));
                    return webResourceResponse;
                }
            }
            vfVar.m54423a();
            return webResourceResponse;
        } catch (Exception unused2) {
            return webResourceResponse;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54421vf(C7078gn.vf vfVar) {
        try {
            for (File file : new File(m54410a()).listFiles()) {
                if (System.currentTimeMillis() - file.lastModified() >= 604800000) {
                    try {
                        C8834y.m41185t(file);
                        String name = file.getName();
                        String strSubstring = name.substring(0, name.indexOf("$"));
                        if (vfVar != null) {
                            vfVar.mo27982a(m54409a(strSubstring));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m54418a(Set<C7078gn.t> set, C7078gn.vf vfVar) {
        File[] fileArrListFiles;
        C7078gn.t tVarM54409a;
        File file = new File(m54410a());
        if (file.exists() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.byazt.zn.m.2
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isDirectory();
            }
        })) != null) {
            for (File file2 : fileArrListFiles) {
                String strSubstring = file2.getName().substring(0, file2.getName().indexOf("$"));
                Iterator<C7078gn.t> it = set.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().m27981vf().equals(strSubstring)) {
                            break;
                        }
                    } else {
                        C8834y.m41185t(file2);
                        if (vfVar != null && (tVarM54409a = m54409a(strSubstring)) != null) {
                            vfVar.mo27982a(tVarM54409a);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7078gn.t m54409a(String str) {
        if (C7078gn.m27964vf().isEmpty()) {
            return null;
        }
        for (C7078gn.t tVar : C7078gn.m27964vf()) {
            if (tVar.m27981vf().equals(str)) {
                return tVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.byazt.zn.m$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 104, 916})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f51040a = new AtomicInteger(0);

        /* JADX INFO: renamed from: t */
        public final AtomicInteger f51041t = new AtomicInteger(0);

        /* JADX INFO: renamed from: vf */
        public final String f51042vf;

        public vf(String str) {
            this.f51042vf = str;
        }

        /* JADX INFO: renamed from: vf */
        public void m54427vf() {
            this.f51040a.incrementAndGet();
        }

        /* JADX INFO: renamed from: a */
        public void m54423a() {
            this.f51041t.incrementAndGet();
        }

        /* JADX INFO: renamed from: t */
        public String m54426t() {
            return this.f51042vf;
        }

        /* JADX INFO: renamed from: dt */
        public int m54424dt() {
            return this.f51040a.get();
        }

        /* JADX INFO: renamed from: i */
        public int m54425i() {
            return this.f51041t.get();
        }
    }
}
