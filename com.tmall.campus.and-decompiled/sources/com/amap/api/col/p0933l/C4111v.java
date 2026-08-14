package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.ali.user.mobile.rpc.ApiConstants;
import com.anythink.core.common.inner.p124b.C4691b;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.lang.ref.WeakReference;
import java.util.Hashtable;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.v */
/* JADX INFO: compiled from: AuthTerrainTask.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4111v {

    /* JADX INFO: renamed from: a */
    public Context f7959a;

    /* JADX INFO: renamed from: b */
    public WeakReference<IAMapDelegate> f7960b;

    /* JADX INFO: renamed from: c */
    public HandlerThread f7961c;

    /* JADX INFO: renamed from: d */
    public Handler f7962d;

    /* JADX INFO: renamed from: e */
    public a f7963e;

    /* JADX INFO: renamed from: f */
    public final Runnable f7964f = new Runnable() { // from class: com.amap.api.col.3l.v.1
        @Override // java.lang.Runnable
        public final void run() {
            if (C4111v.this.f7963e == null) {
                C4111v c4111v = C4111v.this;
                c4111v.f7963e = new a(c4111v.f7959a, C4111v.this);
            }
            C3906dv.m3917a().m3920a(C4111v.this.f7963e);
        }
    };

    /* JADX INFO: renamed from: g */
    public final Runnable f7965g = new Runnable() { // from class: com.amap.api.col.3l.v.2
        @Override // java.lang.Runnable
        public final void run() {
            IAMapDelegate iAMapDelegate = (IAMapDelegate) C4111v.this.f7960b.get();
            if (iAMapDelegate != null) {
                iAMapDelegate.setTerrainAuth(false);
            }
            C3889dd.m3827a(C4111v.this.f7959a, "地形图鉴权失败，当前key没有地形图的使用权限，地形图，将不会呈现！");
        }
    };

    public C4111v(Context context, IAMapDelegate iAMapDelegate) {
        this.f7959a = context.getApplicationContext();
        this.f7960b = new WeakReference<>(iAMapDelegate);
        m5606b();
    }

    /* JADX INFO: renamed from: b */
    public final void m5606b() {
        if (this.f7961c == null) {
            HandlerThread handlerThread = new HandlerThread("terrain_auth");
            this.f7961c = handlerThread;
            handlerThread.start();
            this.f7962d = new Handler(this.f7961c.getLooper());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5607c() {
        Handler handler = this.f7962d;
        if (handler != null) {
            handler.postDelayed(this.f7965g, 1000L);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5605a(long j) {
        Handler handler = this.f7962d;
        if (handler != null) {
            handler.postDelayed(this.f7964f, j);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5604a() {
        Handler handler = this.f7962d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f7962d = null;
        }
        HandlerThread handlerThread = this.f7961c;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f7961c = null;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.v$a */
    /* JADX INFO: compiled from: AuthTerrainTask.java */
    public static class a extends AbstractRunnableC4048jb {

        /* JADX INFO: renamed from: a */
        public Context f7968a;

        /* JADX INFO: renamed from: b */
        public C4111v f7969b;

        /* JADX INFO: renamed from: c */
        public b f7970c;

        public a(Context context, C4111v c4111v) {
            this.f7968a = context;
            this.f7969b = c4111v;
            this.f7970c = new b(context, "");
        }

        @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
        public final void runTask() {
            try {
                c cVarM4227d = this.f7970c.m4227d();
                if (cVarM4227d == null) {
                    this.f7969b.m5605a(30000L);
                } else {
                    if (cVarM4227d.f7975d) {
                        return;
                    }
                    this.f7969b.m5607c();
                }
            } catch (C3935ex e) {
                e.printStackTrace();
                this.f7969b.m5605a(30000L);
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.v$c */
    /* JADX INFO: compiled from: AuthTerrainTask.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public String f7972a;

        /* JADX INFO: renamed from: b */
        public String f7973b;

        /* JADX INFO: renamed from: c */
        public String f7974c;

        /* JADX INFO: renamed from: d */
        public boolean f7975d;

        public c() {
            this.f7975d = false;
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.v$b */
    /* JADX INFO: compiled from: AuthTerrainTask.java */
    public static class b extends AbstractC3936ey<String, c> {

        /* JADX INFO: renamed from: f */
        public boolean f7971f;

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final boolean isSupportIPV6() {
            return true;
        }

        @Override // com.amap.api.col.p0933l.AbstractC3936ey
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ c mo3685a(String str) throws C3935ex {
            return m5608b(str);
        }

        @Override // com.amap.api.col.p0933l.AbstractC3936ey
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ c mo3686a(byte[] bArr) throws C3935ex {
            return m5609b(bArr);
        }

        public b(Context context, String str) {
            super(context, str);
            ((AbstractC3936ey) this).f6618d = "/rest/feedback/terrain";
            this.isPostFlag = false;
            this.f7971f = true;
        }

        /* JADX INFO: renamed from: b */
        public static c m5609b(byte[] bArr) throws C3935ex {
            String str;
            try {
                str = new String(bArr, SymbolExpUtil.CHARSET_UTF8);
            } catch (Exception e) {
                e.printStackTrace();
                str = null;
            }
            if (str == null || "".equals(str)) {
                return null;
            }
            return m5608b(str);
        }

        /* JADX INFO: renamed from: b */
        public static c m5608b(String str) throws C3935ex {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString(ApiConstants.ApiField.INFO);
                String strOptString2 = jSONObject.optString("infocode");
                String strOptString3 = jSONObject.optString("status");
                boolean z = false;
                z = false;
                c cVar = new c(z ? (byte) 1 : (byte) 0);
                cVar.f7972a = strOptString;
                cVar.f7973b = strOptString2;
                cVar.f7974c = strOptString3;
                if (!TextUtils.isEmpty(strOptString2) && TextUtils.equals(strOptString2, C4691b.f13847b)) {
                    z = true;
                }
                cVar.f7975d = z;
                return cVar;
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override // com.amap.api.col.p0933l.AbstractC3887db, com.amap.api.col.p0933l.AbstractC4020ia
        public final Map<String, String> getParams() {
            Hashtable hashtable = new Hashtable(16);
            hashtable.put("key", C3945fg.m4293f(((AbstractC3936ey) this).f6617c));
            if (this.f7971f) {
                hashtable.put("pname", "3dmap");
            }
            String strM4359a = C3947fi.m4359a();
            String strM4361a = C3947fi.m4361a(((AbstractC3936ey) this).f6617c, strM4359a, C3957fs.m4540b(hashtable));
            hashtable.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM4359a);
            hashtable.put("scode", strM4361a);
            return hashtable;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final String getURL() {
            return "http://restsdk.amap.com" + ((AbstractC3936ey) this).f6618d;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final String getIPV6URL() {
            return C3908dx.m3947a(getURL());
        }
    }
}
