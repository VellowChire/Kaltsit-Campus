package com.ubix.ssp.p1504ad.p1509e.p1518q.p1519g;

import android.media.MediaPlayer;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23207f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractViewOnClickListenerC23359e;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23363b;
import java.io.File;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.g.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23209b extends AbstractC23206e implements InterfaceC23207f {

    /* JADX INFO: renamed from: d */
    private AbstractC23206e.a f72388d;

    /* JADX INFO: renamed from: e */
    private MediaPlayer f72389e;

    /* JADX INFO: renamed from: f */
    private int f72390f;

    /* JADX INFO: renamed from: g */
    private boolean f72391g = false;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.g.b$a */
    public class a implements InterfaceC23363b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f72392a;

        public a(int i) {
            this.f72392a = i;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23363b
        /* JADX INFO: renamed from: a */
        public void mo79463a(File file, String str, int i) {
            C23329t.m80216b("onCacheAvailable =" + i);
            C23209b.this.f72390f = i;
            if (this.f72392a > 0) {
                C23209b.this.f72388d.removeMessages(2);
                C23209b.this.f72388d.sendMessageDelayed(C23209b.this.m79417a(C23353a.m80319g(3, "请求超时")), this.f72392a);
            }
            if (100 != i || C23209b.this.f72391g) {
                return;
            }
            C23209b.this.f72391g = true;
            AbstractViewOnClickListenerC23359e.f73144c.m80424a(this);
            C23209b.this.f72388d.sendMessage(C23209b.this.m79418a(str, AbstractViewOnClickListenerC23359e.f73144c.m80426d(str)));
            try {
                if (C23209b.this.f72389e != null) {
                    C23209b.this.f72389e.reset();
                    C23209b.this.f72389e.release();
                    C23209b.this.f72389e = null;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.g.b$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f72394a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC23206e.b f72395b;

        public b(String str, AbstractC23206e.b bVar) {
            this.f72394a = str;
            this.f72395b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23209b.this.f72389e = new MediaPlayer();
                C23209b.this.f72389e.setDataSource(AbstractViewOnClickListenerC23359e.f73144c.m80426d(this.f72394a));
                C23209b.this.f72389e.prepareAsync();
            } catch (Throwable unused) {
                AbstractC23206e.b bVar = this.f72395b;
                if (bVar != null) {
                    bVar.mo78767a(C23353a.m80318f(5, "资源下载错误"));
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private File m79460d(String str) {
        return new File(C23319j.m80108f(C23312c.m80008e()), str.hashCode() + "");
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23207f
    /* JADX INFO: renamed from: a */
    public File mo79420a(String str) {
        if (m79462c(str)) {
            return m79460d(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m79461a(String str, int i, AbstractC23206e.b bVar) {
        C23329t.m80216b("download timer started :" + i + str);
        try {
            if (AbstractViewOnClickListenerC23359e.f73144c == null) {
                AbstractViewOnClickListenerC23359e.m80353a(C23312c.m80008e());
            }
            if (AbstractViewOnClickListenerC23359e.f73144c.m80427e(str)) {
                if (bVar != null) {
                    bVar.mo78766a(this, str, AbstractViewOnClickListenerC23359e.f73144c.m80426d(str), true);
                }
                C23329t.m80216b("download timer ahead return :" + i + str);
                return;
            }
            AbstractC23206e.a aVar = new AbstractC23206e.a(bVar);
            this.f72388d = aVar;
            if (i > 0) {
                aVar.sendMessageDelayed(m79417a(C23353a.m80319g(3, "请求超时")), i);
            }
            if (m79462c(str)) {
                if (bVar != null) {
                    bVar.mo78766a(this, str, m79460d(str).getAbsolutePath(), false);
                }
            } else {
                AbstractViewOnClickListenerC23359e.f73144c.m80425a(new a(i), str);
                try {
                    AbstractViewOnClickListenerC23359e.f73144c.m80423a().execute(new b(str, bVar));
                } catch (Throwable unused) {
                    if (bVar != null) {
                        bVar.mo78767a(C23353a.m80318f(5, "资源下载错误"));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            if (bVar != null) {
                bVar.mo78767a(C23353a.m80318f(5, "资源下载错误"));
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23207f
    /* JADX INFO: renamed from: a */
    public void mo79421a(String str, AbstractC23206e.b bVar) {
        m79461a(str, 10000, bVar);
    }

    /* JADX INFO: renamed from: c */
    public boolean m79462c(String str) {
        return m79460d(str).exists();
    }
}
