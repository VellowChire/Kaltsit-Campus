package com.tmall.campus.permission;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.alibaba.android.intl.privacy.activity.PrivacyDialogActivity;
import com.alibaba.android.intl.privacy.interfaces.PrivacyDialogActionListener;
import com.alibaba.android.intl.privacy.interfaces.PrivacyDialogInterface;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.utils.ProtocolClickListener;
import com.tmall.campus.utils.ProtocolUtils;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CPrivacyDialogActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/permission/CPrivacyDialogActivity;", "Lcom/alibaba/android/intl/privacy/activity/PrivacyDialogActivity;", "()V", "actionListener", "Lcom/alibaba/android/intl/privacy/interfaces/PrivacyDialogActionListener;", "createGrantDialog", "Lcom/tmall/campus/ui/widget/dialog/ConfirmDialog;", "privacyInfo", "Lcom/tmall/campus/permission/PrivacyInfo;", "createPrivacyDialog", "Lcom/alibaba/android/intl/privacy/interfaces/PrivacyDialogInterface;", "createPrivacyInfo", "createTipsDialog", "fixAndroid10NPE", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "PrivacyDialog", "campus_permission_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CPrivacyDialogActivity extends PrivacyDialogActivity {

    @Nullable
    public PrivacyDialogActionListener actionListener;

    @Override // com.alibaba.android.intl.privacy.activity.PrivacyDialogActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        fixAndroid10NPE();
    }

    public final void fixAndroid10NPE() {
        try {
            Field declaredField = PrivacyDialogActivity.class.getDeclaredField("oriIntent");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Intent intent = obj instanceof Intent ? (Intent) obj : null;
            StringBuilder sb = new StringBuilder();
            sb.append("origin action: ");
            sb.append(intent != null ? intent.getAction() : null);
            Log.d("PrivacyDialog", sb.toString());
            if ((intent != null ? intent.getAction() : null) != null || intent == null) {
                return;
            }
            intent.setAction("");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.alibaba.android.intl.privacy.activity.PrivacyDialogActivity
    @NotNull
    public PrivacyDialogInterface createPrivacyDialog() {
        return new PrivacyDialogInterface() { // from class: com.tmall.campus.permission.CPrivacyDialogActivity.createPrivacyDialog.1
            @Override // com.alibaba.android.intl.privacy.interfaces.PrivacyDialogInterface
            public void show(@NotNull PrivacyDialogActionListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                CPrivacyDialogActivity.this.actionListener = listener;
                PrivacyInfo privacyInfoCreatePrivacyInfo = CPrivacyDialogActivity.this.createPrivacyInfo();
                final ConfirmDialog confirmDialogCreateTipsDialog = CPrivacyDialogActivity.this.createTipsDialog(privacyInfoCreatePrivacyInfo);
                final ConfirmDialog confirmDialogCreateGrantDialog = CPrivacyDialogActivity.this.createGrantDialog(privacyInfoCreatePrivacyInfo);
                final CPrivacyDialogActivity cPrivacyDialogActivity = CPrivacyDialogActivity.this;
                confirmDialogCreateTipsDialog.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.permission.CPrivacyDialogActivity$createPrivacyDialog$1$show$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        if (!z) {
                            PrivacyDialogActionListener privacyDialogActionListener = cPrivacyDialogActivity.actionListener;
                            if (privacyDialogActionListener != null) {
                                privacyDialogActionListener.onDisAgreeAction();
                                return;
                            }
                            return;
                        }
                        ConfirmDialog confirmDialog = confirmDialogCreateGrantDialog;
                        FragmentManager supportFragmentManager = cPrivacyDialogActivity.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        confirmDialog.show(supportFragmentManager, "PrivacyDialog");
                    }
                });
                final CPrivacyDialogActivity cPrivacyDialogActivity2 = CPrivacyDialogActivity.this;
                ConfirmDialog onDismissListener = confirmDialogCreateGrantDialog.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.permission.CPrivacyDialogActivity$createPrivacyDialog$1$show$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        if (z) {
                            PrivacyDialogActionListener privacyDialogActionListener = cPrivacyDialogActivity2.actionListener;
                            if (privacyDialogActionListener != null) {
                                privacyDialogActionListener.onAgreeAction();
                                return;
                            }
                            return;
                        }
                        ConfirmDialog confirmDialog = confirmDialogCreateTipsDialog;
                        FragmentManager supportFragmentManager = cPrivacyDialogActivity2.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        confirmDialog.show(supportFragmentManager, "PrivacyDialog");
                    }
                });
                FragmentManager supportFragmentManager = CPrivacyDialogActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                onDismissListener.show(supportFragmentManager, "PrivacyDialog");
            }
        };
    }

    public final ConfirmDialog createGrantDialog(PrivacyInfo privacyInfo) {
        PrivacyDialog privacyDialog = new PrivacyDialog();
        privacyDialog.setPrivacyInfo(privacyInfo);
        Bundle bundle = new Bundle();
        bundle.putString("title", privacyInfo.title);
        bundle.putString("content", privacyInfo.content);
        bundle.putString("positive_text", privacyInfo.agreeBtn);
        bundle.putString("negative_text", privacyInfo.disagreeBtn);
        privacyDialog.setArguments(bundle);
        return privacyDialog;
    }

    public final ConfirmDialog createTipsDialog(PrivacyInfo privacyInfo) {
        ConfirmDialog confirmDialog = new ConfirmDialog();
        Bundle bundle = new Bundle();
        bundle.putString("title", privacyInfo.title);
        bundle.putString("content", getString(R$string.privacy_tips));
        bundle.putString("positive_text", getString(R$string.privacy_tips_agree_btn));
        bundle.putString("negative_text", getString(R$string.privacy_tips_disagree_btn));
        confirmDialog.setArguments(bundle);
        return confirmDialog;
    }

    public final PrivacyInfo createPrivacyInfo() {
        PrivacyInfo privacyInfo = new PrivacyInfo();
        privacyInfo.title = getString(R$string.privacy_title);
        privacyInfo.content = getString(R$string.privacy_content);
        privacyInfo.agreeBtn = getString(R$string.privacy_agree_btn);
        privacyInfo.disagreeBtn = getString(R$string.privacy_disagree_btn);
        privacyInfo.keywords = MapsKt__MapsKt.mapOf(TuplesKt.m86450to(getString(R$string.privacy_keyword_user_service), getResources().getString(R$string.user_agreement_url)), TuplesKt.m86450to(getString(R$string.privacy_keyword_user_privacy), getResources().getString(R$string.privacy_policy_url)));
        privacyInfo.color = getString(R$string.privacy_keyword);
        return privacyInfo;
    }

    /* JADX INFO: compiled from: CPrivacyDialogActivity.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/permission/CPrivacyDialogActivity$PrivacyDialog;", "Lcom/tmall/campus/ui/widget/dialog/ConfirmDialog;", "Lcom/tmall/campus/utils/ProtocolClickListener;", "", "title", "content", "positiveBtnText", "negativeBtnText", "", "updateView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getDialogLayoutId", "()I", "url", "keyword", "onKeywordClick", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/tmall/campus/permission/PrivacyInfo;", "privacyInfo", "Lcom/tmall/campus/permission/PrivacyInfo;", "getPrivacyInfo", "()Lcom/tmall/campus/permission/PrivacyInfo;", "setPrivacyInfo", "(Lcom/tmall/campus/permission/PrivacyInfo;)V", "<init>", "()V", "campus_permission_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class PrivacyDialog extends ConfirmDialog implements ProtocolClickListener {

        @Nullable
        public PrivacyInfo privacyInfo;

        public final void setPrivacyInfo(@Nullable PrivacyInfo privacyInfo) {
            this.privacyInfo = privacyInfo;
        }

        @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog
        public void updateView(@Nullable String title, @Nullable String content, @Nullable String positiveBtnText, @Nullable String negativeBtnText) {
            super.updateView(title, content, positiveBtnText, negativeBtnText);
            PrivacyInfo privacyInfo = this.privacyInfo;
            if (privacyInfo != null) {
                ProtocolUtils protocolUtils = ProtocolUtils.INSTANCE;
                TextView tvContent = getTvContent();
                String str = privacyInfo.content;
                Map<String, String> keywords = privacyInfo.keywords;
                Intrinsics.checkNotNullExpressionValue(keywords, "keywords");
                String color = privacyInfo.color;
                Intrinsics.checkNotNullExpressionValue(color, "color");
                protocolUtils.generateProtocol(tvContent, str, keywords, color, false, this);
            }
        }

        @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
        public int getDialogLayoutId() {
            return R$layout.privacy_dialog_confirm;
        }

        @Override // com.tmall.campus.utils.ProtocolClickListener
        public void onKeywordClick(@NotNull String url, @NotNull String keyword) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            Intent intent = new Intent(getContext(), (Class<?>) PrivacyWebActivity.class);
            intent.putExtra("url", url);
            intent.putExtra("title", keyword);
            Context context = getContext();
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }
}
