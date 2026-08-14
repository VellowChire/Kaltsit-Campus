package com.vivo.push.p1582b;

import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.C23974a;

/* JADX INFO: renamed from: com.vivo.push.b.h */
/* JADX INFO: compiled from: MsgArriveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23984h extends AbstractC24057o {

    /* JADX INFO: renamed from: a */
    private String f75636a;

    public C23984h() {
        super(GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE);
    }

    public C23984h(String str) {
        this();
        this.f75636a = str;
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        c23974a.m83370a("MsgArriveCommand.MSG_TAG", this.f75636a);
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        this.f75636a = c23974a.m83366a("MsgArriveCommand.MSG_TAG");
    }
}
