package com.amap.api.col.p0933l;

import android.content.Context;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.util.Hashtable;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: renamed from: com.amap.api.col.3l.cr */
/* JADX INFO: compiled from: CustomStyleRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3876cr extends AbstractC3936ey<String, a> {

    /* JADX INFO: renamed from: f */
    public String f6150f;

    /* JADX INFO: renamed from: g */
    public String f6151g;

    /* JADX INFO: renamed from: h */
    public String f6152h;

    /* JADX INFO: renamed from: i */
    public final String f6153i;

    /* JADX INFO: renamed from: j */
    public boolean f6154j;

    /* JADX INFO: renamed from: k */
    public String f6155k;

    /* JADX INFO: renamed from: com.amap.api.col.3l.cr$a */
    /* JADX INFO: compiled from: CustomStyleRequest.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public byte[] f6156a;

        /* JADX INFO: renamed from: b */
        public int f6157b = -1;

        /* JADX INFO: renamed from: c */
        public String f6158c = null;

        /* JADX INFO: renamed from: d */
        public boolean f6159d = false;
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

    public C3876cr(Context context, String str) {
        super(context, str);
        this.f6151g = "1.0";
        this.f6152h = "0";
        this.f6153i = "lastModified";
        this.f6154j = false;
        this.f6155k = null;
        ((AbstractC3936ey) this).f6618d = "/map/styles";
        ((AbstractC3936ey) this).f6619e = true;
    }

    public C3876cr(Context context, String str, boolean z) {
        super(context, str);
        this.f6151g = "1.0";
        this.f6152h = "0";
        this.f6153i = "lastModified";
        this.f6155k = null;
        this.f6154j = z;
        if (z) {
            ((AbstractC3936ey) this).f6618d = "/sdk/map/styles";
            this.isPostFlag = false;
        } else {
            ((AbstractC3936ey) this).f6618d = "/map/styles";
        }
        ((AbstractC3936ey) this).f6619e = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m3689b(String str) {
        this.f6155k = str;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3936ey
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a mo3684a(C4021ib c4021ib) throws C3935ex {
        List<String> list;
        if (c4021ib == null) {
            return null;
        }
        a aVarMo3686a = mo3686a(c4021ib.f7381a);
        aVarMo3686a.f6159d = aVarMo3686a.f6156a != null;
        Map<String, List<String>> map = c4021ib.f7382b;
        if (map == null || !map.containsKey("lastModified") || (list = c4021ib.f7382b.get("lastModified")) == null || list.size() <= 0) {
            return aVarMo3686a;
        }
        aVarMo3686a.f6158c = list.get(0);
        return aVarMo3686a;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3936ey
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a mo3686a(byte[] bArr) throws C3935ex {
        a aVar = new a();
        aVar.f6156a = bArr;
        if (this.f6154j && bArr != null) {
            if (bArr.length == 0) {
                aVar.f6156a = null;
            } else if (bArr.length <= 1024) {
                try {
                    if (new String(bArr, SymbolExpUtil.CHARSET_UTF8).contains("errcode")) {
                        aVar.f6156a = null;
                    }
                } catch (Exception e) {
                    C3987gv.m4789b(e, "CustomStyleRequest", "loadData");
                }
            }
        }
        return aVar;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3936ey, com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getRequestHead() {
        C3956fr c3956frM3941a = C3908dx.m3941a();
        String strM4507b = c3956frM3941a != null ? c3956frM3941a.m4507b() : null;
        Hashtable hashtable = new Hashtable(16);
        hashtable.put(RequestParamsUtils.USER_AGENT_KEY, C4112w.f7978c);
        hashtable.put("Accept-Encoding", "gzip");
        hashtable.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", strM4507b, "3dmap"));
        hashtable.put("x-INFO", C3947fi.m4360a(((AbstractC3936ey) this).f6617c));
        hashtable.put("key", C3945fg.m4293f(((AbstractC3936ey) this).f6617c));
        hashtable.put("logversion", XStateConstants.VALUE_SSR_PV);
        return hashtable;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3887db, com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getParams() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", C3945fg.m4293f(((AbstractC3936ey) this).f6617c));
        if (!this.f6154j) {
            hashtable.put("output", "bin");
        } else {
            hashtable.put("sdkType", this.f6155k);
        }
        hashtable.put("styleid", this.f6150f);
        hashtable.put("protocol", this.f6151g);
        hashtable.put("ispublic", "1");
        hashtable.put("lastModified", this.f6152h);
        String strM4359a = C3947fi.m4359a();
        String strM4361a = C3947fi.m4361a(((AbstractC3936ey) this).f6617c, strM4359a, C3957fs.m4540b(hashtable));
        hashtable.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM4359a);
        hashtable.put("scode", strM4361a);
        return hashtable;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getURL() {
        return "http://restsdk.amap.com/v4" + ((AbstractC3936ey) this).f6618d;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getIPV6URL() {
        return C3908dx.m3947a(getURL());
    }

    /* JADX INFO: renamed from: c */
    public final void m3690c(String str) {
        this.f6150f = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m3691d(String str) {
        this.f6152h = str;
    }
}
