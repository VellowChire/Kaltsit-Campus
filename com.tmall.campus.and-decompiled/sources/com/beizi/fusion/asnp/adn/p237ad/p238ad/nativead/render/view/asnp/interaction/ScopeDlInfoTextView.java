package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.InterfaceC6140dc;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.DownloadInfoModel;
import com.meishu.sdk.core.view.DownloadView;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeDlInfoTextView extends ScopeInteractionTextView implements InterfaceC6140dc {

    /* JADX INFO: renamed from: j */
    private DownloadInfoModel f22824j;

    /* JADX INFO: renamed from: k */
    private String f22825k;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.interaction.ScopeDlInfoTextView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6015a extends AbstractC6531qo.a {

        /* JADX INFO: renamed from: c */
        private final String f22826c;

        public C6015a(String str, String str2, String str3) {
            super(str, str2);
            this.f22826c = str3;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            ScopeDlInfoTextView.this.f22825k = this.f22826c;
        }
    }

    public ScopeDlInfoTextView(@NonNull Context context) {
        super(context);
        this.f22825k = null;
    }

    /* JADX INFO: renamed from: b */
    private void m19593b() {
        DownloadInfoModel downloadInfoModel = this.f22824j;
        if (downloadInfoModel == null || !downloadInfoModel.isConformanceByDlInfo()) {
            return;
        }
        SpannableString spannableStringM24031a = AbstractC6531qo.m24031a("应用名称: " + this.f22824j.getName() + " | 开发者: " + this.f22824j.getDeveloper() + " | 应用版本: " + this.f22824j.getVersion() + " | 权限详情 | 隐私协议 | 功能介绍", new C6015a("权限详情", "#02cbf7", DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION), new C6015a("隐私协议", "#02cbf7", DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY), new C6015a("功能介绍", "#02cbf7", "introduction"));
        setHighlightColor(0);
        setMovementMethod(LinkMovementMethod.getInstance());
        setText(spannableStringM24031a);
    }

    @Override // com.beizi.fusion.InterfaceC6140dc
    public void bindDownloadInfo(DownloadInfoModel downloadInfoModel) {
        this.f22824j = downloadInfoModel;
    }

    public void clearDetailActivityTab() {
        this.f22825k = null;
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeTextView, com.beizi.fusion.InterfaceC6309je
    public void fillContent(InterfaceC6309je.a aVar) {
        m19593b();
        super.fillContent(aVar);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionTextView, com.beizi.fusion.InterfaceC6085bd
    public String getActionType() {
        return "downloadInfo";
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionTextView, com.beizi.fusion.InterfaceC6085bd
    public String getInteractionType() {
        return "click";
    }

    public String getWhereDetailActivityTab() {
        return this.f22825k;
    }

    public ScopeDlInfoTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22825k = null;
    }

    public ScopeDlInfoTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22825k = null;
    }
}
