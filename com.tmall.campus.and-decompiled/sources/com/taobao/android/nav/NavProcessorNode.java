package com.taobao.android.nav;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: classes6.dex */
public abstract class NavProcessorNode implements Filter, NavProcessor, Node<NavProcessorNode> {
    private boolean mInit = false;
    private NavProcessor mNavProcessor;
    private NavProcessorNode mNextNode;
    private boolean mSkip;

    public boolean addSchemaWhenDeficiency() {
        return false;
    }

    public Filter asFilter() {
        return this;
    }

    public NavProcessor asNavProcessor() {
        return this;
    }

    public Node asNode() {
        return this;
    }

    @Override // com.taobao.android.nav.Filter
    public abstract boolean filter(Intent intent, NavContext navContext);

    public NavProcessorNode(NavProcessor navProcessor) {
        this.mNavProcessor = navProcessor;
    }

    @Override // com.taobao.android.nav.Node
    public final void addNext(NavProcessorNode navProcessorNode) {
        this.mNextNode = navProcessorNode;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.android.nav.Node
    public final NavProcessorNode getNext() {
        return this.mNextNode;
    }

    @Override // com.taobao.android.nav.Node
    public final boolean execute(Intent intent, NavContext navContext) {
        return process(intent, navContext);
    }

    @Override // com.taobao.android.nav.NavProcessor
    public boolean skip() {
        if (!this.mInit) {
            this.mInit = true;
            this.mSkip = this.mNavProcessor.skip();
        }
        return this.mSkip;
    }

    @Override // com.taobao.android.nav.NavProcessor
    public boolean process(Intent intent, NavContext navContext) {
        return this.mNavProcessor.process(intent, navContext);
    }

    @Override // com.taobao.android.nav.NavProcessor
    public String name() {
        return this.mNavProcessor.name();
    }

    public Uri getUriCompat(Uri uri) {
        String str;
        if (!addSchemaWhenDeficiency()) {
            return uri;
        }
        String scheme = uri.getScheme();
        if (scheme == null) {
            String string = uri.toString();
            if (string.startsWith("//")) {
                str = "http:" + string;
            } else {
                str = "http://" + string;
            }
        } else if (scheme.startsWith("//")) {
            str = "http:" + uri.toString();
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return uri;
        }
        TLog.loge("Nav", "The Url used to determine has a scheme added, urlString: " + str);
        return Uri.parse(str);
    }
}
