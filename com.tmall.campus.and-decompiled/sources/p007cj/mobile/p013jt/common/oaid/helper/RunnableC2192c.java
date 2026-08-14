package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import java.util.concurrent.TimeUnit;
import p007cj.mobile.p013jt.common.oaid.interfaces.C2238a;
import p007cj.mobile.p013jt.common.oaid.interfaces.C2247j;
import p007cj.mobile.p013jt.common.utils.C2353v0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2192c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f3089a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f3090b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2194e f3091c;

    public RunnableC2192c(C2194e c2194e, String str, Context context) {
        this.f3091c = c2194e;
        this.f3089a = str;
        this.f3090b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        if ("ASUS".equals(this.f3089a)) {
            C2191b c2191b = new C2191b(this.f3090b);
            InterfaceC2193d interfaceC2193d = this.f3091c.f3092a;
            try {
                c2191b.f3086a.getPackageManager().getPackageInfo("com.asus.msa.SupplementaryDID", 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
            Intent intent = new Intent();
            intent.setAction("com.asus.msa.action.ACCESS_DID");
            intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
            try {
                if (c2191b.f3086a.bindService(intent, c2191b.f3088c, 1)) {
                    try {
                        C2238a c2238a = new C2238a((IBinder) c2191b.f3087b.take());
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                            c2238a.f3154a.transact(3, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            string = parcelObtain2.readString();
                        } catch (Throwable th) {
                            parcelObtain.recycle();
                            parcelObtain2.recycle();
                            th.printStackTrace();
                            string = "get oaid failed";
                        }
                        parcelObtain.recycle();
                        parcelObtain2.recycle();
                        Parcel parcelObtain3 = Parcel.obtain();
                        Parcel parcelObtain4 = Parcel.obtain();
                        try {
                            parcelObtain3.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                            c2238a.f3154a.transact(1, parcelObtain3, parcelObtain4, 0);
                            parcelObtain4.readException();
                            parcelObtain4.readInt();
                        } catch (Exception unused) {
                            parcelObtain4.recycle();
                            parcelObtain3.recycle();
                        }
                        if (interfaceC2193d != null) {
                            ((C2353v0) interfaceC2193d).m1549a(string);
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        if ("HUAWEI".equals(this.f3089a)) {
            new C2196g(this.f3090b).m1386a(this.f3091c.f3092a);
            return;
        }
        if ("OPPO".equals(this.f3089a)) {
            new C2204o(this.f3090b).m1391a(this.f3091c.f3092a);
            return;
        }
        if (!"SAMSUNG".equals(this.f3089a)) {
            if ("ONEPLUS".equals(this.f3089a)) {
                new C2202m(this.f3090b).m1390a(this.f3091c.f3092a);
                return;
            }
            if ("ZTE".equals(this.f3089a)) {
                new C2210u(this.f3090b).m1395a(this.f3091c.f3092a);
                return;
            }
            if (!"FERRMEOS".equals(this.f3089a)) {
                this.f3091c.getClass();
                if (!C2194e.m1383a()) {
                    return;
                }
            }
            new C2210u(this.f3090b).m1395a(this.f3091c.f3092a);
            return;
        }
        C2206q c2206q = new C2206q(this.f3090b);
        InterfaceC2193d interfaceC2193d2 = this.f3091c.f3092a;
        try {
            c2206q.f3114a.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0);
            Intent intent2 = new Intent();
            intent2.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
            try {
                boolean zBindService = c2206q.f3114a.bindService(intent2, c2206q.f3117d, 1);
                c2206q.f3116c = zBindService;
                try {
                    if (!zBindService) {
                        if (interfaceC2193d2 != null) {
                            ((C2353v0) interfaceC2193d2).m1549a(null);
                            return;
                        }
                        return;
                    }
                    try {
                        try {
                            IBinder iBinder = (IBinder) c2206q.f3115b.poll(2000L, TimeUnit.MILLISECONDS);
                            if (iBinder != null) {
                                String strM1401p = new C2247j(iBinder).m1401p();
                                try {
                                    c2206q.f3114a.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0);
                                } catch (Exception unused3) {
                                }
                                if (interfaceC2193d2 != null) {
                                    ((C2353v0) interfaceC2193d2).m1549a(strM1401p);
                                }
                            } else if (interfaceC2193d2 != null) {
                                ((C2353v0) interfaceC2193d2).m1549a(null);
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            if (interfaceC2193d2 != null) {
                                ((C2353v0) interfaceC2193d2).m1549a(null);
                            }
                        }
                    } catch (InterruptedException unused4) {
                        Thread.currentThread().interrupt();
                        if (interfaceC2193d2 != null) {
                            ((C2353v0) interfaceC2193d2).m1549a(null);
                        }
                    }
                    c2206q.m1392a();
                } catch (Throwable th3) {
                    c2206q.m1392a();
                    throw th3;
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
                if (interfaceC2193d2 != null) {
                    ((C2353v0) interfaceC2193d2).m1549a(null);
                }
            }
        } catch (Exception unused5) {
            if (interfaceC2193d2 != null) {
                ((C2353v0) interfaceC2193d2).m1549a(null);
            }
        }
    }
}
