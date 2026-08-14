package com.beizi.fusion;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.beizi.fusion.zm */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class DialogC6825zm extends Dialog {

    /* JADX INFO: renamed from: a */
    private b f28034a;

    /* JADX INFO: renamed from: b */
    private RelativeLayout f28035b;

    /* JADX INFO: renamed from: c */
    private RecyclerView f28036c;

    /* JADX INFO: renamed from: d */
    private ImageView f28037d;

    /* JADX INFO: renamed from: e */
    private TextView f28038e;

    /* JADX INFO: renamed from: f */
    private TextView f28039f;

    /* JADX INFO: renamed from: g */
    private RelativeLayout f28040g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f28041h;

    /* JADX INFO: renamed from: i */
    private EditText f28042i;

    /* JADX INFO: renamed from: j */
    private TextView f28043j;

    /* JADX INFO: renamed from: k */
    private TextView f28044k;

    /* JADX INFO: renamed from: com.beizi.fusion.zm$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (charSequence != null) {
                DialogC6825zm.this.m26364a(!charSequence.toString().isEmpty());
                DialogC6825zm.this.f28043j.setText(String.valueOf(charSequence.length()));
            } else {
                DialogC6825zm.this.m26364a(false);
                DialogC6825zm.this.f28043j.setText("0");
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.zm$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final Context f28046a;

        /* JADX INFO: renamed from: b */
        private e f28047b;

        public b(Context context) {
            this.f28046a = context;
        }

        /* JADX INFO: renamed from: a */
        public b m26379a(e eVar) {
            this.f28047b = eVar;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public Dialog m26378a() {
            return new DialogC6825zm(this, (a) null);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.zm$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class c extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: a */
        private final Context f28048a;

        /* JADX INFO: renamed from: b */
        private final String[] f28049b;

        /* JADX INFO: renamed from: c */
        private f f28050c;

        public /* synthetic */ c(Context context, a aVar) {
            this(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            String[] strArr = this.f28049b;
            if (strArr != null) {
                return strArr.length;
            }
            return 0;
        }

        private c(Context context) {
            this.f28048a = context;
            this.f28049b = context.getResources().getStringArray(C5985R.array.complain_list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m26382a(f fVar) {
            this.f28050c = fVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(final d dVar, int i) {
            String[] strArr = this.f28049b;
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            final String str = strArr[i];
            dVar.f28051a.setText(str);
            dVar.f28051a.setTextColor(Color.parseColor(C6292ip.m22165a().m22170a("#000000")));
            if (i == this.f28049b.length - 1) {
                dVar.f28052b.setVisibility(8);
            }
            dVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.fusion.zm$c$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m26381a(dVar, str, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public d onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new d(View.inflate(this.f28048a, C5985R.layout.asnp_complain_item_multi_one, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m26381a(d dVar, String str, View view) {
            f fVar = this.f28050c;
            if (fVar != null) {
                fVar.mo26375a(view, dVar.getLayoutPosition(), str);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.zm$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class d extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a */
        private final TextView f28051a;

        /* JADX INFO: renamed from: b */
        private final View f28052b;

        public d(View view) {
            super(view);
            this.f28051a = (TextView) view.findViewById(C5985R.id.complain_item_multi_one_title);
            this.f28052b = view.findViewById(C5985R.id.complain_reason_item_divider);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.zm$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface e extends DialogInterface.OnDismissListener, DialogInterface.OnCancelListener, DialogInterface.OnShowListener {
        /* JADX INFO: renamed from: a */
        void mo20800a(String str);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.zm$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo26375a(View view, int i, String str);
    }

    public /* synthetic */ DialogC6825zm(b bVar, a aVar) {
        this(bVar);
    }

    /* JADX INFO: renamed from: b */
    private void m26365b() {
        View viewInflate = View.inflate(getContext(), C5985R.layout.asnp_complain_dialog, null);
        addContentView(viewInflate, new ViewGroup.LayoutParams(-1, -2));
        this.f28035b = (RelativeLayout) viewInflate.findViewById(C5985R.id.complain_dialog_container_rl);
        this.f28036c = (RecyclerView) viewInflate.findViewById(C5985R.id.complain_reasons_list_recycleview);
        this.f28037d = (ImageView) viewInflate.findViewById(C5985R.id.complain_dialog_close_view);
        this.f28038e = (TextView) viewInflate.findViewById(C5985R.id.complain_other_suggest_view);
        this.f28039f = (TextView) viewInflate.findViewById(C5985R.id.complain_other_suggest_title);
        this.f28040g = (RelativeLayout) viewInflate.findViewById(C5985R.id.complain_normal_ui);
        this.f28041h = (RelativeLayout) viewInflate.findViewById(C5985R.id.complain_other_suggest_layout);
        this.f28042i = (EditText) viewInflate.findViewById(C5985R.id.complain_input_other_edittext);
        this.f28043j = (TextView) viewInflate.findViewById(C5985R.id.complain_other_suggest_number_textview);
        this.f28044k = (TextView) viewInflate.findViewById(C5985R.id.complain_other_suggest_submit);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f28036c.setLayoutManager(linearLayoutManager);
        try {
            m26371d();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private void m26368c() {
        c cVar = new c(getContext(), null);
        cVar.m26382a(new f() { // from class: com.beizi.fusion.zm$$ExternalSyntheticLambda2
            @Override // com.beizi.fusion.DialogC6825zm.f
            /* JADX INFO: renamed from: a */
            public final void mo26375a(View view, int i, String str) {
                this.f$0.m26360a(view, i, str);
            }
        });
        this.f28036c.setAdapter(cVar);
    }

    /* JADX INFO: renamed from: d */
    private void m26371d() {
        try {
            if (C6292ip.m22165a().m22172b()) {
                this.f28035b.setBackground(AppCompatResources.getDrawable(getContext(), C5985R.drawable.asnp_complaint_dialog_shape_black));
            } else {
                this.f28035b.setBackground(AppCompatResources.getDrawable(getContext(), C5985R.drawable.asnp_complaint_dialog_shape));
            }
            this.f28038e.setHintTextColor(Color.parseColor(C6292ip.m22165a().m22170a("#666666")));
            this.f28042i.setHintTextColor(Color.parseColor(C6292ip.m22165a().m22170a("#0A0A0A")));
            this.f28042i.setTextColor(Color.parseColor(C6292ip.m22165a().m22170a("#000000")));
            this.f28039f.setTextColor(Color.parseColor(C6292ip.m22165a().m22170a("#000000")));
            AbstractC6770xn.m25743a(getContext(), this.f28044k, C6292ip.m22165a().m22170a("#B4B4B4"), 0, "", 10);
            AbstractC6770xn.m25743a(getContext(), this.f28042i, C6292ip.m22165a().m22170a("#F3F3F3"), 0, "", 3);
        } catch (Exception e2) {
            AbstractC6556rm.m24193a(e2);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m26372e() {
        this.f28038e.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.fusion.zm$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m26359a(view);
            }
        });
        this.f28042i.addTextChangedListener(new a());
    }

    /* JADX INFO: renamed from: f */
    private void m26373f() {
        this.f28037d.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.fusion.zm$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m26366b(view);
            }
        });
        this.f28044k.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.fusion.zm$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m26369c(view);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    private void m26374g() {
        if (this.f28040g.getVisibility() == 0) {
            this.f28040g.setVisibility(8);
            this.f28041h.setVisibility(0);
            m26370c(this.f28042i);
        } else {
            this.f28040g.setVisibility(0);
            this.f28041h.setVisibility(8);
            m26361a(this.f28042i);
        }
    }

    private DialogC6825zm(b bVar) {
        this(bVar.f28046a, C5985R.style.adscope_complaint_dialog);
        this.f28034a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m26360a(View view, int i, String str) {
        m26363a(str);
    }

    private DialogC6825zm(Context context, int i) {
        super(context, i);
        m26365b();
        m26368c();
        m26372e();
        m26373f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m26359a(View view) {
        m26374g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m26369c(View view) {
        m26363a(this.f28042i.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m26364a(boolean z) {
        String str;
        int i;
        if (z) {
            str = "#3380FF";
            i = -16777216;
        } else {
            str = "#B4B4B4";
            i = -1;
        }
        AbstractC6770xn.m25743a(getContext(), this.f28044k, str, 0, "", 10);
        this.f28044k.setTextColor(i);
        this.f28044k.setEnabled(z);
    }

    /* JADX INFO: renamed from: c */
    private void m26370c(final EditText editText) {
        editText.requestFocus();
        new Handler().postDelayed(new Runnable() { // from class: com.beizi.fusion.zm$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m26367b(editText);
            }
        }, 100L);
    }

    /* JADX INFO: renamed from: a */
    private void m26361a(EditText editText) {
        editText.clearFocus();
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: a */
    private void m26363a(String str) {
        if (this.f28034a.f28047b != null) {
            this.f28034a.f28047b.mo20800a(str);
        }
        m26358a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m26366b(View view) {
        if (this.f28041h.getVisibility() == 4) {
            m26374g();
        } else {
            m26358a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m26358a() {
        if (isShowing()) {
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m26367b(EditText editText) {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        inputMethodManager.showSoftInput(editText, 2);
        inputMethodManager.toggleSoftInput(2, 1);
    }
}
