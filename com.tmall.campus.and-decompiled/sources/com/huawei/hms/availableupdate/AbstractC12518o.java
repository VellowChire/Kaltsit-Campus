package com.huawei.hms.availableupdate;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.o */
/* JADX INFO: compiled from: AbstractDialog.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12518o {

    /* JADX INFO: renamed from: a */
    public AlertDialog f53078a;

    /* JADX INFO: renamed from: b */
    public AbstractC12517n f53079b;

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.o$a */
    /* JADX INFO: compiled from: AbstractDialog.java */
    public class a implements DialogInterface.OnCancelListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            AbstractC12518o.this.m56368c();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m56364a(Context context) {
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier("androidhwext:style/Theme.Emui", null, null);
    }

    /* JADX INFO: renamed from: b */
    public void m56367b() {
        AlertDialog alertDialog = this.f53078a;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m56368c() {
        AbstractC12517n abstractC12517n = this.f53079b;
        if (abstractC12517n != null) {
            abstractC12517n.mo56330a(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m56369d() {
        AbstractC12517n abstractC12517n = this.f53079b;
        if (abstractC12517n != null) {
            abstractC12517n.mo56333b(this);
        }
    }

    /* JADX INFO: renamed from: e */
    public Activity m56370e() {
        AbstractC12517n abstractC12517n = this.f53079b;
        if (abstractC12517n != null) {
            return abstractC12517n.m56361b();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public int m56371f() {
        return m56364a(m56370e()) != 0 ? 0 : 3;
    }

    /* JADX INFO: renamed from: g */
    public abstract AlertDialog mo56292g();

    /* JADX INFO: renamed from: a */
    public void m56366a(AbstractC12517n abstractC12517n) {
        this.f53079b = abstractC12517n;
        if (m56370e() == null || m56370e().isFinishing()) {
            HMSLog.m57337e("AbstractDialog", "In show, The activity is null or finishing.");
            return;
        }
        AlertDialog alertDialogMo56292g = mo56292g();
        this.f53078a = alertDialogMo56292g;
        alertDialogMo56292g.setCanceledOnTouchOutside(false);
        this.f53078a.setOnCancelListener(new a());
        this.f53078a.show();
    }

    /* JADX INFO: renamed from: a */
    public void m56365a() {
        AlertDialog alertDialog = this.f53078a;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }
}
