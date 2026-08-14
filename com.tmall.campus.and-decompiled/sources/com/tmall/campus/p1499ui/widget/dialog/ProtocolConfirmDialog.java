package com.tmall.campus.p1499ui.widget.dialog;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ProtocolClickListener;
import com.tmall.campus.utils.ProtocolUtils;
import com.tmall.campus.utils.ToastUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProtocolConfirmDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 =2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002=>B\u0007¢\u0006\u0004\b<\u0010\u0006J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u00106\u001a\u0004\u0018\u0001058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006?"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ProtocolConfirmDialog;", "Lcom/tmall/campus/ui/widget/dialog/ConfirmDialog;", "Landroid/view/View$OnClickListener;", "Lcom/tmall/campus/utils/ProtocolClickListener;", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "processProtocol", "", "getDialogLayoutId", "()I", "initView", "", "isAgree", "onAction", "(Z)V", "Landroid/view/View;", "v", AtomString.ATOM_EXT_onClick, "(Landroid/view/View;)V", "", "url", "keyword", "onKeywordClick", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/widget/ImageView;", "closeBtn", "Landroid/widget/ImageView;", "getCloseBtn", "()Landroid/widget/ImageView;", "setCloseBtn", "(Landroid/widget/ImageView;)V", "Landroid/widget/CheckBox;", "protocolCb", "Landroid/widget/CheckBox;", "getProtocolCb", "()Landroid/widget/CheckBox;", "setProtocolCb", "(Landroid/widget/CheckBox;)V", "Landroid/widget/TextView;", "protocolTv", "Landroid/widget/TextView;", "getProtocolTv", "()Landroid/widget/TextView;", "setProtocolTv", "(Landroid/widget/TextView;)V", "Landroid/view/ViewGroup;", "protocolContainer", "Landroid/view/ViewGroup;", "getProtocolContainer", "()Landroid/view/ViewGroup;", "setProtocolContainer", "(Landroid/view/ViewGroup;)V", "Lcom/tmall/campus/ui/widget/dialog/ProtocolConfirmDialog$ProtocolInfo;", "protocolInfo", "Lcom/tmall/campus/ui/widget/dialog/ProtocolConfirmDialog$ProtocolInfo;", "getProtocolInfo", "()Lcom/tmall/campus/ui/widget/dialog/ProtocolConfirmDialog$ProtocolInfo;", "setProtocolInfo", "(Lcom/tmall/campus/ui/widget/dialog/ProtocolConfirmDialog$ProtocolInfo;)V", "<init>", "Companion", "ProtocolInfo", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nProtocolConfirmDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProtocolConfirmDialog.kt\ncom/tmall/campus/ui/widget/dialog/ProtocolConfirmDialog\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,113:1\n252#2:114\n*S KotlinDebug\n*F\n+ 1 ProtocolConfirmDialog.kt\ncom/tmall/campus/ui/widget/dialog/ProtocolConfirmDialog\n*L\n93#1:114\n*E\n"})
public class ProtocolConfirmDialog extends ConfirmDialog implements View.OnClickListener, ProtocolClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public ImageView closeBtn;
    public CheckBox protocolCb;
    public ViewGroup protocolContainer;

    @Nullable
    public ProtocolInfo protocolInfo;
    public TextView protocolTv;

    @NotNull
    public final ImageView getCloseBtn() {
        ImageView imageView = this.closeBtn;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
        return null;
    }

    public final void setCloseBtn(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.closeBtn = imageView;
    }

    @NotNull
    public final CheckBox getProtocolCb() {
        CheckBox checkBox = this.protocolCb;
        if (checkBox != null) {
            return checkBox;
        }
        Intrinsics.throwUninitializedPropertyAccessException("protocolCb");
        return null;
    }

    public final void setProtocolCb(@NotNull CheckBox checkBox) {
        Intrinsics.checkNotNullParameter(checkBox, "<set-?>");
        this.protocolCb = checkBox;
    }

    @NotNull
    public final TextView getProtocolTv() {
        TextView textView = this.protocolTv;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("protocolTv");
        return null;
    }

    public final void setProtocolTv(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.protocolTv = textView;
    }

    @NotNull
    public final ViewGroup getProtocolContainer() {
        ViewGroup viewGroup = this.protocolContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("protocolContainer");
        return null;
    }

    public final void setProtocolContainer(@NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.protocolContainer = viewGroup;
    }

    @Nullable
    public final ProtocolInfo getProtocolInfo() {
        return this.protocolInfo;
    }

    /* JADX INFO: compiled from: ProtocolConfirmDialog.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ProtocolConfirmDialog$Companion;", "", "()V", "ARG_CONTENT", "", "ARG_NEGATIVE", "ARG_POSITIVE", "ARG_PROTOCOL", "ARG_TITLE", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/ProtocolConfirmDialog;", "title", "content", "positiveBtnText", "negativeBtnText", "protocolInfo", "Lcom/tmall/campus/ui/widget/dialog/ProtocolConfirmDialog$ProtocolInfo;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ProtocolConfirmDialog newInstance(@NotNull String title, @NotNull String content, @NotNull String positiveBtnText, @NotNull String negativeBtnText, @NotNull ProtocolInfo protocolInfo) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(positiveBtnText, "positiveBtnText");
            Intrinsics.checkNotNullParameter(negativeBtnText, "negativeBtnText");
            Intrinsics.checkNotNullParameter(protocolInfo, "protocolInfo");
            ProtocolConfirmDialog protocolConfirmDialog = new ProtocolConfirmDialog();
            Bundle bundle = new Bundle();
            bundle.putString("title", title);
            bundle.putString("content", content);
            bundle.putString("positive_text", positiveBtnText);
            bundle.putString("negative_text", negativeBtnText);
            bundle.putParcelable("protocol", protocolInfo);
            protocolConfirmDialog.setArguments(bundle);
            return protocolConfirmDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        setTitle(arguments != null ? arguments.getString("title") : null);
        Bundle arguments2 = getArguments();
        setContent(arguments2 != null ? arguments2.getString("content") : null);
        Bundle arguments3 = getArguments();
        setNegativeContent(arguments3 != null ? arguments3.getString("negative_text") : null);
        Bundle arguments4 = getArguments();
        setPositiveContent(arguments4 != null ? arguments4.getString("positive_text") : null);
        Bundle arguments5 = getArguments();
        this.protocolInfo = arguments5 != null ? (ProtocolInfo) arguments5.getParcelable("protocol") : null;
    }

    public void processProtocol() {
        ProtocolInfo protocolInfo = this.protocolInfo;
        if (protocolInfo == null) {
            ViewExtensionsKt.gone(getProtocolCb());
            ViewExtensionsKt.gone(getProtocolTv());
        } else if (protocolInfo != null) {
            ProtocolUtils.INSTANCE.generateProtocol(getProtocolTv(), protocolInfo.getProtocolText(), protocolInfo.getKeywords(), protocolInfo.getKeywordColorStr(), false, this);
        }
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_protocol_confirm;
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        super.initView();
        View viewFindViewById = getRootView().findViewById(R$id.close_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setCloseBtn((ImageView) viewFindViewById);
        getCloseBtn().setOnClickListener(this);
        View viewFindViewById2 = getRootView().findViewById(R$id.protocol_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setProtocolCb((CheckBox) viewFindViewById2);
        View viewFindViewById3 = getRootView().findViewById(R$id.protocol_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setProtocolTv((TextView) viewFindViewById3);
        View viewFindViewById4 = getRootView().findViewById(R$id.protocol_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        setProtocolContainer((ViewGroup) viewFindViewById4);
        TextView tvTitle = getTvTitle();
        if (tvTitle != null) {
            tvTitle.setTextSize(16.0f);
        }
        TextView tvContent = getTvContent();
        if (tvContent != null) {
            tvContent.setTextColor(AppInfo.getAppContext().getResources().getColor(R$color.color_999999, null));
        }
        processProtocol();
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog
    public void onAction(boolean isAgree) {
        if (isAgree && getProtocolCb().getVisibility() == 0 && getProtocolContainer().getVisibility() == 0 && !getProtocolCb().isChecked()) {
            String string = getString(R$string.protocol_check_tooltip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtils.showToast$default(string, 0, 2, null);
            return;
        }
        super.onAction(isAgree);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        if (Intrinsics.areEqual(v, getCloseBtn())) {
            dismiss();
        }
    }

    @Override // com.tmall.campus.utils.ProtocolClickListener
    public void onKeywordClick(@NotNull String url, @NotNull String keyword) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        RouterExtensionsKt.openWebViewUrl(this, url);
    }

    /* JADX INFO: compiled from: ProtocolConfirmDialog.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J3\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ProtocolConfirmDialog$ProtocolInfo;", "Landroid/os/Parcelable;", "protocolText", "", "keywords", "", "keywordColorStr", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getKeywordColorStr", "()Ljava/lang/String;", "getKeywords", "()Ljava/util/Map;", "getProtocolText", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ProtocolInfo implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<ProtocolInfo> CREATOR = new Creator();

        @NotNull
        private final String keywordColorStr;

        @NotNull
        private final Map<String, String> keywords;

        @NotNull
        private final String protocolText;

        /* JADX INFO: compiled from: ProtocolConfirmDialog.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<ProtocolInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final ProtocolInfo createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                return new ProtocolInfo(string, linkedHashMap, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final ProtocolInfo[] newArray(int i) {
                return new ProtocolInfo[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProtocolInfo copy$default(ProtocolInfo protocolInfo, String str, Map map, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = protocolInfo.protocolText;
            }
            if ((i & 2) != 0) {
                map = protocolInfo.keywords;
            }
            if ((i & 4) != 0) {
                str2 = protocolInfo.keywordColorStr;
            }
            return protocolInfo.copy(str, map, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProtocolText() {
            return this.protocolText;
        }

        @NotNull
        public final Map<String, String> component2() {
            return this.keywords;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getKeywordColorStr() {
            return this.keywordColorStr;
        }

        @NotNull
        public final ProtocolInfo copy(@NotNull String protocolText, @NotNull Map<String, String> keywords, @NotNull String keywordColorStr) {
            Intrinsics.checkNotNullParameter(protocolText, "protocolText");
            Intrinsics.checkNotNullParameter(keywords, "keywords");
            Intrinsics.checkNotNullParameter(keywordColorStr, "keywordColorStr");
            return new ProtocolInfo(protocolText, keywords, keywordColorStr);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProtocolInfo)) {
                return false;
            }
            ProtocolInfo protocolInfo = (ProtocolInfo) other;
            return Intrinsics.areEqual(this.protocolText, protocolInfo.protocolText) && Intrinsics.areEqual(this.keywords, protocolInfo.keywords) && Intrinsics.areEqual(this.keywordColorStr, protocolInfo.keywordColorStr);
        }

        public int hashCode() {
            return (((this.protocolText.hashCode() * 31) + this.keywords.hashCode()) * 31) + this.keywordColorStr.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProtocolInfo(protocolText=" + this.protocolText + ", keywords=" + this.keywords + ", keywordColorStr=" + this.keywordColorStr + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.protocolText);
            Map<String, String> map = this.keywords;
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeString(entry.getValue());
            }
            parcel.writeString(this.keywordColorStr);
        }

        public ProtocolInfo(@NotNull String protocolText, @NotNull Map<String, String> keywords, @NotNull String keywordColorStr) {
            Intrinsics.checkNotNullParameter(protocolText, "protocolText");
            Intrinsics.checkNotNullParameter(keywords, "keywords");
            Intrinsics.checkNotNullParameter(keywordColorStr, "keywordColorStr");
            this.protocolText = protocolText;
            this.keywords = keywords;
            this.keywordColorStr = keywordColorStr;
        }

        @NotNull
        public final String getKeywordColorStr() {
            return this.keywordColorStr;
        }

        @NotNull
        public final Map<String, String> getKeywords() {
            return this.keywords;
        }

        @NotNull
        public final String getProtocolText() {
            return this.protocolText;
        }
    }
}
