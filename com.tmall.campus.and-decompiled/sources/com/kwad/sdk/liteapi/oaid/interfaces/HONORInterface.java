package com.kwad.sdk.liteapi.oaid.interfaces;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.Keep;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;
import com.kwad.sdk.liteapi.LiteApiLogger;
import com.kwad.sdk.liteapi.oaid.interfaces.HONORProxyInterface;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public interface HONORInterface extends IInterface {
    void getBoos(HONORProxyInterface hONORProxyInterface);

    void getIDs(HONORProxyInterface hONORProxyInterface);

    /* JADX INFO: renamed from: com.kwad.sdk.liteapi.oaid.interfaces.HONORInterface$a */
    public static class BinderC15426a extends Binder implements HONORInterface {
        private IBinder aUQ;

        public BinderC15426a(IBinder iBinder) {
            this.aUQ = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.aUQ;
        }

        @Override // com.kwad.sdk.liteapi.oaid.interfaces.HONORInterface
        public final void getIDs(HONORProxyInterface hONORProxyInterface) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
                parcelObtain.writeStrongBinder(hONORProxyInterface != null ? (HONORProxyInterface.AbstractBinderC15427a) hONORProxyInterface : null);
                this.aUQ.transact(2, parcelObtain, parcelObtain2, 0);
                LiteApiLogger.m70220d("HONORDeviceIDHelper", "gets + " + this.aUQ);
                parcelObtain2.readException();
            } finally {
                try {
                } finally {
                }
            }
        }

        @Override // com.kwad.sdk.liteapi.oaid.interfaces.HONORInterface
        public final void getBoos(HONORProxyInterface hONORProxyInterface) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
                parcelObtain.writeStrongBinder(hONORProxyInterface != null ? (HONORProxyInterface.AbstractBinderC15427a) hONORProxyInterface : null);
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
