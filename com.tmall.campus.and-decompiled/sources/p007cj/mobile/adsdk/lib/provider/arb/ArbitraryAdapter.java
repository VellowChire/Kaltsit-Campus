package p007cj.mobile.adsdk.lib.provider.arb;

import android.os.Handler;
import p007cj.mobile._aa;
import p007cj.mobile._ef;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public class ArbitraryAdapter {
    private static IArbitraryCallback iArbitraryCallback;

    /* JADX INFO: renamed from: _a */
    public String f2642_a;

    /* JADX INFO: renamed from: _b */
    public long f2643_b;

    /* JADX INFO: renamed from: _c */
    public long f2644_c;

    /* JADX INFO: renamed from: _d */
    public long f2645_d;

    /* JADX INFO: renamed from: _e */
    public long f2646_e;

    /* JADX INFO: renamed from: _f */
    public long f2647_f;

    /* JADX INFO: renamed from: _g */
    public String f2648_g;

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider.arb.ArbitraryAdapter$_a */
    public class RunnableC1962_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _ef f2649_a;

        public RunnableC1962_a(_ef _efVar) {
            this.f2649_a = _efVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArbitraryAdapter.this.handleCallback(this.f2649_a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCallback(_ef _efVar) {
        _ef _efVar2;
        long jCallback;
        IArbitraryCallback iArbitraryCallback2;
        String key = getKey();
        Long maV = ArbitraryManger.getMaV(key);
        long sdv = getSdv();
        long frv = getFrv();
        long cgv = getCgv();
        try {
            iArbitraryCallback2 = iArbitraryCallback;
        } catch (Throwable unused) {
        }
        if (iArbitraryCallback2 != null) {
            jCallback = iArbitraryCallback2.callback(maV, sdv, frv, cgv);
            _efVar2 = _efVar;
        } else {
            _efVar2 = _efVar;
            jCallback = cgv;
        }
        _efVar2.mo610_a(jCallback);
        try {
            _aa.m390_a(key, getReqId(), maV, sdv, frv, cgv, jCallback);
        } catch (Throwable unused2) {
        }
        ArbitraryManger.remove(key);
    }

    public long getCgv() {
        return this.f2645_d;
    }

    public long getFrv() {
        return this.f2644_c;
    }

    public String getKey() {
        return this.f2642_a;
    }

    public String getReqId() {
        return this.f2648_g;
    }

    public long getRts() {
        return this.f2647_f;
    }

    public long getSdv() {
        return this.f2643_b;
    }

    public void setAdLoadCallback(_ef _efVar) {
        if (_efVar == null) {
            return;
        }
        if (TextUtil.isEmpty(getKey())) {
            _efVar.mo610_a(getSdv());
        } else if (getRts() <= 0) {
            handleCallback(_efVar);
        } else {
            new Handler().postDelayed(new RunnableC1962_a(_efVar), this.f2647_f);
        }
    }

    public void setAdLoaded(long j, long j2, long j3, long j4) {
        this.f2647_f = j - (System.currentTimeMillis() - this.f2646_e);
        this.f2643_b = j2;
        this.f2644_c = j3;
        this.f2645_d = j4;
    }

    public void setKey(String str) {
        this.f2642_a = str;
    }

    public void setReqId(String str) {
        this.f2648_g = str;
    }

    public void setSts(long j) {
        this.f2646_e = j;
    }
}
