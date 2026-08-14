package com.smartdigimkt.p1363m;

import android.content.Context;
import com.smartdigimkt.odopt.api.ATOaidBindHandler;
import com.smartdigimkt.p1369n.C18262b;
import com.smartdigimkt.p1369n.C18266d;
import com.smartdigimkt.p1369n.C18269e0;
import com.smartdigimkt.p1369n.C18279j0;
import com.smartdigimkt.p1369n.C18284m;
import com.smartdigimkt.p1369n.C18285m0;
import com.smartdigimkt.p1369n.C18291s;
import com.smartdigimkt.p1369n.C18295w;
import com.smartdigimkt.p1369n.C18298z;
import com.smartdigimkt.p1369n.ServiceConnectionC18264c;
import com.smartdigimkt.p1369n.ServiceConnectionC18274h;
import com.smartdigimkt.p1381p.AbstractC18425f;

/* JADX INFO: renamed from: com.smartdigimkt.m.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18196c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC18194a f67614a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f67615b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f67616c;

    public RunnableC18196c(InterfaceC18194a interfaceC18194a, Context context, String str) {
        this.f67614a = interfaceC18194a;
        this.f67615b = context;
        this.f67616c = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x009e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        C18195b c18195b = new C18195b(this);
        try {
            switch (this.f67616c) {
                case "ASUS":
                    new C18262b(this.f67615b).m77313a(c18195b);
                    break;
                case "OPPO":
                case "ONEPLUS":
                case "REALME":
                    if (!new C18298z(this.f67615b).m77334a(c18195b)) {
                        new C18269e0(this.f67615b).m77317a(c18195b);
                        break;
                    }
                    break;
                case "HUAWEI":
                    new C18284m(this.f67615b).m77325a(c18195b);
                    break;
                case "SAMSUNG":
                    new C18279j0(this.f67615b).m77322a(c18195b);
                    break;
                case "LENOVO":
                case "MOTOLORA":
                    new C18285m0(this.f67615b).m77326a(c18195b);
                    break;
                case "MEIZU":
                    new C18295w(this.f67615b).m77330a(c18195b);
                    break;
                case "FREEME":
                    new ServiceConnectionC18274h(this.f67615b).m77319a(c18195b);
                    break;
                case "COOLPAD":
                    new ServiceConnectionC18264c(this.f67615b).m77314a(c18195b);
                    break;
                case "COOLSEA":
                    new C18266d(this.f67615b).m77315a(c18195b);
                    break;
                case "HONOR":
                    new C18291s(this.f67615b).m77329a(c18195b);
                    break;
                default:
                    ATOaidBindHandler.handleInitOaidBind(this.f67615b, this.f67614a);
                    break;
            }
        } catch (Throwable th) {
            AbstractC18425f.m77407a(5, th.getMessage());
            InterfaceC18194a interfaceC18194a = this.f67614a;
            if (interfaceC18194a != null) {
                interfaceC18194a.mo77269a(th.getMessage());
            }
        }
    }
}
