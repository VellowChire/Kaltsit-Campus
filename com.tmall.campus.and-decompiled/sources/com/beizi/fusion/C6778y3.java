package com.beizi.fusion;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.beizi.p235ad.internal.download.BeiZiWebView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.y3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6778y3 extends BaseExpandableListAdapter {

    /* JADX INFO: renamed from: a */
    private Context f27773a;

    /* JADX INFO: renamed from: b */
    private List f27774b;

    /* JADX INFO: renamed from: com.beizi.fusion.y3$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a {

        /* JADX INFO: renamed from: a */
        TextView f27775a;

        /* JADX INFO: renamed from: b */
        BeiZiWebView f27776b;

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.y3$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b {

        /* JADX INFO: renamed from: a */
        TextView f27778a;

        /* JADX INFO: renamed from: b */
        ImageView f27779b;

        /* JADX INFO: renamed from: c */
        View f27780c;

        public b() {
        }
    }

    public C6778y3(Context context, List list) {
        ArrayList arrayList = new ArrayList();
        this.f27774b = arrayList;
        this.f27773a = context;
        arrayList.clear();
        this.f27774b.addAll(list);
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i, int i2) {
        return ((C6810z7) this.f27774b.get(i)).m26295a();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f27773a).inflate(C5985R.layout.beizi_download_dialog_expand_child_item, (ViewGroup) null);
        a aVar = new a();
        aVar.f27775a = (TextView) viewInflate.findViewById(C5985R.id.beizi_addeci_content_tv);
        aVar.f27776b = (BeiZiWebView) viewInflate.findViewById(C5985R.id.beizi_addeci_content_wb);
        viewInflate.setTag(aVar);
        if ("text".equals(((C6810z7) this.f27774b.get(i)).m26297b())) {
            aVar.f27775a.setVisibility(0);
            aVar.f27776b.setVisibility(8);
            aVar.f27775a.setText(((C6810z7) this.f27774b.get(i)).m26295a());
            return viewInflate;
        }
        if ("h5".equals(((C6810z7) this.f27774b.get(i)).m26297b())) {
            aVar.f27775a.setVisibility(8);
            aVar.f27776b.setVisibility(0);
            aVar.f27776b.loadUrl(((C6810z7) this.f27774b.get(i)).m26295a(), AbstractC6193f9.m21180a());
        }
        return viewInflate;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        return 1;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i) {
        return this.f27774b.get(i);
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f27774b.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = LayoutInflater.from(this.f27773a).inflate(C5985R.layout.beizi_download_dialog_expand_parent_item, (ViewGroup) null);
            bVar = new b();
            bVar.f27778a = (TextView) view.findViewById(C5985R.id.beizi_addep_title_tv);
            bVar.f27779b = (ImageView) view.findViewById(C5985R.id.beizi_addep_fold_iv);
            bVar.f27780c = view.findViewById(C5985R.id.beizi_addep_item_divider_view);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        bVar.f27778a.setText(((C6810z7) this.f27774b.get(i)).m26299c());
        if (z) {
            bVar.f27778a.setTextColor(Color.parseColor("#FF8E15"));
            bVar.f27779b.setBackgroundResource(C5985R.mipmap.beizi_icon_arrow_unfold);
        } else {
            bVar.f27778a.setTextColor(Color.parseColor("#333333"));
            bVar.f27779b.setBackgroundResource(C5985R.mipmap.beizi_icon_arrow_fold);
        }
        if (i == 0) {
            bVar.f27780c.setVisibility(8);
            return view;
        }
        bVar.f27780c.setVisibility(0);
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i, int i2) {
        return false;
    }
}
