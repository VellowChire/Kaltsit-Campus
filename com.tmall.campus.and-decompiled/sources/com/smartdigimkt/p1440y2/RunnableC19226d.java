package com.smartdigimkt.p1440y2;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.smartdigimkt.p1305c4.C17619f;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1407t.C18932l;
import com.smartdigimkt.p1407t.InterfaceC18931k;
import com.smartdigimkt.p1407t.RunnableC18924d;
import com.smartdigimkt.p1417u3.C19025d;
import com.smartdigimkt.p1417u3.C19040s;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.p1442y4.C19248l;
import com.smartdigimkt.sdk.core.bridge.entity.AppInfoEntity;

/* JADX INFO: renamed from: com.smartdigimkt.y2.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19226d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19229g f70849a;

    public RunnableC19226d(C19229g c19229g) {
        this.f70849a = c19229g;
    }

    /* JADX INFO: renamed from: b */
    public final void m78208b() {
        if (this.f70849a.m78231k()) {
            String strM78260a = AbstractC19244h.m78260a(this.f70849a.f70868c);
            Log.i("sdm_sdk", "********************************** " + AbstractC19246j.m78316a() + " *************************************");
            AppInfoEntity appInfoEntity = AbstractC19244h.f70959e0;
            if (!TextUtils.isEmpty(appInfoEntity != null ? appInfoEntity.getMediationVersion() : AbstractC19246j.m78316a())) {
                StringBuilder sb = new StringBuilder("Mediation Version: ");
                AppInfoEntity appInfoEntity2 = AbstractC19244h.f70959e0;
                sb.append(appInfoEntity2 != null ? appInfoEntity2.getMediationVersion() : AbstractC19246j.m78316a());
                Log.i("sdm_sdk", sb.toString());
            }
            Log.i("sdm_sdk", "GAID(ADID): " + AbstractC19244h.m78287m(this.f70849a.f70868c) + " , AndroidID: " + strM78260a + ", OAID: " + AbstractC19244h.f70964h);
            StringBuilder sb2 = new StringBuilder("********************************** ");
            sb2.append(AbstractC19246j.m78316a());
            sb2.append(" *************************************");
            Log.i("sdm_sdk", sb2.toString());
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f70849a.f70863I.compareAndSet(false, true)) {
                C19025d.m77907a(C19229g.m78213f().m78225d()).m77909a(21, new C18238a());
            }
            C17619f.m76584a().m76585a(this.f70849a.f70868c);
            C19229g c19229g = this.f70849a;
            C19229g.m78210a(c19229g, c19229g.f70868c);
            C19229g.m78212c(this.f70849a);
            Context context = this.f70849a.f70868c;
            if (C19248l.f71007c == null) {
                synchronized (C19248l.class) {
                    try {
                        if (C19248l.f71007c == null) {
                            C19248l.f71007c = new C19248l(context);
                        }
                    } finally {
                    }
                }
            }
            C19248l c19248l = C19248l.f71007c;
            c19248l.getClass();
            C19181a c19181aM78058a = C19111d.m78055c().m78058a();
            if (c19181aM78058a == null || c19181aM78058a.f70686z != 0) {
                try {
                    c19248l.m78345b();
                    if (!(Thread.getDefaultUncaughtExceptionHandler() instanceof C19248l)) {
                        c19248l.f71009a = Thread.getDefaultUncaughtExceptionHandler();
                    }
                    Thread.setDefaultUncaughtExceptionHandler(c19248l);
                } catch (Exception unused) {
                }
            }
            C19229g c19229g2 = this.f70849a;
            c19229g2.m78218a(c19229g2.f70868c, this.f70849a.f70866a);
            C18932l c18932lM77862a = C18932l.m77862a();
            c18932lM77862a.getClass();
            C19202e.m78157a().getClass();
            if (C19202e.m78158b()) {
                C19202e.m78157a().m78165c(new RunnableC18924d(c18932lM77862a, null));
            } else {
                c18932lM77862a.m77866a((InterfaceC18931k) null);
            }
            C17795b c17795bM78226e = this.f70849a.m78226e();
            if (c17795bM78226e != null) {
                c17795bM78226e.cleanExpiredInfo();
            }
            C19040s.m77953a().m77955b();
            C19111d.m78055c().m78060e();
            C19229g c19229g3 = this.f70849a;
            c19229g3.m78216a(c19229g3.f70868c, this.f70849a.f70856B);
            m78208b();
            C19229g.m78211b(this.f70849a);
        } catch (Throwable unused2) {
        }
    }
}
