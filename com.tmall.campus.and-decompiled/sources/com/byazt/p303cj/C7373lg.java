package com.byazt.p303cj;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.text.TextUtils;
import com.byazt.p545nl.C9151a;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 68})
public class C7373lg extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31073i;

    /* JADX INFO: renamed from: w */
    public final C7381y f31074w;

    public C7373lg(Context context, C7381y c7381y) {
        super(false, false);
        this.f31073i = context;
        this.f31074w = c7381y;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002c -> B:15:0x002d). Please report as a decompilation issue!!! */
    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo31043vf(JSONObject jSONObject) throws Throwable {
        String strM31078bp;
        C7381y c7381y;
        try {
            c7381y = this.f31074w;
        } catch (Exception e) {
            C9549fo.m45785t("", e);
        }
        if (c7381y == null) {
            strM31078bp = null;
        } else if (c7381y.m31093k()) {
            strM31078bp = Settings.Secure.getString(this.f31073i.getContentResolver(), "android_id");
        } else {
            strM31078bp = this.f31074w.m31078bp();
            if (TextUtils.isEmpty(strM31078bp)) {
            }
        }
        if (!C7367g.m31052vf(strM31078bp) || "9774d56d682e549c".equals(strM31078bp)) {
            SharedPreferences sharedPreferencesM42942a = C9151a.m42942a(this.f31073i, "snssdk_openudid", 0);
            String strM31072a = C7380w.m31072a(sharedPreferencesM42942a.getString("custom_b", null));
            String string = TextUtils.isEmpty(strM31072a) ? sharedPreferencesM42942a.getString("openudid", null) : strM31072a;
            if (!C7367g.m31052vf(string)) {
                string = new BigInteger(64, new SecureRandom()).toString(16);
                if (string.charAt(0) == '-') {
                    string = string.substring(1);
                }
                int length = 13 - string.length();
                if (length > 0) {
                    StringBuilder sb = new StringBuilder();
                    while (length > 0) {
                        sb.append('F');
                        length--;
                    }
                    sb.append(string);
                    string = sb.toString();
                }
                try {
                    string = m31071vf("openudid.dat", string);
                } catch (Exception unused) {
                }
                String strM31073vf = C7380w.m31073vf(string);
                SharedPreferences.Editor editorEdit = sharedPreferencesM42942a.edit();
                editorEdit.putString("custom_b", strM31073vf);
                editorEdit.apply();
            }
            strM31078bp = string;
        }
        jSONObject.put("openudid", strM31078bp);
        return true;
    }
}
