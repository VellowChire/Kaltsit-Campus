package com.byazt.p475kb;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7088k;
import com.byazt.p446is.InterfaceC8414lg;
import com.byazt.p480kh.C8615w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p641rw.InterfaceC9850vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.InterfaceC10662z;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11140s;
import com.byazt.sto.AbstractViewOnClickListenerC10009dt;
import com.byazt.sto.InterfaceC10011t;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kb.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2314, 16})
public class C8585vf extends AbstractViewOnClickListenerC10009dt implements InterfaceC9850vf, InterfaceC10011t {

    /* JADX INFO: renamed from: a */
    public boolean f38050a;

    /* JADX INFO: renamed from: dt */
    public WeakReference<ViewGroup> f38051dt;

    /* JADX INFO: renamed from: fo */
    public View f38052fo;

    /* JADX INFO: renamed from: i */
    public volatile boolean f38053i;

    /* JADX INFO: renamed from: l */
    public int f38054l;

    /* JADX INFO: renamed from: t */
    public C7088k f38055t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10662z f38056vf;

    /* JADX INFO: renamed from: z */
    public InterfaceC8414lg f38057z;

    @Override // com.byazt.p641rw.InterfaceC9850vf
    /* JADX INFO: renamed from: vf */
    public void mo39735vf(InterfaceC10662z interfaceC10662z) {
        this.f38056vf = interfaceC10662z;
    }

    @Override // com.byazt.p641rw.InterfaceC9850vf
    /* JADX INFO: renamed from: vf */
    public void mo39737vf(boolean z, InterfaceC8414lg interfaceC8414lg) {
        this.f38053i = true;
        this.f38050a = z;
        this.f38057z = interfaceC8414lg;
        WeakReference<ViewGroup> weakReference = this.f38051dt;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        C11140s.m54623vf(this.f38051dt, this);
    }

    @Override // com.byazt.p641rw.InterfaceC9850vf
    /* JADX INFO: renamed from: vf */
    public void mo39736vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f38054l = jSONObject.optInt("convertActionType", Integer.MIN_VALUE);
    }

    public C8585vf(C7088k c7088k, WeakReference<ViewGroup> weakReference) {
        super(null);
        this.f38053i = false;
        this.f38054l = Integer.MIN_VALUE;
        this.f38055t = c7088k;
        this.f38051dt = weakReference;
    }

    @Override // com.byazt.p641rw.InterfaceC9850vf
    /* JADX INFO: renamed from: vf */
    public void mo39734vf(View view) {
        this.f45086mj.m27857a(view);
    }

    @Override // com.byazt.p641rw.InterfaceC9850vf
    /* JADX INFO: renamed from: a */
    public void mo39733a(View view) {
        this.f45086mj.m27893vf(view);
    }

    @Override // com.byazt.sto.AbstractViewOnClickListenerC10009dt
    /* JADX INFO: renamed from: vf */
    public void mo30494vf(View view, C7076fo c7076fo) {
        this.f38052fo = view;
        if (this.f38053i) {
            this.f38053i = false;
        } else {
            m39731t(view);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m39731t(View view) {
        try {
            m39732vf(view, ((Integer) view.getTag()).intValue());
        } catch (ArrayIndexOutOfBoundsException e) {
            C8826qa.m41139vf(e);
            e.getMessage();
        } catch (Exception e2) {
            C8826qa.m41125dt("DynamicClickListener", e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m39732vf(View view, int i) {
        CharSequence text;
        if (this.f38056vf != null) {
            if (this.f38050a && this.f38055t != null) {
                C8615w.f38228dt = true;
            }
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            View viewM27869g = this.f45086mj.m27869g();
            if (viewM27869g != null) {
                int[] iArrM54287vf = C11112ab.m54287vf(viewM27869g);
                if (iArrM54287vf != null) {
                    iArr = iArrM54287vf;
                }
                int[] iArrM54260t = C11112ab.m54260t(viewM27869g);
                if (iArrM54260t != null) {
                    iArr2 = iArrM54260t;
                }
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null && text.toString().contains("下载")) {
                    jSONObject.put("is_compliant_download", true);
                }
                jSONObject.putOpt("convertActionType", Integer.valueOf(this.f38054l));
            } catch (Throwable unused) {
            }
            this.f38056vf.mo40381vf(view, i, new C7072e.vf().m27805dt(this.f45086mj.m27862cz()).m27810t(this.f45086mj.m27873jq()).m27801a(this.f45086mj.m27887tn()).m27814vf(this.f45086mj.m27860c()).m27803a(this.f45086mj.m27876lg()).m27816vf(this.f45086mj.m27881qa()).m27815vf(iArr[0]).m27802a(iArr[1]).m27811t(iArr2[0]).m27806dt(iArr2[1]).m27819vf(m39730dt(view)).m27812t(String.valueOf(i)).m27804a(String.valueOf(view.getTag(2097610714))).m27818vf(String.valueOf(view.getTag(2097610715))).m27807dt(String.valueOf(view.getTag(2097610713))).m27820vf(this.f45086mj.m27899y()).m27819vf(jSONObject).m27817vf(this.f45086mj.m27874ju()).m27821vf(), -1);
        }
    }

    /* JADX INFO: renamed from: dt */
    private JSONObject m39730dt(View view) {
        return new JSONObject();
    }

    /* JADX INFO: renamed from: a */
    private void m39729a() {
        WeakReference<ViewGroup> weakReference = this.f38051dt;
        if (weakReference == null || weakReference.get() == null || !C11140s.m54625vf(this.f38051dt.get())) {
            return;
        }
        this.f38054l = 1;
        m39731t(this.f38052fo);
    }

    @Override // com.byazt.sto.InterfaceC10011t
    /* JADX INFO: renamed from: vf */
    public void mo34602vf() {
        m39729a();
        this.f38053i = false;
        InterfaceC8414lg interfaceC8414lg = this.f38057z;
        if (interfaceC8414lg != null) {
            interfaceC8414lg.mo38502i();
        }
    }
}
