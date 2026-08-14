package com.byazt.ykw;

import android.content.Context;
import com.byazt.p635rq.C9834a;
import com.byazt.p635rq.UGTextView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ykw.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 81, 15})
public class C10933t extends C9834a {

    /* JADX INFO: renamed from: fk */
    public String f49788fk;

    /* JADX INFO: renamed from: gm */
    public String f49789gm;

    /* JADX INFO: renamed from: st */
    public String f49790st;

    /* JADX INFO: renamed from: ud */
    public String f49791ud;

    /* JADX INFO: renamed from: wm */
    public String f49792wm;

    public C10933t(Context context) {
        super(context);
    }

    @Override // com.byazt.p635rq.C9834a, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        m53372z(((C9834a) this).f44135vf);
        ((UGTextView) this.f35261i).setGravity(17);
    }

    /* JADX INFO: renamed from: vf */
    public void m53371vf(int i, int i2, int i3, boolean z, boolean z2) {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("remain", i);
            jSONObject.put("index", i2);
            jSONObject.put(MUSMonitor.MODULE_MEASURE_KEY_COUNT, i3);
            boolean z3 = i2 == 1;
            if (z) {
                if (z3) {
                    str = this.f49791ud;
                } else {
                    str = this.f49792wm;
                }
            } else if (z2) {
                str = this.f49790st;
            } else {
                str = this.f49788fk;
            }
            Matcher matcher = Pattern.compile("\\$\\{([^}]+)\\}").matcher(str);
            StringBuffer stringBuffer = new StringBuffer();
            while (matcher.find()) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(jSONObject.optString(matcher.group(1), "")));
            }
            matcher.appendTail(stringBuffer);
            String string = stringBuffer.toString();
            this.f49789gm = string;
            m53372z(string);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m53372z(String str) {
        ((UGTextView) this.f35261i).setText(str);
        try {
            float fMeasureText = ((UGTextView) this.f35261i).getPaint().measureText(str);
            if (fMeasureText >= 0.0f) {
                m36671dt((int) fMeasureText);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p635rq.C9834a, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "text1":
                this.f49788fk = str2;
                break;
            case "text2":
                this.f49790st = str2;
                break;
            case "text3":
                this.f49791ud = str2;
                break;
            case "text4":
                this.f49792wm = str2;
                break;
        }
    }
}
