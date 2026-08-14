package com.kwad.components.core.page.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.core.page.widget.a */
/* JADX INFO: loaded from: classes5.dex */
public final class DialogC13885a extends Dialog {
    private final a afT;
    private final String afU;

    /* JADX INFO: renamed from: com.kwad.components.core.page.widget.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo60444a(DialogInterface dialogInterface);

        /* JADX INFO: renamed from: b */
        void mo60445b(DialogInterface dialogInterface);

        /* JADX INFO: renamed from: c */
        void mo60446c(DialogInterface dialogInterface);
    }

    public DialogC13885a(@NonNull Context context, @NonNull a aVar) {
        this(context, null, aVar);
    }

    public DialogC13885a(@NonNull Context context, String str, @NonNull a aVar) {
        super(context);
        if (context instanceof Activity) {
            setOwnerActivity((Activity) context);
        }
        this.afT = aVar;
        this.afU = str;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
        } catch (Exception unused) {
        }
        setContentView(m64367uU());
        setCanceledOnTouchOutside(false);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setLayout(-1, -1);
        setCancelable(false);
    }

    /* JADX INFO: renamed from: uU */
    private View m64367uU() {
        View viewInflate = C15668m.inflate(getContext(), C14385R.layout.ksad_web_exit_intercept_content_layout, null);
        viewInflate.findViewById(C14385R.id.ksad_exit_intercept_dialog_layout).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.widget.a.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC13885a.this.afT.mo60446c(DialogC13885a.this);
            }
        });
        viewInflate.findViewById(C14385R.id.ksad_exit_intercept_content_layout).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.widget.a.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        });
        viewInflate.findViewById(C14385R.id.ksad_web_exit_intercept_positive_btn).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.widget.a.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC13885a.this.afT.mo60444a(DialogC13885a.this);
            }
        });
        viewInflate.findViewById(C14385R.id.ksad_web_exit_intercept_negative_btn).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.widget.a.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC13885a.this.afT.mo60445b(DialogC13885a.this);
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(C14385R.id.ksad_exit_intercept_content);
        if (!TextUtils.isEmpty(this.afU)) {
            textView.setText(this.afU);
        }
        return viewInflate;
    }
}
