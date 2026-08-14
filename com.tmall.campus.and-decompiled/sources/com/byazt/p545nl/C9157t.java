package com.byazt.p545nl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p263ao.C7033t;
import com.byazt.p335du.C7565w;
import com.byazt.p545nl.C9154g;
import com.byazt.p545nl.RunnableC9160y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.EventListener;
import com.bykv.p828vk.openvk.api.proto.Result;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.io.File;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.nl.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1029, 15})
public class C9157t {

    /* JADX INFO: renamed from: a */
    public static final String f40620a;

    /* JADX INFO: renamed from: t */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C9157t f40621t;

    /* JADX INFO: renamed from: vf */
    public static final String f40622vf;

    /* JADX INFO: renamed from: dt */
    public final Context f40623dt;

    /* JADX INFO: renamed from: i */
    public final Function<SparseArray<Object>, Object> f40624i = new C9154g.t();

    /* JADX INFO: renamed from: mj */
    public volatile boolean f40625mj;

    /* JADX INFO: renamed from: w */
    public RunnableC9160y.vf f40626w;

    static {
        StringBuilder sb = new StringBuilder();
        String str = File.separator;
        sb.append(str);
        sb.append("next");
        f40622vf = sb.toString();
        f40620a = str + "tmp";
    }

    private C9157t(Context context) {
        this.f40623dt = context;
    }

    /* JADX INFO: renamed from: vf */
    public static C9157t m43035vf(Context context) {
        if (f40621t == null) {
            synchronized (C9157t.class) {
                try {
                    if (f40621t == null) {
                        f40621t = new C9157t(context);
                    }
                } finally {
                }
            }
        }
        return f40621t;
    }

    /* JADX INFO: renamed from: vf */
    public void m43042vf(List<RunnableC9160y.vf> list) {
        if (list == null || list.isEmpty()) {
            C9155i.m43027vf("plugin_download", "plugin is empty");
            return;
        }
        RunnableC9160y.vf vfVar = list.get(0);
        this.f40626w = vfVar;
        if (TextUtils.isEmpty(vfVar.f40651t)) {
            return;
        }
        String str = this.f40626w.f40652vf + "-" + this.f40626w.f40645a + "-" + this.f40626w.f40653w + "-" + this.f40626w.f40650mj + ".apk";
        File fileM43034t = m43034t();
        File file = new File(fileM43034t, str);
        if (file.exists()) {
            C9155i.m43027vf("plugin_download", "plugin file already exists");
            C7565w.m32350a("FileDownloadTask", "Plugin file already exists.");
            this.f40626w.f40648g = file.getAbsolutePath();
            RunnableC9160y.vf vfVar2 = this.f40626w;
            vfVar2.f40647fo = vfVar2.f40645a < 7611;
            m43040vf(true, vfVar2.f40652vf, vfVar2.toString());
            return;
        }
        File fileM43033a = m43033a();
        if (!fileM43034t.exists()) {
            fileM43034t.mkdirs();
        }
        if (!fileM43033a.exists()) {
            fileM43033a.mkdirs();
        }
        m43039vf(this.f40626w.f40651t, fileM43034t.getAbsolutePath(), fileM43033a.getAbsolutePath(), str);
    }

    /* JADX INFO: renamed from: vf */
    private void m43039vf(String str, String str2, String str3, String str4) {
        if (this.f40625mj) {
            C7565w.m32350a("FileDownloadTask", "Downloading...");
            return;
        }
        this.f40625mj = true;
        try {
            File file = new File(str2 + "/" + str4);
            if (file.exists()) {
                file.delete();
            }
            C7033t.m27041vf().m27046vf(str, str2, str4, new EventListener() { // from class: com.byazt.nl.t.1
                @Override // com.bykv.p828vk.openvk.api.proto.EventListener
                public ValueSet onEvent(int i, Result result) {
                    C9157t.this.f40625mj = false;
                    if (i == 0) {
                        C9155i.m43027vf("plugin_download", "download success");
                        C9157t.this.f40626w.f40648g = result.message();
                        C7565w.m32350a("FileDownloadTask", "Download end." + C9157t.this.f40626w.f40648g);
                        C9157t.this.f40626w.f40647fo = C9157t.this.f40626w.f40645a < 7611;
                        C9157t c9157t = C9157t.this;
                        c9157t.m43040vf(true, c9157t.f40626w.f40652vf, C9157t.this.f40626w.toString());
                        return null;
                    }
                    String strMessage = result.message();
                    C9155i.m43027vf("plugin_download", "download failed: ".concat(String.valueOf(strMessage)));
                    C7565w.m32355i("FileDownloadTask", "Download failed. ".concat(String.valueOf(strMessage)));
                    C9157t c9157t2 = C9157t.this;
                    c9157t2.m43040vf(false, c9157t2.f40626w.f40652vf, C9157t.this.f40626w.toString());
                    return null;
                }
            });
            C9155i.m43027vf("plugin_download", "start download");
            C7565w.m32350a("FileDownloadTask", "Download start.");
        } catch (Throwable th) {
            C9155i.m43027vf("plugin_download", "download error: ".concat(String.valueOf(th)));
            C7565w.m32355i("FileDownloadTask", "Download file error: ".concat(String.valueOf(th)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m43040vf(boolean z, String str, String str2) {
        ValueSet valueSetM33661a = C7714t.m33658vf().m33664vf(-999900, z ? 0 : 1004).m33668vf(-999903, z).m33666vf(-999902, C7714t.m33658vf().m33667vf(2, str2).m33667vf(3, str).m33661a().sparseArray()).m33661a();
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, 1);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(-99999979, valueSetM33661a.sparseArray());
        this.f40624i.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    private File m43037vf() {
        return C9151a.m42948vf(this.f40623dt, "tt_pangle_bykv_file", 0);
    }

    /* JADX INFO: renamed from: a */
    private File m43033a() {
        return new File(m43037vf(), f40620a);
    }

    /* JADX INFO: renamed from: t */
    private File m43034t() {
        return new File(m43037vf(), f40622vf);
    }
}
