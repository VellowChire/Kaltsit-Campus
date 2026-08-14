package com.beizi.fusion;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.beizi.fusion.InterfaceC6197fd;

/* JADX INFO: renamed from: com.beizi.fusion.d3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6131d3 {

    /* JADX INFO: renamed from: a */
    private final int f23400a = 50;

    /* JADX INFO: renamed from: b */
    private final Context f23401b;

    /* JADX INFO: renamed from: c */
    private final int f23402c;

    /* JADX INFO: renamed from: d */
    private InterfaceC6197fd f23403d;

    /* JADX INFO: renamed from: e */
    private final Handler f23404e;

    /* JADX INFO: renamed from: f */
    private InterfaceC6815zc f23405f;

    /* JADX INFO: renamed from: com.beizi.fusion.d3$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 50 && (C6131d3.this.f23405f instanceof C6171eg)) {
                ((C6171eg) C6131d3.this.f23405f).m21064b(InterfaceC6197fd.a.INVOKE_INTERACTIVE_TRIGGER);
            }
        }
    }

    public C6131d3(Context context, int i) {
        this.f23401b = context;
        this.f23402c = i;
        this.f23404e = new a(context.getMainLooper());
        this.f23405f = AbstractC6003ag.m19520a(context, "invoke", false);
    }

    /* JADX INFO: renamed from: b */
    public void m20531b() {
        int i = this.f23402c;
        if (i > 0) {
            this.f23404e.sendEmptyMessageDelayed(50, i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20530a(InterfaceC6197fd interfaceC6197fd) {
        this.f23403d = interfaceC6197fd;
    }

    /* JADX INFO: renamed from: a */
    public void m20529a(InterfaceC6196fc interfaceC6196fc, Object obj) {
        InterfaceC6815zc interfaceC6815zc;
        if (!(interfaceC6196fc instanceof AbstractC6305ja) || (interfaceC6815zc = this.f23405f) == null) {
            return;
        }
        interfaceC6815zc.mo24075a((Object) null);
        this.f23405f.mo21101a(obj, null);
        this.f23405f.mo21058a();
        this.f23405f.mo21062a(interfaceC6196fc);
        InterfaceC6815zc interfaceC6815zc2 = this.f23405f;
        if (interfaceC6815zc2 instanceof InterfaceC6785ya) {
            ((InterfaceC6785ya) interfaceC6815zc2).mo20438d().mo21045a(this.f23403d);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20528a() {
        InterfaceC6815zc interfaceC6815zc = this.f23405f;
        if (interfaceC6815zc instanceof C6171eg) {
            ((C6171eg) interfaceC6815zc).m21065f();
        }
    }
}
