package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;
import p007cj.mobile.p013jt.common.oaid.interfaces.C2240c;
import p007cj.mobile.p013jt.common.utils.C2353v0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2198i {

    /* JADX INFO: renamed from: a */
    public final Context f3098a;

    /* JADX INFO: renamed from: b */
    public C2240c f3099b;

    /* JADX INFO: renamed from: c */
    public final ServiceConnectionC2197h f3100c = new ServiceConnectionC2197h(this);

    public C2198i(Context context) {
        this.f3098a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m1388a(InterfaceC2193d interfaceC2193d) {
        C2240c c2240c;
        String string;
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        try {
            if (!this.f3098a.bindService(intent, this.f3100c, 1) || (c2240c = this.f3099b) == null) {
                return;
            }
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    c2240c.f3156a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Exception e) {
                    e.printStackTrace();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    string = null;
                }
                C2240c c2240c2 = this.f3099b;
                c2240c2.getClass();
                parcelObtain = Parcel.obtain();
                parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    c2240c2.f3156a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.readInt();
                } catch (Throwable unused) {
                }
                if (interfaceC2193d != null) {
                    ((C2353v0) interfaceC2193d).m1549a(string);
                }
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (Exception unused2) {
        }
    }
}
