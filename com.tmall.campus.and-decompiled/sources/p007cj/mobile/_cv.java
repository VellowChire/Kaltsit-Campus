package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.os.Parcelable;
import android.text.TextUtils;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.p439il.AdBaseConstants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._d3;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.model.AppInfo;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.download.DownloadService;
import p007cj.mobile.p012fw.download.beans.RequestInfo;

/* JADX INFO: loaded from: classes.dex */
public final class _cv {

    /* JADX INFO: renamed from: _a */
    public static final HashMap f649_a = new HashMap();

    /* JADX INFO: renamed from: _b */
    public static AtomicBoolean f650_b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _c */
    public static AtomicBoolean f651_c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _d */
    public static final Handler f652_d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: _e */
    public static final RunnableC1486_b f653_e = new RunnableC1486_b();

    /* JADX INFO: renamed from: cj.mobile._cv$_a */
    public class C1485_a implements InterfaceC1487_c {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _eq f654_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ String f655_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ String f656_c;

        /* JADX INFO: renamed from: _d */
        public final /* synthetic */ Context f657_d;

        /* JADX INFO: renamed from: _e */
        public final /* synthetic */ C1522_f f658_e;

        /* JADX INFO: renamed from: _f */
        public final /* synthetic */ String f659_f;

        /* JADX INFO: renamed from: _g */
        public final /* synthetic */ AdSlot f660_g;

        public C1485_a(_eq _eqVar, String str, String str2, Context context, C1522_f c1522_f, String str3, AdSlot adSlot) {
            this.f654_a = _eqVar;
            this.f655_b = str;
            this.f656_c = str2;
            this.f657_d = context;
            this.f658_e = c1522_f;
            this.f659_f = str3;
            this.f660_g = adSlot;
        }

        /* JADX INFO: renamed from: _a */
        public final void m545_a(int i, int i2, String str) {
            _d3.C1496_a c1496_a;
            Logger.m1202d("PTG_QM_TAG result " + i + " - " + i2);
            boolean z = true;
            if (2 != i) {
                if (1 != i) {
                    _eq _eqVar = this.f654_a;
                    if (_eqVar != null) {
                        _eqVar.mo628_a(str);
                        return;
                    }
                    return;
                }
                _eq _eqVar2 = this.f654_a;
                if (_eqVar2 != null) {
                    _eqVar2.mo626_a();
                }
                C1522_f c1522_f = this.f658_e;
                if (c1522_f != null) {
                    c1522_f.f892_a = 1;
                }
                _b3.m448_a(this.f657_d, c1522_f, this.f660_g);
                return;
            }
            _eq _eqVar3 = this.f654_a;
            if (_eqVar3 != null) {
                _eqVar3.mo626_a();
            }
            _d3 _d3Var = _d3.f688_b;
            String str2 = this.f655_b;
            String str3 = this.f656_c;
            _d3Var.getClass();
            RequestInfo requestInfo = new RequestInfo(str3);
            requestInfo.f2932_d = 10;
            requestInfo.f2935_g = null;
            requestInfo.f2929_a = str2;
            requestInfo.f2930_b = ".apk";
            requestInfo.f2934_f = new _d1(str3, str2);
            requestInfo.f2936_h = true;
            HashMap map = _d3.f690_d;
            synchronized (map) {
                c1496_a = (_d3.C1496_a) map.get(C1973_a.m1220_c(requestInfo.f2931_c));
            }
            if (c1496_a != null && (!c1496_a.f693_b.isEmpty())) {
                Context context = this.f657_d;
                WeakReference<Toast> weakReference = _of.f2253_a;
                Context applicationContext = context.getApplicationContext();
                Toast toast = _of.f2253_a.get();
                if (toast != null) {
                    toast.cancel();
                }
                Toast toastMakeText = Toast.makeText(applicationContext, "正在下载中...", 1);
                toastMakeText.show();
                _of.f2253_a = new WeakReference<>(toastMakeText);
                return;
            }
            Context context2 = this.f657_d;
            C1522_f c1522_f2 = this.f658_e;
            String str4 = this.f659_f;
            String str5 = this.f656_c;
            _eq _eqVar4 = this.f654_a;
            boolean z2 = _gx.m727_b(PtgAdSdk.getContext()) == 0;
            if ((!z2 || PtgAdSdk.getConfig().isAllowDirectDownloadOverMobileNetwork()) && (z2 || PtgAdSdk.getConfig().isAllowDirectDownloadOverWifiNetwork())) {
                z = false;
            }
            if (!(context2 instanceof Activity) || !z) {
                _cv.m543_a(context2, c1522_f2, str4, str5);
                if (_eqVar4 != null) {
                    _eqVar4.mo629_b();
                    return;
                }
                return;
            }
            Activity activity = (Activity) context2;
            String str6 = "是否开始下载" + str4;
            _cw _cwVar = new _cw(context2, c1522_f2, str4, str5, _eqVar4);
            _cp _cpVar = C1448_9.f212_a;
            if (_cpVar != null) {
                _cpVar.dismiss();
                C1448_9.f212_a = null;
            }
            _cp _cpVar2 = new _cp(activity);
            C1448_9.f212_a = _cpVar2;
            _cpVar2.f633_f = str6;
            TextView textView = _cpVar2.f631_d;
            if (textView != null) {
                textView.setText(str6);
            }
            C1448_9.f212_a.setOnDismissListener(new DialogInterfaceOnDismissListenerC1445_6(_cwVar));
            _cp _cpVar3 = C1448_9.f212_a;
            _cpVar3.f634_g = new C1446_7(_cwVar);
            _cpVar3.setOnKeyListener(new DialogInterfaceOnKeyListenerC1447_8());
            Logger.m1202d("PTG_QM_TAG show() ");
            C1448_9.f212_a.show();
        }
    }

    /* JADX INFO: renamed from: cj.mobile._cv$_b */
    public class RunnableC1486_b implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            Context context = PtgAdSdk.getContext();
            String strM849_d = context == null ? "" : _kj.m849_d(context, "uninstall_apk_path");
            Context context2 = PtgAdSdk.getContext();
            String strM849_d2 = context2 != null ? _kj.m849_d(context2, "uninstall_apk_download_url") : "";
            Context context3 = PtgAdSdk.getContext();
            if (context3 != null) {
                _kj.m849_d(context3, "uninstall_apk_app_name");
            }
            if (!TextUtils.isEmpty(strM849_d2) && !TextUtils.isEmpty(strM849_d2)) {
                _cv.m544_a(PtgAdSdk.getContext(), strM849_d);
            }
            _hq.m756_a(PtgAdSdk.getContext());
        }
    }

    /* JADX INFO: renamed from: cj.mobile._cv$_c */
    public interface InterfaceC1487_c {
    }

    /* JADX INFO: renamed from: _a */
    public static PtgAppDownloadListener m540_a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (PtgAppDownloadListener) f649_a.get(C1973_a.m1220_c(str));
    }

    /* JADX INFO: renamed from: _a */
    public static void m542_a(Context context, C1522_f c1522_f, AdSlot adSlot, _eq _eqVar) {
        if (c1522_f == null) {
            _eqVar.mo628_a("资源数据异常！[ad]");
            return;
        }
        if (c1522_f.f892_a != 0) {
            _eqVar.mo628_a("资源数据异常！[action]");
            return;
        }
        String str = c1522_f.f900_i;
        if (TextUtils.isEmpty(str)) {
            _eqVar.mo628_a("资源数据异常！[url]");
            return;
        }
        String strM639_c = c1522_f.m639_c();
        String strM555_a = _d6.m555_a(strM639_c, ".apk");
        File fileM553_a = _d6.m553_a(context, strM555_a);
        if (_d6.m556_a(fileM553_a)) {
            _eqVar.mo626_a();
            String absolutePath = fileM553_a.getAbsolutePath();
            if (context == null || TextUtils.isEmpty(absolutePath)) {
                return;
            }
            _hq.m756_a(context);
            try {
                File file = new File(absolutePath);
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setFlags(268435456);
                intent.addFlags(1);
                intent.addFlags(2);
                intent.setDataAndType(FileProvider.getUriForFile(context, context.getPackageName() + ".fileProvider", file), AdBaseConstants.MIME_APK);
                context.startActivity(intent);
                f650_b.set(true);
                return;
            } catch (Exception e) {
                f650_b.set(false);
                Logger.m1205e(e.getMessage());
                return;
            }
        }
        C1485_a c1485_a = new C1485_a(_eqVar, strM555_a, str, context, c1522_f, strM639_c, adSlot);
        if (c1522_f.f892_a != 0) {
            c1485_a.m545_a(0, PtgErrorCode.SDK_RESOURCE_ERROR, "资源数据异常！[action]");
            return;
        }
        if (TextUtils.isEmpty(c1522_f.f900_i)) {
            c1485_a.m545_a(0, PtgErrorCode.SDK_RESOURCE_ERROR, "资源数据异常！[url]");
            return;
        }
        int i = c1522_f.f902_k;
        if (i != 0) {
            c1485_a.m545_a(i, -1, "");
            return;
        }
        _d3 _d3Var = _d3.f688_b;
        _d3Var.getClass();
        String str2 = c1522_f.f900_i;
        String strM1220_c = C1973_a.m1220_c(str2);
        synchronized (_d3Var.f691_a) {
            try {
                if (!_d3Var.f691_a.containsKey(strM1220_c)) {
                    _d3Var.f691_a.put(strM1220_c, strM1220_c);
                    try {
                        new _cu(str2, new _d2(_d3Var, strM1220_c, c1522_f, c1485_a));
                    } catch (Exception e2) {
                        _d3Var.m549_a(0, PtgErrorCode.SDK_RESOURCE_ERROR, e2.getMessage(), strM1220_c, c1522_f, c1485_a);
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m544_a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            _hq.m756_a(context);
            try {
                File file = new File(str);
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setFlags(268435456);
                intent.addFlags(1);
                intent.addFlags(2);
                intent.setDataAndType(FileProvider.getUriForFile(context, context.getPackageName() + ".fileProvider", file), AdBaseConstants.MIME_APK);
                context.startActivity(intent);
                f650_b.set(true);
                return true;
            } catch (Exception e) {
                f650_b.set(false);
                Logger.m1205e(e.getMessage());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: _a */
    public static void m541_a(Context context, C1522_f c1522_f) {
        AppInfo appInfo;
        ApplicationInfo applicationInfo;
        if (!TextUtils.isEmpty(context == null ? "" : _kj.m849_d(context, "uninstall_apk_path"))) {
            Handler handler = f652_d;
            RunnableC1486_b runnableC1486_b = f653_e;
            handler.removeCallbacks(runnableC1486_b);
            handler.postDelayed(runnableC1486_b, C3774b.f5560a);
            return;
        }
        if (c1522_f == null || c1522_f.f892_a != 0 || (appInfo = c1522_f.f894_c) == null) {
            return;
        }
        String package_name = appInfo.getPackage_name();
        if (TextUtils.isEmpty(package_name)) {
            return;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(package_name, 1);
            if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 8388608) == 0) {
                return;
            }
            if (packageInfo.versionCode > 0) {
                C1976_d.m1231_c(new _cz(c1522_f.f900_i, c1522_f.m639_c()));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0051 A[SYNTHETIC] */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m543_a(Context context, C1522_f c1522_f, String str, String str2) {
        _d3.C1496_a c1496_a;
        boolean z;
        _cq _cqVar;
        Messenger messenger;
        _cx _cxVar = new _cx();
        _d3 _d3Var = _d3.f688_b;
        _cy _cyVar = new _cy(c1522_f, context, _cxVar);
        _d3Var.getClass();
        RequestInfo requestInfo = new RequestInfo(str2);
        requestInfo.f2932_d = 10;
        requestInfo.f2935_g = _cyVar;
        requestInfo.f2929_a = str;
        requestInfo.f2930_b = ".apk";
        requestInfo.f2934_f = new _d1(str2, str);
        requestInfo.f2936_h = true;
        HashMap map = _d3.f689_c;
        map.put(C1973_a.m1220_c(str2), requestInfo);
        synchronized (_d3Var) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                Intent intent = new Intent(context, (Class<?>) DownloadService.class);
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (RequestInfo requestInfo2 : map.values()) {
                    if (requestInfo2 != null) {
                        HashMap map2 = _d3.f690_d;
                        synchronized (map2) {
                            c1496_a = (_d3.C1496_a) map2.get(C1973_a.m1220_c(requestInfo2.f2931_c));
                        }
                        if (c1496_a != null && (!c1496_a.f693_b.isEmpty())) {
                            z = true;
                        }
                        if (!requestInfo2.f2936_h && z) {
                            Logger.m1202d("skip single download task");
                        } else {
                            _cqVar = requestInfo2.f2935_g;
                            if (_cqVar == null) {
                                HashMap map3 = _d3.f690_d;
                                synchronized (map3) {
                                    try {
                                        _d3.C1496_a c1496_a2 = (_d3.C1496_a) map3.get(requestInfo2);
                                        if (c1496_a2 == null) {
                                            c1496_a2 = new _d3.C1496_a(requestInfo2.f2931_c);
                                            map3.put(C1973_a.m1220_c(requestInfo2.f2931_c), c1496_a2);
                                        } else {
                                            Logger.m1205e("download seed has exist");
                                        }
                                        synchronized (c1496_a2) {
                                            c1496_a2.f693_b.add(_cqVar);
                                        }
                                        messenger = c1496_a2.f694_c;
                                        requestInfo2.f2933_e = messenger;
                                    } finally {
                                    }
                                }
                                if (messenger != null && !z) {
                                    arrayList.add(requestInfo2);
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    z = false;
                    if (!requestInfo2.f2936_h) {
                    }
                    _cqVar = requestInfo2.f2935_g;
                    if (_cqVar == null) {
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent.putParcelableArrayListExtra("service_intent_extra", arrayList);
                    try {
                        context.startService(intent);
                    } catch (Exception unused) {
                    }
                }
                _d3.f689_c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
