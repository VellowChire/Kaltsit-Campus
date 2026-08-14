package com.byazt.p334dt;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.byazt.ivl.C8455dt;
import com.byazt.kur.C8704a;
import com.byazt.kur.C8707vf;
import com.byazt.p334dt.C7557i;
import com.byazt.p440im.TTDislikeLayout;
import com.byazt.p440im.TTDislikeScrollListView;
import com.byazt.p568on.C9321a;
import com.byazt.p580pd.InterfaceC9445t;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.byazt.dt.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 71, 71})
public class DialogC7556dt extends Dialog {

    /* JADX INFO: renamed from: a */
    public TTDislikeLayout f32013a;

    /* JADX INFO: renamed from: dt */
    public boolean f32014dt;

    /* JADX INFO: renamed from: i */
    public TextView f32015i;

    /* JADX INFO: renamed from: mj */
    public final boolean f32016mj;

    /* JADX INFO: renamed from: t */
    public final C9321a f32017t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9445t f32018vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC7559vf f32019w;

    public DialogC7556dt(Context context, C9321a c9321a, InterfaceC7559vf interfaceC7559vf) {
        super(context);
        this.f32014dt = false;
        getWindow().addFlags(1024);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.f32017t = c9321a;
        this.f32016mj = c9321a != null ? c9321a.m44038a() : false;
        this.f32019w = interfaceC7559vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m32282vf(InterfaceC9445t interfaceC9445t) {
        this.f32018vf = interfaceC9445t;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        setContentView(C8455dt.m38664vf(getContext(), this.f32016mj), m32280vf());
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        m32274a();
        m32275t();
    }

    /* JADX INFO: renamed from: vf */
    public ViewGroup.LayoutParams m32280vf() {
        return new ViewGroup.LayoutParams(C8707vf.m40352a().mo34860vf(getContext(), 345.0f), -2);
    }

    /* JADX INFO: renamed from: a */
    private void m32274a() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
            window.setDimAmount(0.34f);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m32275t() {
        TTDislikeLayout tTDislikeLayout = (TTDislikeLayout) findViewById(2047279103);
        this.f32013a = tTDislikeLayout;
        m32278vf(tTDislikeLayout);
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            this.f32014dt = false;
            InterfaceC9445t interfaceC9445t = this.f32018vf;
            if (interfaceC9445t != null) {
                interfaceC9445t.mo32264a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        InterfaceC9445t interfaceC9445t = this.f32018vf;
        if (interfaceC9445t == null || this.f32014dt) {
            return;
        }
        interfaceC9445t.mo32265t();
    }

    /* JADX INFO: renamed from: vf */
    public void m32281vf(C9321a c9321a) {
        TTDislikeLayout tTDislikeLayout;
        if (c9321a == null || (tTDislikeLayout = this.f32013a) == null) {
            return;
        }
        TTDislikeScrollListView tTDislikeScrollListView = (TTDislikeScrollListView) tTDislikeLayout.findViewById(2047279097);
        C7557i c7557i = (C7557i) tTDislikeScrollListView.getAdapter();
        if (c7557i != null) {
            tTDislikeScrollListView.setDislikeController(new C8704a(c9321a));
            c7557i.m32291vf(c9321a.m44044vf());
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32278vf(View view) {
        if (view == null) {
            return;
        }
        if (!this.f32016mj) {
            TextView textView = (TextView) view.findViewById(2047279095);
            this.f32015i = textView;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.dt.dt.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (DialogC7556dt.this.f32018vf != null) {
                        DialogC7556dt.this.f32018vf.mo32266vf();
                    }
                    DialogC7556dt.this.dismiss();
                }
            });
        }
        TTDislikeScrollListView tTDislikeScrollListView = (TTDislikeScrollListView) view.findViewById(2047279097);
        tTDislikeScrollListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.byazt.dt.dt.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view2, int i, long j) {
                try {
                    C9907w c9907w = DialogC7556dt.this.f32017t.m44044vf().get(i);
                    if (DialogC7556dt.this.f32016mj && "99:1".equals(c9907w.getId())) {
                        return;
                    }
                    if (DialogC7556dt.this.f32018vf != null) {
                        DialogC7556dt.this.f32018vf.mo32267vf(i, c9907w);
                        DialogC7556dt.this.f32014dt = true;
                    }
                    DialogC7556dt.this.dismiss();
                } catch (Throwable unused) {
                }
            }
        });
        C9321a c9321a = this.f32017t;
        C7557i c7557i = new C7557i(getContext(), c9321a == null ? new ArrayList<>(0) : c9321a.m44044vf(), this.f32016mj, this.f32019w);
        c7557i.m32290vf(new C7557i.vf() { // from class: com.byazt.dt.dt.3
            @Override // com.byazt.p334dt.C7557i.vf
            /* JADX INFO: renamed from: vf */
            public void mo32284vf(int i, C9907w c9907w) {
                if (DialogC7556dt.this.f32018vf != null) {
                    DialogC7556dt.this.f32018vf.mo32267vf(i, c9907w);
                    DialogC7556dt.this.f32014dt = true;
                }
                DialogC7556dt.this.dismiss();
                C8707vf.m40353vf().mo34862vf(DialogC7556dt.this.f32017t, c9907w);
            }
        });
        tTDislikeScrollListView.setAdapter((ListAdapter) c7557i);
        C9321a c9321a2 = this.f32017t;
        if (c9321a2 != null) {
            tTDislikeScrollListView.setDislikeController(new C8704a(c9321a2));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32283vf(String str) {
        TextView textView = this.f32015i;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
