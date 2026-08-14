package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.services.core.AMapException;

/* JADX INFO: renamed from: com.amap.api.col.s.v */
/* JADX INFO: compiled from: NearbyDeleteHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4261v extends AbstractC4143b<String, Integer> {

    /* JADX INFO: renamed from: g */
    public Context f9022g;

    /* JADX INFO: renamed from: h */
    public String f9023h;

    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m6767j();
    }

    public C4261v(Context context, String str) {
        super(context, str);
        this.f9022g = context;
        this.f9023h = str;
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(C4161br.m5925f(this.f9022g));
        stringBuffer.append("&userid=");
        stringBuffer.append(this.f9023h);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: j */
    public static Integer m6767j() throws AMapException {
        return 0;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6607d() + "/nearby/data/delete";
    }
}
