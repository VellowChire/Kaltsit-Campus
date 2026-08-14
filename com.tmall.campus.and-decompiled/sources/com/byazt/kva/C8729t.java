package com.byazt.kva;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.anythink.core.api.ATAdConst;
import com.byazt.cxp.C7463t;
import com.byazt.evl.C7715vf;
import com.byazt.kva.C8730vf;
import com.byazt.p290bv.C7282a;
import com.byazt.p290bv.C7284i;
import com.byazt.p290bv.C7285t;
import com.byazt.p356et.C7703w;
import com.byazt.p481ki.C8618fo;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8832w;
import com.byazt.p513m.BaseException;
import com.byazt.p545nl.C9151a;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p562oh.C9289dt;
import com.byazt.p562oh.C9290i;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p595pw.C9530i;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9820pw;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p720vi.C10336a;
import com.byazt.p763xd.C10665fo;
import com.byazt.p794yq.C10944h;
import com.byazt.p809zf.C11065a;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kva.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1143, 15})
public class C8729t {

    /* JADX INFO: renamed from: a */
    public static final String f38700a;

    /* JADX INFO: renamed from: g */
    public static long f38701g;

    /* JADX INFO: renamed from: i */
    public static final C8729t f38702i;

    /* JADX INFO: renamed from: mj */
    public static final HashMap<String, String> f38703mj;

    /* JADX INFO: renamed from: t */
    public static final String f38704t;

    /* JADX INFO: renamed from: vf */
    public static final String f38705vf;

    /* JADX INFO: renamed from: y */
    public static long f38706y;

    /* JADX INFO: renamed from: dt */
    public FileOutputStream f38707dt;

    /* JADX INFO: renamed from: w */
    public Function<SparseArray<Object>, Object> f38708w;

    static {
        StringBuilder sb = new StringBuilder();
        String str = File.separator;
        sb.append(str);
        sb.append("next");
        f38705vf = sb.toString();
        f38700a = str + "tmp";
        f38704t = str + "conf";
        f38702i = new C8729t();
        f38703mj = new HashMap<>();
    }

    private C8729t() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8729t m40463vf() {
        return f38702i;
    }

    /* JADX INFO: renamed from: vf */
    public void m40483vf(final JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        final Context applicationContext = C9390c.getContext().getApplicationContext();
        C10182i.m49719a(new AbstractRunnableC10183mj("updatePlugin") { // from class: com.byazt.kva.t.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C8729t.this.m40468vf(applicationContext, (List<t>) C8729t.m40455t(jSONArray));
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m40477vf(Context context, int i, String str) {
        int iM41954vf = C9420y.m44864qa().m44928pw().m41954vf(str);
        if (C9420y.m44864qa().m44923oi()) {
            return m40475vf(iM41954vf);
        }
        if (i == -1) {
            i = iM41954vf;
        } else if (i != 1 && i != 2 && i != 3) {
            if (i == 4 || i == 5) {
                return false;
            }
            if (iM41954vf == 3) {
                i = 1;
            }
        }
        return m40475vf(i);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m40475vf(int i) {
        if (i != 1) {
            if (i == 3 || i == 4 || i == 5) {
                return false;
            }
        } else if (!C8816jq.m41017dt(C9390c.getContext())) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m40482vf(Function<SparseArray<Object>, Object> function) {
        this.f38708w = function;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m40468vf(final Context context, List<t> list) throws Throwable {
        synchronized ("__tt_pl_up_lock__") {
            try {
            } catch (Throwable th) {
                th = th;
            }
            try {
                try {
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } catch (Exception e) {
                e = e;
            } catch (Throwable th4) {
                th = th4;
                m40445a(context);
                throw th;
            }
            if (!m40476vf(context)) {
                m40445a(context);
                return;
            }
            final boolean zM40456t = m40456t();
            if (zM40456t && !C8806c.m40980vf(context)) {
                m40445a(context);
                return;
            }
            list.size();
            final CountDownLatch countDownLatch = new CountDownLatch(list.size());
            for (final t tVar : list) {
                try {
                    if (m40478vf(tVar)) {
                        countDownLatch.countDown();
                    } else {
                        C10182i.m49719a(new AbstractRunnableC10183mj("pl download") { // from class: com.byazt.kva.t.2
                            @Override // java.lang.Runnable
                            public void run() {
                                C8729t.this.m40467vf(context, tVar, false, zM40456t);
                                countDownLatch.countDown();
                            }
                        });
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            countDownLatch.await();
            InterfaceC9820pw interfaceC9820pw = (InterfaceC9820pw) C9619dt.getService(ATAdConst.KEY.M_S);
            if (interfaceC9820pw != null) {
                interfaceC9820pw.setState(0, 64, false);
            }
            m40445a(context);
            C10944h.m53426vf().m53482vf("", 7611, 0, "", 14, e.getMessage(), 0L, false, false, false, false, 0);
            C8826qa.m41121a("PluginUpdater", "Handle file error: " + e);
            m40445a(context);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m40476vf(Context context) {
        try {
            File fileM40451dt = m40451dt(context);
            if (!fileM40451dt.exists()) {
                fileM40451dt.mkdirs();
            }
            File file = new File(fileM40451dt, "update.lock");
            if (!file.exists()) {
                file.createNewFile();
            }
            if (!file.exists()) {
                C8826qa.m41121a("PluginUpdater", "create lock file failed");
                return false;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            this.f38707dt = fileOutputStream;
            FileLock fileLockTryLock = fileOutputStream.getChannel().tryLock();
            if (fileLockTryLock != null && fileLockTryLock.isValid()) {
                return true;
            }
            C8826qa.m41121a("PluginUpdater", "Acquire file lock failed");
            this.f38707dt.close();
            return false;
        } catch (Throwable th) {
            FileOutputStream fileOutputStream2 = this.f38707dt;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused) {
                }
            }
            C8826qa.m41121a("PluginUpdater", "Try get file lock failed:" + th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40445a(Context context) {
        FileOutputStream fileOutputStream = this.f38707dt;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        File fileM40451dt = m40451dt(context);
        if (fileM40451dt.exists()) {
            for (File file : fileM40451dt.listFiles()) {
                try {
                    if (!"update.lock".equals(file.getName())) {
                        file.delete();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m40478vf(t tVar) {
        String str = tVar == null ? null : tVar.f38748vf;
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("com.byted.pangle")) {
            z = C7463t.m31802vf().m31821y() == 2;
            if (z) {
                C8826qa.m41121a("PluginUpdater", "force use bst, dont update ad pl");
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: t */
    private static File m40454t(Context context) {
        return C9151a.m42948vf(context, "tt_pangle_bykv_file", 0);
    }

    /* JADX INFO: renamed from: dt */
    private static File m40451dt(Context context) {
        return new File(m40454t(context), f38700a);
    }

    /* JADX INFO: renamed from: i */
    private static File m40453i(Context context) {
        return new File(m40454t(context), f38705vf);
    }

    /* JADX INFO: renamed from: w */
    private static File m40480w(Context context) {
        return new File(m40454t(context), f38704t);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m40447a(t tVar) {
        return "com.byted.pangle".equals(tVar.f38748vf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m40467vf(Context context, t tVar, boolean z, boolean z2) {
        int i;
        String str;
        boolean z3;
        vf vfVar = new vf(0);
        if (!m40477vf(context, tVar.f38743fo, tVar.f38748vf)) {
            str = C9420y.m44864qa().m44928pw() + SymbolExpUtil.SYMBOL_COLON + tVar.f38743fo;
            i = 20;
        } else {
            File fileM40451dt = m40451dt(context);
            if (z2) {
                vfVar = m40461vf(context, fileM40451dt, tVar);
            } else {
                vfVar = m40462vf(context, fileM40451dt, tVar, z, z2);
            }
            i = vfVar.f38755vf;
            str = "";
        }
        String str2 = str;
        int i2 = i;
        if (i2 == 9 || i2 == 14) {
            m40481vf(tVar.f38748vf, 1004);
            z3 = false;
        } else {
            z3 = true;
        }
        C10944h.m53426vf().m53482vf(tVar.f38748vf, m40447a(tVar) ? 7611 : 0, tVar.f38741a, tVar.f38742dt, i2, str2, f38701g - f38706y, z, ((Boolean) m40450dt(tVar).second).booleanValue(), vfVar.f38754t, z2, vfVar.f38753dt);
        if (z3) {
            m40469vf(tVar, vfVar.f38755vf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m40469vf(t tVar, int i) {
        SparseArray<Object> sparseArrayM43887a;
        PluginValueSet pluginValueSetM33673a;
        if (this.f38708w == null || !m40448a(tVar, i)) {
            return;
        }
        SparseArray<Object> sparseArrayM43887a2 = C9289dt.m43885vf().m43889vf(2, tVar.toString()).m43889vf(3, tVar.f38748vf).m43887a();
        boolean z = i == 6 || i == 10 || i == 16;
        SparseArray<Object> sparseArrayM43892a = C9290i.m43891vf().m43896vf(z).m43893vf(z ? 0 : 1004).m43894vf(sparseArrayM43887a2).m43892a();
        try {
            if (C11189dt.m54926vf(C9414td.f41929dt)) {
                sparseArrayM43887a = C9289dt.m43886vf(sparseArrayM43892a).m43888vf(1).m43890vf(SparseArray.class).m43887a();
            } else {
                sparseArrayM43887a = C9289dt.m43885vf().m43888vf(1).m43890vf(SparseArray.class).m43889vf(-99999979, sparseArrayM43892a).m43887a();
            }
            Object objApply = this.f38708w.apply(sparseArrayM43887a);
            if (objApply instanceof SparseArray) {
                pluginValueSetM33673a = C7715vf.m33671vf((SparseArray<Object>) objApply).m33673a();
            } else {
                pluginValueSetM33673a = (C11189dt.m54926vf(C9414td.f41929dt) && (objApply instanceof PluginValueSet)) ? (PluginValueSet) objApply : null;
            }
            if (pluginValueSetM33673a != null && pluginValueSetM33673a.booleanValue(4) && tVar.f38751z != null) {
                HashMap<String, String> map = f38703mj;
                map.put(tVar.f38748vf, new File(tVar.f38751z).getName());
                m40474vf(tVar.f38748vf, tVar.f38747t);
                map.values();
            }
            if (tVar.f38748vf.equals("com.byted.csj.ext")) {
                C8618fo.m39942vf(null);
            }
        } catch (Exception e) {
            C8826qa.m41127t("PluginUpdater", "Download pl done, but install error:" + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m40448a(t tVar, int i) {
        m40447a(tVar);
        return (i == 21 || i == 18) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    private static void m40474vf(String str, String str2) {
        if (str == null) {
            return;
        }
        C9420y.m44864qa().m44949vf(str, str2);
    }

    /* JADX INFO: renamed from: vf */
    private vf m40461vf(Context context, File file, final t tVar) {
        a aVar;
        if (tVar != null) {
            try {
                if (!TextUtils.isEmpty(tVar.f38742dt)) {
                    if (TextUtils.isEmpty(tVar.f38748vf)) {
                        return new vf(12);
                    }
                    if (!m40447a(tVar) && !C9420y.m44864qa().m44964xj().has(tVar.f38748vf)) {
                        return new vf(17);
                    }
                    final Pair<Boolean, Boolean> pairM40450dt = m40450dt(tVar);
                    if (((Boolean) pairM40450dt.first).booleanValue()) {
                        return new vf(18);
                    }
                    if (m40446a(tVar.f38741a)) {
                        return new vf(21);
                    }
                    if (!m40457t(tVar)) {
                        return new vf(19);
                    }
                    final File fileM40480w = m40480w(context);
                    if (!fileM40480w.exists()) {
                        fileM40480w.mkdirs();
                    }
                    if (m40447a(tVar) && C9414td.f41929dt >= tVar.f38741a) {
                        String str = "-" + C8832w.m41168a(tVar.f38748vf) + "-" + C9414td.f41929dt + "-" + C9414td.f41929dt;
                        int i = C9414td.f41929dt;
                        tVar.f38744g = i;
                        tVar.f38750y = i;
                        tVar.f38746mj = true;
                        m40479vf(new File(fileM40480w, str + ".conf"), tVar);
                        return new vf(10);
                    }
                    if (TextUtils.isEmpty(tVar.f38745i) && !tVar.m40501vf()) {
                        return new vf(1);
                    }
                    final String strM41168a = C8832w.m41168a(tVar.f38748vf);
                    StringBuilder sb = new StringBuilder();
                    String strM41168a2 = C8832w.m41168a(tVar.f38745i);
                    if (!TextUtils.isEmpty(strM41168a2)) {
                        sb.append(strM41168a2);
                        sb.append("-");
                    }
                    sb.append(strM41168a);
                    sb.append("-");
                    sb.append(tVar.f38750y);
                    sb.append("-");
                    sb.append(tVar.f38744g);
                    String string = sb.toString();
                    final File fileM40453i = m40453i(context);
                    if (!fileM40453i.exists()) {
                        fileM40453i.mkdirs();
                    }
                    final File file2 = new File(fileM40453i, string + (tVar.m40501vf() ? ".dex.zip" : ".apk"));
                    if (file2.exists()) {
                        tVar.f38749w = C8832w.m41169vf(file2);
                        tVar.f38751z = file2.getAbsolutePath();
                        return new vf(16);
                    }
                    if (file2.getName().equals(f38703mj.get(tVar.f38748vf))) {
                        return new vf(21);
                    }
                    final int i2 = m40447a(tVar) ? 7611 : 0;
                    final File file3 = new File(file, string);
                    f38706y = System.currentTimeMillis();
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    final a aVar2 = new a();
                    new C8730vf(tVar.f38748vf, tVar.f38742dt, file.getAbsolutePath(), string, tVar.f38743fo == 1, new C8730vf.vf() { // from class: com.byazt.kva.t.3

                        /* JADX INFO: renamed from: l */
                        public long f38722l = 0;

                        @Override // com.byazt.kva.C8730vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo40486vf(DownloadInfo downloadInfo) {
                            aVar2.m40500vf(C7703w.m33562w(downloadInfo) > 0);
                            C10944h c10944hM53426vf = C10944h.m53426vf();
                            t tVar2 = tVar;
                            c10944hM53426vf.m53482vf(tVar2.f38748vf, i2, tVar2.f38741a, tVar2.f38742dt, 7, "", 0L, false, ((Boolean) pairM40450dt.second).booleanValue(), aVar2.m40494dt(), true, 1);
                            t tVar3 = tVar;
                            C10944h.m53425t(tVar3.f38748vf, String.valueOf(tVar3.f38741a));
                        }

                        @Override // com.byazt.kva.C8730vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo40488vf(DownloadInfo downloadInfo, BaseException baseException) {
                            long unused = C8729t.f38701g = System.currentTimeMillis();
                            aVar2.m40498vf(9);
                            aVar2.m40492a(1);
                            a aVar3 = aVar2;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(baseException.getErrorCode());
                            sb2.append(" : ");
                            sb2.append(baseException.getErrorMessage() == null ? "" : baseException.getErrorMessage());
                            aVar3.m40499vf(sb2.toString());
                            countDownLatch.countDown();
                        }

                        @Override // com.byazt.kva.C8730vf.vf
                        /* JADX INFO: renamed from: a */
                        public void mo40484a(DownloadInfo downloadInfo) {
                            aVar2.m40498vf(C8729t.this.m40459vf(file3, fileM40480w, file2, fileM40453i, strM41168a, tVar));
                            aVar2.m40492a(1);
                            if (aVar2.m40495i()) {
                                C8729t.this.m40469vf(tVar, aVar2.m40491a());
                            }
                            countDownLatch.countDown();
                        }

                        @Override // com.byazt.kva.C8730vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo40487vf(DownloadInfo downloadInfo, int i3) {
                            int iM40459vf = C8729t.this.m40459vf(file3, fileM40480w, file2, fileM40453i, strM41168a, tVar);
                            C10944h c10944hM53426vf = C10944h.m53426vf();
                            t tVar2 = tVar;
                            c10944hM53426vf.m53482vf(tVar2.f38748vf, i2, tVar2.f38741a, tVar2.f38742dt, 6, "", System.currentTimeMillis() - this.f38722l, false, ((Boolean) pairM40450dt.second).booleanValue(), aVar2.m40494dt(), true, i3);
                            C8729t.this.m40469vf(tVar, iM40459vf);
                        }

                        @Override // com.byazt.kva.C8730vf.vf
                        /* JADX INFO: renamed from: a */
                        public void mo40485a(DownloadInfo downloadInfo, int i3) {
                            this.f38722l = System.currentTimeMillis();
                            C10944h c10944hM53426vf = C10944h.m53426vf();
                            t tVar2 = tVar;
                            c10944hM53426vf.m53482vf(tVar2.f38748vf, i2, tVar2.f38741a, tVar2.f38742dt, 7, "", 0L, false, ((Boolean) pairM40450dt.second).booleanValue(), aVar2.m40494dt(), true, i3);
                        }

                        @Override // com.byazt.kva.C8730vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo40489vf(DownloadInfo downloadInfo, BaseException baseException, int i3) {
                            C10944h c10944hM53426vf = C10944h.m53426vf();
                            t tVar2 = tVar;
                            String str2 = tVar2.f38748vf;
                            int i4 = i2;
                            int i5 = tVar2.f38741a;
                            String str3 = tVar2.f38742dt;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(baseException.getErrorCode());
                            sb2.append(" : ");
                            sb2.append(baseException.getErrorMessage() == null ? "" : baseException.getErrorMessage());
                            c10944hM53426vf.m53482vf(str2, i4, i5, str3, 9, sb2.toString(), System.currentTimeMillis() - this.f38722l, false, ((Boolean) pairM40450dt.second).booleanValue(), aVar2.m40494dt(), true, i3);
                        }
                    }).m40506vf(context);
                    try {
                        aVar = aVar2;
                    } catch (InterruptedException e) {
                        e = e;
                        aVar = aVar2;
                    }
                    try {
                        aVar.m40493a(!countDownLatch.await(600L, TimeUnit.SECONDS));
                    } catch (InterruptedException e2) {
                        e = e2;
                        aVar.m40498vf(9);
                        aVar.m40499vf("countDownLatch interrupted: " + e.getMessage());
                    }
                    if (aVar.m40495i()) {
                        aVar.m40498vf(9);
                        aVar.m40499vf("countDownLatch timeout");
                    }
                    return new vf(aVar.m40491a(), aVar.m40496t(), aVar.m40494dt(), aVar.m40497vf());
                }
            } catch (Exception e3) {
                C8826qa.m41121a("PluginUpdater", "Download file error: " + e3);
                String message = e3.getMessage();
                try {
                    message = Log.getStackTraceString(e3);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
                return new vf(14, message, false, 0);
            }
        }
        return new vf(2);
    }

    /* JADX INFO: renamed from: vf */
    private vf m40462vf(Context context, File file, t tVar, boolean z, boolean z2) {
        C11065a c11065aMo50499vf;
        String str;
        if (tVar != null) {
            try {
                if (!TextUtils.isEmpty(tVar.f38742dt)) {
                    if (TextUtils.isEmpty(tVar.f38748vf)) {
                        return new vf(12);
                    }
                    if (!m40447a(tVar) && !C9420y.m44864qa().m44964xj().has(tVar.f38748vf)) {
                        return new vf(17);
                    }
                    Pair<Boolean, Boolean> pairM40450dt = m40450dt(tVar);
                    if (((Boolean) pairM40450dt.first).booleanValue()) {
                        return new vf(18);
                    }
                    if (m40446a(tVar.f38741a)) {
                        return new vf(21);
                    }
                    if (!m40457t(tVar)) {
                        return new vf(19);
                    }
                    File fileM40480w = m40480w(context);
                    if (!fileM40480w.exists()) {
                        fileM40480w.mkdirs();
                    }
                    if (m40447a(tVar) && C9414td.f41929dt >= tVar.f38741a) {
                        String str2 = "-" + C8832w.m41168a(tVar.f38748vf) + "-" + C9414td.f41929dt + "-" + C9414td.f41929dt;
                        int i = C9414td.f41929dt;
                        tVar.f38744g = i;
                        tVar.f38750y = i;
                        tVar.f38746mj = true;
                        m40479vf(new File(fileM40480w, str2 + ".conf"), tVar);
                        return new vf(10);
                    }
                    if (TextUtils.isEmpty(tVar.f38745i) && !tVar.m40501vf()) {
                        return new vf(1);
                    }
                    String strM41168a = C8832w.m41168a(tVar.f38748vf);
                    StringBuilder sb = new StringBuilder();
                    String strM41168a2 = C8832w.m41168a(tVar.f38745i);
                    if (!TextUtils.isEmpty(strM41168a2)) {
                        sb.append(strM41168a2);
                        sb.append("-");
                    }
                    sb.append(strM41168a);
                    sb.append("-");
                    sb.append(tVar.f38750y);
                    sb.append("-");
                    sb.append(tVar.f38744g);
                    String string = sb.toString();
                    File fileM40453i = m40453i(context);
                    if (!fileM40453i.exists()) {
                        fileM40453i.mkdirs();
                    }
                    File file2 = new File(fileM40453i, string + (tVar.m40501vf() ? ".dex.zip" : ".apk"));
                    if (file2.exists()) {
                        tVar.f38749w = C8832w.m41169vf(file2);
                        tVar.f38751z = file2.getAbsolutePath();
                        return new vf(16);
                    }
                    if (file2.getName().equals(f38703mj.get(tVar.f38748vf))) {
                        return new vf(21);
                    }
                    int i2 = m40447a(tVar) ? 7611 : 0;
                    File file3 = new File(file, string);
                    f38706y = System.currentTimeMillis();
                    String absolutePath = file.getAbsolutePath();
                    boolean zM40449a = m40449a(absolutePath, string);
                    C10944h.m53426vf().m53482vf(tVar.f38748vf, i2, tVar.f38741a, tVar.f38742dt, 7, "", 0L, z, ((Boolean) pairM40450dt.second).booleanValue(), zM40449a, false, 0);
                    C10944h.m53425t(tVar.f38748vf, String.valueOf(tVar.f38741a));
                    if (C10665fo.m52110vf(tVar.f38748vf)) {
                        c11065aMo50499vf = m40464vf(C9530i.m45672vf().m45673a().m53995vf(tVar.f38742dt, absolutePath, string), tVar.f38748vf);
                    } else {
                        C10336a c10336aM53992dt = C9530i.m45672vf().m45673a().m53992dt();
                        c10336aM53992dt.m50510vf(tVar.f38742dt);
                        c10336aM53992dt.m50501vf(absolutePath, string);
                        c11065aMo50499vf = c10336aM53992dt.mo50499vf();
                    }
                    if (c11065aMo50499vf != null && c11065aMo50499vf.m53977g()) {
                        return new vf(m40459vf(file3, fileM40480w, file2, fileM40453i, strM41168a, tVar), "", zM40449a, 0);
                    }
                    f38701g = System.currentTimeMillis();
                    if (c11065aMo50499vf != null) {
                        str = c11065aMo50499vf.m53974a() + " : " + c11065aMo50499vf.m53981t();
                    } else {
                        str = "no response";
                    }
                    return new vf(9, str, zM40449a, 0);
                }
            } catch (Exception e) {
                C8826qa.m41121a("PluginUpdater", "Download file error: " + e);
                if (!z2) {
                    m40466vf(context, tVar);
                }
                String message = e.getMessage();
                try {
                    message = Log.getStackTraceString(e);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
                return new vf(14, message, false, 0);
            }
        }
        return new vf(2);
    }

    /* JADX INFO: renamed from: a */
    private boolean m40449a(String str, String str2) {
        File file = new File(str, str2 + ".temp");
        return file.exists() && file.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public int m40459vf(File file, File file2, File file3, File file4, String str, t tVar) {
        f38701g = System.currentTimeMillis();
        if (!file.exists()) {
            return 13;
        }
        m40473vf(file4, str);
        m40473vf(file2, str);
        if (!file.renameTo(file3)) {
            return 5;
        }
        File file5 = new File(file2, file.getName() + ".conf");
        tVar.f38749w = C8832w.m41169vf(file3);
        tVar.f38751z = file3.getAbsolutePath();
        tVar.f38746mj = tVar.f38741a < m40452i(tVar);
        return m40479vf(file5, tVar) ? 6 : 15;
    }

    /* JADX INFO: renamed from: vf */
    private static C11065a m40464vf(final C10336a c10336a, final String str) throws dt {
        try {
            return (C11065a) new C7284i.vf(new Callable<C11065a>() { // from class: com.byazt.kva.t.4
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public C11065a call() {
                    return c10336a.mo50499vf();
                }
            }, new C7284i.a<C11065a>() { // from class: com.byazt.kva.t.5
                @Override // com.byazt.p290bv.C7284i.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public boolean mo30290vf(C11065a c11065a) {
                    if (((InterfaceC9811ju) C9619dt.getService("device_info_new")).getRealNetworkType(0L) == 0 || c11065a == null) {
                        return false;
                    }
                    Throwable thM53982vf = c11065a.m53982vf();
                    if (thM53982vf != null) {
                        return C7284i.m30282vf(thM53982vf);
                    }
                    return C7284i.m30281vf(c11065a.m53974a());
                }

                @Override // com.byazt.p290bv.C7284i.a
                /* JADX INFO: renamed from: vf */
                public boolean mo30289vf(Exception exc) {
                    if (((InterfaceC9811ju) C9619dt.getService("device_info_new")).getRealNetworkType(0L) == 0) {
                        return false;
                    }
                    return exc instanceof NullPointerException;
                }
            }).m30296vf(C10665fo.m52104a(str)).m30298vf().m30288vf();
        } catch (Exception e) {
            String message = e.getMessage();
            try {
                message = Log.getStackTraceString(e);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
            throw new dt(14, message);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m40466vf(final Context context, final t tVar) {
        if (C10665fo.m52110vf(tVar.f38748vf) && ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getRealNetworkType(0L) == 0) {
            C7285t.m30305vf().m30308vf(new C7285t.a() { // from class: com.byazt.kva.t.6
                @Override // com.byazt.p290bv.C7285t.a
                /* JADX INFO: renamed from: vf */
                public void mo30310vf() throws Exception {
                    C8729t.this.m40467vf(context, tVar, true, false);
                }
            });
        }
    }

    /* JADX INFO: renamed from: t */
    private static boolean m40457t(t tVar) {
        int iM40442a;
        JSONObject jSONObjectOptJSONObject;
        if (m40447a(tVar)) {
            iM40442a = C9414td.f41929dt;
        } else {
            iM40442a = (!C9420y.m44864qa().m44964xj().has(tVar.f38748vf) || (jSONObjectOptJSONObject = C9420y.m44864qa().m44964xj().optJSONObject(tVar.f38748vf)) == null) ? 0 : m40442a(jSONObjectOptJSONObject.optString(PluginConstants.KEY_SDK_VERSION));
        }
        return iM40442a >= tVar.f38750y && iM40442a <= tVar.f38744g;
    }

    /* JADX INFO: renamed from: dt */
    private static Pair<Boolean, Boolean> m40450dt(t tVar) {
        if (m40447a(tVar)) {
            return new Pair<>(Boolean.valueOf(7611 == tVar.f38741a), Boolean.FALSE);
        }
        JSONObject jSONObjectOptJSONObject = C9420y.m44864qa().m44964xj().optJSONObject(tVar.f38748vf);
        int iM40442a = jSONObjectOptJSONObject != null ? m40442a(jSONObjectOptJSONObject.optString(PluginConstants.KEY_PLUGIN_VERSION)) : 0;
        return new Pair<>(Boolean.valueOf(iM40442a == tVar.f38741a), Boolean.valueOf(iM40442a != 0));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m40446a(int i) {
        File fileM42946vf = C9151a.m42946vf(C9390c.getContext());
        if (fileM42946vf == null) {
            return false;
        }
        return new File(fileM42946vf.getParent() + "/pangle_p/com.byted.pangle/version-" + i).exists();
    }

    /* JADX INFO: renamed from: i */
    private static int m40452i(t tVar) {
        int iM40442a;
        if (m40447a(tVar)) {
            iM40442a = 7611;
        } else {
            if (!C9420y.m44864qa().m44964xj().has(tVar.f38748vf)) {
                return 0;
            }
            JSONObject jSONObjectOptJSONObject = C9420y.m44864qa().m44964xj().optJSONObject(tVar.f38748vf);
            iM40442a = jSONObjectOptJSONObject != null ? m40442a(jSONObjectOptJSONObject.optString(PluginConstants.KEY_PLUGIN_VERSION)) : 0;
        }
        return iM40442a;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m40479vf(File file, t tVar) {
        try {
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(tVar.toString());
            fileWriter.close();
            return true;
        } catch (IOException unused) {
            C8826qa.m41121a("PluginUpdater", "Write config failed;");
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m40473vf(File file, final String str) {
        file.listFiles(new FilenameFilter() { // from class: com.byazt.kva.t.7
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                if (str2 == null || !str2.contains(str)) {
                    return false;
                }
                new File(file2, str2).delete();
                C8826qa.m41121a("PluginUpdater", "Delete file: ".concat(str2));
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static List<t> m40455t(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                t tVar = new t();
                tVar.f38748vf = m40465vf(jSONObjectOptJSONObject.optString("package_name"));
                tVar.f38741a = jSONObjectOptJSONObject.optInt("version_code");
                tVar.f38747t = jSONObjectOptJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME);
                tVar.f38742dt = jSONObjectOptJSONObject.optString("download_url");
                tVar.f38745i = jSONObjectOptJSONObject.optString("sign");
                tVar.f38750y = m40442a(jSONObjectOptJSONObject.optString("min_version"));
                tVar.f38744g = m40442a(jSONObjectOptJSONObject.optString("max_version"));
                tVar.f38743fo = jSONObjectOptJSONObject.optInt("plugin_update_network", -2);
                arrayList.add(tVar);
            }
        }
        Collections.sort(arrayList, new Comparator<t>() { // from class: com.byazt.kva.t.8
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int compare(t tVar2, t tVar3) {
                if ("com.byted.pangle".equals(tVar2.f38748vf)) {
                    return -1;
                }
                return "com.byted.pangle".equals(tVar3.f38748vf) ? 1 : 0;
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static String m40443a() {
        String str;
        String strM30267vf = C7282a.m30267vf();
        if ("arm64-v8a".equals(strM30267vf)) {
            str = "@64";
        } else if ("armeabi-v7a".equals(strM30267vf)) {
            str = "@32";
        } else if (!"armeabi".equals(strM30267vf)) {
            str = "";
        } else {
            str = "@armeabi";
        }
        return "com.byted.live.lite" + str;
    }

    /* JADX INFO: renamed from: vf */
    public static String m40465vf(String str) {
        return ("com.byted.live.lite@64".equals(str) || "com.byted.live.lite@32".equals(str) || "com.byted.live.lite@armeabi".equals(str)) ? "com.byted.live.lite" : str;
    }

    /* JADX INFO: renamed from: a */
    private static int m40442a(String str) {
        if (str != null) {
            try {
                return Integer.parseInt(str.replace(".", ""));
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public void m40481vf(String str, int i) {
        SparseArray<Object> sparseArrayM43887a;
        if (this.f38708w == null) {
            return;
        }
        SparseArray<Object> sparseArrayM43892a = C9290i.m43891vf().m43896vf(false).m43893vf(i).m43894vf(C9289dt.m43885vf().m43889vf(3, str).m43887a()).m43892a();
        int i2 = C9414td.f41929dt;
        if (i2 >= 7000 || i2 < 6800) {
            sparseArrayM43887a = C9289dt.m43885vf().m43888vf(1).m43890vf(Void.class).m43889vf(-99999979, sparseArrayM43892a).m43887a();
        } else {
            sparseArrayM43887a = C9289dt.m43886vf(sparseArrayM43892a).m43888vf(1).m43890vf(Void.class).m43887a();
        }
        this.f38708w.apply(sparseArrayM43887a);
    }

    /* JADX INFO: renamed from: t */
    private boolean m40456t() {
        JSONObject jSONObjectM52235cw = C9390c.m44357a().m52235cw();
        if (jSONObjectM52235cw == null) {
            return false;
        }
        return jSONObjectM52235cw.optBoolean("use_downloader", false);
    }

    /* JADX INFO: renamed from: com.byazt.kva.t$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 1143, 300})
    public static final class t {

        /* JADX INFO: renamed from: a */
        public int f38741a;

        /* JADX INFO: renamed from: dt */
        public String f38742dt;

        /* JADX INFO: renamed from: fo */
        public int f38743fo;

        /* JADX INFO: renamed from: g */
        public int f38744g;

        /* JADX INFO: renamed from: i */
        public String f38745i;

        /* JADX INFO: renamed from: mj */
        public boolean f38746mj;

        /* JADX INFO: renamed from: t */
        public String f38747t;

        /* JADX INFO: renamed from: vf */
        public String f38748vf;

        /* JADX INFO: renamed from: w */
        public String f38749w;

        /* JADX INFO: renamed from: y */
        public int f38750y;

        /* JADX INFO: renamed from: z */
        public String f38751z;

        private t() {
        }

        public String toString() {
            try {
                return new JSONObject().put("package_name", this.f38748vf).put("version_code", this.f38741a).put("sign", this.f38745i).put("max_version", this.f38744g).put("min_version", this.f38750y).put("is_revert", this.f38746mj).put("md5", this.f38749w).put("plugin_file", this.f38751z).toString();
            } catch (JSONException unused) {
                return "";
            }
        }

        /* JADX INFO: renamed from: vf */
        public boolean m40501vf() {
            return TextUtils.equals(this.f38748vf, "com.byted.mixed");
        }
    }

    /* JADX INFO: renamed from: com.byazt.kva.t$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, 1143, 1428})
    public static final class dt extends Exception {

        /* JADX INFO: renamed from: vf */
        public final int f38740vf;

        public dt(int i, String str) {
            super(str);
            this.f38740vf = i;
        }
    }

    /* JADX INFO: renamed from: com.byazt.kva.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1143, 77})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f38752a;

        /* JADX INFO: renamed from: dt */
        public int f38753dt;

        /* JADX INFO: renamed from: t */
        public boolean f38754t;

        /* JADX INFO: renamed from: vf */
        public int f38755vf;

        public vf(int i, String str, boolean z, int i2) {
            this.f38755vf = i;
            this.f38752a = str;
            this.f38754t = z;
            this.f38753dt = i2;
        }

        public vf(int i) {
            this(i, "", false, 0);
        }
    }

    /* JADX INFO: renamed from: com.byazt.kva.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 1143, 228})
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f38735a;

        /* JADX INFO: renamed from: dt */
        public boolean f38736dt;

        /* JADX INFO: renamed from: i */
        public int f38737i;

        /* JADX INFO: renamed from: t */
        public boolean f38738t;

        /* JADX INFO: renamed from: vf */
        public int f38739vf;

        private a() {
            this.f38739vf = 0;
            this.f38735a = "";
            this.f38738t = false;
            this.f38736dt = false;
            this.f38737i = 0;
        }

        /* JADX INFO: renamed from: vf */
        public synchronized void m40498vf(int i) {
            this.f38739vf = i;
        }

        /* JADX INFO: renamed from: vf */
        public synchronized void m40499vf(String str) {
            this.f38735a = str;
        }

        /* JADX INFO: renamed from: vf */
        public synchronized void m40500vf(boolean z) {
            this.f38738t = z;
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m40493a(boolean z) {
            this.f38736dt = z;
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m40492a(int i) {
            this.f38737i = i;
        }

        /* JADX INFO: renamed from: vf */
        public synchronized int m40497vf() {
            return this.f38737i;
        }

        /* JADX INFO: renamed from: a */
        public synchronized int m40491a() {
            return this.f38739vf;
        }

        /* JADX INFO: renamed from: t */
        public synchronized String m40496t() {
            return this.f38735a;
        }

        /* JADX INFO: renamed from: dt */
        public synchronized boolean m40494dt() {
            return this.f38738t;
        }

        /* JADX INFO: renamed from: i */
        public synchronized boolean m40495i() {
            return this.f38736dt;
        }
    }
}
