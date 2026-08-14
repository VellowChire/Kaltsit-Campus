package com.tmall.campus.p1481ad.ubixad.incentivead.util;

import com.tmall.campus.p1499ui.widget.LoadingPopup;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IncentiveAd.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/ui/widget/LoadingPopup;", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
final class IncentiveAd$loading$2 extends Lambda implements Function0<LoadingPopup> {
    public static final IncentiveAd$loading$2 INSTANCE = new IncentiveAd$loading$2();

    public IncentiveAd$loading$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final LoadingPopup invoke() {
        return new LoadingPopup();
    }
}
