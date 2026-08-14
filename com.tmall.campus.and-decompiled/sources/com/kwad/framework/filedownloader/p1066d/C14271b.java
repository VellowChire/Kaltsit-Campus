package com.kwad.framework.filedownloader.p1066d;

import android.os.Parcel;
import android.os.Parcelable;
import com.kwad.sdk.utils.C15571az;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.d.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14271b implements Parcelable {
    public static final Parcelable.Creator<C14271b> CREATOR = new Parcelable.Creator<C14271b>() { // from class: com.kwad.framework.filedownloader.d.b.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ C14271b createFromParcel(Parcel parcel) {
            return m65714d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ C14271b[] newArray(int i) {
            return m65713cU(i);
        }

        /* JADX INFO: renamed from: d */
        private static C14271b m65714d(Parcel parcel) {
            return new C14271b(parcel);
        }

        /* JADX INFO: renamed from: cU */
        private static C14271b[] m65713cU(int i) {
            return new C14271b[i];
        }
    };
    private HashMap<String, List<String>> aCJ;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: A */
    public final void m65710A(String str, String str2) {
        C15571az.m71064hY(str);
        C15571az.m71064hY(str2);
        if (this.aCJ == null) {
            this.aCJ = new HashMap<>();
        }
        List<String> arrayList = this.aCJ.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.aCJ.put(str, arrayList);
        }
        if (arrayList.contains(str2)) {
            return;
        }
        arrayList.add(str2);
    }

    /* JADX INFO: renamed from: cf */
    public final void m65712cf(String str) {
        HashMap<String, List<String>> map = this.aCJ;
        if (map == null) {
            return;
        }
        map.remove(str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.aCJ);
    }

    /* JADX INFO: renamed from: CW */
    public final HashMap<String, List<String>> m65711CW() {
        return this.aCJ;
    }

    public C14271b() {
    }

    public C14271b(Parcel parcel) {
        this.aCJ = parcel.readHashMap(String.class.getClassLoader());
    }

    public final String toString() {
        return this.aCJ.toString();
    }
}
