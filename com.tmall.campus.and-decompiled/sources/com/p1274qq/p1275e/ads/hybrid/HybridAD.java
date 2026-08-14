package com.p1274qq.p1275e.ads.hybrid;

import android.content.Context;
import com.p1274qq.p1275e.ads.AbstractAD;
import com.p1274qq.p1275e.comm.p1276pi.HADI;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.util.AdErrorConvertor;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class HybridAD extends AbstractAD<HADI> implements HADI {

    /* JADX INFO: renamed from: h */
    private HybridADListener f64658h;

    /* JADX INFO: renamed from: i */
    private CountDownLatch f64659i = new CountDownLatch(1);

    /* JADX INFO: renamed from: j */
    private HybridADSetting f64660j;

    public HybridAD(Context context, HybridADSetting hybridADSetting, HybridADListener hybridADListener) {
        this.f64660j = hybridADSetting;
        this.f64658h = hybridADListener;
        m76117a(context, "NO_POS_ID");
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.HADI
    public void loadUrl(final String str) {
        if (m76121a()) {
            if (!m76123b()) {
                new Thread(new Runnable() { // from class: com.qq.e.ads.hybrid.HybridAD.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            HybridAD.this.f64659i.await(30L, TimeUnit.SECONDS);
                            if (!HybridAD.this.m76123b() || ((AbstractAD) HybridAD.this).f64599a == null) {
                                GDTLogger.m76282e("初始化错误：广告实例未被初始化");
                                HybridAD.this.m76116a(2001);
                            } else {
                                ((HADI) ((AbstractAD) HybridAD.this).f64599a).loadUrl(str);
                            }
                        } catch (InterruptedException unused) {
                            GDTLogger.m76282e("初始化错误：广告实例未被初始化");
                            HybridAD.this.m76116a(2001);
                        }
                    }
                }).start();
                return;
            }
            T t = this.f64599a;
            if (t != 0) {
                ((HADI) t).loadUrl(str);
            } else {
                m76120a("loadUrl");
            }
        }
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HADI mo76115a(Context context, POFactory pOFactory, String str, String str2, String str3) {
        return pOFactory.getHybridAD(this.f64660j, this.f64658h);
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo76119a(HADI hadi) {
        this.f64659i.countDown();
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b */
    public void mo76122b(int i) {
        HybridADListener hybridADListener = this.f64658h;
        if (hybridADListener != null) {
            hybridADListener.onError(AdErrorConvertor.formatErrorCode(i));
        }
        this.f64659i.countDown();
    }
}
