package p007cj.mobile.content.shortvideo;

import android.media.MediaPlayer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class VideoAdapter extends RecyclerView.Adapter<Holder> {
    public List<ShortVideoBean> data;
    public ShortVideoListener listener;
    public HttpProxyCacheServer proxy;

    public class Holder extends RecyclerView.ViewHolder {
        public FrameLayout flAd;
        public ImageView ivStart;
        public ImageView ivVideo;
        public VideoView vvVideo;

        public Holder(@NonNull View view) {
            super(view);
            this.vvVideo = (VideoView) view.findViewById(C1244R.id.vv_video);
            this.flAd = (FrameLayout) view.findViewById(C1244R.id.fl_ad);
            this.ivVideo = (ImageView) view.findViewById(C1244R.id.iv_video);
            this.ivStart = (ImageView) view.findViewById(C1244R.id.iv_start);
        }
    }

    public VideoAdapter(List<ShortVideoBean> list, HttpProxyCacheServer httpProxyCacheServer, ShortVideoListener shortVideoListener) {
        this.data = list;
        this.proxy = httpProxyCacheServer;
        this.listener = shortVideoListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ShortVideoBean> list = this.data;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull final Holder holder, final int i) {
        holder.vvVideo.setVisibility(8);
        holder.flAd.setVisibility(8);
        holder.ivVideo.setVisibility(8);
        holder.ivStart.setVisibility(8);
        if (this.data.get(i).getAd() != null) {
            holder.flAd.setVisibility(0);
            holder.flAd.removeAllViews();
            if (this.data.get(i).getAd().getParent() != null) {
                ((ViewGroup) this.data.get(i).getAd().getParent()).removeAllViews();
            }
            holder.flAd.addView(this.data.get(i).getAd());
            return;
        }
        holder.vvVideo.setVisibility(0);
        holder.vvVideo.setVideoPath(this.proxy.getProxyUrl(this.data.get(i).getVideoUrl()));
        holder.vvVideo.start();
        holder.vvVideo.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: cj.mobile.content.shortvideo.VideoAdapter.1
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: cj.mobile.content.shortvideo.VideoAdapter.1.1
                    @Override // android.media.MediaPlayer.OnInfoListener
                    public boolean onInfo(MediaPlayer mediaPlayer2, int i2, int i3) {
                        LogUtils.logV("videoPath", "当前地址:" + ((ShortVideoBean) VideoAdapter.this.data.get(i)).getVideoUrl());
                        VideoAdapter.this.listener.onStart(i, false);
                        return false;
                    }
                });
            }
        });
        holder.vvVideo.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: cj.mobile.content.shortvideo.VideoAdapter.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                VideoAdapter.this.listener.onCompletion(i, false);
            }
        });
        holder.vvVideo.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: cj.mobile.content.shortvideo.VideoAdapter.3
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
                LogUtils.logV("videoPath", "加载失败:" + ((ShortVideoBean) VideoAdapter.this.data.get(i)).getVideoUrl());
                HttpUtils.httpDelVideoUrl(((ShortVideoBean) VideoAdapter.this.data.get(i)).getId());
                VideoAdapter.this.data.remove(i);
                VideoAdapter.this.notifyItemRemoved(i);
                return false;
            }
        });
        holder.vvVideo.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.content.shortvideo.VideoAdapter.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                holder.vvVideo.pause();
                holder.ivStart.setVisibility(0);
            }
        });
        holder.ivStart.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.content.shortvideo.VideoAdapter.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                holder.vvVideo.start();
                holder.ivStart.setVisibility(8);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public Holder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new Holder(LayoutInflater.from(viewGroup.getContext()).inflate(C1244R.layout.ly_item_video, viewGroup, false));
    }
}
