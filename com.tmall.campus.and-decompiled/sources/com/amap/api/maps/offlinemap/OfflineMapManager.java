package com.amap.api.maps.offlinemap;

import android.content.Context;
import android.os.Handler;
import com.amap.api.col.p0933l.C3829ax;
import com.amap.api.col.p0933l.C3830ay;
import com.amap.api.col.p0933l.C3835bc;
import com.amap.api.col.p0933l.C3905du;
import com.amap.api.col.p0933l.C3908dx;
import com.amap.api.col.p0933l.C3950fl;
import com.amap.api.col.p0933l.C3953fo;
import com.amap.api.col.p0933l.C3954fp;
import com.amap.api.col.p0933l.C3987gv;
import com.amap.api.maps.AMap;
import com.amap.api.maps.AMapException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class OfflineMapManager {

    /* JADX INFO: renamed from: a */
    C3835bc f9311a;

    /* JADX INFO: renamed from: b */
    C3830ay f9312b;

    /* JADX INFO: renamed from: c */
    private Context f9313c;

    /* JADX INFO: renamed from: d */
    private OfflineMapDownloadListener f9314d;

    /* JADX INFO: renamed from: e */
    private OfflineLoadedListener f9315e;

    /* JADX INFO: renamed from: f */
    private Handler f9316f;

    /* JADX INFO: renamed from: g */
    private Handler f9317g;

    public interface OfflineLoadedListener {
        void onVerifyComplete();
    }

    public interface OfflineMapDownloadListener {
        void onCheckUpdate(boolean z, String str);

        void onDownload(int i, int i2, String str);

        void onRemove(boolean z, String str, String str2);
    }

    public final void restart() {
    }

    public OfflineMapManager(Context context, OfflineMapDownloadListener offlineMapDownloadListener) throws Exception {
        C3954fp c3954fpM4472a = C3953fo.m4472a(context, C3908dx.m3941a());
        if (c3954fpM4472a.f6884a != C3953fo.c.SuccessCode) {
            throw new Exception(c3954fpM4472a.f6885b);
        }
        this.f9314d = offlineMapDownloadListener;
        this.f9313c = context.getApplicationContext();
        this.f9316f = new Handler(this.f9313c.getMainLooper());
        this.f9317g = new Handler(this.f9313c.getMainLooper());
        m6954a(context);
        C3950fl.m4452a().m4457a(this.f9313c);
    }

    public OfflineMapManager(Context context, OfflineMapDownloadListener offlineMapDownloadListener, AMap aMap) {
        this.f9314d = offlineMapDownloadListener;
        this.f9313c = context.getApplicationContext();
        this.f9316f = new Handler(this.f9313c.getMainLooper());
        this.f9317g = new Handler(this.f9313c.getMainLooper());
        try {
            m6954a(context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6954a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f9313c = applicationContext;
        C3830ay.f6004b = false;
        C3830ay c3830ayM3430a = C3830ay.m3430a(applicationContext);
        this.f9312b = c3830ayM3430a;
        c3830ayM3430a.m3444a(new C3830ay.a() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.1
            @Override // com.amap.api.col.p0933l.C3830ay.a
            /* JADX INFO: renamed from: a */
            public final void mo3471a(final C3829ax c3829ax) {
                if (OfflineMapManager.this.f9314d == null || c3829ax == null) {
                    return;
                }
                OfflineMapManager.this.f9316f.post(new Runnable() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            OfflineMapManager.this.f9314d.onDownload(c3829ax.m3401c().m3640b(), c3829ax.getcompleteCode(), c3829ax.getCity());
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.amap.api.col.p0933l.C3830ay.a
            /* JADX INFO: renamed from: b */
            public final void mo3472b(final C3829ax c3829ax) {
                if (OfflineMapManager.this.f9314d == null || c3829ax == null) {
                    return;
                }
                OfflineMapManager.this.f9316f.post(new Runnable() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (!c3829ax.m3401c().equals(c3829ax.f5988g) && !c3829ax.m3401c().equals(c3829ax.f5982a)) {
                                OfflineMapManager.this.f9314d.onCheckUpdate(false, c3829ax.getCity());
                                return;
                            }
                            OfflineMapManager.this.f9314d.onCheckUpdate(true, c3829ax.getCity());
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.amap.api.col.p0933l.C3830ay.a
            /* JADX INFO: renamed from: c */
            public final void mo3473c(final C3829ax c3829ax) {
                if (OfflineMapManager.this.f9314d == null || c3829ax == null) {
                    return;
                }
                OfflineMapManager.this.f9316f.post(new Runnable() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.1.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (c3829ax.m3401c().equals(c3829ax.f5982a)) {
                                OfflineMapManager.this.f9314d.onRemove(true, c3829ax.getCity(), "");
                            } else {
                                OfflineMapManager.this.f9314d.onRemove(false, c3829ax.getCity(), "");
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            }

            @Override // com.amap.api.col.p0933l.C3830ay.a
            /* JADX INFO: renamed from: a */
            public final void mo3470a() {
                if (OfflineMapManager.this.f9315e != null) {
                    OfflineMapManager.this.f9316f.post(new Runnable() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.1.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                OfflineMapManager.this.f9315e.onVerifyComplete();
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    });
                }
            }
        });
        try {
            this.f9312b.m3441a();
            this.f9311a = this.f9312b.f6009f;
            C3905du.m3906b(context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void downloadByCityCode(String str) throws AMapException {
        try {
            this.f9312b.m3460f(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void downloadByCityName(String str) throws AMapException {
        try {
            this.f9312b.m3457e(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void downloadByProvinceName(String str) throws AMapException {
        try {
            m6953a();
            OfflineMapProvince itemByProvinceName = getItemByProvinceName(str);
            if (itemByProvinceName == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            Iterator<OfflineMapCity> it = itemByProvinceName.getCityList().iterator();
            while (it.hasNext()) {
                final String city = it.next().getCity();
                this.f9317g.post(new Runnable() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            OfflineMapManager.this.f9312b.m3457e(city);
                        } catch (AMapException e) {
                            C3987gv.m4789b(e, "OfflineMapManager", "downloadByProvinceName");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            if (th instanceof AMapException) {
                throw th;
            }
            C3987gv.m4789b(th, "OfflineMapManager", "downloadByProvinceName");
        }
    }

    public final void remove(String str) {
        try {
            if (this.f9312b.m3448b(str)) {
                this.f9312b.m3451c(str);
                return;
            }
            OfflineMapProvince offlineMapProvinceM3511c = this.f9311a.m3511c(str);
            if (offlineMapProvinceM3511c != null && offlineMapProvinceM3511c.getCityList() != null) {
                Iterator<OfflineMapCity> it = offlineMapProvinceM3511c.getCityList().iterator();
                while (it.hasNext()) {
                    final String city = it.next().getCity();
                    this.f9317g.post(new Runnable() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.3
                        @Override // java.lang.Runnable
                        public final void run() {
                            OfflineMapManager.this.f9312b.m3451c(city);
                        }
                    });
                }
                return;
            }
            OfflineMapDownloadListener offlineMapDownloadListener = this.f9314d;
            if (offlineMapDownloadListener != null) {
                offlineMapDownloadListener.onRemove(false, str, "没有该城市");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final ArrayList<OfflineMapProvince> getOfflineMapProvinceList() {
        return this.f9311a.m3501a();
    }

    public final OfflineMapCity getItemByCityCode(String str) {
        return this.f9311a.m3500a(str);
    }

    public final OfflineMapCity getItemByCityName(String str) {
        return this.f9311a.m3507b(str);
    }

    public final OfflineMapProvince getItemByProvinceName(String str) {
        return this.f9311a.m3511c(str);
    }

    public final ArrayList<OfflineMapCity> getOfflineMapCityList() {
        return this.f9311a.m3508b();
    }

    public final ArrayList<OfflineMapCity> getDownloadingCityList() {
        return this.f9311a.m3514e();
    }

    public final ArrayList<OfflineMapProvince> getDownloadingProvinceList() {
        return this.f9311a.m3515f();
    }

    public final ArrayList<OfflineMapCity> getDownloadOfflineMapCityList() {
        return this.f9311a.m3512c();
    }

    public final ArrayList<OfflineMapProvince> getDownloadOfflineMapProvinceList() {
        return this.f9311a.m3513d();
    }

    /* JADX INFO: renamed from: a */
    private void m6955a(String str) throws AMapException {
        this.f9312b.m3445a(str);
    }

    public final void updateOfflineCityByCode(String str) throws AMapException {
        OfflineMapCity itemByCityCode = getItemByCityCode(str);
        if (itemByCityCode == null || itemByCityCode.getCity() == null) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        m6955a(itemByCityCode.getCity());
    }

    public final void updateOfflineCityByName(String str) throws AMapException {
        m6955a(str);
    }

    public final void updateOfflineMapProvinceByName(String str) throws AMapException {
        m6955a(str);
    }

    /* JADX INFO: renamed from: a */
    private void m6953a() throws AMapException {
        if (!C3908dx.m3982d(this.f9313c)) {
            throw new AMapException(AMapException.ERROR_CONNECTION);
        }
    }

    public final void stop() {
        this.f9312b.m3452d();
    }

    public final void pause() {
        this.f9312b.m3455e();
    }

    public final void pauseByName(String str) {
        this.f9312b.m3454d(str);
    }

    public final void destroy() {
        try {
            C3830ay c3830ay = this.f9312b;
            if (c3830ay != null) {
                c3830ay.m3458f();
            }
            m6957b();
            Handler handler = this.f9316f;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f9316f = null;
            Handler handler2 = this.f9317g;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
            }
            this.f9317g = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m6957b() {
        this.f9314d = null;
    }

    public final void setOnOfflineLoadedListener(OfflineLoadedListener offlineLoadedListener) {
        this.f9315e = offlineLoadedListener;
    }
}
