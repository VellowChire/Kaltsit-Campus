package p007cj.mobile.content.news;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p007cj.mobile.p010ad.supply.SupplyUtil;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class NewsRecycerAdapter extends RecyclerView.Adapter<ViewHolder> {
    public Context context;
    public List<NewsBean> data;
    public NewsRecycleItemListener listener;

    public class ViewHolder extends RecyclerView.ViewHolder {
        public FrameLayout flAd;
        public FrameLayout flNews;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.flNews = (FrameLayout) view.findViewById(C1244R.id.fl_news);
            this.flAd = (FrameLayout) view.findViewById(C1244R.id.fl_ad);
        }
    }

    public NewsRecycerAdapter(Context context, List<NewsBean> list, NewsRecycleItemListener newsRecycleItemListener) {
        this.context = context;
        this.data = list;
        this.listener = newsRecycleItemListener;
    }

    private View getNewsView(int i) {
        return (this.data.get(i).getImages() == null || this.data.get(i).getImages().size() == 0) ? LayoutInflater.from(this.context).inflate(C1244R.layout.ly_item_news_content_text, (ViewGroup) null) : this.data.get(i).getImages().size() == 1 ? LayoutInflater.from(this.context).inflate(C1244R.layout.ly_item_news_content_image_one, (ViewGroup) null) : LayoutInflater.from(this.context).inflate(C1244R.layout.ly_item_news_content_image_more, (ViewGroup) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull final ViewHolder viewHolder, final int i) {
        viewHolder.flAd.setVisibility(8);
        viewHolder.flAd.removeAllViews();
        viewHolder.flNews.setVisibility(8);
        viewHolder.flNews.removeAllViews();
        if (this.data.get(i).isAd()) {
            if (this.data.get(i).getAd().getParent() != null) {
                ((ViewGroup) this.data.get(i).getAd().getParent()).removeAllViews();
            }
            viewHolder.flAd.setVisibility(0);
            viewHolder.flAd.addView(this.data.get(i).getAd());
        } else {
            viewHolder.flNews.setVisibility(0);
            View newsView = getNewsView(i);
            viewHolder.flNews.addView(newsView);
            viewHolder.flNews.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: cj.mobile.content.news.NewsRecycerAdapter.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    NewsRecycerAdapter.this.listener.callBack((viewHolder.flNews.getWidth() - viewHolder.flNews.getPaddingLeft()) - viewHolder.flNews.getPaddingRight());
                    viewHolder.flNews.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
            TextView textView = (TextView) newsView.findViewById(C1244R.id.tv_title);
            TextView textView2 = (TextView) newsView.findViewById(C1244R.id.tv_author);
            TextView textView3 = (TextView) newsView.findViewById(C1244R.id.tv_time);
            ImageView imageView = (ImageView) newsView.findViewById(C1244R.id.iv_one);
            ImageView imageView2 = (ImageView) newsView.findViewById(C1244R.id.iv_two);
            ImageView imageView3 = (ImageView) newsView.findViewById(C1244R.id.iv_three);
            textView.setText(this.data.get(i).getTitle());
            textView2.setText(this.data.get(i).getAuthor_name());
            textView3.setText(this.data.get(i).getDate());
            if (this.data.get(i).getImages() != null && this.data.get(i).getImages().size() > 0) {
                imageView.setVisibility(0);
                SupplyUtil.setImage(this.context, imageView, this.data.get(i).getImages().get(0));
            }
            if (this.data.get(i).getImages() != null && this.data.get(i).getImages().size() > 1) {
                imageView2.setVisibility(0);
                SupplyUtil.setImage(this.context, imageView2, this.data.get(i).getImages().get(1));
            }
            if (this.data.get(i).getImages() != null && this.data.get(i).getImages().size() > 2) {
                imageView3.setVisibility(0);
                SupplyUtil.setImage(this.context, imageView3, this.data.get(i).getImages().get(2));
            }
        }
        viewHolder.flNews.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.content.news.NewsRecycerAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NewsRecycerAdapter.this.listener.itemClick((NewsBean) NewsRecycerAdapter.this.data.get(i));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C1244R.layout.ly_item_news, viewGroup, false));
    }
}
