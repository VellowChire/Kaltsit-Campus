package com.byazt.p610qo;

import android.util.SparseArray;
import com.byazt.p575oy.C9390c;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p634rp.InterfaceC9833z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qo.i */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1422, 73})
public class C9622i implements InterfaceC9833z, Function {

    /* JADX INFO: renamed from: vf */
    public InterfaceC9827vf f43221vf;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        switch (((Integer) ((SparseArray) obj).get(0)).intValue()) {
            case 1:
                return Boolean.valueOf(isCypherV4());
            case 2:
                return getAppLogUrl();
            case 3:
                return getETAppLogUrl();
            case 4:
                return getStatsUrl();
            case 5:
                return Boolean.valueOf(isMiniEventUpload());
            case 6:
                return Boolean.valueOf(isUploadEventDebugInfo());
            case 7:
                return Boolean.valueOf(getDisable4TypeEncryptFallbackStatus());
            case 8:
                return Boolean.valueOf(isOpenMonitor());
            case 9:
                return Long.valueOf(getAdEventUploadInterval());
            case 10:
                return Integer.valueOf(getAdEventUploadBatch());
            case 11:
                return Integer.valueOf(getStatsBatch());
            case 12:
                return Integer.valueOf(getAdLogExceptionBatch());
            case 13:
                return Integer.valueOf(getMaxMemoryEventCount());
            default:
                return null;
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public boolean getDisable4TypeEncryptFallbackStatus() {
        return false;
    }

    public C9622i(InterfaceC9827vf interfaceC9827vf) {
        this.f43221vf = interfaceC9827vf;
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public boolean isCypherV4() {
        return C9390c.m44357a().m52387tb();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public String getAppLogUrl() {
        return C11136po.m54492e();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public String getETAppLogUrl() {
        return C11136po.m54529pw();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public String getStatsUrl() {
        return C11136po.m54516l("/api/ad/union/sdk/stats/batch/");
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public boolean isMiniEventUpload() {
        return C9390c.m44357a().m52308jw();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public boolean isUploadEventDebugInfo() {
        return C9390c.m44357a().m52364r();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public boolean isOpenMonitor() {
        return C9390c.m44357a().m52374s();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public long getAdEventUploadInterval() {
        long jM52422xj = C9390c.m44357a().m52422xj();
        if (jM52422xj < 0 || jM52422xj == 2147483647L) {
            return 5000L;
        }
        return jM52422xj;
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public int getAdEventUploadBatch() {
        int iM52350po = C9390c.m44357a().m52350po();
        if (iM52350po < 0 || iM52350po == Integer.MAX_VALUE) {
            return 10;
        }
        return iM52350po;
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public int getStatsBatch() {
        return C9390c.m44357a().m52257f();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public int getAdLogExceptionBatch() {
        int iM52223b = C9390c.m44357a().m52223b();
        if (iM52223b <= 0 || iM52223b == Integer.MAX_VALUE) {
            return 100;
        }
        return iM52223b;
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public int getMaxMemoryEventCount() {
        return C9390c.m44357a().m52323m();
    }
}
