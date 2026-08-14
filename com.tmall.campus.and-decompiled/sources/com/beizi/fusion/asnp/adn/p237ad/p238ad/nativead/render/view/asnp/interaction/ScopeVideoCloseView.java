package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.InterfaceC6685wb;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeVideoCloseView extends ScopeInteractionTextView implements InterfaceC6685wb {

    /* JADX INFO: renamed from: j */
    private Handler f22875j;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.interaction.ScopeVideoCloseView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class HandlerC6021a extends Handler {
        public HandlerC6021a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 50) {
                ScopeVideoCloseView.this.setVisibility(0);
            }
        }
    }

    public ScopeVideoCloseView(@NonNull Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.InterfaceC6685wb
    public void delayExposure(long j) {
        if (j < 0) {
            setVisibility(8);
        } else if (j > 0) {
            setVisibility(4);
            if (this.f22875j == null) {
                this.f22875j = new HandlerC6021a(getContext().getMainLooper());
            }
            this.f22875j.sendEmptyMessageDelayed(50, j);
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeTextView, com.beizi.fusion.InterfaceC6309je
    public void setExpressRoot(ScopeExpressContainer scopeExpressContainer) {
        super.setExpressRoot(scopeExpressContainer);
        ScopeExpressContainer.C6040d.m19756a(scopeExpressContainer, (InterfaceC6685wb) this);
    }

    public ScopeVideoCloseView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScopeVideoCloseView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
