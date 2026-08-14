package com.huawei.hms.hatool;

import com.anythink.core.common.p120g.C4598c;
import java.util.Calendar;
import java.util.UUID;

/* JADX INFO: renamed from: com.huawei.hms.hatool.f0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12627f0 {

    /* JADX INFO: renamed from: a */
    public long f53291a = C4598c.f12292a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f53292b = false;

    /* JADX INFO: renamed from: c */
    public a f53293c = null;

    /* JADX INFO: renamed from: com.huawei.hms.hatool.f0$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public String f53294a = UUID.randomUUID().toString().replace("-", "");

        /* JADX INFO: renamed from: b */
        public boolean f53295b;

        /* JADX INFO: renamed from: c */
        public long f53296c;

        public a(long j) {
            this.f53294a += "_" + j;
            this.f53296c = j;
            this.f53295b = true;
            C12627f0.this.f53292b = false;
        }

        /* JADX INFO: renamed from: a */
        public void m56787a(long j) {
            if (C12627f0.this.f53292b) {
                C12627f0.this.f53292b = false;
                m56789b(j);
            } else if (m56790b(this.f53296c, j) || m56788a(this.f53296c, j)) {
                m56789b(j);
            } else {
                this.f53296c = j;
                this.f53295b = false;
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m56788a(long j, long j2) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j2);
            return (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) ? false : true;
        }

        /* JADX INFO: renamed from: b */
        public final void m56789b(long j) {
            C12672y.m57055c("hmsSdk", "getNewSession() session is flush!");
            String string = UUID.randomUUID().toString();
            this.f53294a = string;
            this.f53294a = string.replace("-", "");
            this.f53294a += "_" + j;
            this.f53296c = j;
            this.f53295b = true;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m56790b(long j, long j2) {
            return j2 - j >= C12627f0.this.f53291a;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m56784a() {
        a aVar = this.f53293c;
        if (aVar != null) {
            return aVar.f53294a;
        }
        C12672y.m57060f("hmsSdk", "getSessionName(): session not prepared. onEvent() must be called first.");
        return "";
    }

    /* JADX INFO: renamed from: a */
    public void m56785a(long j) {
        a aVar = this.f53293c;
        if (aVar != null) {
            aVar.m56787a(j);
        } else {
            C12672y.m57055c("hmsSdk", "Session is first flush");
            this.f53293c = new a(j);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m56786b() {
        a aVar = this.f53293c;
        if (aVar != null) {
            return aVar.f53295b;
        }
        C12672y.m57060f("hmsSdk", "isFirstEvent(): session not prepared. onEvent() must be called first.");
        return false;
    }
}
