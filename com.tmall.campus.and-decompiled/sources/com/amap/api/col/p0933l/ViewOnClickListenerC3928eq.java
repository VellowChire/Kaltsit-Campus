package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.tmall.campus.and.R;

/* JADX INFO: renamed from: com.amap.api.col.3l.eq */
/* JADX INFO: compiled from: BottomDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3928eq extends AbstractDialogC3929er implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public OfflineMapManager f6535a;

    /* JADX INFO: renamed from: b */
    public View f6536b;

    /* JADX INFO: renamed from: c */
    public TextView f6537c;

    /* JADX INFO: renamed from: d */
    public TextView f6538d;

    /* JADX INFO: renamed from: e */
    public TextView f6539e;

    /* JADX INFO: renamed from: f */
    public TextView f6540f;

    /* JADX INFO: renamed from: g */
    public int f6541g;

    /* JADX INFO: renamed from: h */
    public String f6542h;

    public ViewOnClickListenerC3928eq(Context context, OfflineMapManager offlineMapManager) {
        super(context);
        this.f6535a = offlineMapManager;
    }

    @Override // com.amap.api.col.p0933l.AbstractDialogC3929er
    /* JADX INFO: renamed from: a */
    public final void mo4172a() {
        View viewM4213a = C3934ew.m4213a(getContext(), R.array.complain_list);
        this.f6536b = viewM4213a;
        setContentView(viewM4213a);
        this.f6536b.setOnClickListener(new View.OnClickListener() { // from class: com.amap.api.col.3l.eq.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewOnClickListenerC3928eq.this.dismiss();
            }
        });
        this.f6537c = (TextView) this.f6536b.findViewById(R.dimen.abc_action_bar_overflow_padding_end_material);
        TextView textView = (TextView) this.f6536b.findViewById(R.dimen.abc_action_bar_overflow_padding_start_material);
        this.f6538d = textView;
        textView.setText("暂停下载");
        this.f6539e = (TextView) this.f6536b.findViewById(R.dimen.abc_action_bar_stacked_max_height);
        this.f6540f = (TextView) this.f6536b.findViewById(R.dimen.abc_action_bar_stacked_tab_max_width);
        this.f6538d.setOnClickListener(this);
        this.f6539e.setOnClickListener(this);
        this.f6540f.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m4173a(int i, String str) {
        this.f6537c.setText(str);
        if (i == 0) {
            this.f6538d.setText("暂停下载");
            this.f6538d.setVisibility(0);
            this.f6539e.setText("取消下载");
        }
        if (i == 2) {
            this.f6538d.setVisibility(8);
            this.f6539e.setText("取消下载");
        } else if (i == -1 || i == 101 || i == 102 || i == 103) {
            this.f6538d.setText("继续下载");
            this.f6538d.setVisibility(0);
        } else if (i == 3) {
            this.f6538d.setVisibility(0);
            this.f6538d.setText("继续下载");
            this.f6539e.setText("取消下载");
        } else if (i == 4) {
            this.f6539e.setText("删除");
            this.f6538d.setVisibility(8);
        }
        this.f6541g = i;
        this.f6542h = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            int id = view.getId();
            if (id != R.dimen.abc_action_bar_overflow_padding_start_material) {
                if (id != R.dimen.abc_action_bar_stacked_max_height) {
                    if (id == R.dimen.abc_action_bar_stacked_tab_max_width) {
                        dismiss();
                        return;
                    }
                    return;
                } else {
                    if (TextUtils.isEmpty(this.f6542h)) {
                        return;
                    }
                    this.f6535a.remove(this.f6542h);
                    dismiss();
                    return;
                }
            }
            int i = this.f6541g;
            if (i == 0) {
                this.f6538d.setText("继续下载");
                this.f6535a.pauseByName(this.f6542h);
            } else if (i == 3 || i == -1 || i == 101 || i == 102 || i == 103) {
                this.f6538d.setText("暂停下载");
                this.f6535a.downloadByCityName(this.f6542h);
            }
            dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
