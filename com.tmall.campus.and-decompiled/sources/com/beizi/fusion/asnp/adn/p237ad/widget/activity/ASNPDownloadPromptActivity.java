package com.beizi.fusion.asnp.adn.p237ad.widget.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.beizi.fusion.AbstractC6494pf;
import com.beizi.fusion.AbstractC6495pg;
import com.beizi.fusion.AbstractC6556rm;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6284ih;
import com.beizi.fusion.C6292ip;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.DownloadInfoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.permission.PermissionModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.BasicWebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ASNPDownloadPromptActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private TextView f23103a;

    /* JADX INFO: renamed from: b */
    private TextView f23104b;

    /* JADX INFO: renamed from: c */
    private TextView f23105c;

    /* JADX INFO: renamed from: d */
    private ImageView f23106d;

    /* JADX INFO: renamed from: e */
    private ImageView f23107e;

    /* JADX INFO: renamed from: f */
    private ExpandableListView f23108f;

    /* JADX INFO: renamed from: g */
    private LinearLayout f23109g;

    /* JADX INFO: renamed from: h */
    private LinearLayout f23110h;

    /* JADX INFO: renamed from: i */
    private FrameLayout f23111i;

    /* JADX INFO: renamed from: j */
    private DownloadInfoModel f23112j;

    /* JADX INFO: renamed from: k */
    private int f23113k = -1;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPDownloadPromptActivity$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class C6065b {

        /* JADX INFO: renamed from: a */
        private final String f23114a;

        /* JADX INFO: renamed from: b */
        private final String f23115b;

        /* JADX INFO: renamed from: c */
        private final String f23116c;

        private C6065b(String str, String str2, String str3) {
            this.f23114a = str2;
            this.f23115b = str3;
            this.f23116c = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public boolean m19935a() {
            if (TextUtils.isEmpty(this.f23115b)) {
                return false;
            }
            return this.f23115b.startsWith("http");
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPDownloadPromptActivity$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class C6066c extends BaseExpandableListAdapter {

        /* JADX INFO: renamed from: a */
        private final Context f23117a;

        /* JADX INFO: renamed from: b */
        private final List f23118b;

        /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPDownloadPromptActivity$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class a {

            /* JADX INFO: renamed from: a */
            TextView f23119a;

            /* JADX INFO: renamed from: b */
            BasicWebView f23120b;
        }

        /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPDownloadPromptActivity$c$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class b {

            /* JADX INFO: renamed from: a */
            TextView f23121a;

            /* JADX INFO: renamed from: b */
            ImageView f23122b;

            /* JADX INFO: renamed from: c */
            View f23123c;
        }

        @Override // android.widget.ExpandableListAdapter
        public Object getChild(int i, int i2) {
            return this.f23118b.get(i);
        }

        @Override // android.widget.ExpandableListAdapter
        public long getChildId(int i, int i2) {
            return i2;
        }

        @Override // android.widget.ExpandableListAdapter
        public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
            a aVar;
            if (view == null) {
                view = LayoutInflater.from(this.f23117a).inflate(C5985R.layout.asnp_download_dialog_expand_child_item, (ViewGroup) null);
                aVar = new a();
                aVar.f23119a = (TextView) view.findViewById(C5985R.id.addeci_content_tv);
                aVar.f23120b = (BasicWebView) view.findViewById(C5985R.id.addeci_content_wb);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            C6065b c6065b = (C6065b) this.f23118b.get(i);
            if (c6065b.m19935a()) {
                aVar.f23119a.setVisibility(8);
                if (TextUtils.isEmpty(c6065b.f23115b)) {
                    aVar.f23120b.setVisibility(8);
                    return view;
                }
                aVar.f23120b.setVisibility(0);
                aVar.f23120b.loadUrl(c6065b.f23115b);
                return view;
            }
            aVar.f23120b.setVisibility(8);
            if (TextUtils.isEmpty(c6065b.f23114a)) {
                aVar.f23119a.setVisibility(8);
                return view;
            }
            aVar.f23119a.setText(c6065b.f23114a);
            aVar.f23119a.setVisibility(0);
            try {
                aVar.f23119a.setTextColor(Color.parseColor(C6292ip.m22165a().m22170a("#8C8C8C")));
            } catch (Exception unused) {
            }
            return view;
        }

        @Override // android.widget.ExpandableListAdapter
        public int getChildrenCount(int i) {
            return 1;
        }

        @Override // android.widget.ExpandableListAdapter
        public Object getGroup(int i) {
            return this.f23118b.get(i);
        }

        @Override // android.widget.ExpandableListAdapter
        public int getGroupCount() {
            return this.f23118b.size();
        }

        @Override // android.widget.ExpandableListAdapter
        public long getGroupId(int i) {
            return i;
        }

        @Override // android.widget.ExpandableListAdapter
        public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
            b bVar;
            if (view == null) {
                view = LayoutInflater.from(this.f23117a).inflate(C5985R.layout.asnp_download_dialog_expand_parent_item, (ViewGroup) null);
                bVar = new b();
                bVar.f23121a = (TextView) view.findViewById(C5985R.id.addep_title_tv);
                bVar.f23122b = (ImageView) view.findViewById(C5985R.id.addep_fold_iv);
                bVar.f23123c = view.findViewById(C5985R.id.addep_item_divider_view);
                view.setTag(bVar);
            } else {
                bVar = (b) view.getTag();
            }
            bVar.f23121a.setText(((C6065b) this.f23118b.get(i)).f23116c);
            if (z) {
                bVar.f23121a.setTextColor(Color.parseColor("#FF8E15"));
                bVar.f23122b.setBackgroundResource(C5985R.mipmap.asnp_icon_arrow_unfold);
            } else {
                try {
                    bVar.f23121a.setTextColor(Color.parseColor(C6292ip.m22165a().m22170a("#333333")));
                } catch (Exception e) {
                    AbstractC6556rm.m24193a(e);
                }
                bVar.f23122b.setBackgroundResource(C5985R.mipmap.asnp_icon_arrow_fold);
            }
            if (i == 0) {
                bVar.f23123c.setVisibility(8);
            } else {
                bVar.f23123c.setVisibility(0);
            }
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

        private C6066c(Context context, List list) {
            ArrayList arrayList = new ArrayList();
            this.f23118b = arrayList;
            this.f23117a = context;
            arrayList.clear();
            arrayList.addAll(list);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19927a() {
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("download_info_key");
            if (TextUtils.isEmpty(stringExtra) || !AbstractC6495pg.m23786a(stringExtra)) {
                return;
            }
            DownloadInfoModel downloadInfoModel = new DownloadInfoModel(AbstractC6495pg.m23793c(stringExtra));
            if (downloadInfoModel.hasParseException()) {
                return;
            }
            this.f23112j = downloadInfoModel;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19931b() {
        this.f23111i = (FrameLayout) findViewById(C5985R.id.adscope_download_dialog_total_layout);
        this.f23110h = (LinearLayout) findViewById(C5985R.id.adscope_download_dialog_linear);
        View viewFindViewById = findViewById(C5985R.id.adscope_download_dialog_divider_view);
        this.f23106d = (ImageView) findViewById(C5985R.id.adscope_download_dialog_close_iv);
        this.f23107e = (ImageView) findViewById(C5985R.id.adscope_download_dialog_icon_iv);
        this.f23103a = (TextView) findViewById(C5985R.id.adscope_download_dialog_name_tv);
        this.f23104b = (TextView) findViewById(C5985R.id.adscope_download_dialog_version_tv);
        this.f23105c = (TextView) findViewById(C5985R.id.adscope_download_dialog_developer_tv);
        this.f23108f = (ExpandableListView) findViewById(C5985R.id.adscope_download_dialog_expand_lv);
        this.f23109g = (LinearLayout) findViewById(C5985R.id.adscope_download_dialog_download_ll);
        this.f23108f.setOnGroupExpandListener(new ExpandableListView.OnGroupExpandListener() { // from class: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPDownloadPromptActivity$$ExternalSyntheticLambda0
            @Override // android.widget.ExpandableListView.OnGroupExpandListener
            public final void onGroupExpand(int i) {
                this.f$0.m19928a(i);
            }
        });
        try {
            this.f23110h.setBackgroundColor(Color.parseColor(C6292ip.m22165a().m22170a("#FFFFFF")));
            viewFindViewById.setBackgroundColor(Color.parseColor(C6292ip.m22165a().m22170a("#CCCCCC")));
            this.f23106d.setImageTintList(ColorStateList.valueOf(Color.parseColor(C6292ip.m22165a().m22170a("#000000"))));
            this.f23103a.setTextColor(Color.parseColor(C6292ip.m22165a().m22170a("#000000")));
            this.f23104b.setTextColor(Color.parseColor(C6292ip.m22165a().m22170a("#8C8C8C")));
            this.f23105c.setTextColor(Color.parseColor(C6292ip.m22165a().m22170a("#8C8C8C")));
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m19933c() {
        this.f23106d.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPDownloadPromptActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m19929a(view);
            }
        });
        this.f23109g.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPDownloadPromptActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m19932b(view);
            }
        });
        DownloadInfoModel downloadInfoModel = this.f23112j;
        if (downloadInfoModel == null) {
            return;
        }
        if (this.f23107e != null && !TextUtils.isEmpty(downloadInfoModel.getIconUrl())) {
            AbstractC6494pf.m23768a(this).mo23333b(this.f23112j.getIconUrl()).mo23334b(true).mo23332a(this.f23107e);
        }
        if (this.f23103a != null && !TextUtils.isEmpty(this.f23112j.getName())) {
            this.f23103a.setText(this.f23112j.getName());
        }
        if (this.f23104b != null && !TextUtils.isEmpty(this.f23112j.getVersion())) {
            this.f23104b.setText(String.format("%s %s", getString(C5985R.string.adscope_version_code), this.f23112j.getVersion()));
        }
        if (this.f23105c != null && !TextUtils.isEmpty(this.f23112j.getDeveloper())) {
            this.f23105c.setText(String.format("%s %s", getString(C5985R.string.adscope_developer), this.f23112j.getDeveloper()));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C6065b(getString(C5985R.string.adscope_app_permission), m19926a(this.f23112j.getPermission()), this.f23112j.getPermissionUrl()));
        arrayList.add(new C6065b(getString(C5985R.string.adscope_app_privacy_policy), this.f23112j.getPolicy(), this.f23112j.getPolicyUrl()));
        arrayList.add(new C6065b(getString(C5985R.string.adscope_app_intro_info), this.f23112j.getAppIntroduction(), this.f23112j.getAppIntroduction()));
        this.f23108f.setAdapter(new C6066c(this, arrayList));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setFinishOnTouchOutside(false);
        m19927a();
        setContentView(C5985R.layout.asnp_download_dialog);
        m19931b();
        m19933c();
    }

    /* JADX INFO: renamed from: a */
    private String m19926a(List list) {
        StringBuilder sb = new StringBuilder();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PermissionModel permissionModel = (PermissionModel) it.next();
                String title = permissionModel.getTitle();
                String describe = permissionModel.getDescribe();
                sb.append(title);
                sb.append(SymbolExpUtil.SYMBOL_COLON);
                sb.append(describe);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m19928a(int i) {
        int i2 = this.f23113k;
        if (i2 != -1) {
            this.f23108f.collapseGroup(i2);
        }
        this.f23113k = i;
    }

    /* JADX INFO: renamed from: a */
    private void m19930a(boolean z) {
        Intent intent = new Intent();
        intent.setAction("com.asnp.ad.ACTION_DOWNLOAD_PROMPT_RESULT");
        if (z) {
            intent.putExtra("prompt", "confirm");
        } else {
            intent.putExtra("prompt", EventBusEnum.ResultType.RESULT_CANCEL);
        }
        finish();
        C6284ih.m22101a(getApplicationContext()).m22106a(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m19932b(View view) {
        m19930a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m19929a(View view) {
        m19930a(false);
    }
}
