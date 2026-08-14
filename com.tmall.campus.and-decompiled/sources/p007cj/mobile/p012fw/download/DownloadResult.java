package p007cj.mobile.p012fw.download;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class DownloadResult implements Parcelable {
    public static final Parcelable.Creator<DownloadResult> CREATOR = new C2092_a();

    /* JADX INFO: renamed from: _a */
    public String f2897_a;

    /* JADX INFO: renamed from: _b */
    public String f2898_b;

    /* JADX INFO: renamed from: _c */
    public String f2899_c;

    /* JADX INFO: renamed from: _d */
    public long f2900_d;

    /* JADX INFO: renamed from: _e */
    public long f2901_e;

    /* JADX INFO: renamed from: cj.mobile.fw.download.DownloadResult$_a */
    public class C2092_a implements Parcelable.Creator<DownloadResult> {
        @Override // android.os.Parcelable.Creator
        public final DownloadResult createFromParcel(Parcel parcel) {
            return new DownloadResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final DownloadResult[] newArray(int i) {
            return new DownloadResult[i];
        }
    }

    public DownloadResult(Parcel parcel) {
        this.f2898_b = parcel.readString();
        this.f2899_c = parcel.readString();
    }

    public DownloadResult(String str, long j, long j2, String str2, String str3) {
        this.f2897_a = str;
        this.f2900_d = j;
        this.f2901_e = j2;
        this.f2898_b = str2;
        this.f2899_c = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f2898_b);
        parcel.writeString(this.f2899_c);
    }
}
