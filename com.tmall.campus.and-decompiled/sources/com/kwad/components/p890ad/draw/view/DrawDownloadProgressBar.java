package com.kwad.components.p890ad.draw.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class DrawDownloadProgressBar extends FrameLayout {

    /* JADX INFO: renamed from: gl */
    private TextProgressBar f55240gl;

    /* JADX INFO: renamed from: gm */
    private View f55241gm;
    private Context mContext;

    public DrawDownloadProgressBar(@NonNull Context context) {
        super(context);
        m59406B(context);
    }

    public DrawDownloadProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m59406B(context);
    }

    public DrawDownloadProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m59406B(context);
    }

    /* JADX INFO: renamed from: B */
    private void m59406B(Context context) {
        this.mContext = context;
        C15668m.inflate(context, C14385R.layout.ksad_draw_download_bar, this);
        this.f55240gl = (TextProgressBar) findViewById(C14385R.id.ksad_download_progress);
        View viewFindViewById = findViewById(C14385R.id.ksad_download_progress_cover);
        this.f55241gm = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.draw.view.DrawDownloadProgressBar.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DrawDownloadProgressBar.this.performClick();
            }
        });
    }

    public void setTextSize(int i) {
        this.f55240gl.setTextDimen(C14445a.m66635a(getContext(), i));
    }

    public void setTextColor(int i) {
        this.f55240gl.setTextColor(i);
    }

    /* JADX INFO: renamed from: e */
    public final void m59407e(String str, int i) {
        if (i == 0 || i == getMax()) {
            this.f55241gm.setVisibility(0);
        } else {
            this.f55241gm.setVisibility(8);
        }
        this.f55240gl.m64365e(str, i);
    }

    public int getMax() {
        return this.f55240gl.getMax();
    }
}
