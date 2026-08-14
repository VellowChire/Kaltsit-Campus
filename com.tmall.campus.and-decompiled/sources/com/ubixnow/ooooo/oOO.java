package com.ubixnow.ooooo;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.hihonor.ads.identifier.AdvertisingIdClient;
import com.ubixnow.ooooo.oOo0o00;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: HonorImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOO implements oOO0O00O {
    private final Context OooO00o;
    private final Handler OooO0O0 = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: HonorImpl.java */
    public class OooO00o implements Runnable {
        public final /* synthetic */ oOO0O000 OooO00o;

        public OooO00o(oOO0O000 ooo0o000) {
            this.OooO00o = ooo0o000;
        }

        @Override // java.lang.Runnable
        public void run() {
            oOO.this.OooO0O0(this.OooO00o);
        }
    }

    /* JADX INFO: compiled from: HonorImpl.java */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ oOO0O000 OooO00o;
        public final /* synthetic */ String OooO0O0;

        public OooO0O0(oOO0O000 ooo0o000, String str) {
            this.OooO00o = ooo0o000;
            this.OooO0O0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooO00o.OooO00o(this.OooO0O0);
        }
    }

    /* JADX INFO: compiled from: HonorImpl.java */
    public class OooO0OO implements Runnable {
        public final /* synthetic */ oOO0O000 OooO00o;
        public final /* synthetic */ oOO0O0 OooO0O0;

        public OooO0OO(oOO0O000 ooo0o000, oOO0O0 ooo0o0) {
            this.OooO00o = ooo0o000;
            this.OooO0O0 = ooo0o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooO00o.OooO00o(this.OooO0O0);
        }
    }

    public oOO(Context context) {
        this.OooO00o = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO0O0(oOO0O000 ooo0o000) {
        try {
            Class.forName("com.hihonor.ads.identifier.AdvertisingIdClient");
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.OooO00o);
                if (advertisingIdInfo == null) {
                    OooO00o(ooo0o000, new oOO0O0("Advertising identifier info is null"));
                } else if (advertisingIdInfo.isLimit) {
                    OooO00o(ooo0o000, new oOO0O0("User has disabled advertising identifier"));
                } else {
                    OooO00o(ooo0o000, advertisingIdInfo.id);
                }
            } catch (Throwable th) {
                oO00o00O.OooO00o(th);
                try {
                    oOo0o00.OooO00o OooO00o2 = oOo0o00.OooO00o(this.OooO00o);
                    if (OooO00o2 == null) {
                        OooO00o(ooo0o000, new oOO0O0("Advertising identifier info is null"));
                    } else if (OooO00o2.OooO0O0) {
                        OooO00o(ooo0o000, new oOO0O0("User has disabled advertising identifier"));
                    } else {
                        OooO00o(ooo0o000, OooO00o2.OooO00o);
                        OooO00o(ooo0o000, new oOO0O0(th));
                    }
                } catch (Throwable th2) {
                    oO00o00O.OooO00o(th2);
                    OooO00o(ooo0o000, new oOO0O0(th2));
                }
            }
        } catch (Throwable th3) {
            oO00o00O.OooO00o(th3);
            try {
                oOo0o00.OooO00o OooO00o3 = oOo0o00.OooO00o(this.OooO00o);
                if (OooO00o3 == null) {
                    OooO00o(ooo0o000, new oOO0O0("Advertising identifier info is null"));
                } else if (OooO00o3.OooO0O0) {
                    OooO00o(ooo0o000, new oOO0O0("User has disabled advertising identifier"));
                } else {
                    OooO00o(ooo0o000, OooO00o3.OooO00o);
                }
            } catch (Throwable th4) {
                oO00o00O.OooO00o(th4);
                OooO00o(ooo0o000, new oOO0O0(th4));
            }
        }
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public boolean OooO00o() {
        if (this.OooO00o == null) {
            return false;
        }
        try {
            Class.forName("com.hihonor.ads.identifier.AdvertisingIdClient");
            return AdvertisingIdClient.isAdvertisingIdAvailable(this.OooO00o);
        } catch (Throwable th) {
            try {
                return oOo0o00.OooO0O0(this.OooO00o);
            } catch (Throwable unused) {
                th.printStackTrace();
                return false;
            }
        }
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public void OooO00o(oOO0O000 ooo0o000) {
        if (this.OooO00o == null || ooo0o000 == null) {
            return;
        }
        Executors.newSingleThreadExecutor().execute(new OooO00o(ooo0o000));
    }

    private void OooO00o(oOO0O000 ooo0o000, String str) {
        this.OooO0O0.post(new OooO0O0(ooo0o000, str));
    }

    private void OooO00o(oOO0O000 ooo0o000, oOO0O0 ooo0o0) {
        this.OooO0O0.post(new OooO0OO(ooo0o000, ooo0o0));
    }
}
