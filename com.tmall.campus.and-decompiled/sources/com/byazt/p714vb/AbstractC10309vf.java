package com.byazt.p714vb;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vb.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1667, 16})
public abstract class AbstractC10309vf {

    /* JADX INFO: renamed from: a */
    public AbstractViewOnTouchListenerC8137t f46881a;

    /* JADX INFO: renamed from: t */
    public String f46882t;

    /* JADX INFO: renamed from: vf */
    public JSONObject f46883vf;

    /* JADX INFO: renamed from: a */
    public abstract void mo50385a();

    /* JADX INFO: renamed from: a */
    public abstract void mo50386a(Canvas canvas);

    /* JADX INFO: renamed from: t */
    public abstract List<PropertyValuesHolder> mo50387t();

    /* JADX INFO: renamed from: vf */
    public abstract void mo50388vf(int i, int i2);

    /* JADX INFO: renamed from: vf */
    public abstract void mo50389vf(Canvas canvas);

    public AbstractC10309vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, JSONObject jSONObject) {
        this.f46883vf = jSONObject;
        this.f46881a = abstractViewOnTouchListenerC8137t;
        m50394vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m50394vf() {
        this.f46882t = this.f46883vf.optString("type");
        mo50385a();
    }

    /* JADX INFO: renamed from: dt */
    public String m50393dt() {
        return this.f46882t;
    }

    /* JADX INFO: renamed from: com.byazt.vb.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1667, 303})
    public static class vf {
        /* JADX INFO: renamed from: vf */
        public static AbstractC10309vf m50395vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, JSONObject jSONObject) {
            if (abstractViewOnTouchListenerC8137t == null || jSONObject == null) {
                return null;
            }
            String strOptString = jSONObject.optString("type");
            strOptString.hashCode();
            switch (strOptString) {
                case "stretch":
                    return new C10307i(abstractViewOnTouchListenerC8137t, jSONObject);
                case "ripple":
                    return new C10305a(abstractViewOnTouchListenerC8137t, jSONObject);
                case "rub_in":
                    return new C10308t(abstractViewOnTouchListenerC8137t, jSONObject);
                case "shine":
                    return new C10306dt(abstractViewOnTouchListenerC8137t, jSONObject);
                default:
                    return null;
            }
        }
    }
}
