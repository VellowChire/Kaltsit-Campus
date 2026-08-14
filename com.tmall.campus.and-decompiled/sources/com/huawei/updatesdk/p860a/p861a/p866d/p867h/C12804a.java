package com.huawei.updatesdk.p860a.p861a.p866d.p867h;

import android.car.Car;
import android.car.CarInfoManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.ali.user.mobile.rpc.ApiConstants;
import com.huawei.updatesdk.p860a.p861a.C12793a;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.h.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12804a {

    /* JADX INFO: renamed from: a */
    private static Car f53981a = null;

    /* JADX INFO: renamed from: b */
    private static String f53982b = null;

    /* JADX INFO: renamed from: c */
    private static String f53983c = null;

    /* JADX INFO: renamed from: d */
    private static boolean f53984d = false;

    /* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.h.a$a */
    public static class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                CarInfoManager carInfoManager = (CarInfoManager) C12804a.f53981a.getCarManager(ApiConstants.ApiField.INFO);
                String unused = C12804a.f53983c = carInfoManager.getManufacturer();
                String unused2 = C12804a.f53982b = carInfoManager.getModel();
                C12793a.m57627b("CarInfoUtil", "car getManufacturer = " + C12804a.f53983c + "  getModel = " + C12804a.f53982b);
            } catch (Throwable th) {
                C12793a.m57626a("CarInfoUtil", "Car not connected in onServiceConnected" + th.toString());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C12793a.m57627b("CarInfoUtil", "onServiceDisconnected");
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m57670a(Context context) {
        if (context == null || f53984d) {
            return;
        }
        try {
            f53984d = true;
            Car carCreateCar = Car.createCar(context.getApplicationContext(), new a());
            f53981a = carCreateCar;
            if (carCreateCar != null) {
                carCreateCar.connect();
            }
        } catch (Throwable th) {
            C12793a.m57626a("CarInfoUtil", "Car Service Connect Error" + th.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m57673b(Context context) {
        m57670a(context);
    }

    /* JADX INFO: renamed from: d */
    public static String m57675d() {
        return f53983c;
    }

    /* JADX INFO: renamed from: e */
    public static String m57676e() {
        return f53982b;
    }
}
