package com.meishu.sdk.platform.p1179ms.splash;

import android.hardware.SensorManager;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.LogUtil;
import com.ubixnow.ooooo.o0O0o;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.e */
/* JADX INFO: compiled from: ShakeUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16514e extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ShakeUtil f61472a;

    public C16514e(ShakeUtil shakeUtil) {
        this.f61472a = shakeUtil;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            if (this.f61472a.f61409c == null && AdSdk.getContext() != null) {
                this.f61472a.f61409c = (SensorManager) AdSdk.getContext().getSystemService(o0O0o.o00OoO0o);
            }
            ShakeUtil shakeUtil = this.f61472a;
            SensorManager sensorManager = shakeUtil.f61409c;
            if (sensorManager != null) {
                int i = shakeUtil.f61407a;
                if (i == 2 || i == 6) {
                    if (shakeUtil.f61417k == null) {
                        shakeUtil.f61417k = sensorManager.getDefaultSensor(4);
                    }
                    ShakeUtil shakeUtil2 = this.f61472a;
                    shakeUtil2.f61409c.registerListener(shakeUtil2.f61421o, shakeUtil2.f61417k, 2);
                } else if (i == 1 || i == 4) {
                    if (shakeUtil.f61418l == null) {
                        shakeUtil.f61418l = sensorManager.getDefaultSensor(9);
                    }
                    ShakeUtil shakeUtil3 = this.f61472a;
                    if (shakeUtil3.f61419m == null) {
                        shakeUtil3.f61419m = shakeUtil3.f61409c.getDefaultSensor(1);
                    }
                    ShakeUtil shakeUtil4 = this.f61472a;
                    if (shakeUtil4.f61417k == null) {
                        shakeUtil4.f61417k = shakeUtil4.f61409c.getDefaultSensor(4);
                    }
                    ShakeUtil shakeUtil5 = this.f61472a;
                    shakeUtil5.f61409c.registerListener(shakeUtil5.f61421o, shakeUtil5.f61418l, 1);
                    ShakeUtil shakeUtil6 = this.f61472a;
                    shakeUtil6.f61409c.registerListener(shakeUtil6.f61421o, shakeUtil6.f61417k, 2);
                    ShakeUtil shakeUtil7 = this.f61472a;
                    shakeUtil7.f61409c.registerListener(shakeUtil7.f61421o, shakeUtil7.f61419m, 2);
                } else if (i == 3 || i == 5 || i == 7 || i == 8) {
                    if (shakeUtil.f61417k == null) {
                        shakeUtil.f61417k = sensorManager.getDefaultSensor(4);
                    }
                    ShakeUtil shakeUtil8 = this.f61472a;
                    shakeUtil8.f61409c.registerListener(shakeUtil8.f61421o, shakeUtil8.f61417k, 2);
                    ShakeUtil shakeUtil9 = this.f61472a;
                    if (shakeUtil9.f61418l == null) {
                        shakeUtil9.f61418l = shakeUtil9.f61409c.getDefaultSensor(9);
                    }
                    ShakeUtil shakeUtil10 = this.f61472a;
                    shakeUtil10.f61409c.registerListener(shakeUtil10.f61421o, shakeUtil10.f61418l, 1);
                    ShakeUtil shakeUtil11 = this.f61472a;
                    if (shakeUtil11.f61419m == null) {
                        shakeUtil11.f61419m = shakeUtil11.f61409c.getDefaultSensor(1);
                    }
                    ShakeUtil shakeUtil12 = this.f61472a;
                    shakeUtil12.f61409c.registerListener(shakeUtil12.f61421o, shakeUtil12.f61419m, 2);
                }
                ShakeUtil shakeUtil13 = this.f61472a;
                if (shakeUtil13.f61420n) {
                    shakeUtil13.f61409c.unregisterListener(shakeUtil13.f61421o);
                    LogUtil.dev("ShakeUtil", "initSensorPause");
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
