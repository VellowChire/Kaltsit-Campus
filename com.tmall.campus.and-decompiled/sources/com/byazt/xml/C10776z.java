package com.byazt.xml;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.byazt.dxk.C7579a;
import com.byazt.dxk.InterfaceC7580vf;
import com.byazt.hwu.C8184i;
import com.byazt.hwu.C8186vf;
import com.byazt.p631rm.MainServerManager;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xjd.C10737t;
import com.byazt.xlv.C10757i;
import com.byazt.ydj.C10890g;
import com.byazt.ydj.C10899z;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.taobao.android.dinamicx.eventchain.DXAtomicFTData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xml.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1066, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C10776z {

    /* JADX INFO: renamed from: vf */
    public static volatile C10776z f49248vf;

    /* JADX INFO: renamed from: a */
    public boolean f49249a;

    /* JADX INFO: renamed from: t */
    public final List<ZeusPluginStateListener> f49253t = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: dt */
    public final List<InterfaceC10769ju> f49250dt = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final Handler f49251i = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: w */
    public InterfaceC10770l f49254w = null;

    /* JADX INFO: renamed from: mj */
    public Map<String, JSONObject> f49252mj = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static C10776z m52844vf() {
        if (f49248vf == null) {
            synchronized (C10776z.class) {
                try {
                    if (f49248vf == null) {
                        f49248vf = new C10776z();
                    }
                } finally {
                }
            }
        }
        return f49248vf;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m52854vf(Application application) {
        if (this.f49249a) {
            ZeusLogger.m55334w(ZeusLogger.TAG_INIT, "ZeusManager zeus has been inited!");
            return;
        }
        m52853vf(3000, 0, null, -1, null);
        Zeus.setAppContext(application);
        GlobalParam globalParam = GlobalParam.getInstance();
        globalParam.init();
        if (application == null) {
            GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_error", "context is null");
            throw new IllegalArgumentException("context must be not null !!!");
        }
        ZeusLogger.setDebug(globalParam.isDebug());
        ZeusLogger.m55330i(ZeusLogger.TAG_INIT, "ZeusManager init, context = " + application + ", hParam = " + globalParam);
        C8184i.m37069a(new Runnable() { // from class: com.byazt.xml.z.1
            @Override // java.lang.Runnable
            public void run() {
                C10899z.m53204a();
            }
        });
        if (GlobalParam.getInstance().isPostBgDexOptByInit()) {
            C10757i.m52800vf();
        }
        C7579a.m32427vf().m32428vf(new InterfaceC7580vf() { // from class: com.byazt.xml.z.2
            @Override // com.byazt.dxk.InterfaceC7580vf
            /* JADX INFO: renamed from: vf */
            public void mo32430vf(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                C10737t.m52737vf(str, jSONObject, jSONObject2, jSONObject3);
            }
        });
        if (!globalParam.isCloseFlipped()) {
            C10763a.m52826vf();
        }
        if (C10890g.m53133qa()) {
            C8184i.m37072vf(new Runnable() { // from class: com.byazt.xml.z.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_common", "invoke SystemConfig");
                        MethodUtils.invokeStaticMethod(Class.forName("com.android.server.SystemConfig"), "getInstance", new Object[0]);
                    } catch (Throwable th) {
                        GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_error", "invoke SystemConfig error : ".concat(String.valueOf(th)));
                    }
                }
            });
        }
        if (C10890g.m53126h()) {
            m52843mj();
        }
        m52845w();
        ContentProviderManager.getInstance().initSystemContentProviderInfo();
        if (!globalParam.closeHookHuaweiOnInit()) {
            Zeus.hookHuaWeiVerifier(application);
        }
        this.f49249a = true;
        m52853vf(3100, 0, null, -1, null);
    }

    /* JADX INFO: renamed from: w */
    private void m52845w() {
        ProviderInfo[] providerInfoArr;
        GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_plugin", "start");
        try {
            PackageInfo packageInfo = Zeus.getAppApplication().getPackageManager().getPackageInfo(Zeus.getAppApplication().getPackageName(), 8);
            if (packageInfo != null && (providerInfoArr = packageInfo.providers) != null) {
                for (ProviderInfo providerInfo : providerInfoArr) {
                    if (!TextUtils.isEmpty(providerInfo.authority)) {
                        if (providerInfo.authority.contains(Zeus.getAppApplication().getPackageName() + ".pangle.servermanager.")) {
                            String str = (TextUtils.isEmpty(providerInfo.processName) || !providerInfo.processName.contains(SymbolExpUtil.SYMBOL_COLON)) ? "main" : providerInfo.processName.split(SymbolExpUtil.SYMBOL_COLON)[1];
                            ProviderInfo providerInfo2 = Zeus.getServerManagerHashMap().get(str);
                            if ((providerInfo2 == null || !TextUtils.equals(str, "main") || !TextUtils.equals(providerInfo.name, MainServerManager.class.getName())) && (providerInfo2 == null || !TextUtils.equals(str, "downloader") || TextUtils.isEmpty(providerInfo2.authority) || !providerInfo2.authority.contains("com.bytedance.sdk.openadsdk.adhost"))) {
                                Zeus.getServerManagerHashMap().put(str, providerInfo);
                            }
                        }
                    }
                }
                GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_plugin", DXAtomicFTData.FT_ACTION_FINISH);
                return;
            }
            ZeusLogger.errReport(ZeusLogger.TAG_INIT, "initServerManager failed. packageInfo:".concat(String.valueOf(packageInfo)));
        } catch (Exception e) {
            GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_plugin", "error:".concat(String.valueOf(e)));
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m52849a() {
        return this.f49249a;
    }

    /* JADX INFO: renamed from: t */
    public List<ZeusPluginStateListener> m52852t() {
        return this.f49253t;
    }

    /* JADX INFO: renamed from: vf */
    public void m52857vf(ZeusPluginStateListener zeusPluginStateListener) {
        this.f49253t.add(zeusPluginStateListener);
    }

    /* JADX INFO: renamed from: a */
    public void m52848a(ZeusPluginStateListener zeusPluginStateListener) {
        List<ZeusPluginStateListener> list = this.f49253t;
        if (list != null) {
            list.remove(zeusPluginStateListener);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m52855vf(InterfaceC10769ju interfaceC10769ju) {
        if (interfaceC10769ju == null) {
            return;
        }
        synchronized (this.f49250dt) {
            this.f49250dt.add(interfaceC10769ju);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52847a(InterfaceC10769ju interfaceC10769ju) {
        if (interfaceC10769ju == null) {
            return;
        }
        synchronized (this.f49250dt) {
            this.f49250dt.remove(interfaceC10769ju);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m52853vf(final int i, final int i2, @Nullable final String str, final int i3, @Nullable final Throwable th) {
        for (final Object obj : m52846y()) {
            this.f49251i.post(new Runnable() { // from class: com.byazt.xml.z.4
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m52843mj() {
        try {
            GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_common", "invoke disableApiWarning");
            FieldUtils.writeField(C8186vf.m37095vf(), "mHiddenApiWarningShown", Boolean.TRUE);
            ZeusLogger.m55334w(ZeusLogger.TAG_INIT, "ZeusManager disableApiWarningShownForAndroidP, true");
        } catch (Exception e) {
            ZeusLogger.errReport(ZeusLogger.TAG_INIT, "disableApiWarningShownForAndroidP failed", e);
        }
    }

    /* JADX INFO: renamed from: y */
    private Object[] m52846y() {
        Object[] array;
        synchronized (this.f49250dt) {
            try {
                array = !this.f49250dt.isEmpty() ? this.f49250dt.toArray() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return array == null ? new Object[0] : array;
    }

    /* JADX INFO: renamed from: vf */
    public void m52856vf(InterfaceC10770l interfaceC10770l) {
        this.f49254w = interfaceC10770l;
    }

    /* JADX INFO: renamed from: dt */
    public InterfaceC10770l m52850dt() {
        return this.f49254w;
    }

    /* JADX INFO: renamed from: i */
    public Map<String, JSONObject> m52851i() {
        return this.f49252mj;
    }
}
