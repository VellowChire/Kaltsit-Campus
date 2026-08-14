package com.byazt.p545nl;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.evl.C7713a;
import com.byazt.evl.C7714t;
import com.byazt.hwu.C8184i;
import com.byazt.p335du.C7565w;
import com.byazt.p351en.C7654vf;
import com.byazt.p555nx.C9256dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.uzl.C10295a;
import com.byazt.uzl.C10298t;
import com.byazt.xjd.InterfaceC10738vf;
import com.byazt.xml.InterfaceC10767h;
import com.byazt.xml.InterfaceC10770l;
import com.byazt.xml.InterfaceC10774w;
import com.byazt.ydj.C10892ju;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.EventListener;
import com.bykv.p828vk.openvk.api.proto.Result;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.IZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTPluginListener;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nl.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1029, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C9154g {

    /* JADX INFO: renamed from: dt */
    public static volatile BaseDexClassLoader f40587dt;

    /* JADX INFO: renamed from: l */
    public static volatile TTPluginListener f40589l;

    /* JADX INFO: renamed from: g */
    public final Context f40593g;

    /* JADX INFO: renamed from: vf */
    public static final String f40591vf = "next" + File.separator;

    /* JADX INFO: renamed from: a */
    public static final HashMap<String, TTPluginListener> f40586a = new HashMap<>();

    /* JADX INFO: renamed from: t */
    public static final HashMap<String, Handler> f40590t = new HashMap<>();

    /* JADX INFO: renamed from: i */
    public static volatile C9154g f40588i = null;

    /* JADX INFO: renamed from: w */
    public final CountDownLatch f40595w = new CountDownLatch(1);

    /* JADX INFO: renamed from: mj */
    public volatile boolean f40594mj = false;

    /* JADX INFO: renamed from: y */
    public volatile String f40596y = "none";

    /* JADX INFO: renamed from: fo */
    public JSONObject f40592fo = new JSONObject();

    /* JADX INFO: renamed from: z */
    public EventListener f40597z = null;

    private C9154g(Context context) {
        this.f40593g = context.getApplicationContext();
        try {
            GlobalParam.getInstance().closeHookHuaweiOnInit(true);
        } catch (Throwable th) {
            C7565w.m32354dt("TTPluginManager", "Unexpected error for closeHookHuaweiOnInit.", th);
        }
        m42984a(context.getApplicationContext());
        Plugin plugin = Zeus.getPlugin("com.byted.pangle");
        if (plugin != null) {
            plugin.setApiBridge(C9256dt.instance());
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9154g m42993vf(Context context) {
        if (f40588i == null) {
            synchronized (C9154g.class) {
                try {
                    if (f40588i == null) {
                        f40588i = new C9154g(context);
                    }
                } finally {
                }
            }
        }
        return f40588i;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m43008vf() {
        return this.f40592fo;
    }

    /* JADX INFO: renamed from: vf */
    public BaseDexClassLoader m43007vf(C9156mj c9156mj, int i) throws Exception {
        boolean z;
        String str;
        if (!this.f40594mj) {
            C7565w.m32353dt("TTPluginManager", "Zeus init failed.");
            throw new C9152dt(4, this.f40596y);
        }
        boolean zM50358a = C10298t.m50358a();
        int i2 = 8;
        if (!Zeus.isPluginInstalled("com.byted.pangle")) {
            if (zM50358a) {
                new RunnableC9160y(this.f40593g).m43068vf();
            }
            if (m42988dt(this.f40593g)) {
                Zeus.installFromDownloadDir();
            }
            try {
                if (!zM50358a) {
                    C7565w.m32350a("TTPluginManager", "dont wait pl");
                } else {
                    C7565w.m32350a("TTPluginManager", "wait start");
                    this.f40595w.await(i, TimeUnit.MILLISECONDS);
                }
                C7565w.m32350a("TTPluginManager", "wait done");
                c9156mj.m43029a("wait_install_cost");
            } catch (Exception unused) {
                C7565w.m32350a("TTPluginManager", "Install wait time out");
                throw new C9152dt(8, "install wait timeout");
            }
        }
        if (Zeus.isPluginLoaded("com.byted.pangle") || Zeus.loadPlugin("com.byted.pangle")) {
            f40587dt = Zeus.getPlugin("com.byted.pangle").mClassLoader;
            z = true;
        } else {
            z = false;
        }
        c9156mj.m43029a("get_classloader_cost");
        Zeus.installFromDownloadDir();
        if (f40587dt == null) {
            if (this.f40595w.getCount() != 0) {
                if (zM50358a) {
                    i2 = 10;
                    str = "this device does not support arm64-v8a, and install wait time out";
                } else {
                    str = "install wait time out";
                }
                C7565w.m32353dt("TTPluginManager", "Install wait time out");
                throw new C9152dt(i2, str);
            }
            if (z) {
                C7565w.m32353dt("TTPluginManager", "Get null after load");
                throw new C9152dt(9, "Get null after load");
            }
        }
        c9156mj.m43029a("get_classloader_done");
        return f40587dt;
    }

    /* JADX INFO: renamed from: a */
    private void m42984a(Context context) {
        try {
            C10892ju.m53141vf().m53163vf(new C9161z());
            C8184i.m37071vf(new InterfaceC10774w() { // from class: com.byazt.nl.g.1
                @Override // com.byazt.xml.InterfaceC10774w
                /* JADX INFO: renamed from: vf */
                public void mo43013vf(Runnable runnable) {
                    C7654vf.m33164vf().m33166dt().execute(runnable);
                }

                @Override // com.byazt.xml.InterfaceC10774w
                /* JADX INFO: renamed from: a */
                public void mo43011a(Runnable runnable) {
                    C7654vf.m33164vf().m33166dt().execute(runnable);
                }

                @Override // com.byazt.xml.InterfaceC10774w
                /* JADX INFO: renamed from: t */
                public void mo43012t(Runnable runnable) {
                    new Handler(Looper.getMainLooper()).post(runnable);
                }
            });
            InterfaceC10738vf interfaceC10738vf = new InterfaceC10738vf() { // from class: com.byazt.nl.g.2
                @Override // com.byazt.xjd.InterfaceC10738vf
                /* JADX INFO: renamed from: vf */
                public void mo43015vf(String str, JSONObject jSONObject) {
                    if ("load_finish".equals(str) && jSONObject != null && "com.byted.pangle".endsWith(jSONObject.optString("plugin_package_name"))) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("duration", jSONObject.opt("duration"));
                            jSONObject2.put("message", jSONObject.opt("message"));
                            C9154g.this.f40592fo.put("zeus", jSONObject2);
                        } catch (Exception e) {
                            C7565w.m32366vf(e);
                        }
                    }
                    if (TTAdSdk.isInitSuccess()) {
                        C9159w.m43059vf(str, jSONObject);
                    } else {
                        C9159w.m43050a(str, jSONObject);
                    }
                }

                @Override // com.byazt.xjd.InterfaceC10738vf
                /* JADX INFO: renamed from: vf */
                public void mo43014vf(String str, String str2) {
                    C9155i.m43027vf(str, str2);
                }
            };
            C8184i.m37071vf(new InterfaceC10774w() { // from class: com.byazt.nl.g.3
                @Override // com.byazt.xml.InterfaceC10774w
                /* JADX INFO: renamed from: vf */
                public void mo43013vf(Runnable runnable) {
                    C7654vf.m33164vf().m33166dt().execute(runnable);
                }

                @Override // com.byazt.xml.InterfaceC10774w
                /* JADX INFO: renamed from: a */
                public void mo43011a(Runnable runnable) {
                    C7654vf.m33164vf().m33166dt().execute(runnable);
                }

                @Override // com.byazt.xml.InterfaceC10774w
                /* JADX INFO: renamed from: t */
                public void mo43012t(Runnable runnable) {
                    new Handler(Looper.getMainLooper()).post(runnable);
                }
            });
            GlobalParam globalParam = GlobalParam.getInstance();
            globalParam.setReporter(interfaceC10738vf);
            globalParam.setCheckPermission(false);
            globalParam.setDownloadDir(m42990t(context));
            globalParam.setLogger(new a());
            globalParam.setSignature("com.byted.pangle", "MIIDfTCCAmWgAwIBAgIEfRwYPjANBgkqhkiG9w0BAQsFADBvMQswCQYDVQQGEwJDTjEQMA4GA1UECBMHQmVpamluZzEQMA4GA1UEBxMHQmVpamluZzESMBAGA1UEChMJQnl0ZURhbmNlMQ8wDQYDVQQLEwZQYW5nbGUxFzAVBgNVBAMTDkNodWFuIFNoYW4gSmlhMB4XDTIxMTEwODA2MjQzOVoXDTQ2MTEwMjA2MjQzOVowbzELMAkGA1UEBhMCQ04xEDAOBgNVBAgTB0JlaWppbmcxEDAOBgNVBAcTB0JlaWppbmcxEjAQBgNVBAoTCUJ5dGVEYW5jZTEPMA0GA1UECxMGUGFuZ2xlMRcwFQYDVQQDEw5DaHVhbiBTaGFuIEppYTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBAIBKeRL+4mfCn1SLYv6OemfwwItkjlLPyqOEugkV6lanFTcZgLwEl5LIkL0y28UncPtMX1Mii6DzCdJ/plw7S9+RT/hYDneu339IKWojaU2qai/5FokHlQ0MMnYl5yry00ghVPsl1u+03cQA2ZnjIMiFhrBJpQzHt7IYvq2aEEMBcY8uT7iFoBI848e1mL1joVS2z02C3NliP7ZNARkXH+rTQAlCJulT5IZk+V/PTaKqzgNrkhsKh0/tBmU7m8u79x/xpgGsE19H18AgS4P/9/MDCRe2Z35boZeccaUy2MXCwv3djzUcDk3rRzQPYzdpyyRnrFMuhiKesc5VHgUMs9kCAwEAAaMhMB8wHQYDVR0OBBYEFENENrNWGzc2WhxdvhoMDs57U70zMA0GCSqGSIb3DQEBCwUAA4IBAQAHqDCrmvyBBmIGXwuL1rwS/Qv9ZJIZykBIaNMm+H1IfitCl4yXd9N2n+PjE0UZtxZ21UZOt9wAr+RFiSl5YRXqpt7WLARTy4YW3RiQ+wiL7bshzeSYBoSiC427Bfeq0WjwY0/jHlr8uouppyJOz++6U9hrYX2EW/6UjH5XlWiKQJ6b2ZzPcP8Xpg/TJn4tWvXJP6jw9kRRP2GmMttY78leWQst2QEZILmWJubXRLPj9O+qx2uP9oGTD4sc1vb9hzkOHBIHzGaalqLFbbGaeFpLFHoGTsnOfPTwUVKDZYmxbkcmR1bp7eYOW+nSQNMLn0FjDewZl5l37Sa/gz0WVHon");
            globalParam.setSignature("com.byted.csj.ext", "MIIDezCCAmOgAwIBAgIENkE1KDANBgkqhkiG9w0BAQsFADBtMQswCQYDVQQGEwI4NjEQMA4GA1UECBMHYmVpamluZzEQMA4GA1UEBxMHYmVpamluZzESMBAGA1UEChMJYnl0ZWRhbmNlMRIwEAYDVQQLEwlieXRlZGFuY2UxEjAQBgNVBAMTCWJ5dGVkYW5jZTAgFw0yMjExMDIwODI3MzlaGA8yMDUwMDMyMDA4MjczOVowbTELMAkGA1UEBhMCODYxEDAOBgNVBAgTB2JlaWppbmcxEDAOBgNVBAcTB2JlaWppbmcxEjAQBgNVBAoTCWJ5dGVkYW5jZTESMBAGA1UECxMJYnl0ZWRhbmNlMRIwEAYDVQQDEwlieXRlZGFuY2UwggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQCc9Z2F3xxOMX1qTXMy2aPmS9OSkqrp8C8bHwS1hkNVR4umKREuqOn73INNo+R706jaCVnlPwxDwWjtX6H74DE4CveivyM9f2wNC3yIyDW+5j7lW/keTQcOlGLDEJQv4O/6FbB/jNU6epjyNaNIZhgZcvTpgaSixbdyHzRTFmvMh+WovdVK/J9LnHOQ+pmPZj7NB6MQRGMUrPEotLHQca3cmnLrnPAaZQaVoaFE9lOt9syyqEuf361SprNIGDtbkJuX3EqV/QOKWFwZX94IS7ZGSvfyCojcD4kaUSbaSoZC7zEuBb7l69g+ZMrJ/v6wkm01wxsNNssUwF7k6Sp0zubbAgMBAAGjITAfMB0GA1UdDgQWBBSxk+gVdDco1dP65hP67qoKNlMEYDANBgkqhkiG9w0BAQsFAAOCAQEAfosExl/AYEbS2xqHBTHa28cvnp/SElUQuzW6aWLqkfk9cxmFSI/euUV3/eB8RN+U2X47Y05u6+XUxTv0tSSEtyXNawm0qWH8jkR4gZY38YqBChKjhea668oT5X3Uocrw7SYXO/BfI8SKPa0uI/U8Cyl3uctbmmq/pPUkd3mKAy+HgyJoThD6K0oyiADlygngUMVTv6Uvid4qPj/bBnxI+LvVeX4l1dxGqWkiafQW9sz+RbFdge3X2XsSH4eo01BsCwOYEv1lHO2FrbAtFNpnIsSqrERdFaAJZ3tlJmg9bA03png8A2AajEjkhaOhduJB8zkSlvHNpoQMIAS9WtkG/w==");
            globalParam.setSignature("com.byted.live.lite", "MIIDSTCCAjGgAwIBAgIEaLy5tzANBgkqhkiG9w0BAQsFADBVMQswCQYDVQQGEwIxMTEMMAoGA1UECBMDMTExMQ4wDAYDVQQHEwUxMTExMTEMMAoGA1UEChMDMTExMQwwCgYDVQQLEwMxMTExDDAKBgNVBAMTAzExMTAeFw0yMDEyMDMxMjQyMTJaFw00NTExMjcxMjQyMTJaMFUxCzAJBgNVBAYTAjExMQwwCgYDVQQIEwMxMTExDjAMBgNVBAcTBTExMTExMQwwCgYDVQQKEwMxMTExDDAKBgNVBAsTAzExMTEMMAoGA1UEAxMDMTExMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA45E52YdkJm4gPCXZq7KDoM1h6pgSswllC/CwDOmh8pDGvX4ROaYP1vr2biRlXMHg7G0iXpxWVdlTtx+4QFd3dC+cGJQk0f6apGo2n2RpMA0zIsSf0VO1a3GjWLei5INo+4RDdciqJ4jfsoqBIjZETRkky+UU4eO/oyrAwOu4KdMln3Bg3u7eHWU4kMFrXxrRruT3Q/9gzlO90yQa0CZPWVDrk6cGJtJwJGhWm+62S3U8D26HE++eGP7ve83QBDGtKqx7HpCAFWUiYBgXGq12H0amQDkKcPcr/EFCaBlombSgkN0t6zBX80m+wcUPC75IBTmMV/DT2dXcgjZ2I1JSCQIDAQABoyEwHzAdBgNVHQ4EFgQUPDyIeKI0KhZFPHyn36gMMIYrpukwDQYJKoZIhvcNAQELBQADggEBAHkl0DoCRwn+XKsDJE+wGMpBBqUDzL6DSOnJx4SNqb7YZZU0ThcDK7jY4If3QRkvMio6ODrVZc2U/m/Tc3VeMk5h2W2UZRUWHNH3k9Xe0720uL20ZeH2Y6IG4L5HG8kIbTbFtX3gJpPG/xAcez+CzyCFLWQAZt1N+csG0syWkXJ0Nryq8VrgSCyCXD1KzFxrOe+65wtu50Vi68Vlbk7BZe/G8Qm0RhKmxq5BPMBJ4uY3be+03Ba5qC//o1XQHOEAjrJKXcN5wqHdFZTkmuxVyIPogZOzx4JlNl0zOrYGDJxp7aZfKF9FkXQyF7x0Ns3mZEtjx/+flXRzAAU9MDhPr/0=");
            Zeus.setDecodeCallback(new InterfaceC10770l() { // from class: com.byazt.nl.g.4
                @Override // com.byazt.xml.InterfaceC10770l
                /* JADX INFO: renamed from: vf */
                public String mo43016vf(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("cypher");
                        String strOptString2 = jSONObject.optString("message");
                        if (!TextUtils.equals(strOptString, "3") || TextUtils.isEmpty(strOptString2)) {
                            return null;
                        }
                        return C10295a.m50345a(strOptString2);
                    } catch (Throwable th) {
                        C7565w.m32350a("TTPluginManager", "dex plugin decode throw error ".concat(String.valueOf(th)));
                        return null;
                    }
                }
            });
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isDexPlugin", 1);
                jSONObject.put("apiVersionCode", 1000);
                jSONObject.put("packageName", "com.byted.mixed");
                jSONObject.put("hostPackageName", "com.byted.pangle");
                jSONObject.put("minPluginVersion", 1000);
                jSONObject.put("maxPluginVersion", 999999999);
                jSONObject.put("internalPath", "");
                jSONObject.put("internalVersionCode", -1);
                jSONObject.put("appKey", "");
                jSONObject.put("appSecretKey", "");
                Zeus.addPackageDexManager("com.byted.mixed", jSONObject);
            } catch (Throwable th) {
                C7565w.m32350a("TTPluginManager", "init dex plugin config throw error " + th);
            }
            globalParam.closeBgDex2oat(true);
            Zeus.init((Application) context);
            Zeus.registerPluginInstallListener(new InterfaceC10767h() { // from class: com.byazt.nl.g.5
                @Override // com.byazt.xml.InterfaceC10767h
                /* JADX INFO: renamed from: vf */
                public void mo43017vf(String str, int i, String str2) {
                    if (i == 7) {
                        C9154g.this.m42985a(str, i);
                        return;
                    }
                    if (i == 6) {
                        C9154g.this.m42985a(str, i);
                        if (C9154g.this.f40597z != null && "com.byted.pangle".equals(str)) {
                            C9154g.this.f40597z.onEvent(0, C7713a.m33652vf().m33657vf(true).m33653a());
                        } else {
                            C7565w.m32350a("TTPluginManager", "no main pl");
                        }
                    }
                }
            });
            this.f40594mj = true;
        } catch (Throwable th2) {
            C7565w.m32354dt("TTPluginManager", "Unexpected error for init zeus.", th2);
            this.f40596y = th2.getMessage();
        }
        PluginManager pluginManager = PluginManager.getInstance();
        pluginManager.registerPlugin("{apiVersionCode:7611,packageName:com.byted.pangle,minPluginVersion:7611,internalPath:'',internalVersionCode:7611}");
        pluginManager.registerPlugin("{apiVersionCode:1000,packageName:com.byted.csj.ext,minPluginVersion:1000,maxPluginVersion:999999999,internalPath:'',internalVersionCode:-1,appKey:'',appSecretKey:''}");
        pluginManager.registerPlugin("{apiVersionCode:2114,packageName:com.byted.live.lite,minPluginVersion:211400,maxPluginVersion:999999,isSupportLibIsolate:true}");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m42985a(String str, int i) {
        if ("com.byted.pangle".equals(str) && i == 6) {
            C7565w.m32353dt("TTPluginManager", "notify to end wait");
            this.f40595w.countDown();
        }
        m43001vf(i == 6, str);
    }

    /* JADX INFO: renamed from: t */
    private static File m42990t(Context context) {
        return new File(C9151a.m42948vf(context, "tt_pangle_bykv_file", 0), f40591vf);
    }

    /* JADX INFO: renamed from: dt */
    private static boolean m42988dt(Context context) {
        File fileM42990t = m42990t(context);
        return fileM42990t.exists() && fileM42990t.listFiles().length != 0;
    }

    /* JADX INFO: renamed from: vf */
    public Bundle m43006vf(String str, Bundle bundle) {
        String strM42995vf = m42995vf(str);
        if (!TextUtils.isEmpty(strM42995vf)) {
            bundle.putString(PluginConstants.KEY_PLUGIN_VERSION, strM42995vf);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(str, bundle);
        Bundle bundle3 = new Bundle();
        bundle3.putBundle(PluginConstants.KEY_PL_CONFIG_INFO, bundle2);
        return bundle3;
    }

    /* JADX INFO: renamed from: vf */
    public static String m42995vf(String str) {
        Context context;
        Plugin plugin;
        try {
            if (!Zeus.isPluginInstalled(str, false) || (plugin = Zeus.getPlugin(str, false)) == null) {
                return null;
            }
            return m42994vf(plugin.getVersion());
        } finally {
            if (context != null) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m42983a(String str) {
        int installedMaxVer;
        try {
            Plugin plugin = Zeus.getPlugin(str, false);
            if (plugin == null || (installedMaxVer = plugin.getInstalledMaxVer()) <= 0) {
                return null;
            }
            return m42994vf(installedMaxVer);
        } catch (Throwable unused) {
            C7565w.m32353dt("TTPluginManager", "Get local version failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43010vf(final TTPluginListener tTPluginListener) {
        if (!this.f40594mj) {
            C7565w.m32353dt("TTPluginManager", "Zeus init failed.");
            if (tTPluginListener != null) {
                tTPluginListener.onPluginListener(1002, null, null, null);
                return;
            }
            return;
        }
        Handler handlerM33165a = C7654vf.m33164vf().m33165a();
        Runnable runnable = new Runnable() { // from class: com.byazt.nl.g.6
            @Override // java.lang.Runnable
            public void run() {
                C7565w.m32350a("TTPluginManager", "Load plugin failed, caused by timeout.");
                tTPluginListener.onPluginListener(1001, null, null, null);
            }
        };
        handlerM33165a.postDelayed(runnable, 180000L);
        String strPackageName = tTPluginListener.packageName();
        Plugin plugin = (Zeus.isPluginInstalled(strPackageName) && (Zeus.isPluginLoaded(strPackageName) || Zeus.loadPlugin(strPackageName))) ? Zeus.getPlugin(strPackageName) : null;
        StringBuilder sb = new StringBuilder("Find plugin:");
        sb.append(plugin != null);
        C7565w.m32350a("TTPluginManager", sb.toString());
        if (plugin != null) {
            m42998vf(plugin);
            handlerM33165a.removeCallbacks(runnable);
            tTPluginListener.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
        } else {
            f40586a.put(strPackageName, tTPluginListener);
            f40590t.put(strPackageName, handlerM33165a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43005a(TTPluginListener tTPluginListener) {
        String strPackageName = tTPluginListener.packageName();
        Plugin plugin = (Zeus.isPluginInstalled(strPackageName) && (Zeus.isPluginLoaded(strPackageName) || Zeus.loadPlugin(strPackageName))) ? Zeus.getPlugin(strPackageName) : null;
        StringBuilder sb = new StringBuilder("Find plugin:");
        sb.append(plugin != null);
        C7565w.m32350a("TTPluginManager", sb.toString());
        if (plugin != null) {
            m42998vf(plugin);
            tTPluginListener.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
        } else {
            f40589l = tTPluginListener;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43009vf(EventListener eventListener) {
        this.f40597z = eventListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public static vf m42987dt(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return m42992vf(new JSONObject(str));
        } catch (JSONException unused) {
            C7565w.m32355i("TTPluginManager", "Invalid plugin info:" + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static vf m42992vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        vf vfVar = new vf();
        vfVar.f40611t = jSONObject.optString("package_name");
        vfVar.f40606dt = jSONObject.optInt("version_code");
        vfVar.f40609i = jSONObject.optString("download_url");
        vfVar.f40610mj = jSONObject.optString("md5");
        vfVar.f40608g = jSONObject.optInt("min_version");
        vfVar.f40607fo = jSONObject.optInt("max_version");
        vfVar.f40612vf = jSONObject.optString("sign");
        vfVar.f40613w = jSONObject.optBoolean("is_revert") ? 3 : 2;
        vfVar.f40605a = new File(jSONObject.optString("plugin_file"));
        return vfVar;
    }

    /* JADX INFO: renamed from: vf */
    private static void m42998vf(Plugin plugin) {
        if (plugin == null) {
            C7565w.m32353dt("TTPluginManager", "plugin is null.");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("action", 0);
        bundle.putString("plugin_pkg_name", plugin.mPkgName);
        bundle.putString(PluginConstants.KEY_PLUGIN_VERSION, m42994vf(plugin.getVersion()));
        TTAdManager adManager = TTAdSdk.getAdManager();
        if (adManager != null) {
            adManager.getExtra(Bundle.class, bundle);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m42994vf(int i) {
        char[] charArray = String.valueOf(i).toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            sb.append(charArray[i2]);
            if (i2 < charArray.length - 1) {
                sb.append(".");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m43003vf(TTPluginListener tTPluginListener, String str) {
        if (tTPluginListener == null || tTPluginListener.packageName() == null) {
            return false;
        }
        return tTPluginListener.packageName().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m42986a(vf vfVar) {
        File file;
        if (vfVar == null || (file = vfVar.f40605a) == null) {
            C7565w.m32353dt("TTPluginManager", "plugin config is null");
            return false;
        }
        boolean zSyncInstallPlugin = Zeus.syncInstallPlugin(vfVar.f40611t, file.getAbsolutePath());
        m43001vf(zSyncInstallPlugin, vfVar.f40611t);
        return zSyncInstallPlugin;
    }

    /* JADX INFO: renamed from: vf */
    private static void m43001vf(boolean z, String str) {
        HashMap<String, TTPluginListener> map = f40586a;
        TTPluginListener tTPluginListener = map.get(str);
        StringBuilder sb = new StringBuilder("Install dl plugin ");
        sb.append(str);
        sb.append(z ? " success" : " failed");
        sb.append(", need notify: ");
        sb.append(tTPluginListener != null);
        C7565w.m32350a("TTPluginManager", sb.toString());
        HashMap<String, Handler> map2 = f40590t;
        Handler handler = map2.get(str);
        if (z) {
            TTPluginListener tTPluginListener2 = f40589l;
            if (!m43003vf(tTPluginListener2, str) && (tTPluginListener == null || handler == null)) {
                return;
            }
            if (Zeus.loadPlugin(str)) {
                Plugin plugin = Zeus.getPlugin(str);
                m42998vf(plugin);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                if (tTPluginListener != null) {
                    tTPluginListener.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
                }
                if (m43003vf(tTPluginListener2, str)) {
                    tTPluginListener2.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
                    f40589l = null;
                }
            } else {
                C7565w.m32350a("TTPluginManager", "handle installed, load failed");
                m42991t(str, 1002);
            }
        } else {
            C7565w.m32350a("TTPluginManager", "handle installed failed");
            m42991t(str, 1003);
        }
        map.remove(str);
        map2.remove(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m43000vf(Throwable th) {
        if (th instanceof AbstractMethodError) {
            Zeus.unInstallPlugin("com.byted.pangle");
            C7565w.m32353dt("TTPluginManager", "AbstractMethodError, rollback to builtin version.");
            C9159w.m43060vf("uninstall_plugin", null, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m42991t(String str, int i) {
        C7565w.m32353dt("TTPluginManager", "plugin update failed");
        Bundle bundle = new Bundle();
        bundle.putInt("code", i);
        TTPluginListener tTPluginListener = f40586a.get(str);
        if (tTPluginListener != null) {
            tTPluginListener.onPluginListener(1001, null, null, bundle);
        }
    }

    /* JADX INFO: renamed from: com.byazt.nl.g$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 1029, 985})
    public static final class a implements IZeusLogger {
        private a() {
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        /* JADX INFO: renamed from: v */
        public void mo43020v(String str, String str2) {
            C7565w.m32363vf(str, str2);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        /* JADX INFO: renamed from: i */
        public void mo43019i(String str, String str2) {
            C7565w.m32357t(str, str2);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        /* JADX INFO: renamed from: w */
        public void mo43021w(String str, String str2) {
            C7565w.m32353dt(str, str2);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        /* JADX INFO: renamed from: w */
        public void mo43022w(String str, String str2, Throwable th) {
            C7565w.m32354dt(str, str2, th);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        /* JADX INFO: renamed from: e */
        public void mo43018e(String str, String str2, Throwable th) {
            C7565w.m32356i(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: com.byazt.nl.g$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 1029, 981})
    public static final class t implements Serializable, Function<SparseArray<Object>, Object> {
        @Override // java.util.function.Function
        public Object apply(SparseArray<Object> sparseArray) {
            if (sparseArray == null) {
                return null;
            }
            ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
            int iIntValue = valueSetM33661a.intValue(-99999987);
            SparseArray sparseArray2 = (SparseArray) valueSetM33661a.objectValue(-99999979, SparseArray.class);
            if (sparseArray2 == null) {
                return null;
            }
            ValueSet valueSetM33661a2 = C7714t.m33660vf((SparseArray<Object>) sparseArray2).m33661a();
            return onEvent(iIntValue, C7713a.m33652vf().m33654vf(valueSetM33661a2.intValue(-999900)).m33656vf(valueSetM33661a2.stringValue(-999901)).m33657vf(valueSetM33661a2.booleanValue(-999903)).m33655vf(C7714t.m33660vf((SparseArray<Object>) valueSetM33661a2.objectValue(-999902, SparseArray.class)).m33661a()).m33653a());
        }

        public SparseArray<Object> onEvent(int i, Result result) {
            C7714t c7714tM33658vf = C7714t.m33658vf();
            if (i == 1) {
                C9155i.m43027vf("plugin_download", "plugin update start");
                ValueSet valueSetValues = result.values();
                if (valueSetValues == null) {
                    C9155i.m43027vf("plugin_download", "valueSet empty");
                    return null;
                }
                String strStringValue = valueSetValues.stringValue(3);
                int iCode = result.code();
                if (result.isSuccess()) {
                    vf vfVarM42987dt = C9154g.m42987dt(valueSetValues.stringValue(2));
                    if (vfVarM42987dt == null || TextUtils.isEmpty(vfVarM42987dt.f40611t)) {
                        C9155i.m43027vf("plugin_download", "plugin update received with invalid config");
                        C7565w.m32353dt("TTPluginManager", "plugin update received with invalid config");
                        return null;
                    }
                    C9155i.m43027vf("plugin_download", "plugin update received: " + vfVarM42987dt.f40611t);
                    C7565w.m32353dt("TTPluginManager", "plugin update received: " + vfVarM42987dt.f40611t);
                    if (vfVarM42987dt.m43024vf()) {
                        C9155i.m43027vf("plugin_download", "plugin revert " + vfVarM42987dt.f40611t);
                        Zeus.unInstallPlugin(vfVarM42987dt.f40611t);
                    } else {
                        m43023vf(vfVarM42987dt);
                        C9155i.m43027vf("plugin_download", "plugin install");
                        if (C9154g.m42986a(vfVarM42987dt)) {
                            c7714tM33658vf.m33668vf(4, true);
                        }
                    }
                } else {
                    C9155i.m43027vf("plugin_download", "plugin update received failed");
                    C7565w.m32353dt("TTPluginManager", "plugin update received failed");
                    C9154g.m42991t(strStringValue, iCode);
                    return null;
                }
            }
            return c7714tM33658vf.m33661a().sparseArray();
        }

        /* JADX INFO: renamed from: vf */
        private void m43023vf(vf vfVar) {
            try {
                if (TextUtils.isEmpty(vfVar.f40611t) || !vfVar.f40611t.equals("com.byted.pangle")) {
                    return;
                }
                C9154g.m42993vf(TTAppContextHolder.getContext()).m43004a();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43004a() {
        EventListener eventListener = this.f40597z;
        if (eventListener != null) {
            eventListener.onEvent(1, C7713a.m33652vf().m33657vf(true).m33653a());
        }
    }

    /* JADX INFO: renamed from: com.byazt.nl.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1029, 147})
    public static final class vf {

        /* JADX INFO: renamed from: dt */
        public int f40606dt;

        /* JADX INFO: renamed from: i */
        public String f40609i;

        /* JADX INFO: renamed from: mj */
        public String f40610mj;

        /* JADX INFO: renamed from: t */
        public String f40611t;

        /* JADX INFO: renamed from: w */
        public int f40613w;

        /* JADX INFO: renamed from: vf */
        public String f40612vf = "";

        /* JADX INFO: renamed from: a */
        public File f40605a = null;

        /* JADX INFO: renamed from: g */
        public int f40608g = 0;

        /* JADX INFO: renamed from: fo */
        public int f40607fo = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: y */
        public List<String> f40614y = null;

        /* JADX INFO: renamed from: vf */
        public boolean m43024vf() {
            return this.f40613w == 3;
        }
    }
}
