package p007cj.mobile;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import com.byazt.p439il.AdBaseConstants;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.weex_framework.common.MUSConstants;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _bd implements InvocationHandler {

    /* JADX INFO: renamed from: _a */
    public final Context f355_a;

    /* JADX INFO: renamed from: _b */
    public final Object f356_b;

    /* JADX INFO: renamed from: _c */
    public final AtomicLong f357_c = new AtomicLong(0);

    public _bd(Context context, Object obj) {
        this.f355_a = context;
        this.f356_b = obj;
    }

    /* JADX INFO: renamed from: _a */
    public static _ly m451_a(Context context, Uri uri) throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ParcelFileDescriptor parcelFileDescriptor = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, C13009t.f54750k);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Exception unused) {
                    }
                }
                return null;
            }
            try {
                try {
                    String str = C1973_a.m1214_a(_oa.m1014_a(), Base64.decode("+CkjPCHq8VuHjQKfnZ8ZvA==".getBytes("UTF-8"), 2)) + parcelFileDescriptorOpenFileDescriptor.getFd();
                    PackageManager packageManager = context.getPackageManager();
                    PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 0);
                    if (packageArchiveInfo == null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Exception unused2) {
                        }
                        return null;
                    }
                    _ly _lyVar = new _ly();
                    String str2 = packageArchiveInfo.packageName;
                    _lyVar.f1841_a = str2;
                    _lyVar.f1842_b = packageArchiveInfo.versionName;
                    try {
                        packageManager.getPackageInfo(str2, 0);
                        _lyVar.f1843_c = 2;
                    } catch (Exception unused3) {
                        _lyVar.f1843_c = 1;
                    }
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Exception unused4) {
                    }
                    return _lyVar;
                } catch (Exception unused5) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Exception unused6) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                if (parcelFileDescriptor != null) {
                    try {
                        parcelFileDescriptor.close();
                    } catch (Exception unused7) {
                    }
                }
                throw th;
            }
        } catch (Exception unused8) {
            parcelFileDescriptorOpenFileDescriptor = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0192  */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Intent intent;
        Uri data;
        Uri data2;
        ComponentName component;
        String packageName;
        ActivityInfo activityInfo;
        ComponentName component2;
        String shortClassName;
        if ("startActivity".equals(method.getName())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = null;
            int i = 0;
            if (objArr == null) {
                intent = null;
                if (intent != null && (component2 = intent.getComponent()) != null && (shortClassName = component2.getShortClassName()) != null && shortClassName.endsWith("PtgLaunchActivity")) {
                    this.f357_c.set(jCurrentTimeMillis);
                } else if (jCurrentTimeMillis - this.f357_c.get() >= 500 && intent != null) {
                    if (PtgAdSdk.getConfig().getLinc() == 1) {
                        boolean zEquals = "android.intent.action.VIEW".equals(intent.getAction());
                        boolean zEquals2 = "android.intent.action.INSTALL_PACKAGE".equals(intent.getAction());
                        if (zEquals || zEquals2) {
                            boolean zEquals3 = AdBaseConstants.MIME_APK.equals(intent.getType());
                            Uri data3 = intent.getData();
                            if (data3 != null) {
                                String lowerCase = data3.toString().toLowerCase();
                                boolean z = lowerCase.endsWith(".apk") || lowerCase.contains(".apk?");
                                if (zEquals3 || z) {
                                    C1976_d.m1230_b(new _bc(this, intent));
                                }
                            }
                        }
                    }
                    if (PtgAdSdk.getConfig().getLind() == 1 && "android.intent.action.VIEW".equals(intent.getAction()) && (data = intent.getData()) != null) {
                        String scheme = data.getScheme();
                        if (!TextUtil.isEmpty(scheme)) {
                            if (TextUtil.isEmpty(scheme)) {
                                try {
                                    component = intent.getComponent();
                                    packageName = this.f355_a.getPackageName();
                                } catch (Exception unused) {
                                }
                                if (component == null || !packageName.equals(component.getPackageName())) {
                                    ResolveInfo resolveInfoResolveActivity = this.f355_a.getPackageManager().resolveActivity(intent, 65536);
                                    if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) {
                                        if (TextUtil.isEmpty(scheme)) {
                                            if (!intent.hasCategory("android.intent.category.BROWSABLE")) {
                                                intent.hasCategory("android.intent.category.DEFAULT");
                                            }
                                            data2 = intent.getData();
                                            if (data2 != null) {
                                                try {
                                                    string = data2.toString();
                                                } catch (Exception unused2) {
                                                }
                                            }
                                            if (string != null) {
                                                try {
                                                    _ok _okVar = new _ok(_mw.f2030_a);
                                                    _okVar.f2260_c = "idp";
                                                    _oj _ojVarM1053_b = _okVar.m1053_b();
                                                    try {
                                                        synchronized (_ojVarM1053_b.f2256_a) {
                                                            _ojVarM1053_b.f2256_a.put(C13009t.f54756q, string);
                                                        }
                                                    } catch (Exception unused3) {
                                                    }
                                                    _ojVarM1053_b.m1040_i(PtgAdSdk.getConfig().getMediaId());
                                                    String strM899_a = _lt.m899_a(PtgAdSdk.config.getBaseTrackingUrl(), _okVar);
                                                    if (TextUtil.isNotEmpty(strM899_a)) {
                                                        NetUtils.m1156_a(strM899_a);
                                                    }
                                                } catch (Exception unused4) {
                                                }
                                            }
                                        } else {
                                            List<String> dpWhiteList = PtgAdSdk.getConfig().getDpWhiteList();
                                            if (!TextUtil.isEmpty(dpWhiteList)) {
                                                for (String str : dpWhiteList) {
                                                    if (str != null && scheme.startsWith(str)) {
                                                        if (!intent.hasCategory("android.intent.category.BROWSABLE")) {
                                                        }
                                                        data2 = intent.getData();
                                                        if (data2 != null) {
                                                        }
                                                        if (string != null) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (!packageName.equals(activityInfo.packageName)) {
                                    }
                                }
                            } else {
                                String[] strArr = {MUSConstants.TEL, "mailto", "sms", "geo", "settings", "data", "javascript", "blob", "about", "ftp", "ldap", "news", "gopher", "http", "https", FileSchemeHandler.SCHEME, "content", "android_asset", "android_resource"};
                                while (true) {
                                    if (i < 19) {
                                        if (strArr[i].equalsIgnoreCase(scheme)) {
                                            break;
                                        }
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                for (Object obj2 : objArr) {
                    if (obj2 instanceof Intent) {
                        intent = (Intent) obj2;
                        break;
                    }
                }
                intent = null;
                if (intent != null) {
                    this.f357_c.set(jCurrentTimeMillis);
                }
            }
        }
        return method.invoke(this.f356_b, objArr);
    }
}
