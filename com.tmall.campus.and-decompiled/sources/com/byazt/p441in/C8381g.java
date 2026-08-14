package com.byazt.p441in;

import android.text.TextUtils;
import android.util.Base64;
import com.byakv.p250z.SoftDecTool;
import com.byazt.p399gv.C8071mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.in.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8381g {

    /* JADX INFO: renamed from: a */
    public static volatile boolean f36885a = false;

    /* JADX INFO: renamed from: t */
    public static AtomicInteger f36886t = new AtomicInteger(0);

    /* JADX INFO: renamed from: vf */
    public static volatile C8381g f36887vf;

    private C8381g() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8381g m38358vf() {
        if (f36887vf == null) {
            synchronized (C8381g.class) {
                try {
                    if (f36887vf == null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            C8071mj.m36180vf("panglearmor");
                            f36885a = true;
                            f36886t.set(1);
                        } catch (Throwable unused) {
                            f36885a = false;
                            f36886t.set(2);
                        }
                        f36887vf = new C8381g();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        InterfaceC8387y interfaceC8387yM38410w = C8386w.m38410w();
                        if (interfaceC8387yM38410w != null) {
                            interfaceC8387yM38410w.mo38414vf(jCurrentTimeMillis2 - jCurrentTimeMillis, f36885a);
                        }
                    }
                } finally {
                }
            }
        }
        return f36887vf;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38356a() {
        return f36885a;
    }

    /* JADX INFO: renamed from: t */
    public static int m38357t() {
        return f36886t.get();
    }

    /* JADX INFO: renamed from: vf */
    public byte[] m38362vf(byte[] bArr) {
        if (bArr != null && bArr.length != 0 && f36885a) {
            try {
                return SoftDecTool.m26457bc(1010, bArr);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m38359a(byte[] bArr) {
        if (bArr != null && bArr.length != 0 && f36885a) {
            try {
                return SoftDecTool.m26457bc(1011, bArr);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m38361vf(JSONObject jSONObject) {
        if (jSONObject == null || !f36885a) {
            return null;
        }
        try {
            byte[] bArrM38362vf = m38362vf(jSONObject.toString().getBytes());
            if (bArrM38362vf == null) {
                return null;
            }
            String strEncodeToString = Base64.encodeToString(bArrM38362vf, 0);
            if (TextUtils.isEmpty(strEncodeToString)) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("message", strEncodeToString);
            jSONObject2.put("cypher", 4);
            return jSONObject2;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m38360vf(String str) {
        if (str == null || str.length() == 0 || !f36885a) {
            return null;
        }
        try {
            byte[] bArrM38359a = m38359a(Base64.decode(str, 0));
            if (bArrM38359a != null) {
                return new String(bArrM38359a);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
