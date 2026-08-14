package com.kwad.components.core.page;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.page.p1025d.C13862b;
import com.kwad.components.core.page.p1025d.C13863c;
import com.kwad.components.core.page.recycle.AbstractC13874a;
import com.kwad.components.core.page.recycle.AbstractC13877d;
import com.kwad.components.core.page.recycle.C13876c;
import com.kwad.components.core.page.recycle.C13878e;
import com.kwad.components.core.page.recycle.DetailWebRecycleView;
import com.kwad.components.core.widget.FeedVideoView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.wrapper.C15668m;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.page.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13849b extends AbstractC13874a {
    private WebView ade;
    private FeedVideoView adf;
    private LinearLayout adg;
    private TextView adh;
    private ImageView adi;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: aX */
    public static C13849b m64193aX(AdTemplate adTemplate) {
        C13849b c13849b = new C13849b();
        Bundle bundle = new Bundle();
        bundle.putString("key_photo", adTemplate.toJson().toString());
        bundle.putBoolean("key_report", adTemplate.mPvReported);
        c13849b.setArguments(bundle);
        return c13849b;
    }

    @Override // com.kwad.components.core.proxy.C13918h, com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String string = getArguments().getString("key_photo");
        AdTemplate adTemplate = new AdTemplate();
        if (string != null) {
            try {
                adTemplate.parseJson(new JSONObject(string));
            } catch (JSONException e) {
                C14994c.printStackTrace(e);
            }
        }
        this.mAdTemplate = adTemplate;
        adTemplate.mPvReported = getArguments().getBoolean("key_report", false);
        this.mAdTemplate.mAdWebVideoPageShowing = true;
    }

    @Override // com.kwad.components.core.page.recycle.AbstractC13874a, com.kwad.components.core.proxy.C13918h, com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public final void onDestroy() {
        super.onDestroy();
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate != null) {
            adTemplate.mAdWebVideoPageShowing = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public void m64188A(View view) {
        this.adg = (LinearLayout) view.findViewById(C14385R.id.ksad_web_tip_bar);
        this.adh = (TextView) view.findViewById(C14385R.id.ksad_web_tip_bar_textview);
        ImageView imageView = (ImageView) view.findViewById(C14385R.id.ksad_web_tip_close_btn);
        this.adi = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.b.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C13849b.this.adg.setVisibility(8);
            }
        });
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        boolean zM68850bF = C15132a.m68850bF(adInfoM69168eO);
        String strM68846bB = C15132a.m68846bB(adInfoM69168eO);
        if (zM68850bF) {
            this.adg.setVisibility(0);
            this.adh.setText(strM68846bB);
            this.adh.setSelected(true);
            return;
        }
        this.adg.setVisibility(8);
    }

    public final void setApkDownloadHelper(C13609d c13609d) {
        this.mApkDownloadHelper = c13609d;
    }

    @Override // com.kwad.components.core.proxy.C13918h, com.kwad.sdk.p1159l.p1160a.InterfaceC15386b
    public final boolean onBackPressed() {
        WebView webView = this.ade;
        if (webView != null && webView.canGoBack()) {
            this.ade.goBack();
            return true;
        }
        FeedVideoView feedVideoView = this.adf;
        if (feedVideoView != null) {
            return feedVideoView.m65430zU();
        }
        return false;
    }

    @Override // com.kwad.components.core.page.recycle.AbstractC13874a, com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        final DetailWebRecycleView detailWebRecycleView = (DetailWebRecycleView) m64326uE();
        detailWebRecycleView.setInterceptRequestFocusForWeb(true);
        detailWebRecycleView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kwad.components.core.page.b.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (detailWebRecycleView.getChildCount() > 0) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = detailWebRecycleView.findViewHolderForAdapterPosition(0);
                    C14994c.m68247d("AdRecycleWebFragment", "recycleView.setTopViewHeight(" + viewHolderFindViewHolderForAdapterPosition.itemView.getHeight() + ")");
                    detailWebRecycleView.setTopViewHeight(viewHolderFindViewHolderForAdapterPosition.itemView.getHeight());
                    View view2 = detailWebRecycleView.findViewHolderForAdapterPosition(0).itemView;
                    if (view2 instanceof FeedVideoView) {
                        C13849b.this.adf = (FeedVideoView) view2;
                    }
                }
                if (detailWebRecycleView.getChildCount() > 1) {
                    View view3 = detailWebRecycleView.findViewHolderForAdapterPosition(1).itemView;
                    C13849b.this.ade = (WebView) view3.findViewById(C14385R.id.ksad_video_webView);
                    C13849b.this.m64188A(view3);
                }
                C14994c.m68247d("AdRecycleWebFragment", "onGlobalLayout");
                detailWebRecycleView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    @Override // com.kwad.components.core.proxy.C13918h
    /* JADX INFO: renamed from: rI */
    public final int mo63501rI() {
        return C14385R.layout.ksad_detail_webview;
    }

    @Override // com.kwad.components.core.page.recycle.AbstractC13874a
    /* JADX INFO: renamed from: a */
    public final AbstractC13877d mo64194a(RecyclerView recyclerView) {
        return new a(this.mAdTemplate, recyclerView.getContext(), new C13878e(this.mAdTemplate, this.mApkDownloadHelper, recyclerView));
    }

    /* JADX INFO: renamed from: com.kwad.components.core.page.b$a */
    public static class a extends AbstractC13877d {
        C13878e adl;
        AdTemplate mAdTemplate;
        private Context mContext;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            return i;
        }

        public a(AdTemplate adTemplate, Context context, C13878e c13878e) {
            this.mAdTemplate = adTemplate;
            this.mContext = context;
            this.adl = c13878e;
        }

        @Override // com.kwad.components.core.page.recycle.AbstractC13877d, androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a */
        public final void onBindViewHolder(C13876c c13876c, int i) {
            super.onBindViewHolder(c13876c, i);
        }

        @Override // com.kwad.components.core.page.recycle.AbstractC13877d
        /* JADX INFO: renamed from: c */
        public final C13876c mo64196c(ViewGroup viewGroup, int i) {
            if (i == 1) {
                View viewM71590a = C15668m.m71590a(this.mContext, C14385R.layout.ksad_datail_webview_container, viewGroup, false);
                Presenter presenter = new Presenter();
                presenter.m70401a(new C13863c());
                return new C13876c(viewM71590a, presenter, this.adl);
            }
            if (i == 0) {
                FeedVideoView feedVideoView = new FeedVideoView(viewGroup.getContext());
                Presenter presenter2 = new Presenter();
                presenter2.m70401a(new C13862b());
                return new C13876c(feedVideoView, presenter2, this.adl);
            }
            View view = new View(viewGroup.getContext());
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, C14445a.m66635a(viewGroup.getContext(), 64.0f)));
            return new C13876c(view, new Presenter(), this.adl);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return C15132a.m68802aL(C15136e.m69168eO(this.mAdTemplate)) ? 3 : 2;
        }
    }
}
