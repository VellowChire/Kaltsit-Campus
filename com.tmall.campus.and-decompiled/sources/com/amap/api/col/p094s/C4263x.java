package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.nearby.UploadInfo;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.s.x */
/* JADX INFO: compiled from: NearbyUpdateHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4263x extends AbstractC4143b<UploadInfo, Integer> {

    /* JADX INFO: renamed from: g */
    public Context f9026g;

    /* JADX INFO: renamed from: h */
    public UploadInfo f9027h;

    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m6769j();
    }

    public C4263x(Context context, UploadInfo uploadInfo) {
        super(context, uploadInfo);
        this.f9026g = context;
        this.f9027h = uploadInfo;
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(C4161br.m5925f(this.f9026g));
        stringBuffer.append("&userid=");
        stringBuffer.append(this.f9027h.getUserID());
        LatLonPoint point = this.f9027h.getPoint();
        int longitude = (int) (point.getLongitude() * 1000000.0d);
        int latitude = (int) (point.getLatitude() * 1000000.0d);
        stringBuffer.append("&location=");
        stringBuffer.append(longitude / 1000000.0f);
        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
        stringBuffer.append(latitude / 1000000.0f);
        stringBuffer.append("&coordtype=");
        stringBuffer.append(this.f9027h.getCoordType());
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: j */
    private static Integer m6769j() throws AMapException {
        return 0;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6607d() + "/nearby/data/create";
    }
}
