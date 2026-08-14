package com.byazt.p703uo;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.byazt.ivl.C8457mj;
import com.byazt.ivl.C8460w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.uo.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 88})
public class AlertDialogC10240fo extends AlertDialog {

    /* JADX INFO: renamed from: a */
    public TextView f46284a;

    /* JADX INFO: renamed from: dt */
    public Button f46285dt;

    /* JADX INFO: renamed from: fo */
    public Drawable f46286fo;

    /* JADX INFO: renamed from: g */
    public String f46287g;

    /* JADX INFO: renamed from: i */
    public Context f46288i;

    /* JADX INFO: renamed from: mj */
    public String f46289mj;

    /* JADX INFO: renamed from: t */
    public Button f46290t;

    /* JADX INFO: renamed from: vf */
    public TextView f46291vf;

    /* JADX INFO: renamed from: w */
    public String f46292w;

    /* JADX INFO: renamed from: y */
    public String f46293y;

    /* JADX INFO: renamed from: z */
    public vf f46294z;

    /* JADX INFO: renamed from: com.byazt.uo.fo$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo46959a(Dialog dialog);

        /* JADX INFO: renamed from: vf */
        void mo46960vf(Dialog dialog);
    }

    public AlertDialogC10240fo(Context context) {
        super(context, R.style.Theme.Dialog);
        C8457mj.m38676vf(this);
        this.f46288i = context;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8460w.m38686au(this.f46288i));
        setCanceledOnTouchOutside(true);
        m49977vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m49977vf() {
        this.f46291vf = (TextView) findViewById(2114387852);
        this.f46284a = (TextView) findViewById(2114387654);
        this.f46290t = (Button) findViewById(2114387751);
        this.f46285dt = (Button) findViewById(2114387889);
        this.f46290t.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.fo.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialogC10240fo.this.dismiss();
                if (AlertDialogC10240fo.this.f46294z != null) {
                    AlertDialogC10240fo.this.f46294z.mo46960vf(AlertDialogC10240fo.this);
                }
            }
        });
        this.f46285dt.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.fo.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialogC10240fo.this.dismiss();
                if (AlertDialogC10240fo.this.f46294z != null) {
                    AlertDialogC10240fo.this.f46294z.mo46959a(AlertDialogC10240fo.this);
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        m49975a();
    }

    /* JADX INFO: renamed from: a */
    private void m49975a() {
        TextView textView = this.f46291vf;
        if (textView != null) {
            textView.setText(this.f46292w);
            Drawable drawable = this.f46286fo;
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = this.f46286fo.getIntrinsicHeight();
                int iM54256t = C11112ab.m54256t(this.f46288i, 45.0f);
                if (intrinsicWidth > iM54256t || intrinsicWidth < iM54256t) {
                    intrinsicWidth = iM54256t;
                }
                if (intrinsicHeight > iM54256t || intrinsicHeight < iM54256t) {
                    intrinsicHeight = iM54256t;
                }
                this.f46286fo.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                this.f46291vf.setCompoundDrawables(this.f46286fo, null, null, null);
                this.f46291vf.setCompoundDrawablePadding(C11112ab.m54256t(this.f46288i, 10.0f));
            }
        }
        TextView textView2 = this.f46284a;
        if (textView2 != null) {
            textView2.setText(this.f46289mj);
        }
        Button button = this.f46290t;
        if (button != null) {
            button.setText(this.f46293y);
        }
        Button button2 = this.f46285dt;
        if (button2 != null) {
            button2.setText(this.f46287g);
        }
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10240fo m49984vf(String str) {
        this.f46292w = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public AlertDialogC10240fo m49978a(String str) {
        this.f46289mj = str;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public AlertDialogC10240fo m49980t(String str) {
        this.f46293y = str;
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public AlertDialogC10240fo m49979dt(String str) {
        this.f46287g = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10240fo m49982vf(Drawable drawable) {
        this.f46286fo = drawable;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10240fo m49983vf(vf vfVar) {
        this.f46294z = vfVar;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10240fo m49981vf(DialogInterface.OnCancelListener onCancelListener) {
        setOnCancelListener(onCancelListener);
        return this;
    }
}
