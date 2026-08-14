package com.amap.api.col.p0933l;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.OfflineMapActivity;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.tmall.campus.and.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.ep */
/* JADX INFO: compiled from: SearchListAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3927ep extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public List<OfflineMapCity> f6524a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public OfflineMapManager f6525b;

    /* JADX INFO: renamed from: c */
    public Activity f6526c;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    public C3927ep(OfflineMapManager offlineMapManager, OfflineMapActivity offlineMapActivity) {
        this.f6525b = offlineMapManager;
        this.f6526c = offlineMapActivity;
    }

    /* JADX INFO: renamed from: a */
    public final void m4171a(List<OfflineMapCity> list) {
        this.f6524a = list;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f6524a.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.f6524a.get(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00f0 A[Catch: Exception -> 0x0048, TRY_LEAVE, TryCatch #0 {Exception -> 0x0048, blocks: (B:2:0x0000, B:4:0x000a, B:8:0x0051, B:21:0x00ad, B:23:0x00b1, B:24:0x00bc, B:25:0x00c9, B:26:0x00d6, B:27:0x00e3, B:28:0x00f0, B:7:0x004b), top: B:32:0x0000 }] */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View getView(int i, View view, ViewGroup viewGroup) {
        final a aVar;
        try {
            final OfflineMapCity offlineMapCity = this.f6524a.get(i);
            if (view == null) {
                aVar = new a();
                view = C3934ew.m4213a(this.f6526c, R.array.exo_controls_playback_speeds);
                aVar.f6530a = (TextView) view.findViewById(R.dimen.abc_action_bar_subtitle_bottom_margin_material);
                aVar.f6531b = (TextView) view.findViewById(R.dimen.abc_action_button_min_width_overflow_material);
                aVar.f6532c = (TextView) view.findViewById(R.dimen.abc_action_button_min_height_material);
                aVar.f6533d = (ImageView) view.findViewById(R.dimen.abc_action_button_min_width_material);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            aVar.f6533d.setOnClickListener(new View.OnClickListener() { // from class: com.amap.api.col.3l.ep.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    aVar.f6533d.setVisibility(8);
                    aVar.f6532c.setVisibility(0);
                    aVar.f6532c.setText("下载中");
                    try {
                        C3927ep.this.f6525b.downloadByCityName(offlineMapCity.getCity());
                    } catch (AMapException e) {
                        e.printStackTrace();
                    }
                }
            });
            aVar.f6532c.setVisibility(0);
            aVar.f6530a.setText(offlineMapCity.getCity());
            TextView textView = aVar.f6531b;
            textView.setText(String.valueOf(((double) ((int) (((offlineMapCity.getSize() / 1024.0d) / 1024.0d) * 100.0d))) / 100.0d) + " M");
            int state = offlineMapCity.getState();
            if (state == -1) {
                aVar.f6533d.setVisibility(8);
                aVar.f6532c.setText("下载失败");
            } else if (state == 0 || state == 1) {
                aVar.f6533d.setVisibility(8);
                aVar.f6532c.setText("下载中");
            } else if (state == 2) {
                aVar.f6533d.setVisibility(8);
                aVar.f6532c.setText("等待下载");
            } else if (state == 3) {
                aVar.f6533d.setVisibility(8);
                aVar.f6532c.setText("暂停中");
            } else if (state == 4) {
                aVar.f6533d.setVisibility(8);
                aVar.f6532c.setText("已下载");
            } else if (state != 6) {
                switch (state) {
                }
            } else {
                aVar.f6533d.setVisibility(0);
                aVar.f6532c.setVisibility(8);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return view;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ep$a */
    /* JADX INFO: compiled from: SearchListAdapter.java */
    public final class a {

        /* JADX INFO: renamed from: a */
        public TextView f6530a;

        /* JADX INFO: renamed from: b */
        public TextView f6531b;

        /* JADX INFO: renamed from: c */
        public TextView f6532c;

        /* JADX INFO: renamed from: d */
        public ImageView f6533d;

        public a() {
        }
    }
}
