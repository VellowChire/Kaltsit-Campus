package com.byazt.p440im;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.byazt.kur.C8704a;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 148, 2450})
public class TTDislikeScrollListView extends ListView {

    /* JADX INFO: renamed from: a */
    public AdapterView.OnItemClickListener f36845a;

    /* JADX INFO: renamed from: t */
    public AdapterView.OnItemClickListener f36846t;

    /* JADX INFO: renamed from: vf */
    public C8704a f36847vf;

    public TTDislikeScrollListView(Context context) {
        super(context);
        this.f36846t = new AdapterView.OnItemClickListener() { // from class: com.byazt.im.TTDislikeScrollListView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (TTDislikeScrollListView.this.getAdapter() != null && TTDislikeScrollListView.this.getAdapter().getItem(i) != null && (TTDislikeScrollListView.this.getAdapter().getItem(i) instanceof C9907w)) {
                    C9907w c9907w = (C9907w) TTDislikeScrollListView.this.getAdapter().getItem(i);
                    if (c9907w.hasSecondOptions()) {
                        return;
                    }
                    if (TTDislikeScrollListView.this.f36845a != null) {
                        TTDislikeScrollListView.this.f36845a.onItemClick(adapterView, view, i, j);
                    }
                    if (TTDislikeScrollListView.this.f36847vf != null) {
                        TTDislikeScrollListView.this.f36847vf.m40350vf(c9907w);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("adapter数据异常，必须为FilterWord");
            }
        };
        m38331vf();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
    }

    /* JADX INFO: renamed from: vf */
    private void m38331vf() {
        super.setOnItemClickListener(this.f36846t);
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f36845a = onItemClickListener;
    }

    public void setDislikeController(C8704a c8704a) {
        this.f36847vf = c8704a;
    }
}
