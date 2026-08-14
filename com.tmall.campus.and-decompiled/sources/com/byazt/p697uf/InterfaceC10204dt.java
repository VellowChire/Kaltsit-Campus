package com.byazt.p697uf;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.byazt.p295cb.C7321l;
import com.byazt.p360f.C7735t;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.uf.dt */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10204dt extends IInterface {
    /* JADX INFO: renamed from: vf */
    void mo49831vf(C10203a c10203a) throws RemoteException;

    /* JADX INFO: renamed from: com.byazt.uf.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 498, 111})
    public static abstract class vf extends Binder implements InterfaceC10204dt {

        /* JADX INFO: renamed from: vf */
        public static String f46145vf = "";

        /* JADX INFO: renamed from: vf */
        public static InterfaceC10204dt m49832vf(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f46145vf);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC10204dt)) {
                return new C26059vf(iBinder);
            }
            return (InterfaceC10204dt) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f46145vf);
                mo49831vf(parcel.readInt() != 0 ? C10203a.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString(f46145vf);
            return true;
        }

        /* JADX INFO: renamed from: com.byazt.uf.dt$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 498, 1320})
        public static class C26059vf implements InterfaceC10204dt {

            /* JADX INFO: renamed from: vf */
            public IBinder f46146vf;

            public C26059vf(IBinder iBinder) {
                if (TextUtils.isEmpty(vf.f46145vf)) {
                    JSONObject jSONObjectM30801g = C7321l.m30801g();
                    String unused = vf.f46145vf = C7735t.m33802vf(jSONObjectM30801g.optString("t"), jSONObjectM30801g.optString("s"));
                }
                this.f46146vf = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f46146vf;
            }

            @Override // com.byazt.p697uf.InterfaceC10204dt
            /* JADX INFO: renamed from: vf */
            public void mo49831vf(C10203a c10203a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(vf.f46145vf);
                    if (c10203a != null) {
                        parcelObtain.writeInt(1);
                        c10203a.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f46146vf.transact(1, parcelObtain, parcelObtain2, 0);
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
