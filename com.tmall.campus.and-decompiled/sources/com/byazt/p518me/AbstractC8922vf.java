package com.byazt.p518me;

import android.os.Parcel;
import android.os.Parcelable;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.me.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 955, 16})
public abstract class AbstractC8922vf implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final Parcelable f39565a;

    /* JADX INFO: renamed from: vf */
    public static final AbstractC8922vf f39564vf = new AbstractC8922vf() { // from class: com.byazt.me.vf.1
    };
    public static final Parcelable.Creator<AbstractC8922vf> CREATOR = new Parcelable.ClassLoaderCreator<AbstractC8922vf>() { // from class: com.byazt.me.vf.2
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public AbstractC8922vf createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public AbstractC8922vf createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) != null) {
                throw new IllegalStateException("superState must be null");
            }
            return AbstractC8922vf.f39564vf;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public AbstractC8922vf[] newArray(int i) {
            return new AbstractC8922vf[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private AbstractC8922vf() {
        this.f39565a = null;
    }

    public AbstractC8922vf(Parcelable parcelable) {
        if (parcelable == null) {
            throw new IllegalArgumentException("superState must not be null");
        }
        this.f39565a = parcelable == f39564vf ? null : parcelable;
    }

    public AbstractC8922vf(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f39565a = parcelable == null ? f39564vf : parcelable;
    }

    /* JADX INFO: renamed from: vf */
    public final Parcelable m41674vf() {
        return this.f39565a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f39565a, i);
    }
}
