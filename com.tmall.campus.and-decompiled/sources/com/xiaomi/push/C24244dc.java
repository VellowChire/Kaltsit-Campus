package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.taobao.accs.common.Constants;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24176am;
import com.xiaomi.push.service.C24478bl;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.xiaomi.push.dc */
/* JADX INFO: loaded from: classes8.dex */
public class C24244dc {

    /* JADX INFO: renamed from: a */
    public static volatile C24244dc f76282a;

    /* JADX INFO: renamed from: a */
    public Context f76283a;

    /* JADX INFO: renamed from: a */
    public final ConcurrentLinkedQueue<b> f76284a;

    /* JADX INFO: renamed from: com.xiaomi.push.dc$a */
    public class a extends b {
        public a() {
            super();
        }

        @Override // com.xiaomi.push.C24244dc.b, com.xiaomi.push.C24176am.b
        /* JADX INFO: renamed from: b */
        public void mo84055b() {
            C24244dc.this.m84418b();
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.dc$b */
    public class b extends C24176am.b {

        /* JADX INFO: renamed from: a */
        public long f76286a = System.currentTimeMillis();

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo84421a() {
            return true;
        }

        @Override // com.xiaomi.push.C24176am.b
        /* JADX INFO: renamed from: b */
        public void mo84055b() {
        }

        /* JADX INFO: renamed from: b */
        public final boolean m84422b() {
            return System.currentTimeMillis() - this.f76286a > C5735bn.f21294e;
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.dc$c */
    public class c extends b {

        /* JADX INFO: renamed from: a */
        public int f76288a;

        /* JADX INFO: renamed from: a */
        public File f76290a;

        /* JADX INFO: renamed from: a */
        public String f76291a;

        /* JADX INFO: renamed from: a */
        public boolean f76292a;

        /* JADX INFO: renamed from: b */
        public String f76293b;

        /* JADX INFO: renamed from: b */
        public boolean f76294b;

        public c(String str, String str2, File file, boolean z) {
            super();
            this.f76291a = str;
            this.f76293b = str2;
            this.f76290a = file;
            this.f76294b = z;
        }

        @Override // com.xiaomi.push.C24244dc.b
        /* JADX INFO: renamed from: a */
        public boolean mo84421a() {
            return C24198bh.m84156e(C24244dc.this.f76283a) || (this.f76294b && C24198bh.m84153b(C24244dc.this.f76283a));
        }

        @Override // com.xiaomi.push.C24244dc.b, com.xiaomi.push.C24176am.b
        /* JADX INFO: renamed from: b */
        public void mo84055b() {
            try {
                if (m84423c()) {
                    HashMap map = new HashMap();
                    map.put("uid", C24478bl.m86183a());
                    map.put("token", this.f76293b);
                    map.put("net", C24198bh.m84144a(C24244dc.this.f76283a));
                    C24198bh.m84148a(this.f76291a, map, this.f76290a, FileSchemeHandler.SCHEME);
                }
                this.f76292a = true;
            } catch (IOException unused) {
            }
        }

        @Override // com.xiaomi.push.C24176am.b
        /* JADX INFO: renamed from: c */
        public void mo84056c() {
            if (!this.f76292a) {
                int i = this.f76288a + 1;
                this.f76288a = i;
                if (i < 3) {
                    C24244dc.this.f76284a.add(this);
                }
            }
            if (this.f76292a || this.f76288a >= 3) {
                this.f76290a.delete();
            }
            C24244dc.this.m84416a((1 << this.f76288a) * 1000);
        }

        /* JADX INFO: renamed from: c */
        public final boolean m84423c() {
            int i;
            int i2 = 0;
            SharedPreferences sharedPreferences = C24244dc.this.f76283a.getSharedPreferences("log.timestamp", 0);
            String string = sharedPreferences.getString("log.requst", "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject(string);
                jCurrentTimeMillis = jSONObject.getLong("time");
                i = jSONObject.getInt(Constants.KEY_TIMES);
            } catch (JSONException unused) {
                i = 0;
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis >= 86400000) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                if (i > 10) {
                    return false;
                }
                i2 = i;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("time", jCurrentTimeMillis);
                jSONObject2.put(Constants.KEY_TIMES, i2 + 1);
                sharedPreferences.edit().putString("log.requst", jSONObject2.toString()).commit();
            } catch (JSONException e) {
                AbstractC24090b.m83717c("JSONException on put " + e.getMessage());
            }
            return true;
        }
    }

    public C24244dc(Context context) {
        ConcurrentLinkedQueue<b> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        this.f76284a = concurrentLinkedQueue;
        this.f76283a = context;
        concurrentLinkedQueue.add(new a());
        m84419b(0L);
    }

    /* JADX INFO: renamed from: a */
    public static C24244dc m84411a(Context context) {
        if (f76282a == null) {
            synchronized (C24244dc.class) {
                try {
                    if (f76282a == null) {
                        f76282a = new C24244dc(context);
                    }
                } finally {
                }
            }
        }
        f76282a.f76283a = context;
        return f76282a;
    }

    /* JADX INFO: renamed from: a */
    public void m84415a() {
        m84420c();
        m84416a(0L);
    }

    /* JADX INFO: renamed from: a */
    public final void m84416a(long j) {
        b bVarPeek = this.f76284a.peek();
        if (bVarPeek == null || !bVarPeek.mo84421a()) {
            return;
        }
        m84419b(j);
    }

    /* JADX INFO: renamed from: a */
    public void m84417a(String str, String str2, Date date, Date date2, int i, boolean z) {
        this.f76284a.add(new C24245dd(this, i, date, date2, str, str2, z));
        m84419b(0L);
    }

    /* JADX INFO: renamed from: b */
    public final void m84418b() {
        if (C24165ab.m84012b() || C24165ab.m84011a()) {
            return;
        }
        try {
            File file = new File(this.f76283a.getExternalFilesDir(null) + "/.logcache");
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    file2.delete();
                }
            }
        } catch (NullPointerException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m84419b(long j) {
        if (this.f76284a.isEmpty()) {
            return;
        }
        C24333go.m85055a(new C24246de(this), j);
    }

    /* JADX INFO: renamed from: c */
    public final void m84420c() {
        while (!this.f76284a.isEmpty()) {
            b bVarPeek = this.f76284a.peek();
            if (bVarPeek != null) {
                if (!bVarPeek.m84422b() && this.f76284a.size() <= 6) {
                    return;
                }
                AbstractC24090b.m83717c("remove Expired task");
                this.f76284a.remove(bVarPeek);
            }
        }
    }
}
