package com.byazt.tck;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.byazt.dxk.C7579a;
import com.byazt.hvi.C8171a;
import com.byazt.hvi.C8172vf;
import com.byazt.p335du.C7565w;
import com.byazt.p574ov.C9374dt;
import com.byazt.p574ov.C9375i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xjd.C10737t;
import com.byazt.ydj.C10894mj;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import com.ubixnow.ooooo.o0O0o;
import java.io.File;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tck.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1255, 63})
public class RunnableC10100a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final String f45524a;

    /* JADX INFO: renamed from: vf */
    public File f45525vf;

    public RunnableC10100a(String str, File file) {
        this.f45525vf = file;
        this.f45524a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        m49128vf();
    }

    /* JADX INFO: renamed from: a */
    private void m49124a() {
        int i = 3;
        while (i > 0) {
            i--;
            try {
                File file = new File(this.f45525vf.getAbsolutePath() + "_unzip");
                if (file.exists()) {
                    file.delete();
                    file.mkdirs();
                }
                C10894mj.m53178a(this.f45525vf.getAbsolutePath(), file.getAbsolutePath());
                File[] fileArrListFiles = file.listFiles();
                File file2 = this.f45525vf;
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    file2 = fileArrListFiles[0];
                }
                File fileM49126vf = m49126vf(file2);
                if (fileM49126vf != null && fileM49126vf.exists() && fileM49126vf.isFile()) {
                    this.f45525vf = fileM49126vf;
                    ZeusLogger.m55327d("Plugin install : unZip count : " + (3 - i));
                    return;
                }
            } catch (Exception e) {
                ZeusLogger.errReport(ZeusLogger.TAG_INIT, "Plugin install : unZip file failed !!!", e);
                C7565w.m32366vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private File m49126vf(File file) {
        if (file.exists() || file.getParent() == null) {
            return file;
        }
        File[] fileArrListFiles = new File(file.getParent()).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.exists() && file2.getName().endsWith(".apk")) {
                return file2;
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: vf */
    private static void m49127vf(String str, int i, @NonNull String str2, int i2, long j, String str3) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt(o0O0o.o000o000, C10737t.m52735vf(Integer.valueOf(i)));
            jSONObject.putOpt("plugin_package_name", C10737t.m52735vf(str2));
            jSONObject.putOpt("version_code", C10737t.m52735vf(Integer.valueOf(i2)));
            jSONObject3.putOpt("duration", Integer.valueOf(C10737t.m52734a(Long.valueOf(j))));
            jSONObject2.putOpt("message", C10737t.m52735vf(str3));
        } catch (JSONException e) {
            C7565w.m32366vf(e);
        }
        C7579a.m32427vf().m32429vf(str, jSONObject, jSONObject3, jSONObject2);
    }

    /* JADX INFO: renamed from: t */
    private C9375i m49125t() {
        C8172vf c8172vfM37013vf;
        if (this.f45525vf == null) {
            return null;
        }
        try {
            File file = new File(this.f45525vf.getAbsolutePath() + "_unzip");
            if (file.exists()) {
                C10894mj.m53182vf(file);
                file.mkdirs();
            }
            C10894mj.m53178a(this.f45525vf.getAbsolutePath(), file.getAbsolutePath());
            File[] fileArrListFiles = file.listFiles();
            LinkedList linkedList = new LinkedList();
            File file2 = null;
            for (File file3 : fileArrListFiles) {
                if (file3.getName().equals("config.json")) {
                    file2 = file3;
                } else if (file3.getName().endsWith(".dex")) {
                    linkedList.add(file3);
                }
            }
            C10894mj.m53182vf(this.f45525vf);
            ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "PluginInstallRunnable Dex deleting downloadFile apkFile=" + this.f45525vf);
            this.f45525vf = file;
            if (linkedList.size() > 0 && file2 != null && file2.isFile() && (c8172vfM37013vf = C8171a.m37013vf(file2, linkedList)) != null) {
                return new C9375i(c8172vfM37013vf);
            }
        } catch (Exception e) {
            C7565w.m32366vf(e);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m49128vf() {
        C9375i c9375iM44293vf;
        File file = this.f45525vf;
        if (file != null && file.getName().endsWith(".dex.zip")) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ZeusLogger.m55327d("Plugin install : start unDexZip file ~~~~");
            c9375iM44293vf = m49125t();
            if (c9375iM44293vf != null) {
                m49127vf(C7579a.f32192mj, C7579a.vf.f32225tn, this.f45524a, 0, SystemClock.elapsedRealtime() - jElapsedRealtime, "");
                ZeusLogger.m55327d("Plugin install : finish install from unDexZip success ~~~~");
            } else {
                ZeusLogger.m55327d("Plugin install : finish install from unDexZip fail ~~~~");
            }
        } else {
            if (C10894mj.m53179a(this.f45525vf)) {
                ZeusLogger.m55327d("Plugin install : start unZip file ~~~~");
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                m49124a();
                m49127vf(C7579a.f32192mj, C7579a.vf.f32222s, this.f45524a, 0, SystemClock.elapsedRealtime() - jElapsedRealtime2, "");
                ZeusLogger.m55327d("Plugin install : start install from unZip ~~~~");
            } else {
                ZeusLogger.m55327d("Plugin install : start install without unZip ~~~~");
            }
            c9375iM44293vf = C9374dt.m44293vf(this.f45525vf);
        }
        if (c9375iM44293vf == null) {
            ZeusPluginStateListener.postStateChange(this.f45524a, 7, " read local file package info failed !!! pluginPkg = " + this.f45524a + " mApkFile.exists = " + this.f45525vf.exists());
            StringBuilder sb = new StringBuilder("PluginInstallRunnable read local file package info failed !!! pluginPkg = ");
            sb.append(this.f45524a);
            ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, sb.toString());
            return false;
        }
        Plugin plugin = PluginManager.getInstance().getPlugin(c9375iM44293vf.f41557vf);
        if (plugin == null) {
            ZeusPluginStateListener.postStateChange(this.f45524a, 7, " plugin == null !!! pluginPkg = " + this.f45524a);
            ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "PluginInstallRunnable cannot query valid plugin !!! packageName = " + c9375iM44293vf.f41557vf);
            return false;
        }
        boolean zInstall = plugin.install(this.f45525vf, c9375iM44293vf);
        if (zInstall) {
            ZeusPluginStateListener.postStateChange(c9375iM44293vf.f41557vf, 6, new Object[0]);
        } else {
            ZeusPluginStateListener.postStateChange(c9375iM44293vf.f41557vf, 7, "Internal error.");
        }
        return zInstall;
    }
}
