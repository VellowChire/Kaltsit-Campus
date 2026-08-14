package com.kwad.components.core.innerEc.live.p989b.p992c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.components.core.innerEc.C13636e;
import com.kwad.components.core.innerEc.live.base.C13675b;
import com.kwad.components.core.innerEc.live.base.QLiveMessage;
import com.kwad.components.core.innerEc.live.base.UserInfo;
import com.kwad.components.core.innerEc.live.comment.C13681a;
import com.kwad.components.core.innerEc.live.comment.history.C13683b;
import com.kwad.components.core.innerEc.live.comment.history.HistoryCommentsResponse;
import com.kwad.components.core.innerEc.live.comment.sendcomment.C13685b;
import com.kwad.components.core.innerEc.live.comment.sendcomment.LiveSendCommentResponse;
import com.kwad.components.core.innerEc.live.config.InterfaceC13686a;
import com.kwad.components.core.innerEc.live.config.net.C13694g;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13661a;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13662b;
import com.kwad.components.core.innerEc.live.p997g.AbstractC13710c;
import com.kwad.components.core.innerEc.live.p999i.ViewOnClickListenerC13715b;
import com.kwad.components.core.innerEc.live.widget.AbstractC13742g;
import com.kwad.components.core.innerEc.live.widget.C13738c;
import com.kwad.components.core.innerEc.live.widget.C13741f;
import com.kwad.components.core.innerEc.live.widget.C13743h;
import com.kwad.components.core.innerEc.live.widget.C13744i;
import com.kwad.components.core.innerEc.live.widget.C13751p;
import com.kwad.components.core.innerEc.live.widget.LiveCommentsView;
import com.kwad.components.core.innerEc.live.widget.OverScrollLayout;
import com.kwad.components.core.innerEc.live.widget.ViewOnTouchListenerC13745j;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbCommentFeed;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCFeedPush;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSystemNoticeFeed;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.p1151g.AbstractC15342b;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.utils.C15599by;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.b.c.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13666c extends C13661a {

    /* JADX INFO: renamed from: Va */
    private OverScrollLayout f58914Va;

    /* JADX INFO: renamed from: Vb */
    private LiveCommentsView f58915Vb;

    /* JADX INFO: renamed from: Vc */
    private C13743h f58916Vc;

    /* JADX INFO: renamed from: Vd */
    private C13741f f58917Vd;

    /* JADX INFO: renamed from: Vk */
    private ViewOnTouchListenerC13745j f58924Vk;

    /* JADX INFO: renamed from: Vm */
    private C13683b f58926Vm;

    /* JADX INFO: renamed from: Vo */
    private C13685b f58928Vo;

    /* JADX INFO: renamed from: Vr */
    private ViewGroup f58931Vr;

    /* JADX INFO: renamed from: Vs */
    private EditText f58932Vs;

    /* JADX INFO: renamed from: Vt */
    private View f58933Vt;

    /* JADX INFO: renamed from: Vu */
    private View f58934Vu;

    /* JADX INFO: renamed from: Vv */
    private ViewGroup f58935Vv;

    /* JADX INFO: renamed from: jk */
    private Handler f58940jk = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: Ve */
    private int f58918Ve = 0;

    /* JADX INFO: renamed from: Vf */
    private int f58919Vf = 8;

    /* JADX INFO: renamed from: Vg */
    private boolean f58920Vg = false;

    /* JADX INFO: renamed from: Vh */
    private List<String> f58921Vh = new ArrayList();

    /* JADX INFO: renamed from: Vi */
    private boolean f58922Vi = true;

    /* JADX INFO: renamed from: Vj */
    private boolean f58923Vj = false;

    /* JADX INFO: renamed from: Vl */
    private int f58925Vl = 0;

    /* JADX INFO: renamed from: Vn */
    private boolean f58927Vn = false;

    /* JADX INFO: renamed from: Vp */
    private List<C13738c> f58929Vp = new ArrayList();

    /* JADX INFO: renamed from: Vq */
    private final Object f58930Vq = new Object();

    /* JADX INFO: renamed from: Vw */
    private boolean f58936Vw = false;

    /* JADX INFO: renamed from: UY */
    private InterfaceC13686a f58913UY = new InterfaceC13686a() { // from class: com.kwad.components.core.innerEc.live.b.c.c.5
        @Override // com.kwad.components.core.innerEc.live.config.InterfaceC13686a
        /* JADX INFO: renamed from: a */
        public final void mo63512a(@NonNull C13694g c13694g) {
        }

        @Override // com.kwad.components.core.innerEc.live.config.InterfaceC13686a
        /* JADX INFO: renamed from: b */
        public final void mo63513b(@NonNull C13694g c13694g) {
            C13666c.this.f58936Vw = c13694g.f59128Ur.f59118Uh.f59125Uo;
        }
    };

    /* JADX INFO: renamed from: Vx */
    private SCMessageListener f58937Vx = new AbstractC13710c() { // from class: com.kwad.components.core.innerEc.live.b.c.c.6
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.components.core.innerEc.live.p997g.AbstractC13708a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo63565g(PbSCFeedPush pbSCFeedPush) {
            if (pbSCFeedPush == null) {
                C14994c.m68256w("LiveAdCommentsPresenter", "scFeedPush is null");
                return;
            }
            List<PbSystemNoticeFeed> systemNoticeFeeds = pbSCFeedPush.getSystemNoticeFeeds();
            if (!C13666c.this.f58920Vg && systemNoticeFeeds != null && systemNoticeFeeds.size() > 0) {
                C13666c.m63527b(C13666c.this, true);
                C13666c c13666c = C13666c.this;
                c13666c.m63522a(new C13738c(C13681a.m63696a(c13666c.getContext(), C13666c.m63516a(C13666c.this, systemNoticeFeeds.get(0).getContent(), "")), 1), false);
            }
            List<PbCommentFeed> commentFeeds = pbSCFeedPush.getCommentFeeds();
            if (commentFeeds == null || commentFeeds.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < commentFeeds.size(); i++) {
                PbCommentFeed pbCommentFeed = commentFeeds.get(i);
                if (!C13666c.this.f58921Vh.contains(pbCommentFeed.getCommentId())) {
                    C13666c.this.f58921Vh.add(pbCommentFeed.getCommentId());
                    arrayList.add(new C13738c(C13681a.m63696a(C13666c.this.getContext(), C13666c.m63516a(C13666c.this, pbCommentFeed.getContent(), pbCommentFeed.getUser().getUserName()))));
                }
            }
            C13666c.this.m63524a((List<C13738c>) arrayList, true);
        }
    };

    /* JADX INFO: renamed from: Vy */
    private C13683b.a f58938Vy = new C13683b.a() { // from class: com.kwad.components.core.innerEc.live.b.c.c.7
        @Override // com.kwad.components.core.innerEc.live.comment.history.C13683b.a
        @SuppressLint({"NotifyDataSetChanged"})
        /* JADX INFO: renamed from: c */
        public final void mo63566c(HistoryCommentsResponse historyCommentsResponse) {
            if (historyCommentsResponse != null && !historyCommentsResponse.historyFeedList.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < historyCommentsResponse.historyFeedList.size(); i++) {
                    PbCommentFeed pbCommentFeed = historyCommentsResponse.historyFeedList.get(i);
                    if (!C13666c.this.f58921Vh.contains(pbCommentFeed.getCommentId())) {
                        C13666c.this.f58921Vh.add(pbCommentFeed.getCommentId());
                        arrayList.add(new C13738c(C13681a.m63696a(C13666c.this.getContext(), C13666c.m63516a(C13666c.this, pbCommentFeed.getContent(), pbCommentFeed.getUser().getUserName()))));
                    }
                }
                C13666c.this.f58916Vc.m63857p(arrayList);
            }
            C13666c.m63530c(C13666c.this, true);
            C13666c.this.m63548rR();
            C13666c.this.f58916Vc.notifyDataSetChanged();
        }

        @Override // com.kwad.components.core.innerEc.live.comment.history.C13683b.a
        /* JADX INFO: renamed from: rC */
        public final void mo63567rC() {
            C13666c.m63530c(C13666c.this, true);
            C13666c.this.m63548rR();
        }
    };

    /* JADX INFO: renamed from: Vz */
    private C13685b.a f58939Vz = new C13685b.a() { // from class: com.kwad.components.core.innerEc.live.b.c.c.8
        @Override // com.kwad.components.core.innerEc.live.comment.sendcomment.C13685b.a
        /* JADX INFO: renamed from: a */
        public final void mo63568a(LiveSendCommentResponse liveSendCommentResponse, C13675b c13675b) {
            if ((liveSendCommentResponse != null && liveSendCommentResponse.commentCode == 228205) || liveSendCommentResponse == null || TextUtils.isEmpty(liveSendCommentResponse.commentId)) {
                return;
            }
            C15550ae.m70824U(C13666c.this.getContext(), "评论成功");
            if (C13666c.this.f58921Vh.contains(liveSendCommentResponse.commentId)) {
                return;
            }
            C13666c.this.f58921Vh.add(liveSendCommentResponse.commentId);
            C13666c c13666c = C13666c.this;
            Context context = c13666c.getContext();
            C13666c c13666c2 = C13666c.this;
            c13666c.m63521a(new C13738c(C13681a.m63696a(context, C13666c.m63516a(c13666c2, c13675b.content, c13666c2.m63547rQ()))));
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ QLiveMessage m63516a(C13666c c13666c, String str, String str2) {
        return m63540m(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m63527b(C13666c c13666c, boolean z) {
        c13666c.f58920Vg = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m63530c(C13666c c13666c, boolean z) {
        c13666c.f58927Vn = true;
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f58935Vv = (ViewGroup) findViewById(C14385R.id.ksad_live_ad_container);
        View viewInflate = LayoutInflater.from(getContext()).inflate(C14385R.layout.ksad_live_comments_layout, (ViewGroup) null);
        this.f58934Vu = viewInflate;
        OverScrollLayout overScrollLayout = (OverScrollLayout) viewInflate.findViewById(C14385R.id.ksad_live_comments_container);
        this.f58914Va = overScrollLayout;
        overScrollLayout.setOverScrollType(OverScrollLayout.OverScrollType.ONLY_DOWN_DRAG);
        LiveCommentsView liveCommentsView = (LiveCommentsView) this.f58934Vu.findViewById(C14385R.id.ksad_live_comments_recyclerview);
        this.f58915Vb = liveCommentsView;
        liveCommentsView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.kwad.components.core.innerEc.live.b.c.c.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                C13666c.this.f58925Vl = i;
                C13666c.this.m63549rS();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (i2 >= 0 || C13666c.this.f58925Vl != 1) {
                    return;
                }
                C13666c.this.m63551rU();
                C13666c.this.f58917Vd.m63835aL(false);
            }
        });
        ViewGroup viewGroup = (ViewGroup) findViewById(C14385R.id.comment_edit_root);
        this.f58931Vr = viewGroup;
        viewGroup.setVisibility(8);
        this.f58932Vs = (EditText) findViewById(C14385R.id.ksad_comment_edit);
        View viewFindViewById = findViewById(C14385R.id.ksad_comment_send);
        this.f58933Vt = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC13715b(new View.OnClickListener() { // from class: com.kwad.components.core.innerEc.live.b.c.c.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String string = C13666c.this.f58932Vs.getText().toString();
                if (TextUtils.isEmpty(string)) {
                    C15550ae.m70829c(C13666c.this.getContext(), "说点什么吧~", 0);
                    return;
                }
                C13666c.this.f58928Vo.m63710a(string, C13666c.this.f58939Vz);
                C13666c.this.m63563sc();
                C13666c.this.f58932Vs.setText("");
                C13666c.this.f58931Vr.setVisibility(8);
            }
        }));
        m63556rZ();
        C13743h c13743h = new C13743h();
        this.f58916Vc = c13743h;
        this.f58915Vb.setAdapter(c13743h);
        m63558sa();
    }

    @Override // com.kwad.components.core.innerEc.live.p989b.p990a.C13661a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f58883Ub.f58900UO.add(new AbstractC15342b<Object, Object>() { // from class: com.kwad.components.core.innerEc.live.b.c.c.3
            @Override // com.kwad.sdk.p1151g.AbstractC15342b
            public final Object apply(Object obj) {
                C13666c c13666c = C13666c.this;
                View viewM63528c = c13666c.m63528c(c13666c.f58935Vv, "commentContainer");
                C14994c.m68247d("LiveAdCommentsPresenter", "find commentContainer view: " + viewM63528c);
                if (viewM63528c == null || !(viewM63528c instanceof ViewGroup)) {
                    return null;
                }
                C13751p.m63895b((ViewGroup) viewM63528c, C13666c.this.f58934Vu);
                return null;
            }
        });
        this.f58883Ub.f58901UQ = new AbstractC15342b<Object, Object>() { // from class: com.kwad.components.core.innerEc.live.b.c.c.4
            @Override // com.kwad.sdk.p1151g.AbstractC15342b
            @SuppressLint({"NotifyDataSetChanged"})
            public final Object apply(Object obj) {
                C13666c.this.f58916Vc.notifyDataSetChanged();
                return null;
            }
        };
        C13744i c13744i = new C13744i();
        c13744i.f59291Zm = true;
        this.f58924Vk = new ViewOnTouchListenerC13745j(c13744i, this.f58915Vb, getActivity());
        C13662b c13662b = this.f58883Ub;
        c13662b.f58897UL = this.f58916Vc;
        C13683b c13683b = new C13683b(c13662b.mAdTemplate);
        this.f58926Vm = c13683b;
        c13683b.m63703a(this.f58938Vy);
        this.f58926Vm.m63705rA();
        this.f58928Vo = new C13685b(this.f58883Ub.mAdTemplate);
        this.f58883Ub.f58893UH.registerSCMessageListener(this.f58937Vx);
        this.f58883Ub.f58891UF.m63723a(this.f58913UY);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f58926Vm.m63704b(this.f58938Vy);
        m63563sc();
        synchronized (this.f58930Vq) {
            this.f58929Vp.clear();
        }
        this.f58883Ub.f58893UH.unregisterSCMessageListener(this.f58937Vx);
        this.f58921Vh.clear();
        this.f58883Ub.f58891UF.m63724b(this.f58913UY);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: rQ */
    public String m63547rQ() {
        String strM63444re = C13636e.m63439rf().m63444re();
        if (TextUtils.isEmpty(strM63444re)) {
            return "广告联盟用户";
        }
        if (!this.f58936Vw) {
            return strM63444re;
        }
        return strM63444re.substring(0, 1) + "***";
    }

    /* JADX INFO: renamed from: m */
    private static QLiveMessage m63540m(String str, String str2) {
        QLiveMessage qLiveMessage = new QLiveMessage();
        qLiveMessage.content = str;
        UserInfo userInfo = new UserInfo();
        qLiveMessage.user = userInfo;
        userInfo.userName = str2;
        return qLiveMessage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: rR */
    public void m63548rR() {
        synchronized (this.f58930Vq) {
            try {
                if (!this.f58929Vp.isEmpty()) {
                    this.f58916Vc.m63857p(new ArrayList(this.f58929Vp));
                    this.f58929Vp.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m63522a(C13738c c13738c, boolean z) {
        if (z && !this.f58927Vn) {
            synchronized (this.f58930Vq) {
                this.f58929Vp.add(c13738c);
            }
        } else {
            this.f58916Vc.m63856b(c13738c);
            if (z) {
                m63523a(AbstractC13742g.c.f59277YZ);
                m63554rX();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m63524a(List<C13738c> list, boolean z) {
        if (z && !this.f58927Vn) {
            synchronized (this.f58930Vq) {
                this.f58929Vp.addAll(list);
            }
        } else {
            this.f58916Vc.m63857p(list);
            if (z) {
                m63523a(AbstractC13742g.c.f59277YZ);
                m63554rX();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: rS */
    public void m63549rS() {
        if (this.f58925Vl == 0) {
            if (m63555rY()) {
                m63552rV();
                return;
            } else {
                m63553rW();
                return;
            }
        }
        m63550rT();
    }

    /* JADX INFO: renamed from: rT */
    private void m63550rT() {
        C15599by.m71282s(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: rU */
    public void m63551rU() {
        this.f58922Vi = false;
    }

    /* JADX INFO: renamed from: rV */
    private void m63552rV() {
        this.f58922Vi = true;
    }

    /* JADX INFO: renamed from: rW */
    private void m63553rW() {
        if (!this.f58923Vj || this.f58922Vi) {
            C15599by.m71276a(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.b.c.c.9
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13666c.this.m63554rX();
                }
            }, this, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: rX */
    public void m63554rX() {
        RecyclerView.Adapter adapter;
        int itemCount;
        if (m63559sb() || this.f58924Vk.m63876sZ() || (adapter = this.f58915Vb.getAdapter()) == null || (itemCount = adapter.getItemCount()) <= 0) {
            return;
        }
        this.f58915Vb.smoothScrollToPosition(itemCount - 1);
    }

    /* JADX INFO: renamed from: rY */
    private boolean m63555rY() {
        if (this.f58915Vb.getChildCount() == 0 || this.f58915Vb.getAdapter() == null) {
            return true;
        }
        LiveCommentsView liveCommentsView = this.f58915Vb;
        View childAt = liveCommentsView.getChildAt(liveCommentsView.getChildCount() - 1);
        return childAt.getBottom() - this.f58919Vf <= this.f58915Vb.getHeight() - this.f58915Vb.getPaddingBottom() && this.f58915Vb.getChildAdapterPosition(childAt) == this.f58915Vb.getAdapter().getItemCount() - 1;
    }

    /* JADX INFO: renamed from: rZ */
    private void m63556rZ() {
        C13741f c13741f = new C13741f(this.f58915Vb);
        this.f58917Vd = c13741f;
        c13741f.setOrientation(1);
        this.f58917Vd.setStackFromEnd(true);
        this.f58917Vd.m63834a(new C13741f.a(true, 250, 200));
        this.f58917Vd.m63835aL(true);
        this.f58915Vb.setLayoutManager(this.f58917Vd);
    }

    /* JADX INFO: renamed from: sa */
    private void m63558sa() {
        this.f58915Vb.setCustomFadingEdgeLength(C14445a.m66635a(getContext(), 24.0f));
        this.f58915Vb.setCustomFadingEdgeTop(0);
    }

    /* JADX INFO: renamed from: a */
    private void m63523a(AbstractC13742g abstractC13742g) {
        this.f58917Vd.m63836b(abstractC13742g);
    }

    /* JADX INFO: renamed from: sb */
    private boolean m63559sb() {
        return this.f58917Vd.m63837sS() instanceof AbstractC13742g.e;
    }

    /* JADX INFO: renamed from: sc */
    public final void m63563sc() {
        this.f58931Vr.setVisibility(8);
        try {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f58931Vr.getWindowToken(), 2);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public View m63528c(View view, String str) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getContentDescription() != null && childAt.getContentDescription().toString().contains(str)) {
                return childAt;
            }
            View viewM63528c = m63528c(childAt, str);
            if (viewM63528c != null) {
                return viewM63528c;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m63521a(C13738c c13738c) {
        m63522a(c13738c, true);
    }
}
