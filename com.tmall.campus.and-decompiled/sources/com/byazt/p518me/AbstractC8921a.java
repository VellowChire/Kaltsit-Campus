package com.byazt.p518me;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.me.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 955, 63})
public abstract class AbstractC8921a {

    /* JADX INFO: renamed from: a */
    public DataSetObserver f39562a;

    /* JADX INFO: renamed from: vf */
    public final DataSetObservable f39563vf = new DataSetObservable();

    /* JADX INFO: renamed from: a */
    public Parcelable m41663a() {
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public float mo41665vf(int i) {
        return 1.0f;
    }

    /* JADX INFO: renamed from: vf */
    public abstract int mo41666vf();

    /* JADX INFO: renamed from: vf */
    public int mo41667vf(Object obj) {
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo41673vf(View view, Object obj);

    /* JADX INFO: renamed from: vf */
    public Object mo41669vf(ViewGroup viewGroup, int i) {
        return m41668vf((View) viewGroup, i);
    }

    /* JADX INFO: renamed from: vf */
    public void mo41672vf(ViewGroup viewGroup, int i, Object obj) {
        m41671vf((View) viewGroup, i, obj);
    }

    @Deprecated
    /* JADX INFO: renamed from: vf */
    public Object m41668vf(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    /* JADX INFO: renamed from: vf */
    public void m41671vf(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* JADX INFO: renamed from: t */
    public void m41664t() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.f39562a;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f39563vf.notifyChanged();
    }

    /* JADX INFO: renamed from: vf */
    public void m41670vf(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f39562a = dataSetObserver;
        }
    }
}
