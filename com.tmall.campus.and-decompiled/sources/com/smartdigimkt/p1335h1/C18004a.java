package com.smartdigimkt.p1335h1;

import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1359l1.AbstractC18165b;
import com.smartdigimkt.p1359l1.AbstractC18167d;
import com.smartdigimkt.p1359l1.C18168e;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1359l1.InterfaceC18170g;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.h1.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18004a extends AbstractC18167d {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f66572d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18006c f66573e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18004a(C18006c c18006c, Map map, String str, String str2) {
        super(str, map);
        this.f66573e = c18006c;
        this.f66572d = str2;
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: a */
    public final void mo77010a() {
        if (!this.f67554c) {
            this.f67554c = true;
            Map map = this.f67552a;
            if (map != null) {
                map.put(C4522b.b.f10979a, Integer.valueOf(this.f67553b));
            }
        }
        InterfaceC18164a interfaceC18164a = this.f66573e.f66578c;
        if (interfaceC18164a != null) {
            interfaceC18164a.onAdClosed();
        }
        C18168e c18168e = AbstractC18165b.f67549a;
        c18168e.f67555a.remove(this.f66572d);
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: b */
    public final void mo77015b(C18183t c18183t) {
        InterfaceC18164a interfaceC18164a = this.f66573e.f66578c;
        if (interfaceC18164a != null) {
            interfaceC18164a.onAdShow(c18183t);
        }
        this.f66573e.f66576a = null;
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: c */
    public final void mo77016c() {
        InterfaceC18164a interfaceC18164a = this.f66573e.f66578c;
        if (interfaceC18164a == null || !(interfaceC18164a instanceof InterfaceC18170g)) {
            return;
        }
        ((InterfaceC18170g) interfaceC18164a).onVideoAdPlayEnd();
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: d */
    public final void mo77017d() {
        InterfaceC18164a interfaceC18164a = this.f66573e.f66578c;
        if (interfaceC18164a == null || !(interfaceC18164a instanceof InterfaceC18170g)) {
            return;
        }
        ((InterfaceC18170g) interfaceC18164a).onVideoAdPlayStart();
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: b */
    public final void mo77014b() {
        InterfaceC18164a interfaceC18164a = this.f66573e.f66578c;
        if (interfaceC18164a == null || !(interfaceC18164a instanceof InterfaceC18170g)) {
            return;
        }
        ((InterfaceC18170g) interfaceC18164a).onRewarded();
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: a */
    public final void mo77011a(C17633f c17633f) {
        InterfaceC18164a interfaceC18164a = this.f66573e.f66578c;
        if (interfaceC18164a != null) {
            interfaceC18164a.onShowFailed(c17633f);
        }
        this.f66573e.f66576a = null;
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: a */
    public final void mo77012a(C18183t c18183t) {
        InterfaceC18164a interfaceC18164a = this.f66573e.f66578c;
        if (interfaceC18164a != null) {
            interfaceC18164a.onAdClick(c18183t);
        }
    }

    @Override // com.smartdigimkt.p1359l1.AbstractC18167d
    /* JADX INFO: renamed from: a */
    public final void mo77013a(boolean z) {
        InterfaceC18164a interfaceC18164a = this.f66573e.f66578c;
        if (interfaceC18164a != null) {
            interfaceC18164a.onDeeplinkCallback(z);
        }
    }
}
