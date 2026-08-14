package com.byazt.p703uo;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.byazt.ivl.C8457mj;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.uo.qa */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 50})
public class AlertDialogC10248qa extends AlertDialog {

    /* JADX INFO: renamed from: a */
    public String f46385a;

    /* JADX INFO: renamed from: dt */
    public vf f46386dt;

    /* JADX INFO: renamed from: t */
    public boolean f46387t;

    /* JADX INFO: renamed from: vf */
    public Context f46388vf;

    /* JADX INFO: renamed from: com.byazt.uo.qa$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo50067a(String str);

        /* JADX INFO: renamed from: vf */
        void mo50068vf(String str);
    }

    public AlertDialogC10248qa(Context context, String str) {
        super(context);
        this.f46388vf = context;
        this.f46385a = str;
        this.f46387t = TextUtils.isEmpty(str);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        C8457mj.m38672a(this);
        setCanceledOnTouchOutside(false);
        if (this.f46388vf == null) {
            this.f46388vf = C9390c.getContext();
        }
        m50065vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m50065vf() {
        setContentView(m50062a());
    }

    /* JADX INFO: renamed from: a */
    private View m50062a() {
        LinearLayout linearLayout = new LinearLayout(this.f46388vf);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(-16777216);
        linearLayout.setGravity(17);
        TextView textView = new TextView(this.f46388vf);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        textView.setLayoutParams(layoutParams2);
        textView.setText("您要访问的网站存在风险");
        textView.setTextColor(-1);
        textView.setTextSize(20.0f);
        linearLayout.addView(textView);
        int iM54256t = C11112ab.m54256t(this.f46388vf, 10.0f) * 2;
        TextView textView2 = new TextView(this.f46388vf);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = iM54256t;
        layoutParams3.gravity = 17;
        textView2.setLayoutParams(layoutParams3);
        textView2.setText("继续访问可能导致个人隐私泄漏、账号被盗用等危害");
        textView2.setTextColor(-1);
        textView2.setTextSize(15.0f);
        linearLayout.addView(textView2);
        int iM54256t2 = C11112ab.m54256t(this.f46388vf, 25.0f);
        int iM54256t3 = C11112ab.m54256t(this.f46388vf, 8.0f);
        if (!this.f46387t) {
            Button button = new Button(this.f46388vf);
            button.setBackgroundColor(-7829368);
            button.setText("继续访问");
            button.setTextColor(-1);
            button.setPadding(iM54256t2, iM54256t3, iM54256t2, iM54256t3);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(C11112ab.m54256t(this.f46388vf, 230.0f), -2);
            layoutParams4.topMargin = iM54256t;
            layoutParams4.gravity = 17;
            button.setLayoutParams(layoutParams4);
            button.setTextSize(25.0f);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.qa.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AlertDialogC10248qa.this.dismiss();
                    if (AlertDialogC10248qa.this.f46386dt == null) {
                        return;
                    }
                    AlertDialogC10248qa.this.f46386dt.mo50068vf(AlertDialogC10248qa.this.f46385a);
                }
            });
            linearLayout.addView(button);
        }
        Button button2 = new Button(this.f46388vf);
        button2.setBackgroundColor(SupportMenu.CATEGORY_MASK);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(C11112ab.m54256t(this.f46388vf, 230.0f), -2);
        layoutParams5.topMargin = iM54256t;
        layoutParams5.gravity = 17;
        button2.setLayoutParams(layoutParams5);
        button2.setText("返回安全链接");
        button2.setTextColor(-1);
        button2.setTextSize(25.0f);
        button2.setTypeface(null, 1);
        button2.setPadding(iM54256t2, iM54256t3, iM54256t2, iM54256t3);
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.qa.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialogC10248qa.this.dismiss();
                if (AlertDialogC10248qa.this.f46386dt == null) {
                    return;
                }
                AlertDialogC10248qa.this.f46386dt.mo50067a(AlertDialogC10248qa.this.f46385a);
            }
        });
        linearLayout.addView(button2);
        linearLayout.setLayoutParams(layoutParams);
        return linearLayout;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        vf vfVar = this.f46386dt;
        if (vfVar == null) {
            return;
        }
        vfVar.mo50067a(this.f46385a);
    }

    /* JADX INFO: renamed from: vf */
    public void m50066vf(vf vfVar) {
        this.f46386dt = vfVar;
    }
}
