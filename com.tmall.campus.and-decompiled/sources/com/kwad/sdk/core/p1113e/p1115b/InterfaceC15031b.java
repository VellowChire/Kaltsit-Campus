package com.kwad.sdk.core.p1113e.p1115b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1113e.p1115b.InterfaceC15032c;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.b.b */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15031b extends IInterface {

    /* JADX INFO: renamed from: com.kwad.sdk.core.e.b.b$a */
    public static class a extends Binder implements InterfaceC15031b {
        private IBinder aUQ;

        public a(IBinder iBinder) {
            this.aUQ = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.aUQ;
        }

        /* JADX INFO: renamed from: a */
        public final void m68472a(InterfaceC15032c interfaceC15032c) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
                parcelObtain.writeStrongBinder(interfaceC15032c != null ? (InterfaceC15032c.a) interfaceC15032c : null);
                this.aUQ.transact(2, parcelObtain, parcelObtain2, 0);
                C14994c.m68247d("HONORDeviceIDHelper", "gets + " + this.aUQ);
                parcelObtain2.readException();
            } finally {
                try {
                } finally {
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m68473b(InterfaceC15032c interfaceC15032c) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
                parcelObtain.writeStrongBinder(interfaceC15032c != null ? (InterfaceC15032c.a) interfaceC15032c : null);
                this.aUQ.transact(3, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                try {
                } finally {
                }
            }
        }
    }
}
