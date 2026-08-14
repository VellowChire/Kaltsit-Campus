package com.beizi.fusion;

import android.view.View;
import com.beizi.fusion.InterfaceC6197fd;

/* JADX INFO: renamed from: com.beizi.fusion.ed */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6168ed implements InterfaceC6757xa {

    /* JADX INFO: renamed from: a */
    private InterfaceC6197fd f23836a;

    /* JADX INFO: renamed from: b */
    private volatile boolean f23837b = false;

    /* JADX INFO: renamed from: b */
    public void m21049b() {
        synchronized (this) {
            this.f23837b = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21048a(Object obj) {
        this.f23837b = false;
    }

    @Override // com.beizi.fusion.InterfaceC6757xa
    /* JADX INFO: renamed from: a */
    public void mo21044a() {
        synchronized (this) {
            this.f23837b = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21047a(InterfaceC6813za interfaceC6813za, View view, Object obj) {
        InterfaceC6197fd interfaceC6197fd;
        synchronized (this) {
            try {
                if (this.f23837b && (interfaceC6197fd = this.f23836a) != null && (interfaceC6813za instanceof InterfaceC6197fd.a)) {
                    interfaceC6197fd.mo21185a(view, (InterfaceC6197fd.a) interfaceC6813za);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.beizi.fusion.InterfaceC6757xa
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo21045a(InterfaceC6197fd interfaceC6197fd) {
        synchronized (this) {
            this.f23836a = interfaceC6197fd;
            interfaceC6197fd.mo19479a(this);
        }
    }
}
