package com.amap.api.col.p0933l;

import com.amap.api.col.p0933l.AbstractC4020ia;
import com.amap.api.col.p0933l.C3953fo;
import com.amap.api.maps.MapsInitializer;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.db */
/* JADX INFO: compiled from: AbstractAMapRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3887db extends AbstractC4020ia {
    protected boolean isPostFlag = true;

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public Map<String, String> getParams() {
        return null;
    }

    public C4021ib makeHttpRequestNeedHeader() throws C3944ff {
        if (C3807ab.f5798a != null && C3953fo.m4472a(C3807ab.f5798a, C3908dx.m3941a()).f6884a != C3953fo.c.SuccessCode) {
            return null;
        }
        setHttpProtocol(MapsInitializer.getProtocol() == 1 ? AbstractC4020ia.c.HTTP : AbstractC4020ia.c.HTTPS);
        C4018hz.m5052c();
        if (this.isPostFlag) {
            return C4012ht.m4966a(this);
        }
        return C4018hz.m5054e(this);
    }

    public byte[] makeHttpRequest() throws C3944ff {
        C4021ib c4021ibMakeHttpRequestNeedHeader = makeHttpRequestNeedHeader();
        if (c4021ibMakeHttpRequestNeedHeader != null) {
            return c4021ibMakeHttpRequestNeedHeader.f7381a;
        }
        return null;
    }

    public byte[] makeHttpRequestWithInterrupted() throws C3944ff {
        setDegradeAbility(AbstractC4020ia.a.INTERRUPT_IO);
        return makeHttpRequest();
    }
}
