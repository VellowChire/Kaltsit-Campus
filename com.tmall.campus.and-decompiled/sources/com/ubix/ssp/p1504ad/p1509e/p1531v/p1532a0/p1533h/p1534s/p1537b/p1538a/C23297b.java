package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1537b.p1538a;

import android.os.IBinder;
import android.os.Parcel;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1537b.p1538a.InterfaceC23296a;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.s.b.a.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23297b implements InterfaceC23298c {

    /* JADX INFO: renamed from: a */
    public IBinder f72741a;

    public C23297b(IBinder iBinder) {
        this.f72741a = iBinder;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1537b.p1538a.InterfaceC23298c
    /* JADX INFO: renamed from: a */
    public void mo79893a(InterfaceC23296a.a aVar) throws Throwable {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcel = null;
        try {
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain2.writeInterfaceToken(InterfaceC5561j.f20235a);
                if (aVar == null) {
                    aVar = null;
                }
                parcelObtain2.writeStrongBinder(aVar);
                this.f72741a.transact(2, parcelObtain2, parcelObtain, 0);
                parcelObtain.readException();
                parcelObtain.recycle();
                parcelObtain2.recycle();
            } catch (Throwable th) {
                th = th;
                parcel = parcelObtain2;
                parcelObtain.recycle();
                parcel.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f72741a;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h.p1534s.p1537b.p1538a.InterfaceC23298c
    /* JADX INFO: renamed from: b */
    public void mo79894b(InterfaceC23296a.a aVar) throws Throwable {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcel = null;
        try {
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain2.writeInterfaceToken(InterfaceC5561j.f20235a);
                if (aVar == null) {
                    aVar = null;
                }
                parcelObtain2.writeStrongBinder(aVar);
                this.f72741a.transact(3, parcelObtain2, parcelObtain, 0);
                parcelObtain.readException();
                parcelObtain.recycle();
                parcelObtain2.recycle();
            } catch (Throwable th) {
                th = th;
                parcel = parcelObtain2;
                parcelObtain.recycle();
                parcel.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
