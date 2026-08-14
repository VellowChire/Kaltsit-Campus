package com.beizi.fusion;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.beizi.fusion.widget.dialog.dislike.FlowLayoutManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.g7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class DialogC6219g7 extends Dialog {

    /* JADX INFO: renamed from: d */
    private static h f24144d;

    /* JADX INFO: renamed from: a */
    private List f24145a;

    /* JADX INFO: renamed from: b */
    private int f24146b;

    /* JADX INFO: renamed from: c */
    private int f24147c;

    /* JADX INFO: renamed from: com.beizi.fusion.g7$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private RecyclerView f24148a;

        /* JADX INFO: renamed from: b */
        private View f24149b;

        /* JADX INFO: renamed from: c */
        private DialogC6219g7 f24150c;

        /* JADX INFO: renamed from: d */
        private c f24151d;

        /* JADX INFO: renamed from: com.beizi.fusion.g7$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class C25930a implements e {
            public C25930a() {
            }

            @Override // com.beizi.fusion.DialogC6219g7.e
            /* JADX INFO: renamed from: a */
            public void mo21458a(View view, int i) {
                if (a.this.f24150c != null) {
                    a.this.f24150c.dismiss();
                }
                if (a.this.f24151d != null) {
                    a.this.f24151d.mo21464a();
                }
            }
        }

        public a(Context context) {
            this.f24150c = new DialogC6219g7(context, C5985R.style.beizi_custom_dialog);
            View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C5985R.layout.beizi_dislike_dialog, (ViewGroup) null, false);
            this.f24149b = viewInflate;
            this.f24150c.addContentView(viewInflate, new ViewGroup.LayoutParams(-1, -2));
            this.f24148a = (RecyclerView) this.f24149b.findViewById(C5985R.id.beizi_dislike_reasons_list_recycleview);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(1);
            this.f24148a.setLayoutManager(linearLayoutManager);
            DialogC6219g7.f24144d.m21470a(new C25930a());
            this.f24148a.setAdapter(DialogC6219g7.f24144d);
            WindowManager.LayoutParams attributes = this.f24150c.getWindow().getAttributes();
            Point point = new Point();
            this.f24150c.getWindow().getWindowManager().getDefaultDisplay().getSize(point);
            attributes.width = (int) (((double) point.x) * 0.85d);
            attributes.gravity = 17;
            this.f24150c.getWindow().setAttributes(attributes);
        }

        /* JADX INFO: renamed from: a */
        public a m21456a(c cVar) {
            this.f24151d = cVar;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public DialogC6219g7 m21457a() {
            this.f24150c.setContentView(this.f24149b);
            this.f24150c.setCancelable(true);
            this.f24150c.setCanceledOnTouchOutside(true);
            return this.f24150c;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g7$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b {

        /* JADX INFO: renamed from: a */
        int f24153a;

        /* JADX INFO: renamed from: b */
        String f24154b;

        /* JADX INFO: renamed from: c */
        List f24155c;

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public void m21462a(List list) {
            this.f24155c = list;
        }

        /* JADX INFO: renamed from: b */
        public List m21463b() {
            return this.f24155c;
        }

        /* JADX INFO: renamed from: a */
        public void m21460a(int i) {
            this.f24153a = i;
        }

        /* JADX INFO: renamed from: a */
        public String m21459a() {
            return this.f24154b;
        }

        /* JADX INFO: renamed from: a */
        public void m21461a(String str) {
            this.f24154b = str;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g7$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo21464a();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g7$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d {

        /* JADX INFO: renamed from: a */
        String f24157a;

        public d() {
        }

        /* JADX INFO: renamed from: a */
        public String m21465a() {
            return this.f24157a;
        }

        /* JADX INFO: renamed from: a */
        public void m21466a(String str) {
            this.f24157a = str;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g7$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo21458a(View view, int i);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g7$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo21467a(View view, int i);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g7$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: a */
        private List f24159a;

        /* JADX INFO: renamed from: b */
        private Context f24160b;

        /* JADX INFO: renamed from: c */
        private f f24161c;

        /* JADX INFO: renamed from: com.beizi.fusion.g7$g$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f24163a;

            public a(int i) {
                this.f24163a = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (g.this.f24161c != null) {
                    g.this.f24161c.mo21467a(view, this.f24163a);
                }
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.g7$g$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a */
            TextView f24165a;

            public b(View view) {
                super(view);
                this.f24165a = (TextView) view.findViewById(C5985R.id.beizi_dislike_item_multi_two_recycleview_item);
            }
        }

        public g(Context context, List list) {
            this.f24160b = context;
            this.f24159a = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f24159a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            b bVar = (b) viewHolder;
            bVar.f24165a.setText(((d) this.f24159a.get(i)).m21465a());
            AbstractC6798yn.m26179a(bVar.itemView, "#FFFAF6F6", 0, "", 10);
            bVar.itemView.setOnClickListener(new a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(C5985R.layout.beizi_dislike_item_multi_two_recycle_item, viewGroup, false));
        }

        /* JADX INFO: renamed from: a */
        public void m21469a(f fVar) {
            this.f24161c = fVar;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g7$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class h extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: a */
        private Context f24167a;

        /* JADX INFO: renamed from: b */
        private List f24168b;

        /* JADX INFO: renamed from: c */
        public e f24169c;

        /* JADX INFO: renamed from: com.beizi.fusion.g7$h$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements f {
            public a() {
            }

            @Override // com.beizi.fusion.DialogC6219g7.f
            /* JADX INFO: renamed from: a */
            public void mo21467a(View view, int i) {
                e eVar = h.this.f24169c;
                if (eVar != null) {
                    eVar.mo21458a(view, i);
                }
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.g7$h$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b extends RecyclerView.ItemDecoration {
            public b() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                super.getItemOffsets(rect, view, recyclerView, state);
                rect.bottom = 30;
                rect.left = 60;
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.g7$h$c */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class c implements View.OnClickListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RecyclerView.ViewHolder f24173a;

            public c(RecyclerView.ViewHolder viewHolder) {
                this.f24173a = viewHolder;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int layoutPosition = this.f24173a.getLayoutPosition();
                if (DialogC6219g7.this.f24147c != h.this.getItemViewType(layoutPosition)) {
                    h.this.f24169c.mo21458a(this.f24173a.itemView, layoutPosition);
                }
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.g7$h$d */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class d extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a */
            private TextView f24175a;

            public d(View view) {
                super(view);
                this.f24175a = (TextView) view.findViewById(C5985R.id.beizi_dislike_item_multi_one_title);
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.g7$h$e */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class e extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a */
            private TextView f24177a;

            /* JADX INFO: renamed from: b */
            private RecyclerView f24178b;

            public e(View view) {
                super(view);
                this.f24177a = (TextView) view.findViewById(C5985R.id.beizi_dislike_item_multi_two_title);
                this.f24178b = (RecyclerView) view.findViewById(C5985R.id.beizi_dislike_item_multi_two_recycleview);
            }
        }

        public h(Context context, List list) {
            this.f24167a = context;
            this.f24168b = list;
        }

        /* JADX INFO: renamed from: a */
        public void m21470a(e eVar) {
            this.f24169c = eVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f24168b.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return (((b) this.f24168b.get(i)).m21463b() == null || ((b) this.f24168b.get(i)).m21463b().size() <= 0) ? DialogC6219g7.this.f24146b : DialogC6219g7.this.f24147c;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            if (viewHolder instanceof d) {
                ((d) viewHolder).f24175a.setText(((b) this.f24168b.get(i)).m21459a());
            } else {
                e eVar = (e) viewHolder;
                eVar.f24177a.setText(((b) this.f24168b.get(i)).m21459a());
                eVar.f24178b.setLayoutManager(new FlowLayoutManager());
                DialogC6219g7 dialogC6219g7 = DialogC6219g7.this;
                g gVar = dialogC6219g7.new g(dialogC6219g7.getContext(), ((b) this.f24168b.get(i)).m21463b());
                eVar.f24178b.setAdapter(gVar);
                gVar.m21469a(new a());
                eVar.f24178b.addItemDecoration(new b());
            }
            if (this.f24169c != null) {
                viewHolder.itemView.setOnClickListener(new c(viewHolder));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return i == DialogC6219g7.this.f24146b ? new d(LayoutInflater.from(viewGroup.getContext()).inflate(C5985R.layout.beizi_dislike_item_multi_one, viewGroup, false)) : new e(LayoutInflater.from(viewGroup.getContext()).inflate(C5985R.layout.beizi_dislike_item_multi_two, viewGroup, false));
        }
    }

    public DialogC6219g7(Context context, int i) {
        super(context, i);
        this.f24145a = null;
        this.f24146b = 1;
        this.f24147c = 2;
        List listM21453b = m21453b();
        this.f24145a = listM21453b;
        f24144d = new h(context, listM21453b);
    }

    /* JADX INFO: renamed from: b */
    private List m21453b() {
        ArrayList arrayList = new ArrayList();
        b bVar = new b();
        bVar.m21461a("内容无法正常展示（卡顿、黑白屏）");
        bVar.m21460a(this.f24146b);
        arrayList.add(bVar);
        b bVar2 = new b();
        bVar2.m21461a("不感兴趣");
        bVar2.m21460a(this.f24146b);
        arrayList.add(bVar2);
        b bVar3 = new b();
        bVar3.m21461a("无法关闭");
        bVar3.m21460a(this.f24146b);
        arrayList.add(bVar3);
        ArrayList arrayList2 = new ArrayList();
        d dVar = new d();
        dVar.m21466a("疑似抄袭");
        arrayList2.add(dVar);
        d dVar2 = new d();
        dVar2.m21466a("虚假欺诈");
        arrayList2.add(dVar2);
        d dVar3 = new d();
        dVar3.m21466a("违法违规");
        arrayList2.add(dVar3);
        d dVar4 = new d();
        dVar4.m21466a("低俗色情");
        arrayList2.add(dVar4);
        b bVar4 = new b();
        bVar4.m21461a("举报广告");
        bVar4.m21462a(arrayList2);
        bVar4.m21460a(this.f24146b);
        arrayList.add(bVar4);
        return arrayList;
    }
}
