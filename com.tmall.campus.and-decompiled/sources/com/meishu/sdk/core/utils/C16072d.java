package com.meishu.sdk.core.utils;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p058e0.C3687a;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.service.C16043d;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.core.utils.PackageBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.d */
/* JADX INFO: compiled from: CheckAppInstallHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16072d {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f60150n = 0;

    /* JADX INFO: renamed from: c */
    public PackageBean f60153c;

    /* JADX INFO: renamed from: d */
    public PackageBean f60154d;

    /* JADX INFO: renamed from: e */
    public int f60155e;

    /* JADX INFO: renamed from: f */
    public long f60156f;

    /* JADX INFO: renamed from: g */
    public int f60157g;

    /* JADX INFO: renamed from: h */
    public int f60158h;

    /* JADX INFO: renamed from: i */
    public int f60159i;

    /* JADX INFO: renamed from: j */
    public int f60160j;

    /* JADX INFO: renamed from: k */
    public int f60161k;

    /* JADX INFO: renamed from: a */
    public final ArrayList<PackageBean.AppBean.PackBean> f60151a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap<String, Boolean> f60152b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: l */
    public volatile boolean f60162l = false;

    /* JADX INFO: renamed from: m */
    public final Object f60163m = new Object();

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.d$a */
    /* JADX INFO: compiled from: CheckAppInstallHelper.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f60164a;

        public a(boolean z) {
            this.f60164a = z;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            if (C16072d.this.m71842a(this.f60164a)) {
                C16115r0.m71971a(AdSdk.getContext(), C16072d.this.f60153c);
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.d$b */
    /* JADX INFO: compiled from: CheckAppInstallHelper.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C16072d f60166a = new C16072d();
    }

    /* JADX INFO: renamed from: a */
    public void m71841a(boolean z, boolean z2) {
        if (z) {
            ExecutorService executorService = C16085h0.f60202a;
            C16085h0.b.f60206a.m71901a(new a(z2));
        } else if (m71842a(z2)) {
            C16115r0.m71971a(AdSdk.getContext(), this.f60153c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m71842a(boolean z) {
        try {
            if (this.f60151a.isEmpty()) {
                synchronized (this.f60163m) {
                    m71840a((PackageBean) null);
                }
            }
            if (this.f60151a.isEmpty()) {
                LogUtil.m71801d("d", "finalList is empty");
                this.f60162l = false;
                return false;
            }
            if (System.currentTimeMillis() - this.f60156f < this.f60159i) {
                LogUtil.m71801d("d", "time interval too close");
                this.f60162l = false;
                return false;
            }
            int i = z ? this.f60158h : this.f60157g;
            if (i <= 0) {
                LogUtil.m71802e("d", "no check PackBean. isInit:" + z);
                this.f60162l = false;
                return false;
            }
            if (this.f60162l) {
                LogUtil.m71802e("d", "isChecking. no check PackBean.");
                this.f60162l = false;
                return false;
            }
            this.f60162l = true;
            ArrayList<PackageBean.AppBean.PackBean> arrayList = this.f60151a;
            if (arrayList != null && !arrayList.isEmpty()) {
                Collections.sort(arrayList, new C16075e(this));
            }
            Iterator<PackageBean.AppBean.PackBean> it = this.f60151a.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PackageBean.AppBean.PackBean next = it.next();
                if (this.f60160j == 0 && !C16043d.m71787a()) {
                    LogUtil.m71801d("d", "app background, no check PackBean");
                    break;
                }
                if (C16115r0.m71974a(AdSdk.getContext(), this.f60155e, next)) {
                    try {
                        this.f60152b.put(next.getId(), Boolean.valueOf(next.getInstalled()));
                    } catch (Throwable unused) {
                    }
                    i2++;
                    if (i2 >= i) {
                        break;
                    }
                    int i3 = this.f60161k;
                    if (i3 > 0) {
                        try {
                            Thread.sleep(i3);
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
            if (i2 == 0) {
                LogUtil.m71801d("d", "checkCount zero.");
                this.f60162l = false;
                return false;
            }
            this.f60156f = System.currentTimeMillis();
            synchronized (this.f60163m) {
                try {
                    AdSdk.getSharedPreferences().edit().putString("packageKey", C16126v.f60327a.toJson(this.f60153c)).commit();
                } catch (Exception unused3) {
                }
            }
            this.f60162l = false;
            return true;
        } catch (Throwable unused4) {
            this.f60162l = false;
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m71840a(PackageBean packageBean) {
        PackageBean packageBeanM71838a;
        try {
            if (packageBean == null) {
                if (!this.f60151a.isEmpty() || (packageBeanM71838a = m71838a()) == null) {
                    return;
                } else {
                    this.f60153c = packageBeanM71838a;
                }
            } else {
                this.f60153c = packageBean;
                m71839a(packageBean.getApp());
            }
            PackageBean packageBean2 = this.f60153c;
            if (packageBean2 != null && packageBean2.getApp() != null) {
                Integer ttl = this.f60153c.getApp().getTtl();
                this.f60155e = ttl != null ? ttl.intValue() : 0;
                Integer a2 = this.f60153c.getApp().getA();
                this.f60158h = a2 != null ? a2.intValue() : 10;
                Integer b2 = this.f60153c.getApp().getB();
                this.f60157g = b2 != null ? b2.intValue() : 5;
                Integer c = this.f60153c.getApp().getC();
                this.f60161k = c != null ? c.intValue() : 200;
                Integer d = this.f60153c.getApp().getD();
                this.f60159i = d != null ? d.intValue() : C3687a.f4972a;
                Integer e = this.f60153c.getApp().getE();
                this.f60160j = e != null ? e.intValue() : 0;
                List<PackageBean.AppBean.PackBean> required = this.f60153c.getApp().getRequired();
                List<PackageBean.AppBean.PackBean> others = this.f60153c.getApp().getOthers();
                this.f60151a.clear();
                this.f60152b.clear();
                if (required != null && !required.isEmpty()) {
                    this.f60151a.addAll(required);
                }
                if (others != null && !others.isEmpty()) {
                    this.f60151a.addAll(others);
                }
                for (PackageBean.AppBean.PackBean packBean : this.f60151a) {
                    if (packBean != null && packBean.getExpirationTime() == 0 && packBean.getLastCheckTime() > 0) {
                        packBean.setExpirationTime((((long) this.f60155e) * 1000) + packBean.getLastCheckTime());
                    }
                    if (!TextUtils.isEmpty(packBean.getId()) && (packBean.getLastCheckTime() > 0 || packBean.getExpirationTime() > 0)) {
                        try {
                            this.f60152b.put(packBean.getId(), Boolean.valueOf(packBean.getInstalled()));
                        } catch (Throwable unused) {
                        }
                    }
                }
                ArrayList<PackageBean.AppBean.PackBean> arrayList = this.f60151a;
                if (arrayList != null && !arrayList.isEmpty()) {
                    Collections.sort(arrayList, new C16075e(this));
                    return;
                }
                return;
            }
            this.f60151a.clear();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m71839a(PackageBean.AppBean appBean) {
        HashMap map;
        if (appBean == null) {
            return;
        }
        PackageBean packageBeanM71838a = m71838a();
        if (packageBeanM71838a == null || packageBeanM71838a.getApp() == null) {
            map = null;
        } else {
            map = new HashMap();
            List<PackageBean.AppBean.PackBean> required = packageBeanM71838a.getApp().getRequired();
            if (required != null && !required.isEmpty()) {
                for (PackageBean.AppBean.PackBean packBean : required) {
                    if (!TextUtils.isEmpty(packBean.getId())) {
                        map.put(packBean.getId(), packBean);
                    }
                }
            }
            List<PackageBean.AppBean.PackBean> others = packageBeanM71838a.getApp().getOthers();
            if (others != null && !others.isEmpty()) {
                for (PackageBean.AppBean.PackBean packBean2 : others) {
                    if (!TextUtils.isEmpty(packBean2.getId())) {
                        map.put(packBean2.getId(), packBean2);
                    }
                }
            }
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        List<PackageBean.AppBean.PackBean> required2 = appBean.getRequired();
        if (required2 != null) {
            for (PackageBean.AppBean.PackBean packBean3 : required2) {
                PackageBean.AppBean.PackBean packBean4 = (PackageBean.AppBean.PackBean) map.get(packBean3.getId());
                if (packBean4 != null) {
                    packBean3.setInstalled(packBean4.getInstalled());
                    packBean3.setLastCheckTime(packBean4.getLastCheckTime());
                    packBean3.setExpirationTime(packBean4.getExpirationTime());
                }
            }
        }
        List<PackageBean.AppBean.PackBean> others2 = appBean.getOthers();
        if (others2 != null) {
            for (PackageBean.AppBean.PackBean packBean5 : others2) {
                PackageBean.AppBean.PackBean packBean6 = (PackageBean.AppBean.PackBean) map.get(packBean5.getId());
                if (packBean6 != null) {
                    packBean5.setInstalled(packBean6.getInstalled());
                    packBean5.setLastCheckTime(packBean6.getLastCheckTime());
                    packBean5.setExpirationTime(packBean6.getExpirationTime());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final PackageBean m71838a() {
        PackageBean packageBean = this.f60154d;
        if (packageBean != null) {
            return packageBean;
        }
        String string = AdSdk.getSharedPreferences().getString("packageKey", "");
        if (TextUtils.isEmpty(string)) {
            this.f60154d = null;
        } else {
            this.f60154d = (PackageBean) C16126v.f60327a.fromJson(string, PackageBean.class);
        }
        return this.f60154d;
    }
}
