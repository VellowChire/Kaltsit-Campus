package com.byazt.p334dt;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.ivl.C8455dt;
import com.byazt.kur.C8707vf;
import com.byazt.p440im.TTDislikeCommentLayout;
import com.byazt.p568on.C9321a;
import com.byazt.p568on.C9322t;
import com.byazt.p580pd.InterfaceC9444a;
import com.byazt.p580pd.InterfaceC9446vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.dt.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 71, 15})
public class DialogC7558t extends Dialog {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC9446vf> f32039a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC9444a f32040dt;

    /* JADX INFO: renamed from: i */
    public EditText f32041i;

    /* JADX INFO: renamed from: t */
    public C9321a f32042t;

    /* JADX INFO: renamed from: vf */
    public TTDislikeCommentLayout f32043vf;

    public DialogC7558t(Context context, C9321a c9321a) {
        super(context);
        this.f32039a = new ArrayList();
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.f32042t = c9321a;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8455dt.m38663vf(getContext()));
        TTDislikeCommentLayout tTDislikeCommentLayout = (TTDislikeCommentLayout) findViewById(2047279090);
        this.f32043vf = tTDislikeCommentLayout;
        m32297vf(tTDislikeCommentLayout);
        m32294i();
    }

    /* JADX INFO: renamed from: vf */
    private void m32297vf(View view) {
        EditText editText = (EditText) view.findViewById(2047279085);
        this.f32041i = editText;
        m32298vf(editText);
        final TextView textView = (TextView) view.findViewById(2047279086);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.dt.t.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String string = DialogC7558t.this.f32041i.getText().toString();
                if (string.length() <= 0 || string.isEmpty()) {
                    return;
                }
                Iterator it = DialogC7558t.this.f32039a.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC9446vf) it.next()).mo34884vf(string, DialogC7558t.this)) {
                        return;
                    }
                }
                C9322t c9322t = new C9322t("0:00", string);
                C8707vf.m40353vf().mo34862vf(DialogC7558t.this.f32042t, c9322t);
                DialogC7558t.this.f32040dt.mo32269vf(0, c9322t);
                DialogC7558t.this.dismiss();
            }
        });
        ((ImageView) view.findViewById(2047279088)).setOnClickListener(new View.OnClickListener() { // from class: com.byazt.dt.t.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                DialogC7558t.this.dismiss();
            }
        });
        final TextView textView2 = (TextView) findViewById(2047279084);
        this.f32041i.addTextChangedListener(new TextWatcher() { // from class: com.byazt.dt.t.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                int iRound = Math.round(charSequence.length());
                textView2.setText(String.valueOf(iRound));
                if (iRound > 0) {
                    textView.setTextColor(-16777216);
                    textView.setClickable(true);
                } else {
                    textView.setTextColor(-7829368);
                    textView.setClickable(false);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m32298vf(EditText editText) {
        editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.byazt.dt.t.4
            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                while (i < i2) {
                    int type = Character.getType(charSequence.charAt(i));
                    if (type == 19 || type == 28) {
                        return "";
                    }
                    i++;
                }
                return null;
            }
        }, new InputFilter.LengthFilter(500)});
    }

    /* JADX INFO: renamed from: i */
    private void m32294i() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Window window = getWindow();
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        window.setAttributes(attributes);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        m32299a();
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        m32301t();
        super.dismiss();
        InterfaceC9444a interfaceC9444a = this.f32040dt;
        if (interfaceC9444a != null) {
            interfaceC9444a.mo32268vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32305vf(InterfaceC9446vf interfaceC9446vf) {
        this.f32039a.add(interfaceC9446vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m32303vf(C9321a c9321a) {
        if (c9321a == null) {
            return;
        }
        this.f32042t = c9321a;
    }

    /* JADX INFO: renamed from: vf */
    public void m32302vf() {
        EditText editText;
        TTDislikeCommentLayout tTDislikeCommentLayout = this.f32043vf;
        if (tTDislikeCommentLayout == null || (editText = (EditText) tTDislikeCommentLayout.findViewById(2047279085)) == null) {
            return;
        }
        editText.setText((CharSequence) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m32304vf(InterfaceC9444a interfaceC9444a) {
        this.f32040dt = interfaceC9444a;
    }

    /* JADX INFO: renamed from: a */
    public void m32299a() {
        EditText editText;
        TTDislikeCommentLayout tTDislikeCommentLayout = this.f32043vf;
        if (tTDislikeCommentLayout == null || (editText = (EditText) tTDislikeCommentLayout.findViewById(2047279085)) == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.f32043vf.getWindowToken(), 0);
        }
        editText.clearFocus();
    }

    /* JADX INFO: renamed from: t */
    public void m32301t() {
        EditText editText;
        InputMethodManager inputMethodManager;
        TTDislikeCommentLayout tTDislikeCommentLayout = this.f32043vf;
        if (tTDislikeCommentLayout == null || (editText = (EditText) tTDislikeCommentLayout.findViewById(2047279085)) == null || (inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.f32043vf.getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: dt */
    public String m32300dt() {
        EditText editText = this.f32041i;
        if (editText != null) {
            return editText.getText().toString();
        }
        return "";
    }
}
