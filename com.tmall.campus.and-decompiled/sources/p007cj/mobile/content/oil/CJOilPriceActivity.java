package p007cj.mobile.content.oil;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.amap.api.services.district.DistrictSearchQuery;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.CJInterstitial;
import p007cj.mobile.CJRewardVideo;
import p007cj.mobile.content.ContentCommon;
import p007cj.mobile.dialog.LoadingDialog;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class CJOilPriceActivity extends Activity {
    public Activity activity;
    public OilPriceAdapter adapter;
    public LoadingDialog dialog;
    public String interstitialId;
    public boolean isOnLoadReward;
    public ListView lvList;
    public String rewardId;
    public TextView tvReward;
    public String userId;
    public List<OilPriceBean> data = new ArrayList();
    public CJInterstitial cjInterstitial = new CJInterstitial();
    public CJRewardVideo cjRewardVideo = CJRewardVideo.getInstance();
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.content.oil.CJOilPriceActivity.3
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            CJOilPriceActivity.this.adapter.notifyDataSetChanged();
        }
    };

    private void getData() {
        HttpUtils.httpGet(HttpCommon.OilPrice, new HttpCallback() { // from class: cj.mobile.content.oil.CJOilPriceActivity.2
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str) {
                LogUtils.logV("oilPrice", str);
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("result");
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        OilPriceBean oilPriceBean = new OilPriceBean();
                        oilPriceBean.setCity(jSONArrayOptJSONArray.optJSONObject(i).optString(DistrictSearchQuery.KEYWORDS_CITY));
                        oilPriceBean.setH92(jSONArrayOptJSONArray.optJSONObject(i).optString("92h"));
                        oilPriceBean.setH95(jSONArrayOptJSONArray.optJSONObject(i).optString("95h"));
                        oilPriceBean.setH98(jSONArrayOptJSONArray.optJSONObject(i).optString("98h"));
                        oilPriceBean.setH0(jSONArrayOptJSONArray.optJSONObject(i).optString("0h"));
                        CJOilPriceActivity.this.data.add(oilPriceBean);
                    }
                    CJOilPriceActivity.this.handler.sendEmptyMessage(1);
                } catch (Exception unused) {
                }
            }
        });
    }

    private void showInterstitial() {
        this.cjInterstitial.loadAd(this.activity, this.interstitialId, new CJInterstitialListener() { // from class: cj.mobile.content.oil.CJOilPriceActivity.4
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
                CJOilPriceActivity.this.cjInterstitial.showAd(CJOilPriceActivity.this.activity);
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onShow() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showReward() {
        this.dialog.show();
        this.cjRewardVideo.setListener(new CJRewardListener() { // from class: cj.mobile.content.oil.CJOilPriceActivity.5
            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClick() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClose() {
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onError(String str, String str2) {
                CJOilPriceActivity.this.dialog.dismiss();
                Toast.makeText(CJOilPriceActivity.this.activity, "请稍后再试", 0).show();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onLoad() {
                if (CJOilPriceActivity.this.isOnLoadReward) {
                    CJOilPriceActivity.this.isOnLoadReward = false;
                    CJOilPriceActivity.this.cjRewardVideo.showAd(CJOilPriceActivity.this.activity);
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onReward(String str) {
                CJRewardListener cJRewardListener = ContentCommon.rewardListener;
                if (cJRewardListener != null) {
                    cJRewardListener.onReward(str);
                }
                CJOilPriceActivity.this.tvReward.setVisibility(8);
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onShow() {
                CJOilPriceActivity.this.dialog.dismiss();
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
        } else if (this.cjRewardVideo.isLoading()) {
            this.isOnLoadReward = true;
            Toast.makeText(this, "请稍等3秒，广告正在拉取中", 0).show();
        } else {
            this.isOnLoadReward = true;
            this.cjRewardVideo.setMainActivity(this.activity);
            this.cjRewardVideo.loadAd(this.rewardId);
            Toast.makeText(this, "开始加载广告", 0).show();
        }
    }

    public void back(View view) {
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_oil_price);
        this.activity = this;
        this.dialog = new LoadingDialog(this.activity);
        this.interstitialId = getIntent().getStringExtra("interstitialId");
        this.rewardId = getIntent().getStringExtra("rewardId");
        this.userId = getIntent().getStringExtra("userId");
        this.lvList = (ListView) findViewById(C1244R.id.lv_list);
        this.tvReward = (TextView) findViewById(C1244R.id.tv_reward);
        OilPriceAdapter oilPriceAdapter = new OilPriceAdapter(this.data);
        this.adapter = oilPriceAdapter;
        this.lvList.setAdapter((ListAdapter) oilPriceAdapter);
        showInterstitial();
        getData();
        this.tvReward.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.content.oil.CJOilPriceActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CJOilPriceActivity.this.showReward();
            }
        });
    }
}
