package com.smartdigimkt.p1327g;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.alibaba.wireless.security.SecExceptionCode;
import com.smartdigimkt.p1321f.C17839u;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1345j.AbstractC18088b;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: renamed from: com.smartdigimkt.g.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C17890p implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17874b0 f66125a;

    /* JADX INFO: renamed from: b */
    public volatile HandlerThread f66126b;

    /* JADX INFO: renamed from: c */
    public Handler f66127c;

    /* JADX INFO: renamed from: d */
    public final List f66128d = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: e */
    public final Map f66129e = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: f */
    public int f66130f;

    public C17890p(InterfaceC17874b0 interfaceC17874b0) {
        this.f66125a = interfaceC17874b0;
    }

    /* JADX INFO: renamed from: a */
    public final void m76854a(C17892r c17892r, int i) {
        InterfaceC17874b0 interfaceC17874b0;
        AbstractC18075d abstractC18075d;
        if (c17892r == null || (interfaceC17874b0 = this.f66125a) == null) {
            return;
        }
        c17892r.f66162y = i;
        AbstractC18074c abstractC18074c = c17892r.f66147j;
        if (abstractC18074c == null || (abstractC18075d = abstractC18074c.f66791w) == null || abstractC18075d.f66799B0 == 1) {
            ((C17839u) interfaceC17874b0).m76806a(c17892r);
        } else if (C19229g.m78213f().f70877l) {
            ((C17839u) this.f66125a).m76806a(c17892r);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            int i = message.what;
            Object obj = message.obj;
            if (obj instanceof C17892r) {
                C17892r c17892r = (C17892r) obj;
                String str = c17892r.f66152o;
                List list = this.f66128d;
                if (list != null) {
                    if (list.contains(str)) {
                        return false;
                    }
                    this.f66128d.add(str);
                }
                m76854a(c17892r, i);
                List list2 = (List) this.f66129e.get(Integer.valueOf(i));
                if (list2 != null) {
                    list2.remove(c17892r);
                    this.f66129e.put(Integer.valueOf(i), list2);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m76855a(ArrayList arrayList) {
        InterfaceC17874b0 interfaceC17874b0;
        List list;
        Context contextM78225d = C19229g.m78213f().m78225d();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            C17892r c17892r = (C17892r) arrayList.get(i);
            if (!AbstractC18088b.m77173b(contextM78225d, c17892r.f66142e) && (interfaceC17874b0 = this.f66125a) != null) {
                if (((C17839u) interfaceC17874b0).m76809a(c17892r.f66152o) && ((list = this.f66128d) == null || !list.contains(c17892r.f66152o))) {
                    arrayList2.add(c17892r);
                }
            }
        }
        arrayList2.size();
        if (arrayList2.size() == 0) {
            return;
        }
        this.f66129e.put(3, arrayList2);
        if (this.f66126b == null) {
            synchronized (C17890p.class) {
                try {
                    if (this.f66126b == null) {
                        this.f66126b = new HandlerThread("sdm_apk_installer");
                        this.f66126b.start();
                        this.f66127c = new Handler(this.f66126b.getLooper(), this);
                    }
                } catch (Throwable th) {
                    th.getMessage();
                } finally {
                }
            }
        }
        this.f66130f = (new Random().nextInt(SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH) + 60) * 1000;
        Handler handler = this.f66127c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            Message messageObtainMessage = this.f66127c.obtainMessage(3);
            messageObtainMessage.obj = arrayList2.get(0);
            this.f66127c.sendMessageDelayed(messageObtainMessage, this.f66130f);
        }
    }
}
