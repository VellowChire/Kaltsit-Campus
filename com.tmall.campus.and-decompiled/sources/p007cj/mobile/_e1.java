package p007cj.mobile;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.Parcel;
import android.provider.Settings;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3658b;
import com.huawei.hms.common.PackageConstants;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public final class _e1 implements _eg {

    /* JADX INFO: renamed from: _a */
    public final Context f786_a;

    /* JADX INFO: renamed from: _b */
    public _a4 f787_b;

    /* JADX INFO: renamed from: _c */
    public ServiceConnectionC1507_a f788_c = new ServiceConnectionC1507_a();

    /* JADX INFO: renamed from: cj.mobile._e1$_a */
    public class ServiceConnectionC1507_a implements ServiceConnection {

        /* JADX INFO: renamed from: cj.mobile._e1$_a$_a */
        public class _a implements Runnable {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ IBinder f790_a;

            /* JADX INFO: renamed from: cj.mobile._e1$_a$_a$_a, reason: collision with other inner class name */
            public class RunnableC25866_a implements Runnable {

                /* JADX INFO: renamed from: _a */
                public final /* synthetic */ String f792_a;

                public RunnableC25866_a(String str) {
                    this.f792_a = str;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    _a4 _a4Var = _e1.this.f787_b;
                    if (_a4Var != null) {
                        _a4Var.mo379_a(this.f792_a);
                    }
                    _e1 _e1Var = _e1.this;
                    _e1Var.f786_a.unbindService(_e1Var.f788_c);
                }
            }

            public _a(IBinder iBinder) {
                this.f790_a = iBinder;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                try {
                    IBinder iBinder = this.f790_a;
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken(C3658b.f4934a);
                        iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } catch (Throwable th) {
                        parcelObtain.recycle();
                        parcelObtain2.recycle();
                        th.printStackTrace();
                        string = null;
                    }
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                    C1976_d.m1231_c(new RunnableC25866_a(string));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }

        public ServiceConnectionC1507_a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C1976_d.m1230_b(new _a(iBinder));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            try {
                _a4 _a4Var = _e1.this.f787_b;
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                }
                _e1 _e1Var = _e1.this;
                _e1Var.f786_a.unbindService(_e1Var.f788_c);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public _e1(Context context) {
        this.f786_a = context;
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m592_a(String str) {
        if (str != null) {
            return "00000000-0000-0000-0000-000000000000".equals(str);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
    
        if (r5.getPackageInfo(com.huawei.hms.common.PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) != null) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #0 {all -> 0x0012, blocks: (B:3:0x0006, B:7:0x000e, B:12:0x0015, B:14:0x0026, B:17:0x002e, B:20:0x0034, B:32:0x0058, B:34:0x005c, B:23:0x0041, B:26:0x0049), top: B:40:0x0006 }] */
    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo371_a(_a4 _a4Var) {
        boolean z;
        PackageManager packageManager;
        String str = "com.huawei.hwid.tv";
        String str2 = "com.huawei.hwid";
        this.f787_b = _a4Var;
        try {
            Context context = this.f786_a;
            if (context == null) {
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                    return;
                }
                return;
            }
            try {
                String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid");
                if (!TextUtils.isEmpty(string) && !m592_a(string)) {
                    if (_a4Var != null) {
                        _a4Var.mo379_a(string);
                        return;
                    }
                    return;
                }
            } catch (Exception unused) {
            }
            z = false;
            try {
                packageManager = this.f786_a.getPackageManager();
            } catch (Exception unused2) {
            }
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) == null) {
                if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) == null) {
                    str2 = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
                }
                z = true;
                if (z) {
                    Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
                    intent.setPackage(str);
                    this.f786_a.bindService(intent, this.f788_c, 1);
                    return;
                } else {
                    if (_a4Var != null) {
                        _a4Var.mo379_a("");
                        return;
                    }
                    return;
                }
            }
            str = str2;
            z = true;
            if (z) {
            }
            str = str2;
            if (z) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
