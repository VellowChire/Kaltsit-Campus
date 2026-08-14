package com.beizi.fusion;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.beizi.fusion.w5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class DialogC6679w5 extends Dialog {

    /* JADX INFO: renamed from: c */
    private static e f26952c;

    /* JADX INFO: renamed from: a */
    private List f26953a;

    /* JADX INFO: renamed from: b */
    private int f26954b;

    /* JADX INFO: renamed from: com.beizi.fusion.w5$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private RecyclerView f26955a;

        /* JADX INFO: renamed from: b */
        private ImageView f26956b;

        /* JADX INFO: renamed from: c */
        private TextView f26957c;

        /* JADX INFO: renamed from: d */
        private RelativeLayout f26958d;

        /* JADX INFO: renamed from: e */
        private RelativeLayout f26959e;

        /* JADX INFO: renamed from: f */
        private EditText f26960f;

        /* JADX INFO: renamed from: g */
        private TextView f26961g;

        /* JADX INFO: renamed from: h */
        private Button f26962h;

        /* JADX INFO: renamed from: i */
        private View f26963i;

        /* JADX INFO: renamed from: j */
        private DialogC6679w5 f26964j;

        /* JADX INFO: renamed from: k */
        private b f26965k;

        /* JADX INFO: renamed from: l */
        private boolean f26966l;

        /* JADX INFO: renamed from: com.beizi.fusion.w5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class C25944a implements d {
            public C25944a() {
            }

            @Override // com.beizi.fusion.DialogC6679w5.d
            /* JADX INFO: renamed from: a */
            public void mo25215a(View view, int i, String str) {
                a.this.m25205a(str);
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.w5$a$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Context f26968a;

            public b(Context context) {
                this.f26968a = context;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.f26966l = true;
                a aVar = a.this;
                aVar.m25201a(this.f26968a, aVar.f26960f);
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.w5$a$c */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class c implements View.OnClickListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Context f26970a;

            public c(Context context) {
                this.f26970a = context;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.this.f26966l) {
                    a.this.f26966l = false;
                    a aVar = a.this;
                    aVar.m25201a(this.f26970a, aVar.f26960f);
                } else {
                    if (a.this.f26964j != null) {
                        a.this.f26964j.dismiss();
                    }
                    if (a.this.f26965k != null) {
                        a.this.f26965k.mo19104a();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.w5$a$d */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class d implements TextWatcher {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Context f26972a;

            public d(Context context) {
                this.f26972a = context;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String string = charSequence.toString();
                int length = charSequence.length();
                if (string.isEmpty()) {
                    a.this.f26962h.setBackground(ContextCompat.getDrawable(this.f26972a, C5985R.drawable.beizi_complaint_button_disable_shape));
                    a.this.f26962h.setTextColor(this.f26972a.getResources().getColor(android.R.color.white));
                    a.this.f26962h.setEnabled(false);
                } else {
                    a.this.f26962h.setBackground(ContextCompat.getDrawable(this.f26972a, C5985R.drawable.beizi_complaint_button_enable_shape));
                    a.this.f26962h.setTextColor(this.f26972a.getResources().getColor(android.R.color.black));
                    a.this.f26962h.setEnabled(true);
                }
                a.this.f26961g.setText(String.valueOf(length));
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.w5$a$e */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class e implements View.OnClickListener {
            public e() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.m25205a(a.this.f26960f.getText().toString());
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.w5$a$f */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class f extends TimerTask {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Context f26975a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ EditText f26976b;

            public f(Context context, EditText editText) {
                this.f26975a = context;
                this.f26976b = editText;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                InputMethodManager inputMethodManager = (InputMethodManager) this.f26975a.getSystemService("input_method");
                inputMethodManager.showSoftInput(this.f26976b, 2);
                inputMethodManager.toggleSoftInput(2, 1);
            }
        }

        public a(Context context) {
            this.f26964j = new DialogC6679w5(context, C5985R.style.beizi_ad_custom_dialog);
            View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C5985R.layout.beizi_complaint_dialog, (ViewGroup) null, false);
            this.f26963i = viewInflate;
            this.f26964j.addContentView(viewInflate, new ViewGroup.LayoutParams(-1, -2));
            this.f26955a = (RecyclerView) this.f26963i.findViewById(C5985R.id.dislike_reasons_list_recycleview);
            this.f26956b = (ImageView) this.f26963i.findViewById(C5985R.id.complaint_dialog_close_view);
            this.f26957c = (TextView) this.f26963i.findViewById(C5985R.id.complaint_other_suggest_view);
            this.f26958d = (RelativeLayout) this.f26963i.findViewById(C5985R.id.complaint_normal_ui);
            this.f26959e = (RelativeLayout) this.f26963i.findViewById(C5985R.id.complaint_other_suggest_layout);
            this.f26960f = (EditText) this.f26963i.findViewById(C5985R.id.complaint_input_other_edittext);
            this.f26961g = (TextView) this.f26963i.findViewById(C5985R.id.complaint_other_suggest_number_textview);
            this.f26962h = (Button) this.f26963i.findViewById(C5985R.id.complaint_other_suggest_submit);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(1);
            this.f26955a.setLayoutManager(linearLayoutManager);
            DialogC6679w5.f26952c.m25219a(new C25944a());
            this.f26955a.setAdapter(DialogC6679w5.f26952c);
            this.f26957c.setOnClickListener(new b(context));
            this.f26956b.setOnClickListener(new c(context));
            this.f26960f.addTextChangedListener(new d(context));
            this.f26962h.setOnClickListener(new e());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m25205a(String str) {
            b bVar;
            if (!TextUtils.isEmpty(str) && (bVar = this.f26965k) != null) {
                bVar.mo19105a(str);
            }
            DialogC6679w5 dialogC6679w5 = this.f26964j;
            if (dialogC6679w5 != null) {
                dialogC6679w5.dismiss();
            }
            AbstractC6440nh.m23345d("BeiZisAd", str + " 被点击了");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m25201a(Context context, EditText editText) {
            if (this.f26966l) {
                this.f26958d.setVisibility(8);
                this.f26959e.setVisibility(0);
                m25202a(context, true, editText);
            } else {
                this.f26958d.setVisibility(0);
                this.f26959e.setVisibility(8);
                m25202a(context, false, editText);
            }
        }

        /* JADX INFO: renamed from: a */
        private void m25202a(Context context, boolean z, EditText editText) {
            if (z) {
                editText.requestFocus();
                new Timer().schedule(new f(context, editText), 100L);
            } else {
                editText.clearFocus();
                ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
            }
        }

        /* JADX INFO: renamed from: a */
        public a m25213a(b bVar) {
            this.f26965k = bVar;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public DialogC6679w5 m25214a() {
            this.f26964j.setContentView(this.f26963i);
            this.f26964j.setCancelable(true);
            this.f26964j.setCanceledOnTouchOutside(false);
            return this.f26964j;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.w5$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo19104a();

        /* JADX INFO: renamed from: a */
        void mo19105a(String str);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.w5$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c {

        /* JADX INFO: renamed from: a */
        int f26978a;

        /* JADX INFO: renamed from: b */
        String f26979b;

        public c() {
        }

        /* JADX INFO: renamed from: a */
        public void m25217a(int i) {
            this.f26978a = i;
        }

        /* JADX INFO: renamed from: a */
        public String m25216a() {
            return this.f26979b;
        }

        /* JADX INFO: renamed from: a */
        public void m25218a(String str) {
            this.f26979b = str;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.w5$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo25215a(View view, int i, String str);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.w5$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: a */
        private List f26981a;

        /* JADX INFO: renamed from: b */
        public d f26982b;

        /* JADX INFO: renamed from: com.beizi.fusion.w5$e$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RecyclerView.ViewHolder f26984a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f26985b;

            public a(RecyclerView.ViewHolder viewHolder, String str) {
                this.f26984a = viewHolder;
                this.f26985b = str;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                e.this.f26982b.mo25215a(this.f26984a.itemView, this.f26984a.getLayoutPosition(), this.f26985b);
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.w5$e$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a */
            private TextView f26987a;

            /* JADX INFO: renamed from: b */
            private View f26988b;

            public b(View view) {
                super(view);
                this.f26987a = (TextView) view.findViewById(C5985R.id.dislike_item_multi_one_title);
                this.f26988b = view.findViewById(C5985R.id.complaint_reason_item_divider);
            }
        }

        public e(Context context, List list) {
            this.f26981a = list;
        }

        /* JADX INFO: renamed from: a */
        public void m25219a(d dVar) {
            this.f26982b = dVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f26981a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return DialogC6679w5.this.f26954b;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            String strM25216a = ((c) this.f26981a.get(i)).m25216a();
            if (viewHolder instanceof b) {
                b bVar = (b) viewHolder;
                bVar.f26987a.setText(strM25216a);
                if (this.f26981a.size() > 0 && i == this.f26981a.size() - 1) {
                    bVar.f26988b.setVisibility(8);
                }
            }
            if (this.f26982b != null) {
                viewHolder.itemView.setOnClickListener(new a(viewHolder, strM25216a));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(C5985R.layout.beizi_complaint_item_multi_one, viewGroup, false));
        }
    }

    public DialogC6679w5(Context context, int i) {
        super(context, i);
        this.f26953a = null;
        this.f26954b = 1;
        List listM25200b = m25200b();
        this.f26953a = listM25200b;
        f26952c = new e(context, listM25200b);
    }

    /* JADX INFO: renamed from: b */
    private List m25200b() {
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"垃圾广告", "感觉有被冒犯或被歧视", "广告涉及欺诈造假", "广告涉及色情暴力", "广告涉及违禁商品/服务", "对广告内容不感兴趣"};
        for (int i = 0; i < 6; i++) {
            String str = strArr[i];
            c cVar = new c();
            cVar.m25218a(str);
            cVar.m25217a(this.f26954b);
            arrayList.add(cVar);
        }
        return arrayList;
    }
}
