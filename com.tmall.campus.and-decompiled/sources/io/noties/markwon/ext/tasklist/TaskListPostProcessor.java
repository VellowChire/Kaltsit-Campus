package io.noties.markwon.ext.tasklist;

import android.text.TextUtils;
import io.noties.markwon.utils.ParserUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.commonmark.node.AbstractVisitor;
import org.commonmark.node.ListItem;
import org.commonmark.node.Node;
import org.commonmark.node.Paragraph;
import org.commonmark.node.Text;
import org.commonmark.parser.PostProcessor;

/* JADX INFO: loaded from: classes8.dex */
class TaskListPostProcessor implements PostProcessor {
    @Override // org.commonmark.parser.PostProcessor
    public Node process(Node node) {
        node.accept(new TaskListVisitor());
        return node;
    }

    public static class TaskListVisitor extends AbstractVisitor {
        private static final Pattern REGEX_TASK_LIST_ITEM = Pattern.compile("^\\[([xX\\s])]\\s+(.*)");

        private TaskListVisitor() {
        }

        @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
        public void visit(ListItem listItem) {
            Node firstChild = listItem.getFirstChild();
            if (firstChild instanceof Paragraph) {
                Node firstChild2 = firstChild.getFirstChild();
                if (firstChild2 instanceof Text) {
                    Matcher matcher = REGEX_TASK_LIST_ITEM.matcher(((Text) firstChild2).getLiteral());
                    if (matcher.matches()) {
                        boolean z = true;
                        String strGroup = matcher.group(1);
                        if (!"x".equals(strGroup) && !"X".equals(strGroup)) {
                            z = false;
                        }
                        TaskListItem taskListItem = new TaskListItem(z);
                        Paragraph paragraph = new Paragraph();
                        listItem.insertBefore(taskListItem);
                        String strGroup2 = matcher.group(2);
                        if (!TextUtils.isEmpty(strGroup2)) {
                            paragraph.appendChild(new Text(strGroup2));
                        }
                        ParserUtils.moveChildren(paragraph, firstChild2);
                        taskListItem.appendChild(paragraph);
                        ParserUtils.moveChildren(taskListItem, firstChild);
                        listItem.unlink();
                        visitChildren(taskListItem);
                        return;
                    }
                }
            }
            visitChildren(listItem);
        }
    }
}
