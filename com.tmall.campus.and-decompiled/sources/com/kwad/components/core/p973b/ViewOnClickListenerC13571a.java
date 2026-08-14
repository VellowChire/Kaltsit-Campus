package com.kwad.components.core.p973b;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.core.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13571a implements View.OnClickListener {

    /* JADX INFO: renamed from: OY */
    @Nullable
    private TextView f58533OY;

    /* JADX INFO: renamed from: OZ */
    @Nullable
    private ImageView f58534OZ;

    /* JADX INFO: renamed from: Pa */
    @Nullable
    private ImageView f58535Pa;

    /* JADX INFO: renamed from: Pb */
    @Nullable
    private a f58536Pb;

    /* JADX INFO: renamed from: wT */
    private ViewGroup f58537wT;

    /* JADX INFO: renamed from: com.kwad.components.core.b.a$a */
    public interface a {
        /* JADX INFO: renamed from: w */
        void mo62985w(View view);

        /* JADX INFO: renamed from: x */
        void mo62986x(View view);
    }

    public ViewOnClickListenerC13571a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(C14385R.id.ksad_kwad_web_title_bar);
        this.f58537wT = viewGroup2;
        if (viewGroup2 == null) {
            return;
        }
        initView();
    }

    private void initView() {
        this.f58533OY = (TextView) this.f58537wT.findViewById(C14385R.id.ksad_kwad_titlebar_title);
        this.f58534OZ = (ImageView) this.f58537wT.findViewById(C14385R.id.ksad_kwad_web_navi_back);
        ImageView imageView = (ImageView) this.f58537wT.findViewById(C14385R.id.ksad_kwad_web_navi_close);
        this.f58535Pa = imageView;
        imageView.setOnClickListener(this);
        this.f58534OZ.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m62980a(@Nullable a aVar) {
        this.f58536Pb = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m62981a(C13572b c13572b) {
        TextView textView;
        C14994c.m68247d("KsTitleBarHelper", "bindView call model: " + c13572b.toString());
        if (this.f58537wT == null || (textView = this.f58533OY) == null) {
            return;
        }
        textView.setText(c13572b.getTitle());
        int iM62988oG = c13572b.m62988oG();
        if (iM62988oG >= 0) {
            this.f58533OY.setTextColor(iM62988oG);
        }
        int iM62989oH = c13572b.m62989oH();
        if (iM62989oH >= 0) {
            this.f58533OY.setBackgroundColor(iM62989oH);
        }
    }

    @MainThread
    /* JADX INFO: renamed from: ak */
    public final void m62982ak(boolean z) {
        ImageView imageView = this.f58535Pa;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @MainThread
    /* JADX INFO: renamed from: al */
    public final void m62983al(boolean z) {
        ImageView imageView = this.f58534OZ;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: ib */
    public final ViewGroup m62984ib() {
        return this.f58537wT;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f58536Pb == null) {
            return;
        }
        if (view.equals(this.f58535Pa)) {
            this.f58536Pb.mo62986x(view);
        } else if (view.equals(this.f58534OZ)) {
            this.f58536Pb.mo62985w(view);
        }
    }
}
