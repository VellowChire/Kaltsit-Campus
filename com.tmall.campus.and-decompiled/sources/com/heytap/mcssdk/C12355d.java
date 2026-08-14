package com.heytap.mcssdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.IBinder;
import com.alibaba.wireless.security.SecExceptionCode;
import com.heytap.mcssdk.p836b.C12352a;
import com.heytap.mcssdk.p837c.C12354a;
import com.heytap.mcssdk.p838d.C12356a;
import com.heytap.mcssdk.p838d.C12357b;
import com.heytap.mcssdk.p838d.InterfaceC12359d;
import com.heytap.mcssdk.p839e.C12360a;
import com.heytap.mcssdk.p839e.C12361b;
import com.heytap.mcssdk.p839e.InterfaceC12362c;
import com.heytap.mcssdk.p840f.C12365c;
import com.heytap.mcssdk.p840f.C12367e;
import com.heytap.mcssdk.p840f.C12369g;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.heytap.msp.push.mode.DataMessage;
import com.heytap.msp.push.mode.MessageStat;
import com.mcs.aidl.IMcsSdkService;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.heytap.mcssdk.d */
/* JADX INFO: loaded from: classes4.dex */
public class C12355d {

    /* JADX INFO: renamed from: c */
    public static final int[] f52604c = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, 46, 109, 99, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED};

    /* JADX INFO: renamed from: d */
    public static final int[] f52605d = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, 46, 109, 99, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, 100, 107, 46, 97, 99, SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT, 105, 111, 110, 46, 82, 69, 67, 69, 73, 86, 69, 95, 83, 68, 75, 95, 77, 69, 83, 83, 65, 71, 69};

    /* JADX INFO: renamed from: w */
    public static int f52606w = 0;

    /* JADX INFO: renamed from: x */
    public static String f52607x;

    /* JADX INFO: renamed from: y */
    public static boolean f52608y;

    /* JADX INFO: renamed from: A */
    public Context f52609A;

    /* JADX INFO: renamed from: B */
    public List<InterfaceC12362c> f52610B;

    /* JADX INFO: renamed from: C */
    public List<InterfaceC12359d> f52611C;

    /* JADX INFO: renamed from: D */
    public String f52612D;

    /* JADX INFO: renamed from: E */
    public String f52613E;

    /* JADX INFO: renamed from: F */
    public String f52614F;

    /* JADX INFO: renamed from: G */
    public ICallBackResultService f52615G;

    /* JADX INFO: renamed from: z */
    public final Object f52616z;

    /* JADX INFO: renamed from: com.heytap.mcssdk.d$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C12355d f52619a = new C12355d();
    }

    public C12355d() {
        this.f52616z = new Object();
        this.f52610B = new ArrayList();
        this.f52611C = new ArrayList();
        this.f52614F = null;
        synchronized (C12355d.class) {
            int i = f52606w;
            if (i > 0) {
                throw new RuntimeException("PushService can't create again!");
            }
            f52606w = i + 1;
        }
        m55954a(new C12357b());
        m55954a(new C12356a());
        m55955a(new C12361b());
        m55955a(new C12360a());
    }

    /* JADX INFO: renamed from: a */
    public static void m55944a(Context context, MessageStat messageStat) {
        C12367e.m56005a(context, messageStat);
    }

    /* JADX INFO: renamed from: a */
    public static void m55945a(Context context, List<MessageStat> list) {
        C12367e.m56006a(context, list);
    }

    /* JADX INFO: renamed from: k */
    public static C12355d m55946k() {
        return a.f52619a;
    }

    /* JADX INFO: renamed from: s */
    public static String m55947s() {
        return "2.1.0";
    }

    /* JADX INFO: renamed from: a */
    public C12355d m55948a(Context context, boolean z) {
        this.f52609A = context.getApplicationContext();
        new C12352a().m55930a(this.f52609A);
        C12365c.m56002f(z);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m55949a() {
        return this.f52614F;
    }

    /* JADX INFO: renamed from: a */
    public final String m55950a(Context context) {
        boolean z;
        boolean z2;
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentServices(new Intent("com.mcs.action.RECEIVE_SDK_MESSAGE"), 8192).iterator();
        while (it.hasNext()) {
            String str = it.next().serviceInfo.packageName;
            try {
                z = (context.getPackageManager().getApplicationInfo(str, 0).flags & 1) == 1;
                z2 = context.getPackageManager().getPackageUid(str, 0) == context.getPackageManager().getPackageUid("android", 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (z || z2) {
                return str;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m55951a(int i, String str, JSONObject jSONObject) {
        synchronized (this.f52616z) {
            this.f52609A.startService(m55962b(i, str, jSONObject));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55952a(int i, JSONObject jSONObject) {
        if (!m55984x()) {
            C12365c.m56001e("mcssdk---", "please call the register first!");
            return;
        }
        m55951a(12307, i + "", jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m55953a(Context context, String str, String str2, JSONObject jSONObject, ICallBackResultService iCallBackResultService) {
        if (context == null) {
            if (iCallBackResultService != null) {
                iCallBackResultService.onRegister(-2, null);
                return;
            }
            return;
        }
        m55944a(context, new MessageStat(context.getPackageName(), "push_register", null));
        if (!m55975n()) {
            if (iCallBackResultService != null) {
                iCallBackResultService.onRegister(-2, null);
            }
        } else {
            this.f52612D = str;
            this.f52613E = str2;
            this.f52609A = context.getApplicationContext();
            this.f52615G = iCallBackResultService;
            m55964b(12289, jSONObject);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m55954a(InterfaceC12359d interfaceC12359d) {
        if (interfaceC12359d != null) {
            this.f52611C.add(interfaceC12359d);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m55955a(InterfaceC12362c interfaceC12362c) {
        if (interfaceC12362c != null) {
            this.f52610B.add(interfaceC12362c);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55956a(ICallBackResultService iCallBackResultService) {
        this.f52615G = iCallBackResultService;
    }

    /* JADX INFO: renamed from: a */
    public void m55957a(DataMessage dataMessage, String str, int i) {
        try {
            Intent intent = new Intent();
            intent.setAction(m55974m());
            intent.setPackage(m55973l());
            intent.putExtra("type", 12291);
            intent.putExtra(TLogEventConst.PARAM_TASK_ID, dataMessage.getTaskID());
            intent.putExtra("appPackage", dataMessage.getAppPackage());
            intent.putExtra("messageID", dataMessage.getMessageID());
            intent.putExtra("messageType", i);
            intent.putExtra("eventID", str);
            this.f52609A.startService(intent);
        } catch (Exception e) {
            C12365c.m56000e("statisticMessage--Exception" + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55958a(String str) {
        this.f52614F = str;
    }

    /* JADX INFO: renamed from: a */
    public void m55959a(String str, String str2) {
        this.f52612D = str;
        this.f52613E = str2;
    }

    /* JADX INFO: renamed from: a */
    public void m55960a(List<Integer> list, int i, int i2, int i3, int i4, JSONObject jSONObject) {
        if (!m55984x()) {
            if (m55978q() != null) {
                m55978q().onSetPushTime(-2, "please call the register first!");
                return;
            }
            return;
        }
        if (list == null || list.size() <= 0 || i < 0 || i2 < 0 || i3 < i || i3 > 23 || i4 < i2 || i4 > 59) {
            throw new IllegalArgumentException("params are not all right,please check params");
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("weekDays", C12354a.m55933a(list));
            jSONObject2.put("startHour", i);
            jSONObject2.put("startMin", i2);
            jSONObject2.put("endHour", i3);
            jSONObject2.put("endMin", i4);
            m55951a(12298, jSONObject2.toString(), jSONObject);
        } catch (JSONException e) {
            C12365c.m56001e("mcssdk---", e.getLocalizedMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m55961a(JSONObject jSONObject) {
        if (m55982v()) {
            m55964b(12289, jSONObject);
        } else if (m55978q() != null) {
            m55978q().onRegister(-2, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Intent m55962b(int i, String str, JSONObject jSONObject) {
        Intent intent = new Intent();
        intent.setAction(m55974m());
        intent.setPackage(m55973l());
        intent.putExtra("type", i);
        JSONObject jSONObject2 = new JSONObject();
        try {
            Context context = this.f52609A;
            jSONObject2.putOpt("versionName", C12369g.m56016c(context, context.getPackageName()));
            Context context2 = this.f52609A;
            jSONObject2.putOpt("versionCode", Integer.valueOf(C12369g.m56015b(context2, context2.getPackageName())));
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.putOpt(next, jSONObject.get(next));
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            intent.putExtra("extra", jSONObject2.toString());
            throw th;
        }
        intent.putExtra("extra", jSONObject2.toString());
        intent.putExtra("params", str);
        intent.putExtra("appPackage", this.f52609A.getPackageName());
        intent.putExtra("appKey", this.f52612D);
        intent.putExtra("appSecret", this.f52613E);
        intent.putExtra("registerID", this.f52614F);
        intent.putExtra("sdkVersion", m55947s());
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public void m55963b(int i) {
        final Intent intentM55962b = m55962b(i, "", null);
        this.f52609A.bindService(intentM55962b, new ServiceConnection() { // from class: com.heytap.mcssdk.d.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                Bundle bundle = new Bundle();
                bundle.putAll(intentM55962b.getExtras());
                try {
                    IMcsSdkService.Stub.asInterface(iBinder).process(bundle);
                } catch (Exception e) {
                    C12365c.m55999b("bindMcsService exception:" + e);
                }
                C12355d.this.f52609A.unbindService(this);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
            }
        }, 1);
    }

    /* JADX INFO: renamed from: b */
    public final void m55964b(int i, JSONObject jSONObject) {
        m55951a(i, "", jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public void m55965b(Context context, String str, String str2, JSONObject jSONObject, ICallBackResultService iCallBackResultService) {
        this.f52612D = str;
        this.f52613E = str2;
        this.f52609A = context.getApplicationContext();
        this.f52615G = iCallBackResultService;
        m55966b(jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public void m55966b(JSONObject jSONObject) {
        if (m55982v()) {
            m55964b(12290, jSONObject);
        } else if (m55978q() != null) {
            m55978q().onUnRegister(-2);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m55967c(JSONObject jSONObject) {
        if (m55984x()) {
            m55964b(12309, jSONObject);
        } else if (m55978q() != null) {
            m55978q().onGetNotificationStatus(-2, 0);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m55968d(JSONObject jSONObject) {
        if (m55984x()) {
            m55964b(12308, jSONObject);
        } else {
            C12365c.m56001e("mcssdk---", "please call the register first!");
        }
    }

    /* JADX INFO: renamed from: f */
    public void m55969f(JSONObject jSONObject) {
        if (m55984x()) {
            m55964b(12310, jSONObject);
        } else {
            C12365c.m56001e("mcssdk---", "please call the register first!");
        }
    }

    /* JADX INFO: renamed from: g */
    public void m55970g(JSONObject jSONObject) {
        if (m55984x()) {
            m55964b(12299, jSONObject);
        } else {
            C12365c.m56001e("mcssdk---", "please call the register first!");
        }
    }

    /* JADX INFO: renamed from: h */
    public void m55971h(JSONObject jSONObject) {
        if (m55984x()) {
            m55964b(12300, jSONObject);
        } else {
            C12365c.m56001e("mcssdk---", "please call the register first!");
        }
    }

    /* JADX INFO: renamed from: j */
    public void m55972j() {
        if (m55982v()) {
            m55963b(12313);
        } else {
            C12365c.m56001e("mcssdk---", "please call the register first!");
        }
    }

    /* JADX INFO: renamed from: l */
    public String m55973l() {
        boolean z;
        if (f52607x == null) {
            String strM55950a = m55950a(this.f52609A);
            if (strM55950a == null) {
                f52607x = C12369g.m56012a(f52604c);
                z = false;
            } else {
                f52607x = strM55950a;
                z = true;
            }
            f52608y = z;
        }
        return f52607x;
    }

    /* JADX INFO: renamed from: m */
    public String m55974m() {
        if (f52607x == null) {
            m55950a(this.f52609A);
        }
        return f52608y ? "com.mcs.action.RECEIVE_SDK_MESSAGE" : C12369g.m56012a(f52605d);
    }

    /* JADX INFO: renamed from: n */
    public boolean m55975n() {
        String strM55973l = m55973l();
        return C12369g.m56013a(this.f52609A, strM55973l) && C12369g.m56015b(this.f52609A, strM55973l) >= 1019 && C12369g.m56014a(this.f52609A, strM55973l, "supportOpenPush");
    }

    /* JADX INFO: renamed from: o */
    public List<InterfaceC12359d> m55976o() {
        return this.f52611C;
    }

    /* JADX INFO: renamed from: p */
    public List<InterfaceC12362c> m55977p() {
        return this.f52610B;
    }

    /* JADX INFO: renamed from: q */
    public ICallBackResultService m55978q() {
        return this.f52615G;
    }

    /* JADX INFO: renamed from: r */
    public void m55979r() {
        if (m55984x()) {
            m55964b(12306, null);
        } else if (m55978q() != null) {
            m55978q().onGetPushStatus(-2, 0);
        }
    }

    /* JADX INFO: renamed from: t */
    public String m55980t() {
        return m55982v() ? C12369g.m56016c(this.f52609A, m55973l()) : "";
    }

    /* JADX INFO: renamed from: u */
    public int m55981u() {
        if (m55982v()) {
            return C12369g.m56015b(this.f52609A, m55973l());
        }
        return 0;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m55982v() {
        return this.f52609A != null;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m55983w() {
        return this.f52614F != null;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m55984x() {
        return m55982v() && m55983w();
    }
}
