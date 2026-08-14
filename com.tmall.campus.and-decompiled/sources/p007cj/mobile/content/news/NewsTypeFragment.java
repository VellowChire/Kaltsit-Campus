package p007cj.mobile.content.news;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.CJNativeExpress;
import p007cj.mobile.dialog.LoadingDialog;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.SPUtils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class NewsTypeFragment extends Fragment {
    public Activity activity;
    public NewsRecycerAdapter adapter;
    public LoadingDialog dialog;
    public ImageView ivRefresh;
    public String nativeExpressId;
    public NewsRecycleItemListener newItemListener;
    public RecyclerView rvNews;
    public int start;
    public String type;
    public int width;
    public int page = 0;
    public List<NewsBean> data = new ArrayList();
    public int interval = 3;
    public CJNativeExpress cjNativeExpress = new CJNativeExpress();
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.content.news.NewsTypeFragment.5
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                NewsTypeFragment.this.dialog.dismiss();
                return;
            }
            if (i == 2) {
                NewsTypeFragment.this.adapter.notifyDataSetChanged();
                return;
            }
            if (i == 3) {
                NewsTypeFragment.this.adapter.notifyItemRangeChanged(NewsTypeFragment.this.start, NewsTypeFragment.this.data.size() - NewsTypeFragment.this.start);
                NewsTypeFragment.this.handler.sendEmptyMessage(4);
            } else {
                if (i != 4) {
                    return;
                }
                NewsTypeFragment.this.getAd();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void getAd() {
        int i = this.width;
        if (i == 0) {
            return;
        }
        this.cjNativeExpress.loadAd(this.activity, i, 0, this.nativeExpressId, new CJNativeExpressListener() { // from class: cj.mobile.content.news.NewsTypeFragment.6
            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void loadSuccess(View view) {
                if (NewsTypeFragment.this.start + NewsTypeFragment.this.interval > NewsTypeFragment.this.data.size()) {
                    NewsTypeFragment.this.data.add(new NewsBean(view));
                    NewsTypeFragment.this.adapter.notifyItemInserted(NewsTypeFragment.this.data.size() - 1);
                    return;
                }
                int i2 = NewsTypeFragment.this.start + NewsTypeFragment.this.interval;
                NewsTypeFragment.this.data.add(i2, new NewsBean(view));
                NewsTypeFragment.this.adapter.notifyItemRangeChanged(i2, NewsTypeFragment.this.data.size() - i2);
                if (NewsTypeFragment.this.interval + i2 + 1 < NewsTypeFragment.this.data.size()) {
                    NewsTypeFragment.this.start = i2 + 1;
                    NewsTypeFragment.this.getAd();
                }
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onClick(View view) {
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onClose(View view) {
                for (int i2 = 0; i2 < NewsTypeFragment.this.data.size(); i2++) {
                    if (((NewsBean) NewsTypeFragment.this.data.get(i2)).getAd() == view) {
                        NewsTypeFragment.this.data.remove(i2);
                        NewsTypeFragment.this.adapter.notifyItemRemoved(i2);
                    }
                }
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onError(String str, String str2) {
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onShow(View view) {
            }
        });
    }

    private void initRecyclerView(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
    }

    private boolean isE(String str) {
        return (str == null || str.equals("")) ? false : true;
    }

    public void getData(int i) {
        this.dialog.show();
        HttpUtils.httpGet(HttpCommon.News + "?page=" + i + "&type=" + this.type, new HttpCallback() { // from class: cj.mobile.content.news.NewsTypeFragment.4
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                NewsTypeFragment.this.handler.sendEmptyMessage(1);
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str) {
                NewsTypeFragment.this.handler.sendEmptyMessage(1);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    NewsTypeFragment.this.setData(jSONObject.optJSONArray("data"));
                    NewsTypeFragment.this.page = jSONObject.optInt("newBatch");
                    SPUtils.putIndex(NewsTypeFragment.this.activity, NewsTypeFragment.this.type, NewsTypeFragment.this.page);
                } catch (Exception unused) {
                }
            }
        });
    }

    public void initView(View view) {
        this.rvNews = (RecyclerView) view.findViewById(C1244R.id.rv_news);
        this.ivRefresh = (ImageView) view.findViewById(C1244R.id.iv_refresh);
        this.page = SPUtils.getIndex(this.activity, this.type);
        this.dialog = new LoadingDialog(this.activity);
        initRecyclerView(this.rvNews);
        NewsRecycerAdapter newsRecycerAdapter = new NewsRecycerAdapter(this.activity, this.data, new NewsRecycleItemListener() { // from class: cj.mobile.content.news.NewsTypeFragment.1
            @Override // p007cj.mobile.content.news.NewsRecycleItemListener
            public void callBack(int i) {
                if (NewsTypeFragment.this.width == 0) {
                    NewsTypeFragment.this.width = i;
                }
            }

            @Override // p007cj.mobile.content.news.NewsRecycleItemListener
            public void itemClick(NewsBean newsBean) {
                NewsTypeFragment.this.newItemListener.itemClick(newsBean);
            }

            @Override // p007cj.mobile.content.news.NewsRecycleItemListener
            public void onScroll() {
            }
        });
        this.adapter = newsRecycerAdapter;
        this.rvNews.setAdapter(newsRecycerAdapter);
        this.rvNews.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: cj.mobile.content.news.NewsTypeFragment.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                int itemCount = recyclerView.getAdapter().getItemCount();
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                int childCount = recyclerView.getChildCount();
                if (i == 0 && iFindLastVisibleItemPosition == itemCount - 1 && childCount > 0) {
                    NewsTypeFragment newsTypeFragment = NewsTypeFragment.this;
                    newsTypeFragment.getData(newsTypeFragment.page);
                }
                NewsTypeFragment.this.newItemListener.onScroll();
            }
        });
        this.ivRefresh.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.content.news.NewsTypeFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                NewsTypeFragment.this.data.clear();
                NewsTypeFragment.this.handler.sendEmptyMessage(2);
                NewsTypeFragment.this.getData(0);
            }
        });
        getData(this.page);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(C1244R.layout.ly_fragment_news, (ViewGroup) null);
        initView(viewInflate);
        return viewInflate;
    }

    public NewsTypeFragment setData(Activity activity, String str, String str2, NewsRecycleItemListener newsRecycleItemListener) {
        this.activity = activity;
        this.type = str;
        this.nativeExpressId = str2;
        this.newItemListener = newsRecycleItemListener;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        this.start = this.data.size();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            NewsBean newsBean = new NewsBean();
            newsBean.setAuthor_name(jSONObjectOptJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.AUTHOR_NAME));
            newsBean.setDate(jSONObjectOptJSONObject.optString(MUSConstants.DATE));
            newsBean.setUniquekey(jSONObjectOptJSONObject.optString("uniquekey"));
            ArrayList arrayList2 = new ArrayList();
            String strOptString = jSONObjectOptJSONObject.optString("thumbnail_pic_s");
            String strOptString2 = jSONObjectOptJSONObject.optString("thumbnail_pic_s02");
            String strOptString3 = jSONObjectOptJSONObject.optString("thumbnail_pic_s03");
            if (isE(strOptString)) {
                arrayList2.add(strOptString);
            }
            if (isE(strOptString2)) {
                arrayList2.add(strOptString2);
            }
            if (isE(strOptString3)) {
                arrayList2.add(strOptString3);
            }
            newsBean.setImages(arrayList2);
            newsBean.setTitle(jSONObjectOptJSONObject.optString("title"));
            newsBean.setUrl(jSONObjectOptJSONObject.optString("url"));
            newsBean.setHtml_data(jSONObjectOptJSONObject.optString("html_data"));
            arrayList.add(newsBean);
        }
        this.data.addAll(arrayList);
        this.handler.sendEmptyMessage(3);
    }
}
