package com.amap.api.col.p0933l;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.AutoCompleteTextView;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.amap.api.maps.offlinemap.DownLoadExpandListView;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.amap.api.offlineservice.AbstractC4310a;
import com.tmall.campus.and.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.eu */
/* JADX INFO: compiled from: OfflineMapPage.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC3932eu extends AbstractC4310a implements TextWatcher, View.OnTouchListener, AbsListView.OnScrollListener, OfflineMapManager.OfflineLoadedListener, OfflineMapManager.OfflineMapDownloadListener {

    /* JADX INFO: renamed from: b */
    public ImageView f6559b;

    /* JADX INFO: renamed from: c */
    public RelativeLayout f6560c;

    /* JADX INFO: renamed from: d */
    public DownLoadExpandListView f6561d;

    /* JADX INFO: renamed from: e */
    public ListView f6562e;

    /* JADX INFO: renamed from: f */
    public ExpandableListView f6563f;

    /* JADX INFO: renamed from: g */
    public ImageView f6564g;

    /* JADX INFO: renamed from: h */
    public ImageView f6565h;

    /* JADX INFO: renamed from: i */
    public AutoCompleteTextView f6566i;

    /* JADX INFO: renamed from: j */
    public RelativeLayout f6567j;

    /* JADX INFO: renamed from: k */
    public RelativeLayout f6568k;

    /* JADX INFO: renamed from: l */
    public ImageView f6569l;

    /* JADX INFO: renamed from: m */
    public ImageView f6570m;

    /* JADX INFO: renamed from: n */
    public RelativeLayout f6571n;

    /* JADX INFO: renamed from: p */
    public C3926eo f6573p;

    /* JADX INFO: renamed from: r */
    public C3925en f6575r;

    /* JADX INFO: renamed from: s */
    public C3927ep f6576s;

    /* JADX INFO: renamed from: x */
    public ViewOnClickListenerC3928eq f6581x;

    /* JADX INFO: renamed from: o */
    public List<OfflineMapProvince> f6572o = new ArrayList();

    /* JADX INFO: renamed from: q */
    public OfflineMapManager f6574q = null;

    /* JADX INFO: renamed from: t */
    public boolean f6577t = true;

    /* JADX INFO: renamed from: u */
    public boolean f6578u = true;

    /* JADX INFO: renamed from: v */
    public int f6579v = -1;

    /* JADX INFO: renamed from: w */
    public long f6580w = 0;

    /* JADX INFO: renamed from: y */
    public boolean f6582y = true;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapManager.OfflineMapDownloadListener
    public final void onCheckUpdate(boolean z, String str) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // com.amap.api.offlineservice.AbstractC4310a
    /* JADX INFO: renamed from: b */
    public final void mo4198b() {
        View viewM4213a = C3934ew.m4213a(this.f9357a, R.array.WheelArrayDefault);
        DownLoadExpandListView downLoadExpandListView = (DownLoadExpandListView) viewM4213a.findViewById(R.dimen.abc_action_bar_default_padding_end_material);
        this.f6561d = downLoadExpandListView;
        downLoadExpandListView.setOnTouchListener(this);
        this.f6567j = (RelativeLayout) viewM4213a.findViewById(R.dimen.abc_action_bar_content_inset_material);
        this.f6564g = (ImageView) viewM4213a.findViewById(R.dimen.abc_action_bar_default_height_material);
        this.f6567j.setOnClickListener(this.f9357a);
        this.f6568k = (RelativeLayout) viewM4213a.findViewById(R.dimen.abc_action_bar_elevation_material);
        this.f6565h = (ImageView) viewM4213a.findViewById(R.dimen.abc_action_bar_icon_vertical_padding_material);
        this.f6568k.setOnClickListener(this.f9357a);
        this.f6571n = (RelativeLayout) viewM4213a.findViewById(R.dimen.abc_action_bar_default_padding_start_material);
        ImageView imageView = (ImageView) this.f6560c.findViewById(R.dimen.abc_button_padding_vertical_material);
        this.f6559b = imageView;
        imageView.setOnClickListener(this.f9357a);
        this.f6570m = (ImageView) this.f6560c.findViewById(R.dimen.abc_config_prefDialogWidth);
        ImageView imageView2 = (ImageView) this.f6560c.findViewById(R.dimen.abc_control_inset_material);
        this.f6569l = imageView2;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.amap.api.col.3l.eu.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    ViewOnTouchListenerC3932eu.this.f6566i.setText("");
                    ViewOnTouchListenerC3932eu.this.f6569l.setVisibility(8);
                    ViewOnTouchListenerC3932eu.this.m4197a(false);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ViewOnTouchListenerC3932eu.this.f6570m.getLayoutParams();
                    layoutParams.leftMargin = ViewOnTouchListenerC3932eu.this.m6971a(95.0f);
                    ViewOnTouchListenerC3932eu.this.f6570m.setLayoutParams(layoutParams);
                    ViewOnTouchListenerC3932eu.this.f6566i.setPadding(ViewOnTouchListenerC3932eu.this.m6971a(105.0f), 0, 0, 0);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        this.f6560c.findViewById(R.dimen.abc_control_padding_material).setOnTouchListener(this);
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) this.f6560c.findViewById(R.dimen.abc_control_corner_material);
        this.f6566i = autoCompleteTextView;
        autoCompleteTextView.addTextChangedListener(this);
        this.f6566i.setOnTouchListener(this);
        this.f6562e = (ListView) this.f6560c.findViewById(R.dimen.abc_dialog_fixed_height_major);
        ExpandableListView expandableListView = (ExpandableListView) this.f6560c.findViewById(R.dimen.abc_dialog_corner_radius_material);
        this.f6563f = expandableListView;
        expandableListView.addHeaderView(viewM4213a);
        this.f6563f.setOnTouchListener(this);
        this.f6563f.setOnScrollListener(this);
        try {
            OfflineMapManager offlineMapManager = new OfflineMapManager(this.f9357a, this);
            this.f6574q = offlineMapManager;
            offlineMapManager.setOnOfflineLoadedListener(this);
        } catch (Exception e) {
            Log.e("OfflineMapPage", "e=".concat(String.valueOf(e)));
        }
        m4205i();
        C3926eo c3926eo = new C3926eo(this.f6572o, this.f6574q, this.f9357a);
        this.f6573p = c3926eo;
        this.f6563f.setAdapter(c3926eo);
        this.f6563f.setOnGroupCollapseListener(this.f6573p);
        this.f6563f.setOnGroupExpandListener(this.f6573p);
        this.f6563f.setGroupIndicator(null);
        if (this.f6577t) {
            this.f6565h.setBackgroundResource(R.animator.design_appbar_state_list_animator);
            this.f6563f.setVisibility(0);
        } else {
            this.f6565h.setBackgroundResource(R.animator.fragment_close_exit);
            this.f6563f.setVisibility(8);
        }
        if (this.f6578u) {
            this.f6564g.setBackgroundResource(R.animator.design_appbar_state_list_animator);
            this.f6561d.setVisibility(0);
        } else {
            this.f6564g.setBackgroundResource(R.animator.fragment_close_exit);
            this.f6561d.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4202f() {
        try {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f6570m.getLayoutParams();
            layoutParams.leftMargin = m6971a(18.0f);
            this.f6570m.setLayoutParams(layoutParams);
            this.f6566i.setPadding(m6971a(30.0f), 0, 0, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.offlineservice.AbstractC4310a
    /* JADX INFO: renamed from: a */
    public final void mo4195a(View view) {
        try {
            int id = view.getId();
            if (id == R.dimen.abc_button_padding_vertical_material) {
                this.f9357a.closeScr();
                return;
            }
            if (id == R.dimen.abc_action_bar_content_inset_material) {
                if (this.f6578u) {
                    this.f6561d.setVisibility(8);
                    this.f6564g.setBackgroundResource(R.animator.fragment_close_exit);
                    this.f6578u = false;
                    return;
                } else {
                    this.f6561d.setVisibility(0);
                    this.f6564g.setBackgroundResource(R.animator.design_appbar_state_list_animator);
                    this.f6578u = true;
                    return;
                }
            }
            if (id == R.dimen.abc_action_bar_elevation_material) {
                if (this.f6577t) {
                    this.f6573p.m4169b();
                    this.f6565h.setBackgroundResource(R.animator.fragment_close_exit);
                    this.f6577t = false;
                } else {
                    this.f6573p.m4167a();
                    this.f6565h.setBackgroundResource(R.animator.design_appbar_state_list_animator);
                    this.f6577t = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.offlineservice.AbstractC4310a
    /* JADX INFO: renamed from: d */
    public final RelativeLayout mo4200d() {
        if (this.f6560c == null) {
            this.f6560c = (RelativeLayout) C3934ew.m4213a(this.f9357a, R.array.week_string_array);
        }
        return this.f6560c;
    }

    @Override // com.amap.api.offlineservice.AbstractC4310a
    /* JADX INFO: renamed from: e */
    public final void mo4201e() {
        this.f6574q.destroy();
    }

    /* JADX INFO: renamed from: g */
    public final void m4203g() {
        m4205i();
        C3927ep c3927ep = new C3927ep(this.f6574q, this.f9357a);
        this.f6576s = c3927ep;
        this.f6562e.setAdapter((ListAdapter) c3927ep);
    }

    /* JADX INFO: renamed from: h */
    public final void m4204h() {
        C3925en c3925en = new C3925en(this.f9357a, this, this.f6574q, this.f6572o);
        this.f6575r = c3925en;
        this.f6561d.setAdapter(c3925en);
        this.f6575r.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: a */
    public final void m4196a(OfflineMapCity offlineMapCity) {
        try {
            if (this.f6581x == null) {
                this.f6581x = new ViewOnClickListenerC3928eq(this.f9357a, this.f6574q);
            }
            this.f6581x.m4173a(offlineMapCity.getState(), offlineMapCity.getCity());
            this.f6581x.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m4205i() {
        ArrayList<OfflineMapProvince> offlineMapProvinceList = this.f6574q.getOfflineMapProvinceList();
        this.f6572o.clear();
        this.f6572o.add(null);
        ArrayList<OfflineMapCity> arrayList = new ArrayList<>();
        ArrayList<OfflineMapCity> arrayList2 = new ArrayList<>();
        ArrayList<OfflineMapCity> arrayList3 = new ArrayList<>();
        for (int i = 0; i < offlineMapProvinceList.size(); i++) {
            OfflineMapProvince offlineMapProvince = offlineMapProvinceList.get(i);
            if (offlineMapProvince.getCityList().size() != 1) {
                this.f6572o.add(i + 1, offlineMapProvince);
            } else {
                String provinceName = offlineMapProvince.getProvinceName();
                if (provinceName.contains("香港")) {
                    arrayList2.addAll(offlineMapProvince.getCityList());
                } else if (provinceName.contains("澳门")) {
                    arrayList2.addAll(offlineMapProvince.getCityList());
                } else if (provinceName.contains("全国概要图")) {
                    arrayList3.addAll(0, offlineMapProvince.getCityList());
                } else {
                    arrayList3.addAll(offlineMapProvince.getCityList());
                }
            }
        }
        OfflineMapProvince offlineMapProvince2 = new OfflineMapProvince();
        offlineMapProvince2.setProvinceName("基本功能包+直辖市");
        offlineMapProvince2.setCityList(arrayList3);
        this.f6572o.set(0, offlineMapProvince2);
        OfflineMapProvince offlineMapProvince3 = new OfflineMapProvince();
        offlineMapProvince3.setProvinceName("直辖市");
        offlineMapProvince3.setCityList(arrayList);
        OfflineMapProvince offlineMapProvince4 = new OfflineMapProvince();
        offlineMapProvince4.setProvinceName("港澳");
        offlineMapProvince4.setCityList(arrayList2);
        this.f6572o.add(offlineMapProvince4);
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapManager.OfflineMapDownloadListener
    public final void onDownload(int i, int i2, String str) {
        if (i == 101) {
            try {
                Toast.makeText(this.f9357a, "网络异常", 0).show();
                this.f6574q.pause();
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (i == 2) {
            this.f6575r.m4165a();
        }
        if (this.f6579v == i) {
            if (System.currentTimeMillis() - this.f6580w > 1200) {
                if (this.f6582y) {
                    this.f6575r.notifyDataSetChanged();
                }
                this.f6580w = System.currentTimeMillis();
                return;
            }
            return;
        }
        C3926eo c3926eo = this.f6573p;
        if (c3926eo != null) {
            c3926eo.notifyDataSetChanged();
        }
        C3925en c3925en = this.f6575r;
        if (c3925en != null) {
            c3925en.notifyDataSetChanged();
        }
        C3927ep c3927ep = this.f6576s;
        if (c3927ep != null) {
            c3927ep.notifyDataSetChanged();
        }
        this.f6579v = i;
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapManager.OfflineMapDownloadListener
    public final void onRemove(boolean z, String str, String str2) {
        C3925en c3925en = this.f6575r;
        if (c3925en != null) {
            c3925en.m4166b();
        }
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapManager.OfflineLoadedListener
    public final void onVerifyComplete() {
        m4203g();
        m4204h();
    }

    @Override // com.amap.api.offlineservice.AbstractC4310a
    /* JADX INFO: renamed from: c */
    public final boolean mo4199c() {
        try {
            if (this.f6562e.getVisibility() == 0) {
                this.f6566i.setText("");
                this.f6569l.setVisibility(8);
                m4197a(false);
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return super.mo4199c();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        m4206j();
        if (view.getId() != R.dimen.abc_control_corner_material) {
            return false;
        }
        m4202f();
        return false;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (TextUtils.isEmpty(charSequence)) {
            m4197a(false);
            this.f6569l.setVisibility(8);
            return;
        }
        this.f6569l.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        List<OfflineMapProvince> list = this.f6572o;
        if (list != null && list.size() > 0) {
            ArrayList<OfflineMapCity> arrayList2 = new ArrayList();
            Iterator<OfflineMapProvince> it = this.f6572o.iterator();
            while (it.hasNext()) {
                arrayList2.addAll(it.next().getCityList());
            }
            for (OfflineMapCity offlineMapCity : arrayList2) {
                String city = offlineMapCity.getCity();
                String pinyin = offlineMapCity.getPinyin();
                String jianpin = offlineMapCity.getJianpin();
                if (charSequence.length() == 1) {
                    if (jianpin.startsWith(String.valueOf(charSequence))) {
                        arrayList.add(offlineMapCity);
                    }
                } else if (jianpin.startsWith(String.valueOf(charSequence)) || pinyin.startsWith(String.valueOf(charSequence)) || city.startsWith(String.valueOf(charSequence))) {
                    arrayList.add(offlineMapCity);
                }
            }
        }
        if (arrayList.size() > 0) {
            m4197a(true);
            Collections.sort(arrayList, new Comparator<OfflineMapCity>() { // from class: com.amap.api.col.3l.eu.2
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(OfflineMapCity offlineMapCity2, OfflineMapCity offlineMapCity3) {
                    return m4207a(offlineMapCity2, offlineMapCity3);
                }

                /* JADX INFO: renamed from: a */
                public static int m4207a(OfflineMapCity offlineMapCity2, OfflineMapCity offlineMapCity3) {
                    char[] charArray = offlineMapCity2.getJianpin().toCharArray();
                    char[] charArray2 = offlineMapCity3.getJianpin().toCharArray();
                    return (charArray[0] >= charArray2[0] && charArray[1] >= charArray2[1]) ? 0 : 1;
                }
            });
            C3927ep c3927ep = this.f6576s;
            if (c3927ep != null) {
                c3927ep.m4171a(arrayList);
                this.f6576s.notifyDataSetChanged();
                return;
            }
            return;
        }
        Toast.makeText(this.f9357a, "未找到相关城市", 0).show();
    }

    /* JADX INFO: renamed from: a */
    public final void m4197a(boolean z) {
        if (z) {
            this.f6567j.setVisibility(8);
            this.f6568k.setVisibility(8);
            this.f6561d.setVisibility(8);
            this.f6563f.setVisibility(8);
            this.f6571n.setVisibility(8);
            this.f6562e.setVisibility(0);
            return;
        }
        this.f6567j.setVisibility(0);
        this.f6568k.setVisibility(0);
        this.f6571n.setVisibility(0);
        this.f6561d.setVisibility(this.f6578u ? 0 : 8);
        this.f6563f.setVisibility(this.f6577t ? 0 : 8);
        this.f6562e.setVisibility(8);
    }

    /* JADX INFO: renamed from: j */
    public final void m4206j() {
        AutoCompleteTextView autoCompleteTextView = this.f6566i;
        if (autoCompleteTextView == null || !autoCompleteTextView.isFocused()) {
            return;
        }
        this.f6566i.clearFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) this.f9357a.getSystemService("input_method");
        if (inputMethodManager == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.f6566i.getWindowToken(), 2);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 2) {
            this.f6582y = false;
        } else {
            this.f6582y = true;
        }
    }
}
