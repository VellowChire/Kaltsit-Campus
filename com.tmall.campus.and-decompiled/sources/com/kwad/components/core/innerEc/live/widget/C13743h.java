package com.kwad.components.core.innerEc.live.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13743h extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: Ze */
    private final List<C13738c> f59282Ze = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final void m63856b(C13738c c13738c) {
        this.f59282Ze.add(c13738c);
        notifyItemInserted(this.f59282Ze.size() - 1);
    }

    /* JADX INFO: renamed from: p */
    public final void m63857p(List<C13738c> list) {
        int size = this.f59282Ze.size();
        this.f59282Ze.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.f59282Ze.get(i).getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 1) {
            return new a(layoutInflaterFrom.inflate(C14385R.layout.ksad_live_system_notice_item, viewGroup, false));
        }
        return new b(layoutInflaterFrom.inflate(C14385R.layout.ksad_live_simple_list_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        C13738c c13738c = this.f59282Ze.get(i);
        if (viewHolder instanceof b) {
            ((b) viewHolder).m63860c(c13738c);
        } else if (viewHolder instanceof a) {
            ((a) viewHolder).m63858c(c13738c);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f59282Ze.size();
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.h$b */
    public static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: Zf */
        private final TextView f59284Zf;

        public b(@NonNull View view) {
            super(view);
            this.f59284Zf = (TextView) view.findViewById(C14385R.id.ksad_content);
        }

        /* JADX INFO: renamed from: c */
        public final void m63860c(C13738c c13738c) {
            this.f59284Zf.setText(c13738c.m63818sO());
            final ViewGroup viewGroup = (ViewGroup) this.f59284Zf.getParent();
            final ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            this.f59284Zf.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.widget.h.b.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (b.this.f59284Zf.getLineCount() == 1) {
                        viewGroup.setBackground(ContextCompat.getDrawable(b.this.itemView.getContext(), C14385R.drawable.ksad_live_comment_single_line_bg));
                    } else {
                        viewGroup.setBackground(ContextCompat.getDrawable(b.this.itemView.getContext(), C14385R.drawable.ksad_live_comment_double_line_bg));
                    }
                    viewGroup.setLayoutParams(layoutParams);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.h$a */
    public static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: Zf */
        private final TextView f59283Zf;

        public a(@NonNull View view) {
            super(view);
            this.f59283Zf = (TextView) view.findViewById(C14385R.id.ksad_content);
        }

        /* JADX INFO: renamed from: c */
        public final void m63858c(C13738c c13738c) {
            this.f59283Zf.setText(c13738c.m63818sO());
        }
    }
}
