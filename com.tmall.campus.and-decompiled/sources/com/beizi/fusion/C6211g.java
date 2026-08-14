package com.beizi.fusion;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.InterfaceC6336kd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.update.UpdateModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.InitTraceModel;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.beizi.fusion.g */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6211g {

    /* JADX INFO: renamed from: i */
    public static String f24029i = "";

    /* JADX INFO: renamed from: c */
    private C6645v f24032c;

    /* JADX INFO: renamed from: d */
    private ConfigResponseModel f24033d;

    /* JADX INFO: renamed from: g */
    private final Context f24036g;

    /* JADX INFO: renamed from: h */
    private InitTraceModel f24037h;

    /* JADX INFO: renamed from: b */
    private final Object f24031b = new Object();

    /* JADX INFO: renamed from: e */
    private final CopyOnWriteArrayList f24034e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f */
    private final CopyOnWriteArrayList f24035f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    private final InterfaceC6281id f24030a = C6072b0.m20061a().m20063b();

    /* JADX INFO: renamed from: com.beizi.fusion.g$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a {
        EXPIRED,
        PREFER_UPDATE,
        VALID
    }

    public C6211g(Context context) {
        this.f24036g = context.getApplicationContext();
        m21257g();
    }

    /* JADX INFO: renamed from: e */
    private ConfigResponseModel m21256e() {
        C6645v c6645v = this.f24032c;
        String strMo21201a = ((InterfaceC6336kd) C6229gh.m21489a().m25701b(this.f24036g)).mo21201a((c6645v == null || !c6645v.m24842z()) ? "HWw9dLkKDNgwNzWnlZfncmtPx6/S/OexIO9o3Ndz7NHBxRWzEV6Jz0AKSZAraeKqperf55vtOA7uwo/LDJxa2J4UOSxuX+RqqRylO8Xmop1cV5pcF2DIa9uwa1Znj9DH6wA+NoD6H/NVvutC40OEpiHoUKP2X7GT4IhVtxvVia9Va/rPxqkVQcWeJQHaNXcVmkbbqsMn074PHX5m7Y6tAh1u/inDt7lJNk8yKHLiPJqPKSHGJSWCqvVE2Mffi+aGEHk0sD71G8jvYy4iPmuKQ3YUe8soZxmCnFZ0cK6TeVHJNESRCbdbpotAIezV/TQKrU+L7ObzkAgr9JH+4N/WzqCgB6vkghsWvOPuOyNvam5Ozxk/U4ip1ukx+fPEwzKPBqa2hR11CBHm+dWTEgC/SmvvAb0bL7ud7SekhQJ56RszwKQUvgiXxlnjqlbBu8jEYiz+e1AjFKTHfyUS+9Un6IXP1GDKM3A2PXtayxKSH59vtI2JYCjsqvlrwlzRV1YmxcJ1mt60lMoLuUQtSmaz6vKAzi1yVs3KmaUjl1ln/EdaCbhZl0gBCQRXR2HB6YzsFVlPVabwFVjT7iQEFOH4AQZkfEIfp/a3Q3ymXZuODkxyFOkM/jbrXgZrpF9PXtUOyDFQBqiYKQx26Wxa2Cf/Eidkot/09PjPBWrnUCjFaznYk2EDUYSbr9ILqUPKrbrmaooNjSmQCcrffWwhGZ8DGBsbhYmUx7Ep9VZ7o92bV1swPJ7/3TuR+8+TFspnCDuozWtOgXjFRg3dUJcIk5hMvzIfDx//xpRkD8o1Kj+O4UVbCI16owB5iXjRnhZwXJ8Drb6nNY8VyUAXvSvtVHR/NVlG+CZCXZDx9UZmJh8v07OY0vRjmxuCuerVxnajunn5ZX63+US1pElr41R1RmfZJ9bpFjyXbLNlxSfiEjVC+RWNgfg8LRus733Mw6dHGzevCJIoj3tl24g435XoIjz/ONS6HLWJfgJeQSD3kkPFKvqSJ6ytr4KGMwMw3qX7YX89JytiJgCZ03BxGdsAXX4Ddq53Q/IoMeLgbnOTnb0Xd2tqwuexHEhu91wYgY0OdIRfTwL7OCiXa4ggEXPRUPkvRx0LjJqxFS8YyB6mFO6tNg9q/LJkcCUxbihLmiwa6oBSeW6wkutWxFaX+kF28fyHJdJkCYYG1rmD/Zl3/TBLGGPU1Rcw3PmacJ8no2Ns0kg00C26ZA2legRxxKOacwL1DEPqwUMCzBqFrRxNEOPvTJ6u+WWfUx30HC25FBlFNJR34bXIYHl1CZZJgVGWG/OatTXPQPKa9tPKdRjgHfQ3lDeaukdFgSSgyH8ZOhXa+N5Yo4+FplkVAPICgDYR5hiTdrUPKIKrzHNqqpiX/W1r//XBn2vmRaIPGhcVwbh0bL/KM0aedTvpbTiyCeyvKsCUpDTPGVaXim2SZaqOnsy4733Av2BEMPwdbAiHmVlf8rcGkZ7gYbWiXFPO0f5nKvPkoHjg+EfthW/w+zWjmtHSGgaot4CWV/jE95HcoOBAXxfCZnfxExc3vEu3c0Wf2WjJsNj1H1hSS6PtGBU7uqpF/U8Igd99K528CYs41VvfGAOAb5Csug/NoUwUp4etPtySPNjMCaY+sJ3cUaksdsbc/aE=" : "HWw9dLkKDNgwNzWnlZfncmtPx6/S/OexIO9o3Ndz7NHBxRWzEV6Jz0AKSZAraeKqperf55vtOA7uwo/LDJxa2J4UOSxuX+RqqRylO8Xmop1cV5pcF2DIa9uwa1Znj9DH6wA+NoD6H/NVvutC40OEpiHoUKP2X7GT4IhVtxvVia9Va/rPxqkVQcWeJQHaNXcVmkbbqsMn074PHX5m7Y6tAh1u/inDt7lJNk8yKHLiPJqPKSHGJSWCqvVE2Mffi+aGFQymFBwz+TyUCNXzSZPam11bmCrKEjhOnBkdbixXbhJi2qs1Uu4Bedg4LarV0DRevLTVCZOuYgFQgdGni9/uzEv7ltXSlhtnXLG05CAIoojzmPGCDz54hiMFk16YHOROgnoHRx7/WCyfd3XvVwJNpTGzhq1bNjZYLyrCznyhwDJg/Lm89JAHpfQfSo/qAFLziplAr3eQc7fQlmwv/IKkw7g89+LoZOBZNFG/z7gH1bX4QG47qpy7GajCUnTVxAaizzBxQsVXaF60CqaCYultuESuBFG8M8iaiAgvnA5vycGw+L6ZlafApaH1QzaPCZQqbggIGypZziYONW6sMpMu40EWt0nZ8cRTnk6/xmjQnFhT84RU6tTqJwTADhsAKiH1ibXH1rzgIb5eBE5jd1iC2Y3hSqE6fNdn+L6BYN+Rv2JThRmBKTrpuJcLJdRW2pdwkqzwJzVze0/hCvKN5O4J+0i8QrYp/14c6nrmmwMX21whwB4VyrZFiTSnEaqiBLWhiC0EY65UrY6VXofap712kvcGoUXGiObQpfYHtla8VvvfBdPNfFdKVlvgI26OhMB8yqXCfSN01v/A7yNxqcoK9T1MkNOEKAFwlSE6ZhTQ8fEiySnUwbDRRZxJRVwsrRBYHCz1nlwdEPL+9lhyxQyUj/g43OpJ/LUpieYNNszhZc1Lqb5hzT7vif1sH5CajEmHRpQ9oZS34s8B75u1C8OIUEVtxye4GStFHHH7yuQBEdBxnSXEPLv3IKWCvpfGM2ajO4eS9/VCf79eDKNrZFbIG1ytGtttsk5M+QZwsXp5AeVGNtRCPXUB0/Z19VhmTRMISLvH+uHth3475X5CYiWwwziHKWaCwM/g+EWx9TfTnr5QlqE+ss4vL6BmFwGVp66sR2a+C1At7vuBj8CAdbw02MxAqTqxt320M88jS+pAk9gjVS/emSbovWMeW1YsVUFNghikq4QloTD8R3fJdIOsdTu2+/FB2beVg2cGx4XQODvODpscsqzZVXs0cdRk7eL5i+h9hwWkuuF44k1jcQZDP8mIapyGlP/4XRGeXMWQsFFxy8rUypj0tazSOa28b6lgBbvnd7k0uJmW75zX8iIpk+6bKgzGA69Ceptc1fmbEOg+mnyuOmAV3o9lvbR288ThtV5+Nd1AO0KzspfXnjFUUikD4byfqDSo/Kdhzt4Xr1ei/Lzmwsaruym3iljogGnhqQFs9FsK5yKNUYWMTwaUgt7cd9Dv3Ny19u1Mds6aPON79S/VYXcb99ObaPyBgpI4gVrLz+4iOgi0Rh9Hg4wOWtPUYM3Xto2JW5o8pajyPQtCQ1GjTFwnE4KR1YPTy8tH3i+Dcos9cPPZL7yrpLgdy63H9VXjU3zvhI0h8mlw8D+9AhedjIFVSe0uF3vP/X4q", "1001", InterfaceC6336kd.a.STEP_BY_STEP, false);
        if (TextUtils.isEmpty(strMo21201a)) {
            return null;
        }
        ConfigResponseModel configResponseModel = new ConfigResponseModel(AbstractC6495pg.m23793c(strMo21201a));
        if (configResponseModel.hasParseException()) {
            return null;
        }
        return configResponseModel;
    }

    /* JADX INFO: renamed from: g */
    private void m21257g() {
        if (this.f24036g != null) {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacksMo19418a = this.f24030a.mo19418a();
            Context context = this.f24036g;
            if (context instanceof Application) {
                ((Application) context).registerActivityLifecycleCallbacks(activityLifecycleCallbacksMo19418a);
            } else if (context instanceof Activity) {
                ((Activity) context).getApplication().registerActivityLifecycleCallbacks(activityLifecycleCallbacksMo19418a);
            } else if (context instanceof Service) {
                ((Service) context).getApplication().registerActivityLifecycleCallbacks(activityLifecycleCallbacksMo19418a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21262a(InitTraceModel initTraceModel) {
        this.f24037h = initTraceModel;
    }

    /* JADX INFO: renamed from: b */
    public InitTraceModel m21266b() {
        InitTraceModel initTraceModel = this.f24037h;
        if (initTraceModel != null) {
            return initTraceModel.m86979deepCopy();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public long m21269c() {
        InitTraceModel initTraceModel = this.f24037h;
        if (initTraceModel != null) {
            return initTraceModel.getInitEndTs();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public boolean m21271d() {
        return this.f24033d != null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m21272f() {
        ConfigResponseModel configResponseModelM21252a;
        if (this.f24032c.m24841y()) {
            try {
                if (!TextUtils.isEmpty(f24029i)) {
                    m21261a(new ConfigResponseModel(AbstractC6495pg.m23793c(AbstractC6086be.m20132a(this.f24036g.getAssets().open(f24029i)))), false, false);
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        String strM23555a = AbstractC6479p0.m23555a(this.f24036g, AbstractC6479p0.m23560b(), "asnpConfigV3", "");
        String strM23555a2 = AbstractC6479p0.m23555a(this.f24036g, AbstractC6479p0.m23560b(), "asnpCfgPattern", "101,1001");
        if (!TextUtils.isEmpty(strM23555a) && !TextUtils.isEmpty(strM23555a2)) {
            String strMo21201a = ((InterfaceC6336kd) C6229gh.m21489a().m25701b(this.f24036g)).mo21201a(strM23555a, strM23555a2, InterfaceC6336kd.a.STEP_BY_STEP, false);
            if (!TextUtils.isEmpty(strMo21201a) && (configResponseModelM21252a = m21252a(strMo21201a)) != null) {
                m21261a(configResponseModelM21252a, false, false);
                return false;
            }
        }
        ConfigResponseModel configResponseModelM21256e = m21256e();
        if (configResponseModelM21256e != null) {
            m21261a(configResponseModelM21256e, false, true);
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public void m21273h() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f24035f;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC6435nc) it.next()).mo23322a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C6645v m21260a() {
        return this.f24032c;
    }

    /* JADX INFO: renamed from: c */
    private void m21255c(final boolean z) {
        ((InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f24036g)).mo21098f(new Runnable() { // from class: com.beizi.fusion.g$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m21254b(z);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m21265a(C6645v c6645v) {
        this.f24032c = c6645v;
    }

    /* JADX INFO: renamed from: b */
    public void m21267b(InterfaceC6463oc interfaceC6463oc) {
        this.f24034e.remove(interfaceC6463oc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m21254b(boolean z) {
        a aVarM21259a = m21259a(System.currentTimeMillis());
        CopyOnWriteArrayList copyOnWriteArrayList = this.f24034e;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Iterator it = this.f24034e.iterator();
        while (it.hasNext()) {
            ((InterfaceC6463oc) it.next()).mo19381a(this.f24033d, aVarM21259a, z);
        }
    }

    /* JADX INFO: renamed from: a */
    public ConfigResponseModel m21258a(boolean z) {
        ConfigResponseModel configResponseModel;
        if (z && (configResponseModel = this.f24033d) != null) {
            return configResponseModel.m86977deepCopy();
        }
        return this.f24033d;
    }

    /* JADX INFO: renamed from: c */
    public boolean m21270c(long j) {
        if (this.f24033d != null) {
            long jM23553a = AbstractC6479p0.m23553a(this.f24036g, AbstractC6479p0.m23560b(), "asnpConfigLast", 0L);
            UpdateModel update = this.f24033d.getUpdate();
            if (update != null) {
                long j2 = j - jM23553a;
                if (j2 > update.getExpireTime() && j2 < update.getMaxExpireTime()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m21261a(ConfigResponseModel configResponseModel, boolean z, boolean z2) {
        ConfigResponseModel configResponseModel2 = this.f24033d;
        if (configResponseModel2 == null) {
            m21253a(configResponseModel);
            if (z2) {
                return;
            }
            m21255c(z);
            return;
        }
        if (z) {
            m21253a(configResponseModel2.partUpdate(configResponseModel));
            AbstractC6479p0.m23561b(this.f24036g, AbstractC6479p0.m23560b(), "asnpConfigLast", System.currentTimeMillis());
            m21255c(true);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m21268b(long j) {
        if (this.f24033d != null) {
            long jM23553a = AbstractC6479p0.m23553a(this.f24036g, AbstractC6479p0.m23560b(), "asnpConfigLast", 0L);
            UpdateModel update = this.f24033d.getUpdate();
            if (update != null && j - jM23553a > update.getMaxExpireTime()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m21253a(ConfigResponseModel configResponseModel) {
        synchronized (this.f24031b) {
            this.f24033d = configResponseModel;
        }
    }

    /* JADX INFO: renamed from: a */
    private ConfigResponseModel m21252a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConfigResponseModel configResponseModel = new ConfigResponseModel(AbstractC6495pg.m23793c(str));
        if (configResponseModel.hasParseException()) {
            return null;
        }
        return configResponseModel;
    }

    /* JADX INFO: renamed from: a */
    public void m21264a(InterfaceC6463oc interfaceC6463oc) {
        this.f24034e.add(interfaceC6463oc);
    }

    /* JADX INFO: renamed from: a */
    public void m21263a(InterfaceC6435nc interfaceC6435nc) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f24035f;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.contains(interfaceC6435nc)) {
            return;
        }
        this.f24035f.add(interfaceC6435nc);
    }

    /* JADX INFO: renamed from: a */
    public a m21259a(long j) {
        return m21268b(j) ? m21270c(j) ? a.PREFER_UPDATE : a.EXPIRED : a.VALID;
    }
}
