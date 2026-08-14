package p007cj.mobile.content.horoscope;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.Toast;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import p007cj.mobile.CJBanner;
import p007cj.mobile.CJInterstitial;
import p007cj.mobile.CJRewardVideo;
import p007cj.mobile.content.ContentCommon;
import p007cj.mobile.dialog.LoadingDialog;
import p007cj.mobile.listener.CJBannerListener;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class CJHoroscopeActivity extends Activity {
    public Activity activity;
    public CJHoroscopeAdapter adapter;
    public String bannerId;
    public List<CJHoroscopeBean> data;
    public LoadingDialog dialog;
    public FrameLayout fl_banenr;
    public GridView gv_dial;
    public String insertId;
    public boolean isOnLoadReward;
    public boolean isReward;
    public ImageView oset_iv_back;
    public String rewardId;
    public String userId;
    public CJInterstitial cjInterstitial = new CJInterstitial();
    public CJBanner cjBanner = new CJBanner();
    public CJRewardVideo cjRewardVideo = CJRewardVideo.getInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public void reward(String str, int i) {
        Intent intent = new Intent(this.activity, (Class<?>) CJHoroscopeDetailsActivity.class);
        intent.putExtra("name", str);
        intent.putExtra("drawable", i);
        startActivity(intent);
    }

    private void showBanner() {
        this.cjBanner.loadAd(this, this.bannerId, this.fl_banenr.getWidth(), this.fl_banenr.getHeight(), new CJBannerListener() { // from class: cj.mobile.content.horoscope.CJHoroscopeActivity.4
            @Override // p007cj.mobile.listener.CJBannerListener
            public void onClick() {
            }

            @Override // p007cj.mobile.listener.CJBannerListener
            public void onClose() {
            }

            @Override // p007cj.mobile.listener.CJBannerListener
            public void onError(String str, String str2) {
            }

            @Override // p007cj.mobile.listener.CJBannerListener
            public void onLoad() {
                CJHoroscopeActivity.this.cjBanner.showAd(CJHoroscopeActivity.this.fl_banenr);
            }

            @Override // p007cj.mobile.listener.CJBannerListener
            public void onShow() {
            }
        });
    }

    private void showInsert() {
        this.cjInterstitial.loadAd(this, this.insertId, new CJInterstitialListener() { // from class: cj.mobile.content.horoscope.CJHoroscopeActivity.3
            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClick() {
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClose() {
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onError(String str, String str2) {
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onLoad() {
                CJHoroscopeActivity.this.cjInterstitial.showAd(CJHoroscopeActivity.this.activity);
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onShow() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showReward(final String str, final int i) {
        this.dialog.show();
        this.isReward = false;
        this.cjRewardVideo.setListener(new CJRewardListener() { // from class: cj.mobile.content.horoscope.CJHoroscopeActivity.5
            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClick() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClose() {
                if (CJHoroscopeActivity.this.isReward) {
                    CJHoroscopeActivity.this.reward(str, i);
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onError(String str2, String str3) {
                CJHoroscopeActivity.this.dialog.dismiss();
                Toast.makeText(CJHoroscopeActivity.this.activity, "请稍后再试", 0).show();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onLoad() {
                if (CJHoroscopeActivity.this.isOnLoadReward) {
                    CJHoroscopeActivity.this.isOnLoadReward = false;
                    CJHoroscopeActivity.this.cjRewardVideo.showAd(CJHoroscopeActivity.this.activity);
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onReward(String str2) {
                CJHoroscopeActivity.this.isReward = true;
                CJRewardListener cJRewardListener = ContentCommon.rewardListener;
                if (cJRewardListener != null) {
                    cJRewardListener.onReward(str2);
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onShow() {
                CJHoroscopeActivity.this.dialog.dismiss();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoEnd() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoStart() {
            }
        });
        if (this.cjRewardVideo.isValid()) {
            this.cjRewardVideo.setUserId(this.userId);
            this.cjRewardVideo.showAd(this);
        } else {
            if (this.cjRewardVideo.isLoading()) {
                this.isOnLoadReward = true;
                return;
            }
            this.isOnLoadReward = true;
            this.cjRewardVideo.setMainActivity(this.activity);
            this.cjRewardVideo.loadAd(this.rewardId);
        }
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_activity_constellatory);
        this.activity = this;
        this.dialog = new LoadingDialog(this.activity);
        this.gv_dial = (GridView) findViewById(C1244R.id.gv_dial);
        this.fl_banenr = (FrameLayout) findViewById(C1244R.id.fl_banenr);
        this.oset_iv_back = (ImageView) findViewById(C1244R.id.oset_iv_back);
        this.bannerId = getIntent().getStringExtra("bannerId");
        this.insertId = getIntent().getStringExtra("interstitialId");
        this.rewardId = getIntent().getStringExtra("rewardId");
        this.userId = getIntent().getStringExtra("userId");
        ArrayList arrayList = new ArrayList();
        this.data = arrayList;
        arrayList.add(new CJHoroscopeBean("白羊座", C1244R.mipmap.ly_constellatory_baiyang));
        this.data.add(new CJHoroscopeBean("金牛座", C1244R.mipmap.ly_constellatory_jinniu));
        this.data.add(new CJHoroscopeBean("双子座", C1244R.mipmap.ly_constellatory_shuangzi));
        this.data.add(new CJHoroscopeBean("巨蟹座", C1244R.mipmap.ly_constellatory_juxie));
        this.data.add(new CJHoroscopeBean("狮子座", C1244R.mipmap.ly_constellatory_shizi));
        this.data.add(new CJHoroscopeBean("处女座", C1244R.mipmap.ly_constellatory_chunv));
        this.data.add(new CJHoroscopeBean("天秤座", C1244R.mipmap.ly_constellatory_tiancheng));
        this.data.add(new CJHoroscopeBean("天蝎座", C1244R.mipmap.ly_constellatory_tianxie));
        this.data.add(new CJHoroscopeBean("射手座", C1244R.mipmap.ly_constellatory_sheshou));
        this.data.add(new CJHoroscopeBean("摩羯座", C1244R.mipmap.ly_constellatory_mojie));
        this.data.add(new CJHoroscopeBean("水瓶座", C1244R.mipmap.ly_constellatory_shuiping));
        this.data.add(new CJHoroscopeBean("双鱼座", C1244R.mipmap.ly_constellatory_shuangyu));
        CJHoroscopeAdapter cJHoroscopeAdapter = new CJHoroscopeAdapter(this, this.data);
        this.adapter = cJHoroscopeAdapter;
        this.gv_dial.setAdapter((ListAdapter) cJHoroscopeAdapter);
        this.gv_dial.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: cj.mobile.content.horoscope.CJHoroscopeActivity.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                CJHoroscopeActivity cJHoroscopeActivity = CJHoroscopeActivity.this;
                cJHoroscopeActivity.showReward(((CJHoroscopeBean) cJHoroscopeActivity.data.get(i)).getName(), ((CJHoroscopeBean) CJHoroscopeActivity.this.data.get(i)).getResImg());
            }
        });
        this.oset_iv_back.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.content.horoscope.CJHoroscopeActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CJHoroscopeActivity.this.finish();
            }
        });
        showBanner();
        showInsert();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.cjInterstitial.destroy();
        this.cjBanner.destroy();
    }
}
