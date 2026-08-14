package com.smartdigimkt.sdk.basead.p1406ui.web;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.smartdigimkt.p1378o2.ViewOnClickListenerC18410o;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class WebLoadFailRefrshView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public View.OnClickListener f69886a;

    public WebLoadFailRefrshView(Context context) {
        super(context);
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "web_load_fail_refresh", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        setOrientation(1);
        setGravity(17);
        findViewById(AbstractC19247k.m78322a(getContext(), "web_load_fail_refresh", "id")).setOnClickListener(new ViewOnClickListenerC18410o(this));
    }

    public void setOnRefreshListener(View.OnClickListener onClickListener) {
        this.f69886a = onClickListener;
    }
}
