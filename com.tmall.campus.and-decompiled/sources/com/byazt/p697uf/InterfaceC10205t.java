package com.byazt.p697uf;

import android.annotation.SuppressLint;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.byazt.p295cb.C7321l;
import com.byazt.p360f.C7735t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p697uf.InterfaceC10204dt;
import com.kuaishou.weapon.p887p0.C13009t;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.uf.t */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10205t extends IInterface {
    /* JADX INFO: renamed from: vf */
    void mo49835vf(C10203a c10203a, InterfaceC10204dt interfaceC10204dt) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.uf.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 498, 77})
    public static abstract class vf extends Binder implements InterfaceC10205t {

        /* JADX INFO: renamed from: vf */
        public static String f46147vf = "";

        /* JADX INFO: renamed from: vf */
        public static InterfaceC10205t m49836vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f46147vf);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC10205t)) {
                return new C26060vf(iBinder);
            }
            return (InterfaceC10205t) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        @SuppressLint({"WrongConstant"})
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(f46147vf);
                return true;
            }
            if (i == 1) {
                parcel.enforceInterface(f46147vf);
                mo49835vf(parcel.readInt() != 0 ? C10203a.CREATOR.createFromParcel(parcel) : null, InterfaceC10204dt.vf.m49832vf(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        /* JADX INFO: renamed from: com.byazt.uf.t$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 498, 1522})
        public static class C26060vf implements InterfaceC10205t {

            /* JADX INFO: renamed from: vf */
            public IBinder f46148vf;

            public C26060vf(IBinder iBinder) {
                if (TextUtils.isEmpty(vf.f46147vf)) {
                    JSONObject jSONObjectM30801g = C7321l.m30801g();
                    String unused = vf.f46147vf = C7735t.m33802vf(jSONObjectM30801g.optString(C13009t.f54750k), jSONObjectM30801g.optString("s"));
                }
                this.f46148vf = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f46148vf;
            }

            @Override // com.byazt.p697uf.InterfaceC10205t
            /* JADX INFO: renamed from: vf */
            public void mo49835vf(C10203a c10203a, InterfaceC10204dt interfaceC10204dt) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(vf.f46147vf);
                    if (c10203a != null) {
                        parcelObtain.writeInt(1);
                        c10203a.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(interfaceC10204dt != null ? interfaceC10204dt.asBinder() : null);
                    this.f46148vf.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }
    }
}
