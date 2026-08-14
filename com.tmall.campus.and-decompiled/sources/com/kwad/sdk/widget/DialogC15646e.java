package com.kwad.sdk.widget;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.sdk.widget.e */
/* JADX INFO: loaded from: classes5.dex */
public final class DialogC15646e extends DialogC15644c {
    private int btA;
    private String btB;
    private int btC;
    private b btx;
    private String bty;
    private String btz;

    /* JADX INFO: renamed from: com.kwad.sdk.widget.e$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo71028a(DialogInterface dialogInterface);

        /* JADX INFO: renamed from: b */
        void mo71029b(DialogInterface dialogInterface);

        /* JADX INFO: renamed from: c */
        void mo71030c(DialogInterface dialogInterface);
    }

    public DialogC15646e(a aVar) {
        super(aVar.mContext);
        m71501a(aVar);
    }

    /* JADX INFO: renamed from: a */
    private void m71501a(a aVar) {
        int color;
        int color2;
        if (aVar.mContext instanceof Activity) {
            setOwnerActivity((Activity) aVar.mContext);
        }
        this.btx = aVar.btx;
        this.bty = aVar.bty;
        this.btz = !TextUtils.isEmpty(aVar.btz) ? aVar.btz : aVar.mContext.getString(C14385R.string.ksad_no_title_common_dialog_positivebtn_title);
        if (aVar.btA == 0) {
            color = aVar.mContext.getResources().getColor(C14385R.color.ksad_no_title_common_dialog_positivebtn_color);
        } else {
            color = aVar.btA;
        }
        this.btA = color;
        this.btB = !TextUtils.isEmpty(aVar.btB) ? aVar.btB : aVar.mContext.getString(C14385R.string.ksad_no_title_common_dialog_negativebtn_title);
        if (aVar.btC == 0) {
            color2 = aVar.mContext.getResources().getColor(C14385R.color.ksad_no_title_common_dialog_negativebtn_color);
        } else {
            color2 = aVar.btC;
        }
        this.btC = color2;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            requestWindowFeature(1);
            setContentView(m71502uU());
            setCanceledOnTouchOutside(true);
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().setLayout(-1, -1);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: uU */
    private View m71502uU() {
        View viewInflate = LayoutInflater.from(C15668m.wrapContextIfNeed(getContext())).inflate(C14385R.layout.ksad_no_title_common_dialog_content_layout, (ViewGroup) null, false);
        viewInflate.findViewById(C14385R.id.ksad_no_title_common_dialog_layout).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.sdk.widget.e.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (DialogC15646e.this.btx != null) {
                    DialogC15646e.this.btx.mo71030c(DialogC15646e.this);
                }
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(C14385R.id.ksad_no_title_common_positive_btn);
        if (!TextUtils.isEmpty(this.btz)) {
            textView.setText(this.btz);
        }
        textView.setTextColor(this.btA);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.sdk.widget.e.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (DialogC15646e.this.btx != null) {
                    DialogC15646e.this.btx.mo71028a(DialogC15646e.this);
                }
            }
        });
        TextView textView2 = (TextView) viewInflate.findViewById(C14385R.id.ksad_no_title_common_negative_btn);
        if (!TextUtils.isEmpty(this.btB)) {
            textView2.setText(this.btB);
        }
        textView2.setTextColor(this.btC);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.sdk.widget.e.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (DialogC15646e.this.btx != null) {
                    DialogC15646e.this.btx.mo71029b(DialogC15646e.this);
                }
            }
        });
        ((TextView) viewInflate.findViewById(C14385R.id.ksad_no_title_common_content_text)).setText(this.bty);
        return viewInflate;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.widget.e$a */
    public static class a {
        private int btA;
        private String btB;
        private int btC;
        private b btx;
        private String bty;
        private String btz;
        private Context mContext;

        public a(@NonNull Context context) {
            this.mContext = context;
        }

        /* JADX INFO: renamed from: iG */
        public final a m71512iG(@NonNull String str) {
            this.bty = str;
            return this;
        }

        /* JADX INFO: renamed from: iH */
        public final a m71513iH(String str) {
            this.btz = str;
            return this;
        }

        /* JADX INFO: renamed from: iI */
        public final a m71514iI(String str) {
            this.btB = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m71511a(b bVar) {
            this.btx = bVar;
            return this;
        }

        /* JADX INFO: renamed from: XL */
        public final DialogC15646e m71510XL() {
            return new DialogC15646e(this);
        }
    }
}
