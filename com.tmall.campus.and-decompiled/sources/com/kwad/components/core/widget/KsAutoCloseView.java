package com.kwad.components.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class KsAutoCloseView extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: Fz */
    private static String f59523Fz = "%s秒后自动关闭";
    private TextView awl;
    private ImageView awm;
    private InterfaceC14199a awn;
    private boolean awo;
    private boolean awp;
    private int countDown;

    /* JADX INFO: renamed from: com.kwad.components.core.widget.KsAutoCloseView$a */
    public interface InterfaceC14199a {
        /* JADX INFO: renamed from: en */
        void mo60385en();

        /* JADX INFO: renamed from: eo */
        void mo60386eo();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m65445e(KsAutoCloseView ksAutoCloseView) {
        int i = ksAutoCloseView.countDown;
        ksAutoCloseView.countDown = i - 1;
        return i;
    }

    public KsAutoCloseView(Context context) {
        super(context);
        this.countDown = 10;
        this.awo = true;
        this.awp = false;
        m65438A(context);
    }

    public KsAutoCloseView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.countDown = 10;
        this.awo = true;
        this.awp = false;
        m65438A(context);
    }

    public KsAutoCloseView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.countDown = 10;
        this.awo = true;
        this.awp = false;
        m65438A(context);
    }

    public void setViewListener(InterfaceC14199a interfaceC14199a) {
        this.awn = interfaceC14199a;
    }

    @RequiresApi(api = 21)
    public KsAutoCloseView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.countDown = 10;
        this.awo = true;
        this.awp = false;
        m65438A(context);
    }

    /* JADX INFO: renamed from: A */
    private void m65438A(Context context) {
        C15668m.inflate(context, C14385R.layout.ksad_auto_close, this);
        this.awl = (TextView) findViewById(C14385R.id.ksad_auto_close_text);
        ImageView imageView = (ImageView) findViewById(C14385R.id.ksad_auto_close_btn);
        this.awm = imageView;
        imageView.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: au */
    public final void m65446au(int i) {
        if (i <= 0) {
            return;
        }
        this.countDown = i;
        post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.widget.KsAutoCloseView.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (KsAutoCloseView.this.awo) {
                    if (!KsAutoCloseView.this.awp) {
                        if (KsAutoCloseView.this.countDown == 0) {
                            if (KsAutoCloseView.this.awn != null) {
                                KsAutoCloseView.this.awn.mo60385en();
                                return;
                            }
                            return;
                        } else {
                            KsAutoCloseView ksAutoCloseView = KsAutoCloseView.this;
                            ksAutoCloseView.m65439R(ksAutoCloseView.countDown);
                            KsAutoCloseView.m65445e(KsAutoCloseView.this);
                            KsAutoCloseView.this.postDelayed(this, 1000L);
                            return;
                        }
                    }
                    KsAutoCloseView.this.postDelayed(this, 1000L);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m65439R(int i) {
        this.awl.setText(String.format(f59523Fz, Integer.valueOf(i)));
    }

    public void setCountDownPaused(boolean z) {
        this.awp = z;
    }

    /* JADX INFO: renamed from: bq */
    public final void m65447bq(boolean z) {
        this.awo = z;
        int i = z ? 0 : 8;
        TextView textView = this.awl;
        if (textView != null) {
            textView.setVisibility(i);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.awn != null && view.equals(this.awm)) {
            this.awn.mo60386eo();
        }
    }
}
