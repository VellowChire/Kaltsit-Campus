package com.byazt.oqi;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.TextView;
import com.byazt.ivl.C8460w;
import com.byazt.p271az.C7061b;
import com.byazt.p271az.C7088k;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p575oy.C9390c;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.sto.C10008a;

/* JADX INFO: renamed from: com.byazt.oqi.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 445, 63})
public class AlertDialogC9354a extends AlertDialog implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: a */
    public final HandlerC8813gn f41483a;

    /* JADX INFO: renamed from: dt */
    public TextView f41484dt;

    /* JADX INFO: renamed from: fo */
    public boolean f41485fo;

    /* JADX INFO: renamed from: g */
    public long f41486g;

    /* JADX INFO: renamed from: i */
    public TextView f41487i;

    /* JADX INFO: renamed from: mj */
    public final String f41488mj;

    /* JADX INFO: renamed from: t */
    public Context f41489t;

    /* JADX INFO: renamed from: vf */
    public C10008a f41490vf;

    /* JADX INFO: renamed from: w */
    public TextView f41491w;

    /* JADX INFO: renamed from: y */
    public final vf f41492y;

    /* JADX INFO: renamed from: com.byazt.oqi.a$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo30515a(Dialog dialog);

        /* JADX INFO: renamed from: vf */
        void mo30516vf(Dialog dialog);
    }

    public AlertDialogC9354a(Context context, C7088k c7088k, vf vfVar) {
        super(context);
        this.f41483a = new HandlerC8813gn(Looper.getMainLooper(), this);
        this.f41485fo = false;
        this.f41489t = context;
        if (context == null) {
            this.f41489t = C9390c.getContext();
        }
        this.f41488mj = C7061b.m27606w(c7088k);
        this.f41492y = vfVar;
        if (C7061b.m27600i(c7088k) == 3) {
            this.f41485fo = true;
            this.f41486g = 5L;
        } else {
            this.f41486g = C7061b.m27607y(c7088k);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8460w.m38698fj(this.f41489t));
        setCanceledOnTouchOutside(false);
        m44220vf();
        this.f41483a.sendEmptyMessageDelayed(101, 1000L);
    }

    /* JADX INFO: renamed from: vf */
    private void m44220vf() {
        this.f41484dt = (TextView) findViewById(2114387826);
        this.f41487i = (TextView) findViewById(2114387638);
        this.f41491w = (TextView) findViewById(2114387833);
        if (this.f41492y == null) {
            return;
        }
        C11112ab.m54272vf((View) this.f41487i, (View.OnClickListener) this.f41490vf, "goLiveListener");
        C11112ab.m54272vf(this.f41491w, new View.OnClickListener() { // from class: com.byazt.oqi.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialogC9354a.this.f41492y.mo30516vf(AlertDialogC9354a.this);
            }
        }, "cancelTv");
    }

    /* JADX INFO: renamed from: vf */
    public void m44221vf(C10008a c10008a) {
        this.f41490vf = c10008a;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        C11112ab.m54282vf(this.f41484dt, this.f41488mj);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            this.f41483a.removeMessages(101);
            this.f41483a.sendEmptyMessageDelayed(101, 1000L);
        } else {
            this.f41483a.removeMessages(101);
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        vf vfVar;
        if (message.what == 101) {
            long j = this.f41486g - 1;
            this.f41486g = j;
            if (j <= 0) {
                if (this.f41485fo && (vfVar = this.f41492y) != null) {
                    vfVar.mo30515a(this);
                }
                vf vfVar2 = this.f41492y;
                if (vfVar2 != null) {
                    vfVar2.mo30516vf(this);
                    return;
                }
                return;
            }
            if (this.f41485fo) {
                C11112ab.m54282vf(this.f41491w, "残忍拒绝");
            } else {
                C11112ab.m54282vf(this.f41491w, String.format("残忍拒绝(%1$s)", String.valueOf(j)));
            }
            this.f41483a.sendEmptyMessageDelayed(101, 1000L);
        }
    }
}
