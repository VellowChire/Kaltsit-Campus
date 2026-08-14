package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.bl */
/* JADX INFO: loaded from: classes5.dex */
public class C12935bl {

    /* JADX INFO: renamed from: a */
    private Context f54291a;

    public C12935bl(Context context) {
        this.f54291a = context;
    }

    /* JADX INFO: renamed from: a */
    public String m58323a(String str, String str2) {
        try {
            return m58326c(str, new String(C12950c.m58372a(str2.getBytes(), 2)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58322a(String str) {
        try {
            return m58324b(str, new String(C12950c.m58372a("a3NyaXNrY3RsYnVzaW5zc3Z4cHprd3NwYWlvcXBrc3M=".getBytes(), 2)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m58321b(String str) {
        try {
            String str2 = new String(C12950c.m58372a("a3NyaXNrY3RsYnVzaW5zc3Z4cHprd3NwYWlvcXBrc3M=".getBytes(), 2));
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            if (str2.length() < 16) {
                int length = str2.length();
                StringBuilder sb = new StringBuilder(str2);
                for (int i = 0; i < 16 - length; i++) {
                    sb.append("0");
                }
                str2 = sb.toString();
            } else if (str2.length() > 16) {
                str2 = str2.substring(0, 16);
            }
            return new String(AbstractC12977d.m58482b(C12997i.m58618a(C12923b.m58185b(str2.substring(0, 16), str2.substring(0, 16), C12950c.m58372a(str.getBytes(), 2)), str2.substring(0, 16))));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m58324b(String str, String str2) {
        byte[] bArrM58618a;
        try {
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            if (str2.length() < 16) {
                int length = str2.length();
                StringBuilder sb = new StringBuilder(str2);
                for (int i = 0; i < 16 - length; i++) {
                    sb.append("0");
                }
                str2 = sb.toString();
            } else if (str2.length() > 16) {
                str2 = str2.substring(0, 16);
            }
            byte[] bArrM58372a = C12950c.m58372a(str.getBytes(), 2);
            if (Engine.loadSuccess) {
                bArrM58618a = Engine.getInstance(this.f54291a).m58627dr(Engine.getInstance(this.f54291a).m58626dc(bArrM58372a, str2.substring(0, 16).getBytes()), str2.getBytes());
            } else {
                bArrM58618a = C12997i.m58618a(C12923b.m58185b(str2.substring(0, 16), str2.substring(0, 16), bArrM58372a), str2.substring(0, 16));
            }
            return new String(AbstractC12977d.m58482b(bArrM58618a));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public String m58325c(String str) {
        try {
            return m58326c(str, new String(C12950c.m58372a("a3NyaXNrY3RsYnVzaW5zc3Z4cHprd3NwYWlvcXBrc3M=".getBytes(), 2)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public String m58326c(String str, String str2) {
        byte[] bArrM58183a;
        try {
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            if (str2.length() < 16) {
                int length = str2.length();
                StringBuilder sb = new StringBuilder(str2);
                for (int i = 0; i < 16 - length; i++) {
                    sb.append("0");
                }
                str2 = sb.toString();
            } else if (str2.length() > 16) {
                str2 = str2.substring(0, 16);
            }
            byte[] bArrM58480a = AbstractC12977d.m58480a(str.getBytes());
            if (Engine.loadSuccess) {
                bArrM58183a = Engine.getInstance(this.f54291a).m58624ac(Engine.getInstance(this.f54291a).m58625ar(bArrM58480a, str2.getBytes()), str2.substring(0, 16).getBytes());
            } else {
                try {
                    bArrM58183a = C12923b.m58183a(str2.substring(0, 16), str2.substring(0, 16), C12997i.m58621b(bArrM58480a, str2));
                } catch (Throwable unused) {
                    bArrM58183a = null;
                }
            }
            if (bArrM58183a != null && bArrM58183a.length > 0) {
                return C12950c.m58375b(bArrM58183a, 2);
            }
        } catch (Exception unused2) {
        }
        return null;
    }
}
