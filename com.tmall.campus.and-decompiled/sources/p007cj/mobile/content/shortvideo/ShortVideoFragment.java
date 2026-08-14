package p007cj.mobile.content.shortvideo;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.CJVideoFlow;
import p007cj.mobile.listener.CJShortVideoListener;
import p007cj.mobile.listener.CJVideoFlowListener;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;
import p007cj.mobile.utils.videocache.VideoUtils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class ShortVideoFragment extends Fragment {
    public Activity activity;
    public VideoAdapter adapter;
    public int code;
    public int currentPosition;
    public int dataSize;
    public boolean isLoadAdIng;
    public boolean isLoadDataIng;
    public int lastAdIndex;
    public CJShortVideoListener listener;
    public String message;
    public String posId;
    public HttpProxyCacheServer proxy;
    public RecyclerView recyclerView;
    public List<ShortVideoBean> data = new ArrayList();
    public int page = 1;
    public ShortVideoListener shortVideoListener = new ShortVideoListener() { // from class: cj.mobile.content.shortvideo.ShortVideoFragment.4
        @Override // p007cj.mobile.content.shortvideo.ShortVideoListener
        public void onCompletion(int i, boolean z) {
            int i2;
            if (!z && ShortVideoFragment.this.data.size() > (i2 = i + 1)) {
                ShortVideoFragment.this.recyclerView.scrollToPosition(i2);
                ShortVideoFragment.this.currentPosition = i2;
                if (ShortVideoFragment.this.currentPosition > ShortVideoFragment.this.data.size() - 5) {
                    ShortVideoFragment.access$508(ShortVideoFragment.this);
                    ShortVideoFragment.this.getData();
                }
            }
            if (ShortVideoFragment.this.lastAdIndex <= ShortVideoFragment.this.currentPosition) {
                ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
                shortVideoFragment.getAd(shortVideoFragment.currentPosition + 3);
            }
            if (ShortVideoFragment.this.listener != null) {
                ShortVideoFragment.this.listener.endVideo(i, z);
            }
        }

        @Override // p007cj.mobile.content.shortvideo.ShortVideoListener
        public void onPause(int i, boolean z) {
            if (ShortVideoFragment.this.listener != null) {
                ShortVideoFragment.this.listener.pauseVideo(i, z);
            }
        }

        @Override // p007cj.mobile.content.shortvideo.ShortVideoListener
        public void onResume(int i, boolean z) {
            if (ShortVideoFragment.this.listener != null) {
                ShortVideoFragment.this.listener.resumeVideo(i, z);
            }
        }

        @Override // p007cj.mobile.content.shortvideo.ShortVideoListener
        public void onStart(int i, boolean z) {
            if (ShortVideoFragment.this.listener != null) {
                ShortVideoFragment.this.listener.startVideo(i, z);
            }
        }
    };
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.content.shortvideo.ShortVideoFragment.5
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                ShortVideoFragment.this.adapter.notifyItemRangeInserted(ShortVideoFragment.this.dataSize, ShortVideoFragment.this.data.size() - ShortVideoFragment.this.dataSize);
            } else {
                if (i != 2) {
                    return;
                }
                Toast.makeText(ShortVideoFragment.this.getContext(), ShortVideoFragment.this.message, 0).show();
            }
        }
    };

    public static /* synthetic */ int access$508(ShortVideoFragment shortVideoFragment) {
        int i = shortVideoFragment.page;
        shortVideoFragment.page = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAd(final int i) {
        if (i > this.data.size() || this.isLoadAdIng) {
            return;
        }
        this.isLoadAdIng = true;
        new CJVideoFlow().loadAd(getActivity(), this.posId, this.recyclerView.getWidth(), this.recyclerView.getHeight(), new CJVideoFlowListener() { // from class: cj.mobile.content.shortvideo.ShortVideoFragment.3
            @Override // p007cj.mobile.listener.CJVideoFlowListener
            public void onClick(View view) {
            }

            @Override // p007cj.mobile.listener.CJVideoFlowListener
            public void onError(String str, String str2) {
                ShortVideoFragment.this.isLoadAdIng = false;
            }

            @Override // p007cj.mobile.listener.CJVideoFlowListener
            public void onLoad(View view) {
                ShortVideoFragment.this.isLoadAdIng = false;
                ShortVideoFragment.this.data.add(i, new ShortVideoBean(view));
                ShortVideoFragment.this.adapter.notifyItemInserted(i);
                ShortVideoFragment.this.lastAdIndex = i;
            }

            @Override // p007cj.mobile.listener.CJVideoFlowListener
            public void onShow(View view) {
            }

            @Override // p007cj.mobile.listener.CJVideoFlowListener
            public void onVideoCompleted(View view) {
                ShortVideoFragment.this.shortVideoListener.onCompletion(i, true);
            }

            @Override // p007cj.mobile.listener.CJVideoFlowListener
            public void onVideoPaused(View view) {
                ShortVideoFragment.this.shortVideoListener.onPause(i, true);
            }

            @Override // p007cj.mobile.listener.CJVideoFlowListener
            public void onVideoResume(View view) {
                ShortVideoFragment.this.shortVideoListener.onResume(i, true);
            }

            @Override // p007cj.mobile.listener.CJVideoFlowListener
            public void onVideoStart(View view) {
                ShortVideoFragment.this.shortVideoListener.onStart(i, true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getData() {
        if (this.isLoadDataIng) {
            return;
        }
        this.isLoadDataIng = true;
        HttpUtils.httpGet(HttpCommon.ShortVideo + "?page=" + this.page, new HttpCallback() { // from class: cj.mobile.content.shortvideo.ShortVideoFragment.2
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                ShortVideoFragment.this.isLoadDataIng = false;
                ShortVideoFragment.this.message = "网络加载失败：" + iOException.getMessage();
                ShortVideoFragment.this.handler.sendEmptyMessage(2);
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str) {
                ShortVideoFragment.this.isLoadDataIng = false;
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.optInt("code") != 200) {
                        ShortVideoFragment.this.message = jSONObject.optString("message");
                        ShortVideoFragment.this.handler.sendEmptyMessage(2);
                        return;
                    }
                    ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
                    shortVideoFragment.dataSize = shortVideoFragment.data.size();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optJSONObject(i).optString("link");
                        ShortVideoBean shortVideoBean = new ShortVideoBean(strOptString, jSONArrayOptJSONArray.optJSONObject(i).optString("id"));
                        if (i < 3) {
                            ShortVideoFragment.this.proxy.getProxyUrl(strOptString);
                        }
                        ShortVideoFragment.this.data.add(shortVideoBean);
                    }
                    ShortVideoFragment.this.handler.sendEmptyMessage(1);
                } catch (Exception unused) {
                }
            }
        });
    }

    private void initView(View view) {
        this.recyclerView = (RecyclerView) view.findViewById(C1244R.id.recyclerView);
        VerticalLayoutManager verticalLayoutManager = new VerticalLayoutManager(getContext(), 1, false);
        this.recyclerView.setLayoutManager(verticalLayoutManager);
        HttpProxyCacheServer proxy = VideoUtils.getProxy(getContext().getApplicationContext());
        this.proxy = proxy;
        VideoAdapter videoAdapter = new VideoAdapter(this.data, proxy, this.shortVideoListener);
        this.adapter = videoAdapter;
        this.recyclerView.setAdapter(videoAdapter);
        verticalLayoutManager.setOnViewPagerListener(new OnViewPagerListener() { // from class: cj.mobile.content.shortvideo.ShortVideoFragment.1
            @Override // p007cj.mobile.content.shortvideo.OnViewPagerListener
            public void onPageRelease(boolean z, View view2) {
                ((VideoView) view2.findViewById(C1244R.id.vv_video)).stopPlayback();
            }

            @Override // p007cj.mobile.content.shortvideo.OnViewPagerListener
            public void onPageSelected(boolean z, View view2) {
                if (ShortVideoFragment.this.recyclerView.getChildAt(0) == null) {
                    return;
                }
                ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
                shortVideoFragment.currentPosition = ((RecyclerView.LayoutParams) shortVideoFragment.recyclerView.getChildAt(0).getLayoutParams()).getViewAdapterPosition();
                if (ShortVideoFragment.this.lastAdIndex <= ShortVideoFragment.this.currentPosition) {
                    ShortVideoFragment shortVideoFragment2 = ShortVideoFragment.this;
                    shortVideoFragment2.getAd(shortVideoFragment2.currentPosition + 3);
                }
                if (ShortVideoFragment.this.currentPosition >= ShortVideoFragment.this.data.size() - 5) {
                    ShortVideoFragment.access$508(ShortVideoFragment.this);
                    ShortVideoFragment.this.getData();
                } else if (ShortVideoFragment.this.lastAdIndex <= ShortVideoFragment.this.currentPosition) {
                    ShortVideoFragment shortVideoFragment3 = ShortVideoFragment.this;
                    shortVideoFragment3.getAd(shortVideoFragment3.currentPosition + 3);
                }
                if (((ShortVideoBean) ShortVideoFragment.this.data.get(ShortVideoFragment.this.currentPosition)).getAd() == null) {
                    ((VideoView) view2.findViewById(C1244R.id.vv_video)).start();
                }
                if (ShortVideoFragment.this.data.size() > ShortVideoFragment.this.currentPosition + 2 && ((ShortVideoBean) ShortVideoFragment.this.data.get(ShortVideoFragment.this.currentPosition + 1)).getAd() == null) {
                    ShortVideoFragment.this.proxy.getProxyUrl(((ShortVideoBean) ShortVideoFragment.this.data.get(ShortVideoFragment.this.currentPosition + 1)).getVideoUrl());
                }
                if (ShortVideoFragment.this.data.size() <= ShortVideoFragment.this.currentPosition + 3 || ((ShortVideoBean) ShortVideoFragment.this.data.get(ShortVideoFragment.this.currentPosition + 2)).getAd() != null) {
                    return;
                }
                ShortVideoFragment.this.proxy.getProxyUrl(((ShortVideoBean) ShortVideoFragment.this.data.get(ShortVideoFragment.this.currentPosition + 2)).getVideoUrl());
            }
        });
        getData();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(C1244R.layout.ly_fragment_short_video, (ViewGroup) null);
        initView(viewInflate);
        return viewInflate;
    }

    public ShortVideoFragment setActivity(Activity activity) {
        this.activity = activity;
        return this;
    }

    public ShortVideoFragment setListener(CJShortVideoListener cJShortVideoListener) {
        this.listener = cJShortVideoListener;
        return this;
    }

    public ShortVideoFragment setPosId(String str) {
        this.posId = str;
        return this;
    }
}
