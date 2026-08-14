package com.anythink.odopt.p222a.p223a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.odopt.p222a.InterfaceC5547a;
import com.anythink.odopt.p222a.p223a.InterfaceC5567p;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C5566o {

    /* JADX INFO: renamed from: a */
    private static final String f20256a = "OppoOaid";

    /* JADX INFO: renamed from: b */
    private Context f20257b;

    /* JADX INFO: renamed from: c */
    private InterfaceC5547a f20258c;

    /* JADX INFO: renamed from: d */
    private InterfaceC5567p f20259d;

    /* JADX INFO: renamed from: e */
    private final ServiceConnection f20260e = new ServiceConnection() { // from class: com.anythink.odopt.a.a.o.1
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C5566o.this.f20259d = InterfaceC5567p.a.m17118a(iBinder);
            C5566o.m17113a(C5566o.this);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C5566o.this.f20259d = null;
        }
    };

    public C5566o(Context context) {
        this.f20257b = context;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m17117a(InterfaceC5547a interfaceC5547a) {
        if (this.f20257b == null) {
            return false;
        }
        this.f20258c = interfaceC5547a;
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
            intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
            return this.f20257b.bindService(intent, this.f20260e, 1);
        } catch (Throwable th) {
            m17115a("", "bindService failed: " + th.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17112a() {
        try {
            if (this.f20259d != null) {
                String strM17116b = m17116b("OUID");
                if (!TextUtils.isEmpty(strM17116b)) {
                    m17115a(strM17116b, "");
                    if (r0 != null) {
                        try {
                            this.f20257b.unbindService(this.f20260e);
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                    return;
                }
                try {
                    SystemClock.sleep(C3774b.f5560a);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                m17115a(m17116b("OUID"), "");
            } else {
                m17115a("", "get oaid failed: oppoOaidInterface is null.");
            }
            Context context = this.f20257b;
            if (context != null) {
                try {
                    context.unbindService(this.f20260e);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable th2) {
            try {
                m17115a("", "get oaid failed: " + th2.getMessage());
                Context context2 = this.f20257b;
                if (context2 != null) {
                    try {
                        context2.unbindService(this.f20260e);
                    } catch (Throwable unused3) {
                    }
                }
            } finally {
                Context context3 = this.f20257b;
                if (context3 != null) {
                    try {
                        context3.unbindService(this.f20260e);
                    } catch (Throwable unused4) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17114a(String str) {
        m17115a(str, "");
    }

    /* JADX INFO: renamed from: a */
    private void m17115a(String str, String str2) {
        if (this.f20258c != null) {
            if (!TextUtils.isEmpty(str)) {
                this.f20258c.mo17049a(str, false);
                return;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "oaid is null or empty.";
            }
            this.f20258c.mo17048a(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    private String m17116b(String str) {
        Signature[] signatureArr;
        String packageName = this.f20257b.getPackageName();
        String string = null;
        try {
            signatureArr = this.f20257b.getPackageManager().getPackageInfo(packageName, 64).signatures;
        } catch (Exception e) {
            e.printStackTrace();
            signatureArr = null;
        }
        if (signatureArr != null && signatureArr.length > 0) {
            byte[] byteArray = signatureArr[0].toByteArray();
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                if (messageDigest != null) {
                    byte[] bArrDigest = messageDigest.digest(byteArray);
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArrDigest) {
                        sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                    }
                    string = sb.toString();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return ((InterfaceC5567p.a.C25911a) this.f20259d).m17119a(packageName, string, str);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m17113a(C5566o c5566o) {
        try {
            if (c5566o.f20259d != null) {
                String strM17116b = c5566o.m17116b("OUID");
                if (!TextUtils.isEmpty(strM17116b)) {
                    c5566o.m17115a(strM17116b, "");
                    if (r0 != null) {
                        try {
                            c5566o.f20257b.unbindService(c5566o.f20260e);
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                    return;
                }
                try {
                    SystemClock.sleep(C3774b.f5560a);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                c5566o.m17115a(c5566o.m17116b("OUID"), "");
            } else {
                c5566o.m17115a("", "get oaid failed: oppoOaidInterface is null.");
            }
            Context context = c5566o.f20257b;
            if (context != null) {
                try {
                    context.unbindService(c5566o.f20260e);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable th2) {
            try {
                c5566o.m17115a("", "get oaid failed: " + th2.getMessage());
                Context context2 = c5566o.f20257b;
                if (context2 != null) {
                    try {
                        context2.unbindService(c5566o.f20260e);
                    } catch (Throwable unused3) {
                    }
                }
            } finally {
                Context context3 = c5566o.f20257b;
                if (context3 != null) {
                    try {
                        context3.unbindService(c5566o.f20260e);
                    } catch (Throwable unused4) {
                    }
                }
            }
        }
    }
}
