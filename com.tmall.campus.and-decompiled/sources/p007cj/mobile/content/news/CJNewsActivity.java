package p007cj.mobile.content.news;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p007cj.mobile.content.ContentCommon;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class CJNewsActivity extends FragmentActivity {
    public Activity activity;
    public String interstitialId;
    public String nativeExpressId;
    public String rewardId;

    /* JADX INFO: renamed from: rv */
    public RecyclerView f2694rv;
    public TextView tvReward;
    public TextView tvTitle;
    public NewsTypeAdapter typeAdapter;
    public List<String> typeData;
    public List<String> typeKey;
    public ArrayList<NewsTypeFragment> fragments = new ArrayList<>();
    public boolean isVisible = true;
    public int downTimeNow = 60000;
    public int readCount = 3;
    public int downTempTime = 0;
    public boolean isReward = true;
    public Map<String, String> click = new HashMap();
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.content.news.CJNewsActivity.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (CJNewsActivity.this.isVisible) {
                if (CJNewsActivity.this.downTimeNow > 0 && CJNewsActivity.this.downTempTime <= 0) {
                    CJNewsActivity.this.tvReward.setText("继续浏览" + (CJNewsActivity.this.downTimeNow / 1000) + "秒并且阅读" + CJNewsActivity.this.readCount + "篇新闻即可获得奖励，" + CJNewsActivity.this.click.size() + "/" + CJNewsActivity.this.readCount + "篇");
                    CJNewsActivity.this.handler.sendEmptyMessageDelayed(1, 1000L);
                    return;
                }
                if (CJNewsActivity.this.downTimeNow <= 0 && CJNewsActivity.this.click.size() >= CJNewsActivity.this.readCount) {
                    ContentCommon.rewardListener.onReward("");
                    CJNewsActivity.this.tvReward.setVisibility(8);
                    CJNewsActivity.this.isReward = false;
                    Toast.makeText(CJNewsActivity.this.activity, "任务完成", 0).show();
                    return;
                }
                if (CJNewsActivity.this.downTimeNow > 0) {
                    CJNewsActivity cJNewsActivity = CJNewsActivity.this;
                    cJNewsActivity.downTimeNow -= 50;
                }
                CJNewsActivity cJNewsActivity2 = CJNewsActivity.this;
                cJNewsActivity2.downTempTime -= 50;
                CJNewsActivity.this.tvReward.setText("继续浏览" + (CJNewsActivity.this.downTimeNow / 1000) + "秒并且阅读" + CJNewsActivity.this.readCount + "篇新闻即可获得奖励，" + CJNewsActivity.this.click.size() + "/" + CJNewsActivity.this.readCount + "篇");
                CJNewsActivity.this.handler.sendEmptyMessageDelayed(1, 50L);
            }
        }
    };
    public NewsRecycleItemListener newsItemListener = new NewsRecycleItemListener() { // from class: cj.mobile.content.news.CJNewsActivity.3
        @Override // p007cj.mobile.content.news.NewsRecycleItemListener
        public void callBack(int i) {
        }

        @Override // p007cj.mobile.content.news.NewsRecycleItemListener
        public void itemClick(NewsBean newsBean) {
            CJNewsActivity.this.handler.removeMessages(1);
            CJNewsActivity.this.isVisible = false;
            CJNewsActivity.this.click.put(newsBean.getUniquekey(), "1");
            Intent intent = new Intent(CJNewsActivity.this.activity, (Class<?>) NewsDetailsActivity.class);
            intent.putExtra("html_data", newsBean.getHtml_data());
            intent.putExtra("url", newsBean.getUrl());
            intent.putExtra("interstitialId", CJNewsActivity.this.interstitialId);
            intent.putExtra("downTimeNow", CJNewsActivity.this.downTimeNow);
            intent.putExtra("clickCountNow", CJNewsActivity.this.click.size());
            intent.putExtra("readCount", CJNewsActivity.this.readCount);
            intent.putExtra("isReward", CJNewsActivity.this.isReward);
            CJNewsActivity.this.startActivityForResult(intent, 1000);
        }

        @Override // p007cj.mobile.content.news.NewsRecycleItemListener
        public void onScroll() {
            CJNewsActivity.this.downTempTime = 5000;
        }
    };

    private void initFragmentData() {
        this.typeData = new ArrayList();
        this.typeKey = new ArrayList();
        this.typeData.add("推荐");
        this.typeKey.add("top");
        this.fragments.add(new NewsTypeFragment().setData(this.activity, "top", this.nativeExpressId, this.newsItemListener));
        this.typeData.add("财经");
        this.typeKey.add("caijing");
        this.fragments.add(new NewsTypeFragment().setData(this.activity, "caijing", this.nativeExpressId, this.newsItemListener));
        this.typeData.add("娱乐");
        this.typeKey.add("yule");
        this.fragments.add(new NewsTypeFragment().setData(this.activity, "yule", this.nativeExpressId, this.newsItemListener));
        this.typeData.add("科技");
        this.typeKey.add("keji");
        this.fragments.add(new NewsTypeFragment().setData(this.activity, "keji", this.nativeExpressId, this.newsItemListener));
        this.typeData.add("军事");
        this.typeKey.add("junshi");
        this.fragments.add(new NewsTypeFragment().setData(this.activity, "junshi", this.nativeExpressId, this.newsItemListener));
        this.typeData.add("体育");
        this.typeKey.add("tiyu");
        this.fragments.add(new NewsTypeFragment().setData(this.activity, "tiyu", this.nativeExpressId, this.newsItemListener));
        this.typeData.add("社会");
        this.typeKey.add("shehui");
        this.fragments.add(new NewsTypeFragment().setData(this.activity, "shehui", this.nativeExpressId, this.newsItemListener));
        this.typeData.add("国内");
        this.typeKey.add("guonei");
        this.fragments.add(new NewsTypeFragment().setData(this.activity, "guonei", this.nativeExpressId, this.newsItemListener));
        this.typeData.add("国际");
        this.typeKey.add("guoji");
        this.fragments.add(new NewsTypeFragment().setData(this.activity, "guoji", this.nativeExpressId, this.newsItemListener));
        this.typeData.add("时尚");
        this.typeKey.add("shishang");
        this.fragments.add(new NewsTypeFragment().setData(this.activity, "shishang", this.nativeExpressId, this.newsItemListener));
    }

    private void initRecyclerView() {
        this.f2694rv.setLayoutManager(new LinearLayoutManager(this, 0, false));
    }

    public void back(View view) {
        finish();
    }

    public void changeFragment(int i) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment != null) {
                fragmentTransactionBeginTransaction.hide(fragment);
            }
        }
        fragmentTransactionBeginTransaction.commit();
        if (!this.fragments.get(i).isAdded()) {
            getSupportFragmentManager().beginTransaction().add(C1244R.id.fl_news, this.fragments.get(i), "" + i).commit();
            return;
        }
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("" + i);
        FragmentTransaction fragmentTransactionBeginTransaction2 = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction2.show(fragmentFindFragmentByTag);
        fragmentTransactionBeginTransaction2.commit();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.isVisible = true;
        if (i2 == 100) {
            this.downTimeNow = intent.getIntExtra("downTimeNow", 0);
            this.isReward = intent.getBooleanExtra("isReward", true);
            if (this.downTimeNow > 0 || this.click.size() < this.readCount) {
                this.handler.sendEmptyMessageDelayed(1, 50L);
            } else {
                this.tvReward.setVisibility(8);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_activity_news);
        this.activity = this;
        this.rewardId = getIntent().getStringExtra("rewardId");
        this.nativeExpressId = getIntent().getStringExtra("nativeExpressId");
        this.interstitialId = getIntent().getStringExtra("interstitialId");
        this.downTimeNow = getIntent().getIntExtra("downTime", 60) * 1000;
        this.readCount = getIntent().getIntExtra("readCount", 3);
        String stringExtra = getIntent().getStringExtra("title");
        this.f2694rv = (RecyclerView) findViewById(C1244R.id.f174rv);
        this.tvTitle = (TextView) findViewById(C1244R.id.tv_title);
        this.tvReward = (TextView) findViewById(C1244R.id.tv_reward);
        this.tvTitle.setText(stringExtra);
        initRecyclerView();
        initFragmentData();
        this.typeAdapter = new NewsTypeAdapter(this, this.typeData, new RecycleItemListener() { // from class: cj.mobile.content.news.CJNewsActivity.1
            @Override // p007cj.mobile.content.news.RecycleItemListener
            public void onItemClick(int i) {
                CJNewsActivity.this.typeAdapter.setIndex(i);
                CJNewsActivity.this.changeFragment(i);
            }
        });
        if (this.isReward) {
            this.tvReward.setVisibility(0);
            this.handler.sendEmptyMessageDelayed(1, 50L);
        }
        this.f2694rv.setAdapter(this.typeAdapter);
        changeFragment(0);
    }
}
