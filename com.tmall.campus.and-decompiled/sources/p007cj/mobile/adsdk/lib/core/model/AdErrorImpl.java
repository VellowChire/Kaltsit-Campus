package p007cj.mobile.adsdk.lib.core.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import p007cj.mobile.C1597_j;
import p007cj.mobile._ib;
import p007cj.mobile.adsdk.lib.model.AdError;

/* JADX INFO: loaded from: classes.dex */
public class AdErrorImpl implements AdError, Parcelable {
    public static final Parcelable.Creator<AdErrorImpl> CREATOR = new C1929_a();

    /* JADX INFO: renamed from: _a */
    public int f2470_a;

    /* JADX INFO: renamed from: _b */
    public String f2471_b;

    /* JADX INFO: renamed from: _c */
    public String f2472_c;

    /* JADX INFO: renamed from: _d */
    public int f2473_d;

    /* JADX INFO: renamed from: _e */
    public String f2474_e;

    /* JADX INFO: renamed from: _f */
    public Throwable f2475_f;

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.core.model.AdErrorImpl$_a */
    public class C1929_a implements Parcelable.Creator<AdErrorImpl> {
        @Override // android.os.Parcelable.Creator
        public final AdErrorImpl createFromParcel(Parcel parcel) {
            AdErrorImpl adErrorImpl = new AdErrorImpl();
            adErrorImpl.f2472_c = parcel.readString();
            adErrorImpl.f2470_a = parcel.readInt();
            adErrorImpl.f2471_b = parcel.readString();
            adErrorImpl.f2475_f = (Throwable) parcel.readSerializable();
            adErrorImpl.f2473_d = parcel.readInt();
            adErrorImpl.f2474_e = parcel.readString();
            return adErrorImpl;
        }

        @Override // android.os.Parcelable.Creator
        public final AdErrorImpl[] newArray(int i) {
            return new AdErrorImpl[i];
        }
    }

    public AdErrorImpl() {
        this(0, "");
    }

    public AdErrorImpl(int i, String str) {
        this(i, str, 0);
    }

    public AdErrorImpl(int i, String str, int i2) {
        this(i, str, (Object) null);
    }

    public AdErrorImpl(int i, String str, Object obj) {
        this.f2470_a = i;
        this.f2471_b = str;
        this.f2475_f = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdError
    public final int getConsumerErrCode() {
        return this.f2473_d;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdError
    public final String getConsumerErrMsg() {
        return this.f2474_e;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdError
    public final String getConsumerType() {
        return this.f2472_c;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdError
    public final int getErrorCode() {
        return this.f2470_a;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdError
    public final String getMessage() {
        return this.f2471_b;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdError
    public final Throwable getThrowable() {
        return this.f2475_f;
    }

    public final String toString() {
        StringBuilder sbM779_a = _ib.m779_a("AdErrorImpl{errorCode=");
        sbM779_a.append(this.f2470_a);
        sbM779_a.append(", message='");
        StringBuilder sbM798_a = C1597_j.m798_a(C1597_j.m798_a(sbM779_a, this.f2471_b, DinamicTokenizer.TokenSQ, ", consumerType='"), this.f2472_c, DinamicTokenizer.TokenSQ, ", consumerErrCode=");
        sbM798_a.append(this.f2473_d);
        sbM798_a.append(", consumerErrMsg='");
        sbM798_a.append(this.f2474_e);
        sbM798_a.append(DinamicTokenizer.TokenSQ);
        sbM798_a.append(DinamicTokenizer.TokenRBR);
        return sbM798_a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            parcel.writeInt(this.f2470_a);
            parcel.writeString(this.f2471_b);
            parcel.writeSerializable(this.f2475_f);
            parcel.writeInt(this.f2473_d);
            parcel.writeString(this.f2474_e);
        }
    }
}
