package com.byazt.p303cj;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.UnsupportedEncodingException;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 80})
public class C7380w extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31088i;

    public C7380w(Context context) {
        super(false, false);
        this.f31088i = context;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws Throwable {
        SharedPreferences sharedPreferencesM42942a = C9151a.m42942a(this.f31088i, "snssdk_openudid", 0);
        String strM31072a = m31072a(sharedPreferencesM42942a.getString("custom_a", null));
        if (TextUtils.isEmpty(strM31072a)) {
            strM31072a = sharedPreferencesM42942a.getString("clientudid", null);
        }
        if (!C7367g.m31052vf(strM31072a)) {
            try {
                strM31072a = UUID.randomUUID().toString();
                strM31072a = m31071vf("clientudid.dat", strM31072a);
            } catch (Exception unused) {
            }
            String strM31073vf = m31073vf(strM31072a);
            SharedPreferences.Editor editorEdit = sharedPreferencesM42942a.edit();
            editorEdit.putString("custom_a", strM31073vf);
            editorEdit.apply();
        }
        jSONObject.put("clientudid", strM31072a);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static String m31073vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 0);
        } catch (UnsupportedEncodingException e) {
            C8826qa.m41139vf(e);
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m31072a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new String(Base64.decode(str.getBytes("UTF-8"), 0));
        } catch (UnsupportedEncodingException e) {
            C8826qa.m41139vf(e);
            return str;
        }
    }
}
