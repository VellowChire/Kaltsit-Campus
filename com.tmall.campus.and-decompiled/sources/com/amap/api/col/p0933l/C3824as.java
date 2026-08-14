package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.col.p0933l.C3823ar;

/* JADX INFO: renamed from: com.amap.api.col.3l.as */
/* JADX INFO: compiled from: ScaleRotateGestureDetector.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3824as extends C3823ar {

    /* JADX INFO: renamed from: com.amap.api.col.3l.as$a */
    /* JADX INFO: compiled from: ScaleRotateGestureDetector.java */
    public static abstract class a implements C3823ar.a {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo3326a(C3824as c3824as);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo3327b(C3824as c3824as);

        /* JADX INFO: renamed from: c */
        public abstract void mo3328c(C3824as c3824as);

        @Override // com.amap.api.col.p0933l.C3823ar.a
        /* JADX INFO: renamed from: a */
        public final boolean mo3322a(C3823ar c3823ar) {
            return mo3326a((C3824as) c3823ar);
        }

        @Override // com.amap.api.col.p0933l.C3823ar.a
        /* JADX INFO: renamed from: b */
        public final boolean mo3323b(C3823ar c3823ar) {
            return mo3327b((C3824as) c3823ar);
        }

        @Override // com.amap.api.col.p0933l.C3823ar.a
        /* JADX INFO: renamed from: c */
        public final void mo3324c(C3823ar c3823ar) {
            mo3328c((C3824as) c3823ar);
        }
    }

    public C3824as(Context context, a aVar) {
        super(context, aVar);
    }

    /* JADX INFO: renamed from: j */
    public final float m3325j() {
        return (float) (((Math.atan2(m3316g(), m3315f()) - Math.atan2(m3314e(), m3313d())) * 180.0d) / 3.141592653589793d);
    }
}
