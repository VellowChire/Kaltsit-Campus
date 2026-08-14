package com.amap.api.col.p0933l;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.tmall.campus.and.R;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.eo */
/* JADX INFO: compiled from: OfflineListAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3926eo extends BaseExpandableListAdapter implements ExpandableListView.OnGroupCollapseListener, ExpandableListView.OnGroupExpandListener {

    /* JADX INFO: renamed from: a */
    public boolean[] f6517a;

    /* JADX INFO: renamed from: b */
    public int f6518b = -1;

    /* JADX INFO: renamed from: c */
    public List<OfflineMapProvince> f6519c;

    /* JADX INFO: renamed from: d */
    public OfflineMapManager f6520d;

    /* JADX INFO: renamed from: e */
    public Context f6521e;

    @Override // android.widget.ExpandableListAdapter
    public final Object getChild(int i, int i2) {
        return null;
    }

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
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean isChildSelectable(int i, int i2) {
        return true;
    }

    public C3926eo(List<OfflineMapProvince> list, OfflineMapManager offlineMapManager, Context context) {
        this.f6519c = list;
        this.f6520d = offlineMapManager;
        this.f6521e = context;
        this.f6517a = new boolean[list.size()];
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getGroupCount() {
        int i = this.f6518b;
        return i == -1 ? this.f6519c.size() : i;
    }

    @Override // android.widget.ExpandableListAdapter
    public final Object getGroup(int i) {
        return this.f6519c.get(i).getProvinceName();
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getChildrenCount(int i) {
        if (m4168a(i)) {
            return this.f6519c.get(i).getCityList().size();
        }
        return this.f6519c.get(i).getCityList().size();
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = (RelativeLayout) C3934ew.m4213a(this.f6521e, R.array.preview_array);
        }
        TextView textView = (TextView) view.findViewById(R.dimen.abc_alert_dialog_button_dimen);
        ImageView imageView = (ImageView) view.findViewById(R.dimen.abc_button_inset_horizontal_material);
        textView.setText(this.f6519c.get(i).getProvinceName());
        if (this.f6517a[i]) {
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
            ViewOnClickListenerC3930es viewOnClickListenerC3930es = new ViewOnClickListenerC3930es(this.f6521e, this.f6520d);
            viewOnClickListenerC3930es.m4177a(1);
            View viewM4176a = viewOnClickListenerC3930es.m4176a();
            aVar.f6522a = viewOnClickListenerC3930es;
            viewM4176a.setTag(aVar);
            view = viewM4176a;
        }
        aVar.f6522a.m4179a(this.f6519c.get(i).getCityList().get(i2));
        return view;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4168a(int i) {
        return (i == 0 || i == getGroupCount() - 1) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final void m4167a() {
        this.f6518b = -1;
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: b */
    public final void m4169b() {
        this.f6518b = 0;
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.eo$a */
    /* JADX INFO: compiled from: OfflineListAdapter.java */
    public final class a {

        /* JADX INFO: renamed from: a */
        public ViewOnClickListenerC3930es f6522a;

        public a() {
        }
    }

    @Override // android.widget.ExpandableListView.OnGroupCollapseListener
    public final void onGroupCollapse(int i) {
        this.f6517a[i] = false;
    }

    @Override // android.widget.ExpandableListView.OnGroupExpandListener
    public final void onGroupExpand(int i) {
        this.f6517a[i] = true;
    }
}
