package com.anythink.core.p212d.p214b;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p212d.p213a.C5246a;
import com.anythink.core.p212d.p213a.C5249d;
import com.anythink.core.p215e.C5267f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.d.b.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5253c implements InterfaceC5252b {

    /* JADX INFO: renamed from: a */
    private static final String f18083a = "PlacementStatRecWrapper";

    /* JADX INFO: renamed from: c */
    private final InterfaceC5252b f18085c = new C5254d();

    /* JADX INFO: renamed from: b */
    private final Handler f18084b = C5185d.m14395a().m14402a(11);

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final void mo15026a(final String str, final String str2, final int i, final ATAdRequest aTAdRequest, final C4652bx c4652bx) {
        m15029a(new Runnable() { // from class: com.anythink.core.d.b.c.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C5253c.this.f18085c != null) {
                    C5253c.this.f18085c.mo15026a(str, str2, i, aTAdRequest, c4652bx);
                }
            }
        });
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final void mo15025a(final AbstractC4651bw abstractC4651bw, final C4652bx c4652bx) {
        m15029a(new Runnable() { // from class: com.anythink.core.d.b.c.2
            @Override // java.lang.Runnable
            public final void run() {
                if (C5253c.this.f18085c != null) {
                    C5253c.this.f18085c.mo15025a(abstractC4651bw, c4652bx);
                }
            }
        });
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final List<C5246a> mo15021a(int i, String str, int i2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Log.w(f18083a, "The getStatisticsBeanList method cannot be called from the main thread.");
        }
        InterfaceC5252b interfaceC5252b = this.f18085c;
        return interfaceC5252b != null ? interfaceC5252b.mo15021a(i, str, i2) : new ArrayList();
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final JSONObject mo15022a(String str) {
        return mo15023a(str, 0);
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final JSONObject mo15023a(String str, int i) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Log.w(f18083a, "The getUserValueParams method cannot be called from the main thread.");
        }
        InterfaceC5252b interfaceC5252b = this.f18085c;
        return interfaceC5252b != null ? interfaceC5252b.mo15023a(str, i) : new JSONObject();
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final JSONObject mo15024a(String str, int i, int i2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Log.w(f18083a, "The getUserValueParams with count method cannot be called from the main thread.");
        }
        InterfaceC5252b interfaceC5252b = this.f18085c;
        return interfaceC5252b != null ? interfaceC5252b.mo15024a(str, i, i2) : new JSONObject();
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: b */
    public final void mo15027b(String str) {
        InterfaceC5252b interfaceC5252b = this.f18085c;
        if (interfaceC5252b != null) {
            interfaceC5252b.mo15027b(str);
        }
    }

    @Override // com.anythink.core.p212d.p214b.InterfaceC5252b
    /* JADX INFO: renamed from: a */
    public final C5249d mo15020a(String str, int i, C5267f c5267f) {
        InterfaceC5252b interfaceC5252b = this.f18085c;
        return interfaceC5252b != null ? interfaceC5252b.mo15020a(str, i, c5267f) : new C5249d();
    }

    /* JADX INFO: renamed from: a */
    private void m15029a(Runnable runnable) {
        Handler handler = this.f18084b;
        if (handler != null) {
            handler.post(runnable);
        }
    }
}
