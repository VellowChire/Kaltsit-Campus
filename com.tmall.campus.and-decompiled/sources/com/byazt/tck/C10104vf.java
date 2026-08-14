package com.byazt.tck;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.hvi.C8171a;
import com.byazt.hvi.C8172vf;
import com.byazt.hwu.C8183dt;
import com.byazt.hwu.C8185t;
import com.byazt.p335du.C7565w;
import com.byazt.p574ov.C9375i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10887a;
import com.byazt.ydj.C10892ju;
import com.byazt.ydj.C10894mj;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tck.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1255, 16})
public class C10104vf extends Plugin {

    /* JADX INFO: renamed from: vf */
    public C8172vf f45559vf;

    public C10104vf(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m49170vf(C8172vf c8172vf) {
        this.f45559vf = c8172vf;
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    public JSONObject getJsonConfig() {
        C8172vf c8172vf = this.f45559vf;
        if (c8172vf == null) {
            return null;
        }
        return c8172vf.m37027w();
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    public String toString() {
        return "DexPlugin{pkg=" + this.mPkgName + ", ver=" + this.mVersionCode + ", life=" + this.mLifeCycle + DinamicTokenizer.TokenRBR;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0056 A[Catch: all -> 0x000e, Exception -> 0x0054, TRY_LEAVE, TryCatch #0 {Exception -> 0x0054, blocks: (B:22:0x0046, B:24:0x0049, B:27:0x0056), top: B:50:0x0046, outer: #1 }] */
    @Override // com.bytedance.pangle.plugin.Plugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void init() {
        C8172vf c8172vf;
        if (this.mInitialized) {
            return;
        }
        synchronized (this.initializeLock) {
            try {
                if (this.mInitialized) {
                    return;
                }
                if (C8183dt.m37065a(Zeus.getAppApplication())) {
                    deleteIfNeeded();
                    String strM53175z = C10892ju.m53141vf().m53175z(this.mPkgName);
                    if (TextUtils.isEmpty(strM53175z)) {
                        strM53175z = this.mPkgName;
                    }
                    int iM37012vf = C8171a.m37012vf(strM53175z);
                    if (iM37012vf != -1) {
                        File[] fileArrM37078fo = C8185t.m37078fo(strM53175z, iM37012vf);
                        File file = new File(C8185t.m37093z(strM53175z, iM37012vf));
                        if (fileArrM37078fo != null) {
                            try {
                                if (fileArrM37078fo.length > 0) {
                                    this.f45559vf = C8171a.m37013vf(file, (List<File>) Arrays.asList(fileArrM37078fo));
                                } else {
                                    ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPlugin initDexPlugins unDexZip fail throw exception");
                                }
                            } catch (Exception e) {
                                ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPlugin initDexPlugins fail throw exception ".concat(String.valueOf(e)));
                                C7565w.m32366vf(e);
                            }
                            if (fileArrM37078fo == null || fileArrM37078fo.length <= 0 || !file.isFile() || (c8172vf = this.f45559vf) == null || !c8172vf.m37026vf()) {
                                iM37012vf = 0;
                            } else {
                                updateToInstalled(iM37012vf);
                            }
                            m49168vf(iM37012vf);
                            ZeusLogger.m55330i(ZeusLogger.TAG_INIT, "DexPlugin initDexPlugins result=".concat(String.valueOf(this)));
                            C10892ju.m53141vf().m53164vf(this.mPkgName);
                            C10892ju.m53141vf().m53147dt(this.mPkgName);
                            C10892ju.m53141vf().m53170vf(this.mPkgName, C10887a.m53112vf(Zeus.getAppApplication()));
                            C10892ju.m53141vf().m53165vf(this.mPkgName, this.mApiVersionCode);
                        }
                    }
                    m49169vf();
                } else {
                    updateInstallStateFromMainProcess();
                }
                this.mInitialized = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    public boolean install(File file, C9375i c9375i) {
        boolean zM37015vf = false;
        if (c9375i != null) {
            try {
                C8172vf c8172vf = c9375i.f41556t;
                if (c8172vf != null) {
                    ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPlugin thread name=" + Thread.currentThread().getName() + " install dex from config " + c8172vf);
                    String strM37020a = c8172vf.m37020a();
                    int iM37024t = c8172vf.m37024t();
                    synchronized (this.installLock) {
                        try {
                            ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPlugin synchronized begin, packageName=" + strM37020a + " plugin=" + this);
                            boolean zM37026vf = c8172vf.m37026vf();
                            if (zM37026vf && (zM37015vf = C8171a.m37015vf(c8172vf, SystemClock.elapsedRealtime()))) {
                                ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPlugin markPluginInstalled, packageName=" + strM37020a + " version=" + iM37024t);
                            }
                            synchronized (this) {
                                try {
                                    if (zM37026vf) {
                                        if (this.mLifeCycle == 3) {
                                            ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPlugin Dex LIFE_LOADED " + strM37020a + SymbolExpUtil.SYMBOL_COLON + this.mVersionCode);
                                        } else if (zM37015vf) {
                                            updateToInstalled(iM37024t);
                                            ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPlugin Dex INSTALLED_SUCCESS " + strM37020a + SymbolExpUtil.SYMBOL_COLON + iM37024t);
                                        } else {
                                            ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPlugin Dex INSTALL_FAILED " + strM37020a + SymbolExpUtil.SYMBOL_COLON + iM37024t);
                                        }
                                    } else {
                                        ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPlugin Dex invalid " + strM37020a + SymbolExpUtil.SYMBOL_COLON + iM37024t);
                                    }
                                    C10894mj.m53182vf(file);
                                    ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPlugin Dex deleting unDexZip pkgName=" + strM37020a + " version=" + iM37024t + " apkFile=" + file);
                                } finally {
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "DexPlugin DEX ZIP IMPOSSIBLE!!!", th2);
            }
        }
        return zM37015vf;
    }

    @Override // com.bytedance.pangle.plugin.Plugin
    public void deleteIfNeeded() {
        if (C8183dt.m37065a(Zeus.getAppApplication()) && C10892ju.m53141vf().m53151g(this.mPkgName)) {
            C10892ju.m53141vf().m53174y(this.mPkgName);
            String strM37087vf = C8185t.m37087vf(this.mPkgName);
            C10894mj.m53186vf(strM37087vf);
            ZeusLogger.m55334w(ZeusLogger.TAG_INIT, "DexPlugin deleteIfNeeded " + this.mPkgName + " dir=" + strM37087vf);
            m49166a();
            m49167t();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m49166a() {
        List<String> listM53155ju = C10892ju.m53141vf().m53155ju(this.mPkgName);
        if (listM53155ju == null || listM53155ju.size() <= 0) {
            return;
        }
        for (String str : listM53155ju) {
            if (!TextUtils.isEmpty(str)) {
                int iM37012vf = C8171a.m37012vf(str);
                if (iM37012vf != -1) {
                    C10892ju.m53141vf().m53169vf(str, iM37012vf, false);
                }
                C10894mj.m53186vf(C8185t.m37087vf(str));
            }
        }
        C10892ju.m53141vf().m53152h(this.mPkgName);
        ZeusLogger.m55334w(ZeusLogger.TAG_INIT, "DexPlugin deleteAliasLastTimePackageName list=".concat(String.valueOf(listM53155ju)));
    }

    /* JADX INFO: renamed from: t */
    private void m49167t() {
        String strM53175z = C10892ju.m53141vf().m53175z(this.mPkgName);
        if (TextUtils.isEmpty(strM53175z)) {
            return;
        }
        String strM37087vf = C8185t.m37087vf(strM53175z);
        C10894mj.m53186vf(strM37087vf);
        C10892ju.m53141vf().m53156l(this.mPkgName);
        ZeusLogger.m55334w(ZeusLogger.TAG_INIT, "DexPlugin deleteA_PackageName dir=".concat(String.valueOf(strM37087vf)));
    }

    /* JADX INFO: renamed from: vf */
    private void m49168vf(int i) {
        if (C8183dt.m37065a(Zeus.getAppApplication())) {
            m49166a();
            String strM53175z = C10892ju.m53141vf().m53175z(this.mPkgName);
            if (!TextUtils.isEmpty(strM53175z)) {
                C8171a.m37014vf(strM53175z, i);
            } else {
                C8171a.m37014vf(this.mPkgName, i);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49169vf() {
        String strM37087vf = C8185t.m37087vf(this.mPkgName);
        if (TextUtils.isEmpty(strM37087vf)) {
            return;
        }
        File[] fileArrListFiles = new File(strM37087vf).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            ZeusLogger.m55328d(ZeusLogger.TAG_LOAD, "DexPlugin clear install file, packageName=" + this.mPkgName + " no children files,need delete dir=" + strM37087vf);
            C10894mj.m53186vf(strM37087vf);
        }
    }
}
