package com.anythink.core.basead.p106ui.web;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.anythink.core.common.p202v.C5202p;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes2.dex */
public class WebLoadFailRefrshView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private View.OnClickListener f10517a;

    public WebLoadFailRefrshView(Context context) {
        super(context);
        LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "web_load_fail_refresh", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        setOrientation(1);
        setGravity(17);
        findViewById(C5202p.m14641a(getContext(), "web_load_fail_refresh", "id")).setOnClickListener(new ViewOnClickListenerC44851());
    }

    /* JADX INFO: renamed from: a */
    private void m7528a() {
        LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "web_load_fail_refresh", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        setOrientation(1);
        setGravity(17);
        findViewById(C5202p.m14641a(getContext(), "web_load_fail_refresh", "id")).setOnClickListener(new ViewOnClickListenerC44851());
    }

    /* JADX INFO: renamed from: com.anythink.core.basead.ui.web.WebLoadFailRefrshView$1 */
    public class ViewOnClickListenerC44851 implements View.OnClickListener {
        public ViewOnClickListenerC44851() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (WebLoadFailRefrshView.this.f10517a != null) {
                WebLoadFailRefrshView.this.f10517a.onClick(view);
            }
        }
    }

    public void setOnRefreshListener(View.OnClickListener onClickListener) {
        this.f10517a = onClickListener;
    }
}
