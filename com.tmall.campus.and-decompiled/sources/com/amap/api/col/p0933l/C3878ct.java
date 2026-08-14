package com.amap.api.col.p0933l;

import android.content.Context;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.ct */
/* JADX INFO: compiled from: CustomStyleTextureRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3878ct extends AbstractC3936ey<String, a> {

    /* JADX INFO: renamed from: com.amap.api.col.3l.ct$a */
    /* JADX INFO: compiled from: CustomStyleTextureRequest.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public byte[] f6168a;

        /* JADX INFO: renamed from: b */
        public int f6169b = -1;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3936ey
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ a mo3685a(String str) throws C3935ex {
        return null;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final boolean isSupportIPV6() {
        return true;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3936ey
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ a mo3686a(byte[] bArr) throws C3935ex {
        return m3701b(bArr);
    }

    /* JADX INFO: renamed from: b */
    public final void m3702b(String str) {
        ((AbstractC3936ey) this).f6618d = str;
    }

    public C3878ct(Context context, String str) {
        super(context, str);
        ((AbstractC3936ey) this).f6618d = "/map/styles";
    }

    /* JADX INFO: renamed from: b */
    public static a m3701b(byte[] bArr) throws C3935ex {
        a aVar = new a();
        aVar.f6168a = bArr;
        return aVar;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3887db, com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getParams() {
        HashMap map = new HashMap(16);
        map.put("key", C3945fg.m4293f(((AbstractC3936ey) this).f6617c));
        map.put("output", "bin");
        String strM4359a = C3947fi.m4359a();
        String strM4361a = C3947fi.m4361a(((AbstractC3936ey) this).f6617c, strM4359a, C3957fs.m4540b(map));
        map.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM4359a);
        map.put("scode", strM4361a);
        return map;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getURL() {
        return ((AbstractC3936ey) this).f6618d;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getIPV6URL() {
        return C3908dx.m3947a(getURL());
    }
}
