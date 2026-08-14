package com.ubix.ssp.p1504ad.p1509e.p1530u;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ubix.ssp.p1504ad.p1509e.C23173e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23320k;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.f */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractViewOnClickListenerC23267f extends RelativeLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    protected int f72672a;

    /* JADX INFO: renamed from: b */
    protected double f72673b;

    /* JADX INFO: renamed from: c */
    protected C23320k f72674c;

    /* JADX INFO: renamed from: d */
    protected Dialog f72675d;

    /* JADX INFO: renamed from: e */
    protected a f72676e;

    /* JADX INFO: renamed from: f */
    protected boolean f72677f;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.f$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo78769a();

        /* JADX INFO: renamed from: a */
        void mo78770a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f);

        /* JADX INFO: renamed from: a */
        void mo78771a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f, HashMap<String, String> map);

        /* JADX INFO: renamed from: b */
        void mo78772b();

        /* JADX INFO: renamed from: b */
        void mo78773b(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f);

        /* JADX INFO: renamed from: c */
        void mo78774c();

        /* JADX INFO: renamed from: c */
        void mo78775c(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f);
    }

    public AbstractViewOnClickListenerC23267f(Context context) {
        super(context);
        this.f72672a = 0;
        this.f72673b = 3.0d;
        this.f72677f = false;
        this.f72673b = C23326q.m80161a().m80168a(getContext());
        float f = getContext().getApplicationContext().getResources().getConfiguration().fontScale;
        f = f < 1.0f ? 1.0f : f;
        this.f72672a = Math.min((int) (((((double) C23326q.m80161a().m80173g(context)) / this.f72673b) / ((double) f)) / 13.0d), (int) (16.0f / f));
    }

    /* JADX INFO: renamed from: a */
    public void m79834a() {
        this.f72677f = true;
        try {
            C23320k c23320k = this.f72674c;
            if (c23320k != null) {
                c23320k.m80116a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Dialog dialog = this.f72675d;
            if (dialog != null) {
                dialog.dismiss();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        a aVar = this.f72676e;
        if (aVar != null) {
            aVar.mo78773b(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo79815a(Dialog dialog, a aVar);

    /* JADX INFO: renamed from: a */
    public abstract void mo79816a(C23320k c23320k, a aVar);

    /* JADX INFO: renamed from: b */
    public TextView m79835b() {
        TextView textViewM79162a = C23173e.m79162a(getContext());
        textViewM79162a.setTextColor(-8158333);
        textViewM79162a.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        return textViewM79162a;
    }

    public abstract void setData(Bundle bundle);
}
