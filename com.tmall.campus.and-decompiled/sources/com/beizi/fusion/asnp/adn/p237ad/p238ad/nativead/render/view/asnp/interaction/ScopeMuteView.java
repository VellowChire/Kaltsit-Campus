package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeMuteView extends ScopeInteractionImageView {

    /* JADX INFO: renamed from: m */
    private ScopeVideoView f22850m;

    public ScopeMuteView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    private void m19616a(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ScopeVideoView) {
                this.f22850m = (ScopeVideoView) childAt;
            } else if (childAt instanceof ViewGroup) {
                m19616a((ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m19618f() {
        ScopeExpressContainer expressRoot = getExpressRoot();
        if (expressRoot != null) {
            ScopeVideoView scopeVideoViewM19761e = ScopeExpressContainer.C6040d.m19761e(expressRoot);
            if (scopeVideoViewM19761e instanceof ScopeVideoView) {
                this.f22850m = scopeVideoViewM19761e;
            } else if (expressRoot.getChildCount() > 0) {
                m19616a(expressRoot);
            }
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeImageView, com.beizi.fusion.InterfaceC6309je
    public void fillContent(InterfaceC6309je.a aVar) {
        m19618f();
        super.fillContent(aVar);
    }

    public void switchVideoVoice() {
        ScopeVideoView scopeVideoView = this.f22850m;
        if (scopeVideoView != null) {
            scopeVideoView.switchVoice(new ScopeVideoView.InterfaceC6047e() { // from class: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.interaction.ScopeMuteView$$ExternalSyntheticLambda0
                @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView.InterfaceC6047e
                /* JADX INFO: renamed from: a */
                public final void mo19619a(boolean z) {
                    this.f$0.m19617a(z);
                }
            });
        }
    }

    public ScopeMuteView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeMuteView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m19617a(boolean z) {
        if (z) {
            setImageResource(C5985R.drawable.asnp_voice_off);
        } else {
            setImageResource(C5985R.drawable.asnp_voice_on);
        }
    }
}
