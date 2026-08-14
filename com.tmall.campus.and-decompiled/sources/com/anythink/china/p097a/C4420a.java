package com.anythink.china.p097a;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.InterfaceC4562l;
import com.anythink.core.common.p121h.C4677s;
import com.anythink.core.common.p121h.C4678t;
import com.anythink.core.common.p157m.AbstractC4877c;
import com.anythink.core.common.p157m.C4888d;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.res.image.C5098c;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.baidu.mobads.sdk.internal.C5735bn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.china.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4420a {

    /* JADX INFO: renamed from: a */
    private static final String f10167a = "a";

    /* JADX INFO: renamed from: b */
    private static final long f10168b = 1800000;

    /* JADX INFO: renamed from: c */
    private static volatile C4420a f10169c;

    /* JADX INFO: renamed from: f */
    private volatile Handler f10172f;

    /* JADX INFO: renamed from: h */
    private a f10174h;

    /* JADX INFO: renamed from: e */
    private final Object f10171e = new Object();

    /* JADX INFO: renamed from: g */
    private final AtomicLong f10173g = new AtomicLong(0);

    /* JADX INFO: renamed from: d */
    private final InterfaceC4423d f10170d = new C4421b();

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7171a(JSONObject jSONObject) {
        try {
            C5263b c5263bM15349a = C5265d.m15349a();
            if (c5263bM15349a != null && !c5263bM15349a.m15183J() && jSONObject != null) {
                String strM15263e = c5263bM15349a.m15263e();
                if (TextUtils.isEmpty(strM15263e)) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(strM15263e);
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(C5735bn.f21301l);
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList.add(jSONArrayOptJSONArray.optJSONObject(i).optString("name"));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                List<C4677s.a> listM10375a = C4677s.m10373a(jSONObject).m10375a();
                if (listM10375a != null && !listM10375a.isEmpty()) {
                    for (C4677s.a aVar : listM10375a) {
                        if (!arrayList.contains(aVar.m10378a())) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("name", aVar.m10378a());
                            arrayList2.add(jSONObject3);
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    jSONArrayOptJSONArray.put((JSONObject) it.next());
                }
                jSONObject2.put(C5735bn.f21301l, jSONArrayOptJSONArray);
                c5263bM15349a.m15205a(jSONObject2.toString());
                C4569s.m8182b().m8262a(c5263bM15349a);
            }
        } catch (Throwable unused) {
        }
    }

    private C4420a() {
    }

    /* JADX INFO: renamed from: a */
    public static C4420a m7169a() {
        if (f10169c == null) {
            synchronized (C4420a.class) {
                try {
                    if (f10169c == null) {
                        f10169c = new C4420a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10169c;
    }

    /* JADX INFO: renamed from: a */
    public final void m7176a(C5263b c5263b) {
        boolean z;
        if (c5263b == null || c5263b.m15183J()) {
            return;
        }
        if (!c5263b.m15253ay()) {
            this.f10173g.set(0L);
            if (this.f10172f != null) {
                this.f10172f.removeCallbacksAndMessages(null);
                return;
            }
            return;
        }
        if (this.f10172f == null) {
            synchronized (this.f10171e) {
                try {
                    if (this.f10172f == null) {
                        this.f10172f = C5185d.m14395a().m14402a(18);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int iM15254az = c5263b.m15254az();
        synchronized (this.f10171e) {
            long j = this.f10173g.get();
            this.f10173g.set(iM15254az);
            z = j == 0;
        }
        if (!z || this.f10172f == null) {
            return;
        }
        this.f10172f.removeCallbacksAndMessages(null);
        this.f10172f.post(new Runnable() { // from class: com.anythink.china.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                C4420a c4420a = C4420a.this;
                C4569s.m8182b();
                C4420a.m7170a(c4420a, C4569s.m8223z());
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m7172a(boolean z) {
        synchronized (this.f10171e) {
            byte b = 0;
            try {
                if (!z) {
                    if (this.f10174h != null) {
                        C4569s.m8182b().m8291b(this.f10174h);
                    }
                    this.f10174h = new a(this, b);
                    C4569s.m8182b().m8261a(this.f10174h);
                    C4685i.m10824a();
                    C5160f.m14162a(C5263b.a.f18265A, C5098c.f16999a, "The application is in the background and cannot be obtained", C4685i.m10843m(), "", "", "", (ATAdRequest) null);
                    return;
                }
                if (this.f10174h != null) {
                    C4569s.m8182b().m8291b(this.f10174h);
                    this.f10174h = null;
                }
                InterfaceC4423d interfaceC4423d = this.f10170d;
                Context contextM8317g = C4569s.m8182b().m8317g();
                C5263b c5263bM15349a = C5265d.m15349a();
                C4569s c4569sM8182b = C4569s.m8182b();
                long j = C4422c.f10185a;
                int iM15249au = c5263bM15349a.m15249au();
                boolean zM15242an = c5263bM15349a.m15242an();
                if (c4569sM8182b.m8303c(C4902f.f15185bH) || iM15249au != 2 || c5263bM15349a.m15183J()) {
                    j &= -257;
                }
                if (c4569sM8182b.m8303c("sensor_deny")) {
                    j &= -193;
                }
                if (c4569sM8182b.m8303c("bld_serial")) {
                    j &= -3;
                }
                if (c4569sM8182b.m8303c("android_id")) {
                    j &= -5;
                }
                if (c4569sM8182b.m8303c("imei")) {
                    j &= -2;
                }
                if (c4569sM8182b.m8303c("s_c")) {
                    j &= -9;
                }
                if (c4569sM8182b.m8303c("screen")) {
                    j &= -17;
                }
                if (c4569sM8182b.m8303c(C4902f.f15186bI)) {
                    j &= -513;
                }
                if (c4569sM8182b.m8303c("battery")) {
                    j &= -1025;
                }
                if (ATSDKGlobalSetting.isDenyApi_getRunningAppProcesses()) {
                    j &= -2049;
                }
                if (c4569sM8182b.m8303c("cpu")) {
                    j &= -4097;
                }
                if (c4569sM8182b.m8303c("u_a")) {
                    j &= -8193;
                }
                if (c4569sM8182b.m8303c(C4902f.f15187bJ)) {
                    j &= -16385;
                }
                if (c4569sM8182b.m8303c("d_s")) {
                    j &= -32769;
                }
                if (c4569sM8182b.m8303c("ua")) {
                    j &= -65537;
                }
                if (c4569sM8182b.m8303c(C4902f.f15188bK)) {
                    j &= -131073;
                }
                if (c4569sM8182b.m8303c("oaid")) {
                    j &= -262145;
                }
                if (c4569sM8182b.m8303c(C4902f.f15189bL)) {
                    j &= -524289;
                }
                if (c4569sM8182b.m8303c(C4902f.f15190bM)) {
                    j &= -1048577;
                }
                if (c4569sM8182b.m8303c("package_name")) {
                    j &= -2097153;
                }
                if (c4569sM8182b.m8303c("app_vn")) {
                    j &= -8388609;
                }
                if (c4569sM8182b.m8303c("app_vc")) {
                    j &= -4194305;
                }
                if (c4569sM8182b.m8303c("t_mem")) {
                    j &= -16777217;
                }
                if (c4569sM8182b.m8303c("network_type")) {
                    j &= -33554433;
                }
                if (c4569sM8182b.m8303c("wifi_name")) {
                    j &= -67108865;
                }
                if (c4569sM8182b.m8303c("ip_v4") || c4569sM8182b.m8303c("ip_v6") || c4569sM8182b.m8303c("mac")) {
                    j &= -134217729;
                }
                if (!zM15242an) {
                    j &= -268435457;
                }
                byte[] bArrMo7178a = interfaceC4423d.mo7178a(contextM8317g, j);
                if (bArrMo7178a == null || bArrMo7178a.length == 0) {
                    return;
                }
                new C4888d(new C4678t(bArrMo7178a)).mo7194a(0, (InterfaceC4915s) new AnonymousClass2());
                if (this.f10172f != null) {
                    long j2 = this.f10173g.get();
                    if (j2 <= 0) {
                        j2 = 1800000;
                    }
                    this.f10172f.removeCallbacksAndMessages(null);
                    this.f10172f.postDelayed(new AnonymousClass3(), j2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.china.a.a$2, reason: invalid class name */
    public class AnonymousClass2 extends AbstractC4877c {
        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadError(int i, String str, AdError adError) {
        }

        public AnonymousClass2() {
        }

        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadFinish(int i, Object obj) {
            if (obj instanceof JSONObject) {
                C4420a.m7171a((JSONObject) obj);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m7174b(JSONObject jSONObject) {
        try {
            C5263b c5263bM15349a = C5265d.m15349a();
            if (c5263bM15349a != null && !c5263bM15349a.m15183J() && jSONObject != null) {
                String strM15263e = c5263bM15349a.m15263e();
                if (TextUtils.isEmpty(strM15263e)) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(strM15263e);
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(C5735bn.f21301l);
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList.add(jSONArrayOptJSONArray.optJSONObject(i).optString("name"));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                List<C4677s.a> listM10375a = C4677s.m10373a(jSONObject).m10375a();
                if (listM10375a != null && !listM10375a.isEmpty()) {
                    for (C4677s.a aVar : listM10375a) {
                        if (!arrayList.contains(aVar.m10378a())) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("name", aVar.m10378a());
                            arrayList2.add(jSONObject3);
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    jSONArrayOptJSONArray.put((JSONObject) it.next());
                }
                jSONObject2.put(C5735bn.f21301l, jSONArrayOptJSONArray);
                c5263bM15349a.m15205a(jSONObject2.toString());
                C4569s.m8182b().m8262a(c5263bM15349a);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7173b() {
        if (this.f10172f != null) {
            long j = this.f10173g.get();
            if (j <= 0) {
                j = 1800000;
            }
            this.f10172f.removeCallbacksAndMessages(null);
            this.f10172f.postDelayed(new AnonymousClass3(), j);
        }
    }

    /* JADX INFO: renamed from: com.anythink.china.a.a$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4420a c4420a = C4420a.this;
            C4569s.m8182b();
            C4420a.m7170a(c4420a, C4569s.m8223z());
        }
    }

    /* JADX INFO: renamed from: c */
    private static long m7175c() {
        C5263b c5263bM15349a = C5265d.m15349a();
        C4569s c4569sM8182b = C4569s.m8182b();
        long j = C4422c.f10185a;
        int iM15249au = c5263bM15349a.m15249au();
        boolean zM15242an = c5263bM15349a.m15242an();
        if (c4569sM8182b.m8303c(C4902f.f15185bH) || iM15249au != 2 || c5263bM15349a.m15183J()) {
            j &= -257;
        }
        if (c4569sM8182b.m8303c("sensor_deny")) {
            j &= -193;
        }
        if (c4569sM8182b.m8303c("bld_serial")) {
            j &= -3;
        }
        if (c4569sM8182b.m8303c("android_id")) {
            j &= -5;
        }
        if (c4569sM8182b.m8303c("imei")) {
            j &= -2;
        }
        if (c4569sM8182b.m8303c("s_c")) {
            j &= -9;
        }
        if (c4569sM8182b.m8303c("screen")) {
            j &= -17;
        }
        if (c4569sM8182b.m8303c(C4902f.f15186bI)) {
            j &= -513;
        }
        if (c4569sM8182b.m8303c("battery")) {
            j &= -1025;
        }
        if (ATSDKGlobalSetting.isDenyApi_getRunningAppProcesses()) {
            j &= -2049;
        }
        if (c4569sM8182b.m8303c("cpu")) {
            j &= -4097;
        }
        if (c4569sM8182b.m8303c("u_a")) {
            j &= -8193;
        }
        if (c4569sM8182b.m8303c(C4902f.f15187bJ)) {
            j &= -16385;
        }
        if (c4569sM8182b.m8303c("d_s")) {
            j &= -32769;
        }
        if (c4569sM8182b.m8303c("ua")) {
            j &= -65537;
        }
        if (c4569sM8182b.m8303c(C4902f.f15188bK)) {
            j &= -131073;
        }
        if (c4569sM8182b.m8303c("oaid")) {
            j &= -262145;
        }
        if (c4569sM8182b.m8303c(C4902f.f15189bL)) {
            j &= -524289;
        }
        if (c4569sM8182b.m8303c(C4902f.f15190bM)) {
            j &= -1048577;
        }
        if (c4569sM8182b.m8303c("package_name")) {
            j &= -2097153;
        }
        if (c4569sM8182b.m8303c("app_vn")) {
            j &= -8388609;
        }
        if (c4569sM8182b.m8303c("app_vc")) {
            j &= -4194305;
        }
        if (c4569sM8182b.m8303c("t_mem")) {
            j &= -16777217;
        }
        if (c4569sM8182b.m8303c("network_type")) {
            j &= -33554433;
        }
        if (c4569sM8182b.m8303c("wifi_name")) {
            j &= -67108865;
        }
        if (c4569sM8182b.m8303c("ip_v4") || c4569sM8182b.m8303c("ip_v6") || c4569sM8182b.m8303c("mac")) {
            j &= -134217729;
        }
        return !zM15242an ? j & (-268435457) : j;
    }

    /* JADX INFO: renamed from: com.anythink.china.a.a$a */
    public class a implements InterfaceC4562l {
        private a() {
        }

        public /* synthetic */ a(C4420a c4420a, byte b) {
            this();
        }

        @Override // com.anythink.core.common.p117d.InterfaceC4562l
        /* JADX INFO: renamed from: a */
        public final void mo7177a(boolean z) {
            if (z) {
                C4420a.m7170a(C4420a.this, true);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7170a(C4420a c4420a, boolean z) {
        synchronized (c4420a.f10171e) {
            byte b = 0;
            try {
                if (!z) {
                    if (c4420a.f10174h != null) {
                        C4569s.m8182b().m8291b(c4420a.f10174h);
                    }
                    c4420a.f10174h = new a(c4420a, b);
                    C4569s.m8182b().m8261a(c4420a.f10174h);
                    C4685i.m10824a();
                    C5160f.m14162a(C5263b.a.f18265A, C5098c.f16999a, "The application is in the background and cannot be obtained", C4685i.m10843m(), "", "", "", (ATAdRequest) null);
                    return;
                }
                if (c4420a.f10174h != null) {
                    C4569s.m8182b().m8291b(c4420a.f10174h);
                    c4420a.f10174h = null;
                }
                InterfaceC4423d interfaceC4423d = c4420a.f10170d;
                Context contextM8317g = C4569s.m8182b().m8317g();
                C5263b c5263bM15349a = C5265d.m15349a();
                C4569s c4569sM8182b = C4569s.m8182b();
                long j = C4422c.f10185a;
                int iM15249au = c5263bM15349a.m15249au();
                boolean zM15242an = c5263bM15349a.m15242an();
                if (c4569sM8182b.m8303c(C4902f.f15185bH) || iM15249au != 2 || c5263bM15349a.m15183J()) {
                    j &= -257;
                }
                if (c4569sM8182b.m8303c("sensor_deny")) {
                    j &= -193;
                }
                if (c4569sM8182b.m8303c("bld_serial")) {
                    j &= -3;
                }
                if (c4569sM8182b.m8303c("android_id")) {
                    j &= -5;
                }
                if (c4569sM8182b.m8303c("imei")) {
                    j &= -2;
                }
                if (c4569sM8182b.m8303c("s_c")) {
                    j &= -9;
                }
                if (c4569sM8182b.m8303c("screen")) {
                    j &= -17;
                }
                if (c4569sM8182b.m8303c(C4902f.f15186bI)) {
                    j &= -513;
                }
                if (c4569sM8182b.m8303c("battery")) {
                    j &= -1025;
                }
                if (ATSDKGlobalSetting.isDenyApi_getRunningAppProcesses()) {
                    j &= -2049;
                }
                if (c4569sM8182b.m8303c("cpu")) {
                    j &= -4097;
                }
                if (c4569sM8182b.m8303c("u_a")) {
                    j &= -8193;
                }
                if (c4569sM8182b.m8303c(C4902f.f15187bJ)) {
                    j &= -16385;
                }
                if (c4569sM8182b.m8303c("d_s")) {
                    j &= -32769;
                }
                if (c4569sM8182b.m8303c("ua")) {
                    j &= -65537;
                }
                if (c4569sM8182b.m8303c(C4902f.f15188bK)) {
                    j &= -131073;
                }
                if (c4569sM8182b.m8303c("oaid")) {
                    j &= -262145;
                }
                if (c4569sM8182b.m8303c(C4902f.f15189bL)) {
                    j &= -524289;
                }
                if (c4569sM8182b.m8303c(C4902f.f15190bM)) {
                    j &= -1048577;
                }
                if (c4569sM8182b.m8303c("package_name")) {
                    j &= -2097153;
                }
                if (c4569sM8182b.m8303c("app_vn")) {
                    j &= -8388609;
                }
                if (c4569sM8182b.m8303c("app_vc")) {
                    j &= -4194305;
                }
                if (c4569sM8182b.m8303c("t_mem")) {
                    j &= -16777217;
                }
                if (c4569sM8182b.m8303c("network_type")) {
                    j &= -33554433;
                }
                if (c4569sM8182b.m8303c("wifi_name")) {
                    j &= -67108865;
                }
                if (c4569sM8182b.m8303c("ip_v4") || c4569sM8182b.m8303c("ip_v6") || c4569sM8182b.m8303c("mac")) {
                    j &= -134217729;
                }
                if (!zM15242an) {
                    j &= -268435457;
                }
                byte[] bArrMo7178a = interfaceC4423d.mo7178a(contextM8317g, j);
                if (bArrMo7178a == null || bArrMo7178a.length == 0) {
                    return;
                }
                new C4888d(new C4678t(bArrMo7178a)).mo7194a(0, (InterfaceC4915s) c4420a.new AnonymousClass2());
                if (c4420a.f10172f != null) {
                    long j2 = c4420a.f10173g.get();
                    if (j2 <= 0) {
                        j2 = 1800000;
                    }
                    c4420a.f10172f.removeCallbacksAndMessages(null);
                    c4420a.f10172f.postDelayed(c4420a.new AnonymousClass3(), j2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
