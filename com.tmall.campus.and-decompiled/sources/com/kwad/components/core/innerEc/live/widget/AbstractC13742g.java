package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.g */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13742g {

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.g$e */
    public static final class e extends AbstractC13742g {
        public final String toString() {
            return "SlowSpeed";
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.g$c */
    public static final class c extends AbstractC13742g {

        /* JADX INFO: renamed from: YZ */
        public static final c f59277YZ = new c();

        public final String toString() {
            return "NormalSpeed";
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.g$b */
    public static final class b extends AbstractC13742g {
        public final String toString() {
            return "ImmediatelySpeed";
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.g$f */
    public static final class f extends AbstractC13742g {

        /* JADX INFO: renamed from: Zd */
        private final int f59281Zd;

        /* JADX INFO: renamed from: sW */
        public final int m63855sW() {
            return this.f59281Zd;
        }

        public final String toString() {
            return "SpecificSpeed(speedPx=" + this.f59281Zd + ")";
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.g$a */
    public static final class a extends AbstractC13742g {

        /* JADX INFO: renamed from: ro */
        private final int f59276ro;

        /* JADX INFO: renamed from: sU */
        public final int m63851sU() {
            return this.f59276ro;
        }

        public final String toString() {
            return "FixedTimeSpeed(time=" + this.f59276ro + ")";
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.g$d */
    public static final class d extends AbstractC13742g {

        /* JADX INFO: renamed from: Za */
        private final List<C13747l> f59278Za;

        /* JADX INFO: renamed from: Zb */
        private volatile List<C13746k> f59279Zb;

        /* JADX INFO: renamed from: Zc */
        private volatile boolean f59280Zc;
        private final Context context;

        @Nullable
        /* JADX INFO: renamed from: sV */
        public final List<C13746k> m63854sV() {
            if (!this.f59280Zc) {
                synchronized (this) {
                    if (!this.f59280Zc) {
                        try {
                            this.f59279Zb = m63852o(this.f59278Za);
                        } catch (Exception e) {
                            C14994c.m68254i("LiveCommentScrollSpeedStrategy", "covertSegmentsToPercentDataList error" + e);
                            this.f59279Zb = null;
                        }
                        this.f59280Zc = true;
                    }
                }
            }
            return this.f59279Zb;
        }

        public final String toString() {
            return "SegmentsSpeed(segments=" + this.f59278Za + ")";
        }

        /* JADX INFO: renamed from: o */
        private List<C13746k> m63852o(@NonNull List<C13747l> list) {
            ArrayList arrayList = new ArrayList();
            Iterator<C13747l> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                i += it.next().aad;
            }
            ArrayList arrayList2 = new ArrayList();
            for (C13747l c13747l : list) {
                float f = (c13747l.aad * 1.0f) / i;
                arrayList.add(Integer.valueOf((int) (((f * 1000.0f) * 1000.0f) / C14445a.m66635a(this.context, c13747l.aae))));
                C13746k c13746k = new C13746k();
                c13746k.aac = f;
                arrayList2.add(c13746k);
            }
            Iterator it2 = arrayList.iterator();
            int iIntValue = 0;
            while (it2.hasNext()) {
                iIntValue += ((Integer) it2.next()).intValue();
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                ((C13746k) arrayList2.get(i2)).aab = (((Integer) arrayList.get(i2)).intValue() * 1.0f) / iIntValue;
            }
            C14994c.m68254i("LiveCommentScrollSpeedStrategy", "covertSegmentsToPercentDataListsegments " + list + "percentDataList" + arrayList2);
            return arrayList2;
        }

        /* JADX INFO: renamed from: bi */
        public final int m63853bi(int i) {
            try {
                Iterator<C13747l> it = this.f59278Za.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    i2 += it.next().aad;
                }
                if (i2 <= 0) {
                    return 0;
                }
                int iM66635a = 0;
                for (C13747l c13747l : this.f59278Za) {
                    iM66635a += (int) (((i * ((c13747l.aad * 1.0f) / i2)) * 1000.0f) / C14445a.m66635a(this.context, c13747l.aae));
                }
                return iM66635a;
            } catch (Exception e) {
                C14994c.m68254i("LiveCommentScrollSpeedStrategy", "SegmentsSpeed calculateScrollTime error" + e);
                return 0;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static boolean m63850n(@Nullable List<C13746k> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (C13746k c13746k : list) {
            if (c13746k.aac <= 0.0f || c13746k.aab <= 0.0f) {
                return false;
            }
        }
        return true;
    }
}
