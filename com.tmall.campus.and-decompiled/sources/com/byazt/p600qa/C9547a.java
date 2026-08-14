package com.byazt.p600qa;

import com.byazt.p479kg.InterfaceC8606t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qa.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 50, 63})
public class C9547a implements InterfaceC8606t {

    /* JADX INFO: renamed from: vf */
    public static volatile C9547a f42874vf;

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArraySet<InterfaceC8606t> f42875a = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: vf */
    public static C9547a m45779vf() {
        if (f42874vf == null) {
            synchronized (C9547a.class) {
                try {
                    if (f42874vf == null) {
                        f42874vf = new C9547a();
                    }
                } finally {
                }
            }
        }
        return f42874vf;
    }

    private C9547a() {
    }

    @Override // com.byazt.p479kg.InterfaceC8606t
    /* JADX INFO: renamed from: vf */
    public void mo39827vf(String str, String str2, String str3) {
        Iterator<InterfaceC8606t> it = this.f42875a.iterator();
        while (it.hasNext()) {
            it.next().mo39827vf(str, str2, str3);
        }
    }

    @Override // com.byazt.p479kg.InterfaceC8606t
    /* JADX INFO: renamed from: vf */
    public void mo39828vf(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Iterator<InterfaceC8606t> it = this.f42875a.iterator();
        while (it.hasNext()) {
            it.next().mo39828vf(z, str, str2, str3, str4, str5, str6);
        }
    }

    @Override // com.byazt.p479kg.InterfaceC8606t
    /* JADX INFO: renamed from: vf */
    public void mo39829vf(boolean z, JSONObject jSONObject) {
        Iterator<InterfaceC8606t> it = this.f42875a.iterator();
        while (it.hasNext()) {
            it.next().mo39829vf(z, jSONObject);
        }
    }

    @Override // com.byazt.p479kg.InterfaceC8606t
    /* JADX INFO: renamed from: a */
    public void mo39826a(boolean z, JSONObject jSONObject) {
        Iterator<InterfaceC8606t> it = this.f42875a.iterator();
        while (it.hasNext()) {
            it.next().mo39826a(z, jSONObject);
        }
    }
}
