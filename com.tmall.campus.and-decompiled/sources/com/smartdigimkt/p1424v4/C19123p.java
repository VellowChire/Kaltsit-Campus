package com.smartdigimkt.p1424v4;

import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.sdk.api.AdError;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.v4.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C19123p implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final String f70438a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18021b f70439b;

    /* JADX INFO: renamed from: c */
    public final Map f70440c;

    public C19123p(String str, C19122o c19122o, ConcurrentHashMap concurrentHashMap) {
        this.f70438a = str;
        this.f70439b = c19122o;
        this.f70440c = concurrentHashMap;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
        InterfaceC18021b interfaceC18021b = this.f70439b;
        if (interfaceC18021b != null) {
            interfaceC18021b.mo76494a(i);
        }
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        InterfaceC18021b interfaceC18021b = this.f70439b;
        if (interfaceC18021b != null) {
            interfaceC18021b.mo76495a(i, obj);
        }
        Map map = this.f70440c;
        if (map != null) {
            map.remove(this.f70438a);
        }
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        InterfaceC18021b interfaceC18021b = this.f70439b;
        if (interfaceC18021b != null) {
            interfaceC18021b.mo76496a(i, str, adError);
        }
        Map map = this.f70440c;
        if (map != null) {
            map.remove(this.f70438a);
        }
    }
}
