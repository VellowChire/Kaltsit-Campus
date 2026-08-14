package com.beizi.fusion;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.beizi.fusion.DialogC6679w5;

/* JADX INFO: renamed from: com.beizi.fusion.x5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6752x5 {

    /* JADX INFO: renamed from: a */
    private TextView f27551a;

    /* JADX INFO: renamed from: b */
    private b f27552b;

    /* JADX INFO: renamed from: com.beizi.fusion.x5$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: com.beizi.fusion.x5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class C25947a implements DialogC6679w5.b {
            public C25947a() {
            }

            @Override // com.beizi.fusion.DialogC6679w5.b
            /* JADX INFO: renamed from: a */
            public void mo19104a() {
            }

            @Override // com.beizi.fusion.DialogC6679w5.b
            /* JADX INFO: renamed from: a */
            public void mo19105a(String str) {
                if (C6752x5.this.f27552b != null) {
                    C6752x5.this.f27552b.mo20978a(str);
                }
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Context context = C6752x5.this.f27551a.getContext();
                View rootView = C6752x5.this.f27551a.getRootView();
                if (rootView != null) {
                    context = rootView.getContext();
                }
                DialogC6679w5.a aVar = new DialogC6679w5.a(context);
                aVar.m25213a(new C25947a());
                aVar.m25214a().show();
            } catch (Exception e) {
                AbstractC6396mh.m23009b("BeiZis", "e ：" + e);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x5$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo20978a(String str);
    }

    /* JADX INFO: renamed from: a */
    public void m25695a(Context context, ViewGroup viewGroup, String str) {
        try {
            m25692a(context, str);
            TextView textView = this.f27551a;
            if (textView != null) {
                viewGroup.addView(textView);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25692a(Context context, String str) {
        try {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            TextView textView = new TextView(context);
            this.f27551a = textView;
            textView.setText("投诉");
            this.f27551a.setTextColor(Color.parseColor("#FFFFFF"));
            AbstractC6798yn.m26179a(this.f27551a, "#99000000", 0, "", 30);
            if ("1".equals(str)) {
                this.f27551a.setTextSize(2, 13.0f);
                this.f27551a.setPadding(AbstractC6670vo.m25097a(context, 12.0f), AbstractC6670vo.m25097a(context, 1.0f), AbstractC6670vo.m25097a(context, 12.0f), AbstractC6670vo.m25097a(context, 1.0f));
                layoutParams.leftMargin = 18;
                layoutParams.topMargin = 18;
            } else if ("2".equals(str)) {
                this.f27551a.setTextSize(2, 13.0f);
                this.f27551a.setPadding(AbstractC6670vo.m25097a(context, 12.0f), AbstractC6670vo.m25097a(context, 1.0f), AbstractC6670vo.m25097a(context, 12.0f), AbstractC6670vo.m25097a(context, 1.0f));
                layoutParams.leftMargin = AbstractC6670vo.m25097a(context, 16.0f);
                layoutParams.topMargin = AbstractC6670vo.m25097a(context, 16.0f);
            } else if ("3".equals(str)) {
                this.f27551a.setTextSize(2, 10.0f);
                this.f27551a.setPadding(AbstractC6670vo.m25097a(context, 11.0f), AbstractC6670vo.m25097a(context, 1.0f), AbstractC6670vo.m25097a(context, 11.0f), AbstractC6670vo.m25097a(context, 1.0f));
                layoutParams.leftMargin = 16;
                layoutParams.topMargin = 16;
            }
            this.f27551a.setLayoutParams(layoutParams);
            m25694a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25694a() {
        try {
            this.f27551a.setOnClickListener(new a());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25696a(b bVar) {
        this.f27552b = bVar;
    }
}
