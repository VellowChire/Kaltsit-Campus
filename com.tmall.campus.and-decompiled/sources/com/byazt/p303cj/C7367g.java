package com.byazt.p303cj;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p479kg.C8607vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p536na.C9080dt;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9552ju;
import com.byazt.p659sp.C9973mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.oO00OOOo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7367g {

    /* JADX INFO: renamed from: w */
    public static final String[] f31058w = {"channel", "package", "app_version"};

    /* JADX INFO: renamed from: a */
    public final Context f31059a;

    /* JADX INFO: renamed from: mj */
    public final SharedPreferences f31062mj;

    /* JADX INFO: renamed from: t */
    public final C7381y f31063t;

    /* JADX INFO: renamed from: vf */
    public boolean f31064vf;

    /* JADX INFO: renamed from: i */
    public final ArrayList<AbstractC7377t> f31061i = new ArrayList<>(32);

    /* JADX INFO: renamed from: y */
    public int f31065y = 0;

    /* JADX INFO: renamed from: dt */
    @NonNull
    public JSONObject f31060dt = new JSONObject();

    public C7367g(Context context, C7381y c7381y) {
        this.f31059a = context;
        this.f31063t = c7381y;
        this.f31062mj = c7381y.m31090i();
        if (C8607vf.f38159a) {
            C9973mj.m48129vf(context);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    public JSONObject m31064vf() {
        if (this.f31064vf) {
            return m31048lg();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    public <T> T m31063vf(String str, T t) {
        Object objOpt;
        JSONObject jSONObjectM31048lg = m31048lg();
        if (jSONObjectM31048lg == null || (objOpt = jSONObjectM31048lg.opt(str)) == null) {
            objOpt = null;
        }
        return objOpt == null ? t : (T) objOpt;
    }

    @NonNull
    /* JADX INFO: renamed from: lg */
    private JSONObject m31048lg() {
        return this.f31060dt;
    }

    /* JADX INFO: renamed from: a */
    public int m31053a() {
        int iOptInt = this.f31064vf ? m31048lg().optInt("version_code", -1) : -1;
        for (int i = 0; i < 3 && iOptInt == -1; i++) {
            m31068w();
            iOptInt = this.f31064vf ? m31048lg().optInt("version_code", -1) : -1;
        }
        return iOptInt;
    }

    /* JADX INFO: renamed from: t */
    public String m31062t() {
        String strOptString = this.f31064vf ? m31048lg().optString("app_version", null) : null;
        for (int i = 0; i < 3 && strOptString == null; i++) {
            m31068w();
            strOptString = this.f31064vf ? m31048lg().optString("app_version", null) : null;
        }
        return strOptString;
    }

    /* JADX INFO: renamed from: dt */
    public void m31054dt() {
        C9080dt.m42570i().m42587y();
    }

    /* JADX INFO: renamed from: i */
    public void m31058i() {
        try {
            new C7368h(this.f31059a, this.f31063t).mo31043vf(this.f31060dt);
        } catch (Exception e) {
            C8826qa.m41128t("od", "e:" + e.getMessage(), e);
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m31068w() {
        synchronized (this.f31061i) {
            try {
                if (this.f31061i.size() == 0) {
                    this.f31061i.add(new C7365dt(this.f31059a, this.f31063t));
                    this.f31061i.add(new C7380w(this.f31059a));
                    this.f31061i.add(new C7374mj(this.f31059a, this.f31063t));
                    this.f31061i.add(new C7366fo(this.f31059a));
                    this.f31061i.add(new C7382z(this.f31059a));
                    this.f31061i.add(new C7372l(this.f31059a, this.f31063t));
                    this.f31061i.add(new C7371ju(this.f31059a));
                    this.f31061i.add(new C7373lg(this.f31059a, this.f31063t));
                    this.f31061i.add(new C7376qa(this.f31059a, this.f31063t));
                    this.f31061i.add(new C7364cz());
                    this.f31061i.add(new C7370jq(this.f31063t));
                    this.f31061i.add(new C7378tn(this.f31059a));
                    this.f31061i.add(new C7363c(this.f31059a));
                    this.f31061i.add(new C7375ot(this.f31059a, this.f31063t));
                    this.f31061i.add(new C7379vf(this.f31059a, this.f31063t));
                    this.f31061i.add(new C7368h(this.f31059a, this.f31063t));
                    this.f31061i.add(new C7369i(this.f31059a, this.f31063t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        JSONObject jSONObjectM31048lg = m31048lg();
        JSONObject jSONObject = new JSONObject();
        C9552ju.m45801t(jSONObject, jSONObjectM31048lg);
        int i = 0;
        int i2 = 0;
        boolean z = true;
        for (AbstractC7377t abstractC7377t : this.f31061i) {
            if (!abstractC7377t.f31084vf || abstractC7377t.f31083t || m31051vf(abstractC7377t)) {
                try {
                    abstractC7377t.f31084vf = abstractC7377t.mo31043vf(jSONObject);
                } catch (SecurityException e) {
                    if (!abstractC7377t.f31081a) {
                        i++;
                        C9549fo.m45782a("loadHeader, " + this.f31065y, e);
                        if (!abstractC7377t.f31084vf && this.f31065y > 10) {
                            abstractC7377t.f31084vf = true;
                        }
                    }
                } catch (JSONException e2) {
                    C9549fo.m45783a(e2);
                }
                if (!abstractC7377t.f31084vf && !abstractC7377t.f31081a) {
                    i2++;
                }
            }
            z &= abstractC7377t.f31084vf || abstractC7377t.f31081a;
        }
        if (z) {
            int length = f31058w.length;
            for (int i3 = 0; i3 < length; i3++) {
                z &= !TextUtils.isEmpty(jSONObject.optString(r7[i3]));
            }
            String strOptString = jSONObject.optString("user_unique_id", null);
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    jSONObject.put("user_unique_id", strOptString);
                } catch (JSONException unused) {
                }
            }
        }
        this.f31060dt = jSONObject;
        this.f31064vf = z;
        if (C9549fo.f42876a) {
            C9549fo.m45787vf("loadHeader, " + this.f31064vf + ", " + this.f31065y + ", " + this.f31060dt.toString(), null);
        } else {
            C9549fo.m45784dt("loadHeader, " + this.f31064vf + ", " + this.f31065y, null);
        }
        if (i > 0 && i == i2) {
            this.f31065y++;
            if (m31060l() != 0) {
                this.f31065y += 10;
            }
        }
        if (this.f31064vf) {
            C8607vf.m39838l().mo39827vf(m31061mj(), m31056g(), m31055fo());
        }
        return this.f31064vf;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m31051vf(AbstractC7377t abstractC7377t) {
        boolean z = !this.f31063t.m31081cz() && abstractC7377t.f31082dt;
        if (C9549fo.f42876a) {
            C9549fo.m45787vf("needSyncFromSub " + abstractC7377t + TextNode.PADDING_TEXT + z, null);
        }
        return z;
    }

    /* JADX INFO: renamed from: vf */
    public void m31066vf(JSONObject jSONObject) {
        this.f31063t.m31111t(jSONObject);
        m31045a(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m31045a(JSONObject jSONObject) {
        if (jSONObject == null) {
            C9549fo.m45782a("null abconfig", null);
            return;
        }
        String strOptString = m31048lg().optString("ab_version");
        if (!TextUtils.isEmpty(strOptString)) {
            String[] strArrSplit = strOptString.split(SymbolExpUtil.SYMBOL_COMMA);
            Set<String> hashSet = new HashSet<>();
            for (String str : strArrSplit) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            Iterator<String> itKeys = jSONObject.keys();
            HashSet hashSet2 = new HashSet();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next instanceof String) {
                    String str2 = next;
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            hashSet2.add(jSONObject.getJSONObject(str2).optString("vid"));
                        } catch (JSONException e) {
                            C9549fo.m45783a(e);
                        }
                    }
                }
            }
            hashSet.retainAll(hashSet2);
            m31047a("ab_version", m31049vf(hashSet));
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m31049vf(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public void m31065vf(HashMap<String, Object> map) {
        JSONObject jSONObjectOptJSONObject = null;
        if (map != null && !map.isEmpty()) {
            try {
                jSONObjectOptJSONObject = m31048lg().optJSONObject("custom");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey())) {
                        jSONObjectOptJSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            } catch (JSONException e) {
                C9549fo.m45783a(e);
            }
        }
        if (m31047a("custom", jSONObjectOptJSONObject)) {
            this.f31063t.m31076a(jSONObjectOptJSONObject);
        }
    }

    /* JADX INFO: renamed from: mj */
    public String m31061mj() {
        return m31048lg().optString("device_id", "");
    }

    /* JADX INFO: renamed from: y */
    public String m31069y() {
        return m31048lg().optString(oO00OOOo.OooO0OO, "");
    }

    /* JADX INFO: renamed from: g */
    public String m31056g() {
        return m31048lg().optString("install_id", "");
    }

    /* JADX INFO: renamed from: fo */
    public String m31055fo() {
        return m31048lg().optString("ssid", "");
    }

    /* JADX INFO: renamed from: z */
    public String m31070z() {
        return m31048lg().optString("user_unique_id", "");
    }

    /* JADX INFO: renamed from: a */
    private boolean m31047a(String str, Object obj) {
        boolean z;
        Object objOpt = m31048lg().opt(str);
        if ((obj == null || obj.equals(objOpt)) && (obj != null || objOpt == null)) {
            z = false;
        } else {
            synchronized (this) {
                try {
                    JSONObject jSONObject = this.f31060dt;
                    JSONObject jSONObject2 = new JSONObject();
                    C9552ju.m45801t(jSONObject2, jSONObject);
                    jSONObject2.put(str, obj);
                    this.f31060dt = jSONObject2;
                } catch (JSONException e) {
                    C9549fo.m45783a(e);
                }
            }
            z = true;
        }
        C9549fo.m45787vf("updateHeader, " + str + ", " + objOpt + ", " + obj, null);
        return z;
    }

    /* JADX INFO: renamed from: vf */
    public static void m31050vf(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m31052vf(String str) {
        int length = str != null ? str.length() : 0;
        if (length < 13 || length > 128) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'a' || cCharAt > 'f') && ((cCharAt < 'A' || cCharAt > 'F') && cCharAt != '-'))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m31046a(String str) {
        if (!TextUtils.isEmpty(str) && !"unknown".equalsIgnoreCase(str) && !AtomString.ATOM_EXT_Null.equalsIgnoreCase(str)) {
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) != '0') {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public int m31060l() {
        String strOptString = m31048lg().optString("device_id", "");
        m31048lg().optString("install_id", "");
        if (m31046a(strOptString)) {
            return this.f31062mj.getInt("version_code", 0) == m31048lg().optInt("version_code", -1) ? 1 : 2;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ju */
    public long m31059ju() {
        return m31048lg().optLong("register_time", 0L);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m31067vf(JSONObject jSONObject, String str, String str2, String str3) {
        boolean z;
        boolean z2;
        if (C9549fo.f42876a) {
            C9549fo.m45787vf("saveRegisterInfo, " + str + ", " + str2 + ", " + str3 + ", " + jSONObject, null);
        }
        boolean zM31046a = m31046a(str);
        boolean zM31046a2 = m31046a(str2);
        try {
            boolean zM31046a3 = m31046a(str3);
            int i = this.f31062mj.getInt("version_code", 0);
            int iOptInt = m31048lg().optInt("version_code", 0);
            SharedPreferences.Editor editorEdit = this.f31062mj.edit();
            if (i != iOptInt) {
                editorEdit.putInt("version_code", iOptInt);
            }
            if (zM31046a) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                editorEdit.putLong("register_time", jCurrentTimeMillis);
                m31047a("register_time", Long.valueOf(jCurrentTimeMillis));
            } else if (!zM31046a) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("response", jSONObject);
                C8607vf.m39848vf("tt_fetch_did_error", jSONObject2);
            }
            String strOptString = m31048lg().optString("device_id", "");
            if (zM31046a && m31047a("device_id", str)) {
                editorEdit.putString("device_id", str);
                z = true;
            } else {
                z = false;
            }
            String strOptString2 = m31048lg().optString("install_id", "");
            if (zM31046a2 && m31047a("install_id", str2)) {
                editorEdit.putString("install_id", str2);
                z = true;
            }
            String strOptString3 = m31048lg().optString("ssid", "");
            if (zM31046a3 && m31047a("ssid", str3)) {
                editorEdit.putString("ssid", str3);
                z2 = true;
            } else {
                z2 = z;
            }
            C8607vf.m39838l().mo39828vf(z2, strOptString, str, strOptString2, str2, strOptString3, str3);
            editorEdit.apply();
        } catch (JSONException e) {
            C9549fo.m45783a(e);
        }
        return zM31046a && zM31046a2;
    }

    /* JADX INFO: renamed from: h */
    public String m31057h() {
        return m31048lg().optString("ab_sdk_version", "");
    }
}
