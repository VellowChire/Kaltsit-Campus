package com.amap.api.col.p0933l;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.tmall.campus.and.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.en */
/* JADX INFO: compiled from: OfflineDownloadedAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3925en extends BaseExpandableListAdapter implements ExpandableListView.OnGroupCollapseListener, ExpandableListView.OnGroupExpandListener {

    /* JADX INFO: renamed from: b */
    public boolean[] f6507b;

    /* JADX INFO: renamed from: c */
    public Context f6508c;

    /* JADX INFO: renamed from: d */
    public ViewOnClickListenerC3930es f6509d;

    /* JADX INFO: renamed from: f */
    public ViewOnTouchListenerC3932eu f6511f;

    /* JADX INFO: renamed from: g */
    public OfflineMapManager f6512g;

    /* JADX INFO: renamed from: e */
    public List<OfflineMapProvince> f6510e = new ArrayList();

    /* JADX INFO: renamed from: a */
    public List<OfflineMapProvince> f6506a = new ArrayList();

    @Override // android.widget.ExpandableListAdapter
    public final long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public final long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean isChildSelectable(int i, int i2) {
        return true;
    }

    public C3925en(Context context, ViewOnTouchListenerC3932eu viewOnTouchListenerC3932eu, OfflineMapManager offlineMapManager, List<OfflineMapProvince> list) {
        this.f6508c = context;
        this.f6511f = viewOnTouchListenerC3932eu;
        this.f6512g = offlineMapManager;
        if (list != null && list.size() > 0) {
            this.f6510e.clear();
            this.f6510e.addAll(list);
            for (OfflineMapProvince offlineMapProvince : this.f6510e) {
                if (offlineMapProvince != null && offlineMapProvince.getDownloadedCityList().size() > 0) {
                    this.f6506a.add(offlineMapProvince);
                }
            }
        }
        this.f6507b = new boolean[this.f6506a.size()];
    }

    /* JADX INFO: renamed from: a */
    public final void m4165a() {
        for (OfflineMapProvince offlineMapProvince : this.f6510e) {
            if (offlineMapProvince.getDownloadedCityList().size() > 0 && !this.f6506a.contains(offlineMapProvince)) {
                this.f6506a.add(offlineMapProvince);
            }
        }
        this.f6507b = new boolean[this.f6506a.size()];
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: b */
    public final void m4166b() {
        try {
            for (int size = this.f6506a.size(); size > 0; size--) {
                OfflineMapProvince offlineMapProvince = this.f6506a.get(size - 1);
                if (offlineMapProvince.getDownloadedCityList().size() == 0) {
                    this.f6506a.remove(offlineMapProvince);
                }
            }
            this.f6507b = new boolean[this.f6506a.size()];
            notifyDataSetChanged();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getGroupCount() {
        return this.f6506a.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getChildrenCount(int i) {
        return this.f6506a.get(i).getDownloadedCityList().size();
    }

    @Override // android.widget.ExpandableListAdapter
    public final Object getGroup(int i) {
        return this.f6506a.get(i).getProvinceName();
    }

    @Override // android.widget.ExpandableListAdapter
    public final Object getChild(int i, int i2) {
        return this.f6506a.get(i).getDownloadedCityList().get(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = (RelativeLayout) C3934ew.m4213a(this.f6508c, R.array.preview_array);
        }
        TextView textView = (TextView) view.findViewById(R.dimen.abc_alert_dialog_button_dimen);
        ImageView imageView = (ImageView) view.findViewById(R.dimen.abc_button_inset_horizontal_material);
        textView.setText(this.f6506a.get(i).getProvinceName());
        if (this.f6507b[i]) {
            imageView.setImageDrawable(C3934ew.m4211a().getDrawable(R.animator.fragment_fade_enter));
        } else {
            imageView.setImageDrawable(C3934ew.m4211a().getDrawable(R.animator.fragment_fade_exit));
        }
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        a aVar;
        if (view != null) {
            aVar = (a) view.getTag();
        } else {
            aVar = new a();
            ViewOnClickListenerC3930es viewOnClickListenerC3930es = new ViewOnClickListenerC3930es(this.f6508c, this.f6512g);
            this.f6509d = viewOnClickListenerC3930es;
            viewOnClickListenerC3930es.m4177a(2);
            view = this.f6509d.m4176a();
            aVar.f6515a = this.f6509d;
            view.setTag(aVar);
        }
        OfflineMapProvince offlineMapProvince = this.f6506a.get(i);
        if (i2 < offlineMapProvince.getDownloadedCityList().size()) {
            final OfflineMapCity offlineMapCity = offlineMapProvince.getDownloadedCityList().get(i2);
            aVar.f6515a.m4179a(offlineMapCity);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.amap.api.col.3l.en.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C3925en.this.f6511f.m4196a(offlineMapCity);
                }
            });
        }
        return view;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.en$a */
    /* JADX INFO: compiled from: OfflineDownloadedAdapter.java */
    public final class a {

        /* JADX INFO: renamed from: a */
        public ViewOnClickListenerC3930es f6515a;

        public a() {
        }
    }

    @Override // android.widget.ExpandableListView.OnGroupCollapseListener
    public final void onGroupCollapse(int i) {
        this.f6507b[i] = false;
    }

    @Override // android.widget.ExpandableListView.OnGroupExpandListener
    public final void onGroupExpand(int i) {
        this.f6507b[i] = true;
    }
}
