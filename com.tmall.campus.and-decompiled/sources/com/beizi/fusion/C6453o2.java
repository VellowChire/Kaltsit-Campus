package com.beizi.fusion;

import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseAdCommon;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseAdEventLog;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseSimpleLog;
import com.beizi.fusion.asnp.common.analyse2.base.model.init.AnalyseEventModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.beizi.fusion.o2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6453o2 {

    /* JADX INFO: renamed from: a */
    private final String f25521a;

    /* JADX INFO: renamed from: b */
    private final String f25522b;

    /* JADX INFO: renamed from: c */
    private final String f25523c;

    /* JADX INFO: renamed from: d */
    private AnalyseEventModel f25524d;

    /* JADX INFO: renamed from: e */
    private C6453o2 f25525e;

    /* JADX INFO: renamed from: f */
    private b f25526f;

    /* JADX INFO: renamed from: g */
    private c f25527g;

    /* JADX INFO: renamed from: h */
    private final d f25528h = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.o2$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements d {
        public a() {
        }

        @Override // com.beizi.fusion.C6453o2.d
        /* JADX INFO: renamed from: a */
        public void mo23467a(List list) {
            C6453o2 c6453o2 = C6453o2.this;
            c6453o2.m23458a(list, c6453o2.f25524d, C6453o2.this.f25521a, C6453o2.this.f25522b);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.o2$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class b extends CopyOnWriteArrayList {

        /* JADX INFO: renamed from: a */
        private final int f25530a;

        /* JADX INFO: renamed from: b */
        private final a f25531b;

        /* JADX INFO: renamed from: c */
        private d f25532c;

        /* JADX INFO: renamed from: com.beizi.fusion.o2$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractC6573sb {
            public a(long j) {
                super(j);
            }

            @Override // com.beizi.fusion.AbstractC6573sb
            /* JADX INFO: renamed from: b */
            public void mo23473b() {
                synchronized (b.this) {
                    b.this.m23471b();
                }
            }
        }

        public b(int i, long j) {
            this.f25530a = i <= 0 ? 1 : i;
            this.f25531b = new a(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m23471b() {
            this.f25531b.m24478a();
            m23470a(m23468a());
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public boolean add(Object obj) {
            boolean zAdd;
            synchronized (this) {
                try {
                    zAdd = super.add(obj);
                    if (zAdd && size() == 1) {
                        this.f25531b.m24479c();
                    }
                    if (zAdd && size() == this.f25530a) {
                        m23471b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zAdd;
        }

        /* JADX INFO: renamed from: a */
        public void m23472a(d dVar) {
            this.f25532c = dVar;
        }

        /* JADX INFO: renamed from: a */
        private void m23470a(List list) {
            d dVar = this.f25532c;
            if (dVar != null) {
                dVar.mo23467a(list);
            }
        }

        /* JADX INFO: renamed from: a */
        private List m23468a() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this);
                clear();
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.o2$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo23474a(List list, AnalyseEventModel analyseEventModel, String str, String str2);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.o2$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo23467a(List list);
    }

    public C6453o2(String str, String str2, String str3) {
        this.f25521a = str;
        this.f25522b = str2;
        this.f25523c = str3;
    }

    /* JADX INFO: renamed from: d */
    public void m23466d(C6453o2 c6453o2) {
        this.f25525e = c6453o2;
    }

    /* JADX INFO: renamed from: b */
    private void m23461b(AnalyseSimpleLog analyseSimpleLog) {
        C6453o2 c6453o2 = this.f25525e;
        if (c6453o2 != null) {
            c6453o2.m23465c(analyseSimpleLog);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m23465c(AnalyseSimpleLog analyseSimpleLog) {
        this.f25526f.m23472a(this.f25528h);
        if (!m23459a(analyseSimpleLog)) {
            m23461b(analyseSimpleLog);
            return;
        }
        if (analyseSimpleLog != null) {
            analyseSimpleLog.m20013a(this.f25524d.m20016c() + "");
        }
        this.f25526f.add(analyseSimpleLog);
    }

    /* JADX INFO: renamed from: a */
    public void m23464a(c cVar) {
        this.f25527g = cVar;
    }

    /* JADX INFO: renamed from: a */
    public void m23463a(AnalyseEventModel analyseEventModel) {
        long j;
        this.f25524d = analyseEventModel;
        try {
            j = Long.parseLong(analyseEventModel.m20017d());
        } catch (NumberFormatException unused) {
            j = 0;
        }
        this.f25526f = new b(analyseEventModel.getCount(), j);
    }

    /* JADX INFO: renamed from: a */
    private boolean m23459a(AnalyseSimpleLog analyseSimpleLog) {
        AnalyseAdCommon analyseAdCommonM20003b;
        AnalyseEventModel analyseEventModel = this.f25524d;
        if (analyseEventModel == null || analyseEventModel.m20015b() == null || this.f25524d.m20015b().isEmpty() || !this.f25524d.m20015b().contains(analyseSimpleLog.getEventCode())) {
            return false;
        }
        int iM20016c = this.f25524d.m20016c();
        String strM20000b = this.f25523c;
        if ((analyseSimpleLog instanceof AnalyseAdEventLog) && (analyseAdCommonM20003b = ((AnalyseAdEventLog) analyseSimpleLog).m20003b()) != null) {
            strM20000b = analyseAdCommonM20003b.m20000b();
        }
        return AbstractC6500pl.m23799a(iM20016c, strM20000b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23458a(List list, AnalyseEventModel analyseEventModel, String str, String str2) {
        c cVar = this.f25527g;
        if (cVar != null) {
            cVar.mo23474a(list, analyseEventModel, str, str2);
        }
    }
}
