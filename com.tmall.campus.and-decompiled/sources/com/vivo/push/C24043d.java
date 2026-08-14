package com.vivo.push;

import android.content.Intent;
import com.vivo.push.p1582b.C23985i;
import com.vivo.push.p1582b.C23986j;
import com.vivo.push.p1582b.C23987k;
import com.vivo.push.p1582b.C23988l;
import com.vivo.push.p1582b.C23989m;
import com.vivo.push.p1582b.C23990n;
import com.vivo.push.p1582b.C23991o;
import com.vivo.push.p1582b.C23992p;
import com.vivo.push.p1582b.C23993q;
import com.vivo.push.p1582b.C23994r;
import com.vivo.push.p1582b.C23996t;
import com.vivo.push.p1582b.C23997u;
import com.vivo.push.p1583c.AbstractC24036y;
import com.vivo.push.p1583c.C24010af;
import com.vivo.push.util.C24077o;

/* JADX INFO: renamed from: com.vivo.push.d */
/* JADX INFO: compiled from: PushClientFactory.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24043d implements IPushClientFactory {

    /* JADX INFO: renamed from: a */
    private C24010af f75718a = new C24010af();

    @Override // com.vivo.push.IPushClientFactory
    public final AbstractC24057o createReceiverCommand(Intent intent) {
        AbstractC24057o c23997u;
        AbstractC24057o c23996t;
        int intExtra = intent.getIntExtra("command", -1);
        if (intExtra < 0) {
            intExtra = intent.getIntExtra("method", -1);
        }
        if (intExtra == 20) {
            c23997u = new C23997u();
        } else if (intExtra != 2016) {
            switch (intExtra) {
                case 1:
                case 2:
                    c23996t = new C23996t(intExtra);
                    c23997u = c23996t;
                    break;
                case 3:
                    c23997u = new C23991o();
                    break;
                case 4:
                    c23997u = new C23993q();
                    break;
                case 5:
                    c23997u = new C23992p();
                    break;
                case 6:
                    c23997u = new C23994r();
                    break;
                case 7:
                    c23997u = new C23990n();
                    break;
                case 8:
                    c23997u = new C23989m();
                    break;
                case 9:
                    c23997u = new C23987k();
                    break;
                case 10:
                case 11:
                    c23996t = new C23985i(intExtra);
                    c23997u = c23996t;
                    break;
                case 12:
                    c23997u = new C23986j();
                    break;
                default:
                    c23997u = null;
                    break;
            }
        } else {
            c23997u = new C23988l();
        }
        if (c23997u != null) {
            C23974a c23974aM83364a = C23974a.m83364a(intent);
            if (c23974aM83364a == null) {
                C24077o.m83639b("PushCommand", "bundleWapper is null");
            } else {
                c23997u.m83568b(c23974aM83364a);
            }
        }
        return c23997u;
    }

    @Override // com.vivo.push.IPushClientFactory
    public final AbstractRunnableC24052l createTask(AbstractC24057o abstractC24057o) {
        return C24010af.m83442a(abstractC24057o);
    }

    @Override // com.vivo.push.IPushClientFactory
    public final AbstractC24036y createReceiveTask(AbstractC24057o abstractC24057o) {
        return C24010af.m83443b(abstractC24057o);
    }
}
