package com.beizi.fusion.asnp.adn.p237ad.widget.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.beizi.fusion.AbstractC6495pg;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.DownloadInfoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.permission.PermissionModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.BasicWebView;
import com.google.android.material.tabs.TabLayout;
import com.meishu.sdk.core.view.DownloadView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ASNPDlInfoDetailActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private TabLayout f23091a;

    /* JADX INFO: renamed from: b */
    private TextView f23092b;

    /* JADX INFO: renamed from: c */
    private TextView f23093c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f23094d;

    /* JADX INFO: renamed from: e */
    private BasicWebView f23095e;

    /* JADX INFO: renamed from: f */
    private String f23096f;

    /* JADX INFO: renamed from: g */
    private Map f23097g;

    /* JADX INFO: renamed from: h */
    private final String[] f23098h = {"introduction", DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY, DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION};

    /* JADX INFO: renamed from: i */
    private int f23099i = -1;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPDlInfoDetailActivity$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6062a implements TabLayout.OnTabSelectedListener {
        public C6062a() {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
            int position = tab.getPosition();
            if (ASNPDlInfoDetailActivity.this.f23099i != position) {
                ASNPDlInfoDetailActivity.this.m19914a(position);
                ASNPDlInfoDetailActivity.this.f23099i = position;
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            ASNPDlInfoDetailActivity.this.f23099i = tab.getPosition();
            ASNPDlInfoDetailActivity aSNPDlInfoDetailActivity = ASNPDlInfoDetailActivity.this;
            aSNPDlInfoDetailActivity.m19914a(aSNPDlInfoDetailActivity.f23099i);
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPDlInfoDetailActivity$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class C6063b {

        /* JADX INFO: renamed from: a */
        private final String f23101a;

        /* JADX INFO: renamed from: b */
        private final String f23102b;

        public /* synthetic */ C6063b(String str, String str2, C6062a c6062a) {
            this(str, str2);
        }

        private C6063b(String str, String str2) {
            this.f23101a = str;
            this.f23102b = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public boolean m19922a() {
            if (TextUtils.isEmpty(this.f23102b)) {
                return false;
            }
            return this.f23102b.startsWith("http");
        }
    }

    /* JADX INFO: renamed from: c */
    private void m19920c() {
        this.f23094d = (FrameLayout) findViewById(C5985R.id.asnp_download_detail_layout);
        this.f23092b = (TextView) findViewById(C5985R.id.asnp_download_detail_title);
        this.f23095e = (BasicWebView) findViewById(C5985R.id.asnp_download_detail_web);
        this.f23093c = (TextView) findViewById(C5985R.id.asnp_download_detail_content);
        ((ImageView) findViewById(C5985R.id.asnp_download_detail_back)).setOnClickListener(new View.OnClickListener() { // from class: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPDlInfoDetailActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m19915a(view);
            }
        });
        TabLayout tabLayout = (TabLayout) findViewById(C5985R.id.asnp_download_detail_tab);
        this.f23091a = tabLayout;
        tabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new C6062a());
    }

    /* JADX INFO: renamed from: d */
    private void m19921d() {
        m19916a("introduction");
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5985R.layout.asnp_download_detail_layout);
        m19920c();
        m19918b();
    }

    /* JADX INFO: renamed from: b */
    private void m19918b() {
        Intent intent = getIntent();
        if (intent == null) {
            m19913a();
            return;
        }
        if (m19917a(intent)) {
            m19913a();
            return;
        }
        String stringExtra = intent.getStringExtra("whichTab");
        if (TextUtils.isEmpty(stringExtra)) {
            m19921d();
        } else {
            m19916a(stringExtra);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19916a(String str) {
        int i;
        if (!TextUtils.isEmpty(str)) {
            if ("introduction".equalsIgnoreCase(str)) {
                i = 0;
            } else if (DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY.equalsIgnoreCase(str)) {
                i = 1;
            } else {
                i = DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION.equals(str) ? 2 : -1;
            }
            TabLayout tabLayout = this.f23091a;
            if (tabLayout != null && i != -1) {
                tabLayout.selectTab(tabLayout.getTabAt(i));
                return;
            }
        }
        m19921d();
    }

    /* JADX INFO: renamed from: a */
    private boolean m19917a(Intent intent) {
        String stringExtra = intent.getStringExtra("dlm");
        if (!TextUtils.isEmpty(stringExtra) && AbstractC6495pg.m23786a(stringExtra)) {
            DownloadInfoModel downloadInfoModel = new DownloadInfoModel(AbstractC6495pg.m23793c(stringExtra));
            if (!downloadInfoModel.hasParseException()) {
                this.f23096f = downloadInfoModel.getName();
                ArrayMap arrayMap = new ArrayMap();
                this.f23097g = arrayMap;
                C6062a c6062a = null;
                arrayMap.put("introduction", new C6063b(downloadInfoModel.getAppIntroduction(), "", c6062a));
                this.f23097g.put(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY, new C6063b(downloadInfoModel.getPolicy(), downloadInfoModel.getPolicyUrl(), c6062a));
                this.f23097g.put(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION, new C6063b(m19912a(downloadInfoModel.getPermission()), downloadInfoModel.getPermissionUrl(), c6062a));
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m19913a() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m19915a(View view) {
        m19913a();
    }

    /* JADX INFO: renamed from: a */
    private String m19912a(List list) {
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
    public void m19914a(int i) {
        C6063b c6063b;
        this.f23092b.setText(this.f23096f);
        if (i < 3) {
            String str = this.f23098h[i];
            Map map = this.f23097g;
            if (map == null || (c6063b = (C6063b) map.get(str)) == null) {
                return;
            }
            if (c6063b.m19922a()) {
                this.f23094d.setVisibility(8);
                this.f23095e.setVisibility(4);
                this.f23095e.loadUrl(c6063b.f23102b);
            } else {
                this.f23094d.setVisibility(0);
                this.f23095e.setVisibility(8);
                this.f23093c.setText(c6063b.f23101a);
            }
        }
    }
}
