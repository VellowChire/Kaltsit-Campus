package com.byazt.p703uo;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byazt.p391gm.C7998y;
import com.byazt.p427hz.C8192dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p749wp.InterfaceC10492a;
import com.byazt.p817zn.C11112ab;
import com.byazt.xtd.TTViewStub;

/* JADX INFO: renamed from: com.byazt.uo.lg */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 68})
public class C10246lg {

    /* JADX INFO: renamed from: a */
    public TextView f46371a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC10492a f46372dt;

    /* JADX INFO: renamed from: g */
    public View f46373g;

    /* JADX INFO: renamed from: i */
    public a f46374i;

    /* JADX INFO: renamed from: mj */
    public C8192dt f46375mj;

    /* JADX INFO: renamed from: t */
    public Context f46376t;

    /* JADX INFO: renamed from: vf */
    public View f46377vf;

    /* JADX INFO: renamed from: w */
    public boolean f46378w = false;

    /* JADX INFO: renamed from: y */
    public TTViewStub f46379y;

    /* JADX INFO: renamed from: com.byazt.uo.lg$a */
    public interface a {
        /* JADX INFO: renamed from: fo */
        boolean mo50055fo();

        /* JADX INFO: renamed from: l */
        void mo50056l();
    }

    /* JADX INFO: renamed from: com.byazt.uo.lg$vf */
    public enum vf {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    /* JADX INFO: renamed from: vf */
    public void m50050vf(Context context, View view) {
        if (context == null || !(view instanceof ViewGroup)) {
            return;
        }
        this.f46373g = view;
        this.f46376t = C9390c.getContext().getApplicationContext();
        try {
            this.f46379y = new TTViewStub(context, new C7998y());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50046vf(Context context, View view, boolean z) {
        TTViewStub tTViewStub;
        if (context == null || view == null || (tTViewStub = this.f46379y) == null || tTViewStub.getParent() == null || this.f46377vf != null) {
            return;
        }
        this.f46379y.m52988vf();
        this.f46377vf = view.findViewById(2114387870);
        this.f46371a = (TextView) view.findViewById(2114387817);
        View viewFindViewById = view.findViewById(2114387880);
        if (z) {
            viewFindViewById.setClickable(true);
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.lg.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C10246lg.this.m50045t();
                    if (C10246lg.this.f46372dt != null) {
                        C10246lg.this.f46372dt.mo34041vf(vf.START_VIDEO, (String) null);
                    }
                }
            });
        } else {
            viewFindViewById.setOnClickListener(null);
            viewFindViewById.setClickable(false);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50051vf(InterfaceC10492a interfaceC10492a, a aVar) {
        this.f46374i = aVar;
        this.f46372dt = interfaceC10492a;
    }

    /* JADX INFO: renamed from: a */
    private void m50043a() {
        this.f46375mj = null;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m50054vf(int i, C8192dt c8192dt, boolean z) {
        Context context = this.f46376t;
        if (context != null && c8192dt != null) {
            try {
                m50046vf(context, this.f46373g, z);
                this.f46375mj = c8192dt;
                if (i == 1 || i == 2) {
                    return m50049vf(i);
                }
                return true;
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m50049vf(int i) {
        a aVar;
        if (m50053vf() || this.f46378w) {
            return true;
        }
        if (this.f46372dt != null && (aVar = this.f46374i) != null) {
            if (aVar.mo50055fo()) {
                this.f46372dt.mo34014i(null, null);
            }
            this.f46372dt.mo34041vf(vf.PAUSE_VIDEO, (String) null);
        }
        m50047vf(this.f46375mj, true);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m50045t() {
        if (this.f46376t == null) {
            return;
        }
        m50044dt();
    }

    /* JADX INFO: renamed from: vf */
    public void m50052vf(boolean z) {
        if (z) {
            m50043a();
        }
        m50044dt();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m50053vf() {
        View view = this.f46377vf;
        return view != null && view.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: dt */
    private void m50044dt() {
        View view = this.f46377vf;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50047vf(C8192dt c8192dt, boolean z) {
        View view;
        String str;
        View view2;
        if (c8192dt == null || (view = this.f46377vf) == null || this.f46376t == null || view.getVisibility() == 0) {
            return;
        }
        a aVar = this.f46374i;
        if (aVar != null) {
            aVar.mo50056l();
        }
        int iCeil = (int) Math.ceil((c8192dt.getSize() * 1.0d) / 1048576.0d);
        if (z) {
            str = "播放将消耗" + iCeil + "MB流量";
        } else {
            str = "播放将消耗流量";
        }
        C11112ab.m54270vf(this.f46377vf, 0);
        C11112ab.m54282vf(this.f46371a, str);
        if (!C11112ab.m54238dt(this.f46377vf) || (view2 = this.f46377vf) == null) {
            return;
        }
        view2.bringToFront();
    }
}
