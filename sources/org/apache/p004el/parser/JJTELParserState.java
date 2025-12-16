package org.apache.p004el.parser;

import java.util.ArrayList;
import java.util.List;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/tomcat-embed-el-9.0.68.jar:org/apache/el/parser/JJTELParserState.class */
public class JJTELParserState {
    private List<Node> nodes = new ArrayList();
    private List<Integer> marks = new ArrayList();

    /* renamed from: sp */
    private int f254sp = 0;

    /* renamed from: mk */
    private int f255mk = 0;
    private boolean node_created;

    public boolean nodeCreated() {
        return this.node_created;
    }

    public void reset() {
        this.nodes.clear();
        this.marks.clear();
        this.f254sp = 0;
        this.f255mk = 0;
    }

    public Node rootNode() {
        return this.nodes.get(0);
    }

    public void pushNode(Node n) {
        this.nodes.add(n);
        this.f254sp++;
    }

    public Node popNode() {
        int i = this.f254sp - 1;
        this.f254sp = i;
        if (i < this.f255mk) {
            this.f255mk = this.marks.remove(this.marks.size() - 1).intValue();
        }
        return this.nodes.remove(this.nodes.size() - 1);
    }

    public Node peekNode() {
        return this.nodes.get(this.nodes.size() - 1);
    }

    public int nodeArity() {
        return this.f254sp - this.f255mk;
    }

    public void clearNodeScope(Node n) {
        while (this.f254sp > this.f255mk) {
            popNode();
        }
        this.f255mk = this.marks.remove(this.marks.size() - 1).intValue();
    }

    public void openNodeScope(Node n) {
        this.marks.add(Integer.valueOf(this.f255mk));
        this.f255mk = this.f254sp;
        n.jjtOpen();
    }

    public void closeNodeScope(Node n, int num) {
        this.f255mk = this.marks.remove(this.marks.size() - 1).intValue();
        while (true) {
            int i = num;
            num--;
            if (i > 0) {
                Node c = popNode();
                c.jjtSetParent(n);
                n.jjtAddChild(c, num);
            } else {
                n.jjtClose();
                pushNode(n);
                this.node_created = true;
                return;
            }
        }
    }

    public void closeNodeScope(Node n, boolean condition) {
        if (condition) {
            int a = nodeArity();
            this.f255mk = this.marks.remove(this.marks.size() - 1).intValue();
            while (true) {
                int i = a;
                a--;
                if (i > 0) {
                    Node c = popNode();
                    c.jjtSetParent(n);
                    n.jjtAddChild(c, a);
                } else {
                    n.jjtClose();
                    pushNode(n);
                    this.node_created = true;
                    return;
                }
            }
        } else {
            this.f255mk = this.marks.remove(this.marks.size() - 1).intValue();
            this.node_created = false;
        }
    }
}
