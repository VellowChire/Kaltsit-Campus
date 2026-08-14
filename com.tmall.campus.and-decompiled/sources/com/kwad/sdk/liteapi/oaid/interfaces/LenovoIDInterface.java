package com.kwad.sdk.liteapi.oaid.interfaces;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.Keep;
import com.alipay.sdk.p048m.p082q0.InterfaceC3765a;
import com.kwad.sdk.liteapi.LiteApiLogger;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public interface LenovoIDInterface extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo70227a(String str);

    /* JADX INFO: renamed from: c */
    boolean mo70228c();

    String getId(String str);

    String getOaid();

    String getUdid();

    /* JADX INFO: renamed from: com.kwad.sdk.liteapi.oaid.interfaces.LenovoIDInterface$a */
    public static final class C15429a implements LenovoIDInterface {
        private IBinder aUQ;

        public C15429a(IBinder iBinder) {
            this.aUQ = iBinder;
        }

        @Override // com.kwad.sdk.liteapi.oaid.interfaces.LenovoIDInterface
        public final String getOaid() {
            String string;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    this.aUQ.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                } catch (Exception e) {
                    LiteApiLogger.printStackTrace(e);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    string = null;
                }
                return string;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // com.kwad.sdk.liteapi.oaid.interfaces.LenovoIDInterface
        /* JADX INFO: renamed from: a */
        public final String mo70227a(String str) {
            String string;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    parcelObtain.writeString(str);
                    this.aUQ.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                } catch (Exception e) {
                    LiteApiLogger.printStackTrace(e);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    string = null;
                }
                return string;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // com.kwad.sdk.liteapi.oaid.interfaces.LenovoIDInterface
        public final String getUdid() {
            String string;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    this.aUQ.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                } catch (Exception e) {
                    LiteApiLogger.printStackTrace(e);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    string = null;
                }
                return string;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // com.kwad.sdk.liteapi.oaid.interfaces.LenovoIDInterface
        public final String getId(String str) {
            String string;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    parcelObtain.writeString(str);
                    this.aUQ.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                } catch (Exception e) {
                    LiteApiLogger.printStackTrace(e);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    string = null;
                }
                return string;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // com.kwad.sdk.liteapi.oaid.interfaces.LenovoIDInterface
        /* JADX INFO: renamed from: c */
        public final boolean mo70228c() {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            boolean z = false;
            try {
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3765a.a.f5476a);
                    this.aUQ.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z = true;
                    }
                } catch (Exception e) {
                    LiteApiLogger.printStackTrace(e);
                }
                return z;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.aUQ;
        }
    }
}
