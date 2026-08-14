package com.byazt.p703uo;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.byazt.ivl.C8457mj;
import com.byazt.ivl.C8460w;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.uo.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 16})
public class AlertDialogC10250vf extends AlertDialog {

    /* JADX INFO: renamed from: a */
    public String f46431a;

    /* JADX INFO: renamed from: vf */
    public Context f46432vf;

    public AlertDialogC10250vf(Context context, String str) {
        super(context, R.style.Theme.Dialog);
        C8457mj.m38676vf(this);
        this.f46432vf = context == null ? C9390c.getContext() : context;
        this.f46431a = str;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8460w.m38714mp(getContext()));
        m50109vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m50109vf() {
        ((TextView) findViewById(2114387699)).setText(this.f46431a);
        findViewById(2114387755).setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.vf.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialogC10250vf.this.dismiss();
            }
        });
    }
}
