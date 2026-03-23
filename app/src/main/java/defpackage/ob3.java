package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ob3 {
    private lb3 a;
    private lb3 b;
    private final List c;

    public ob3() {
        this.a = new lb3("", 0L, null);
        this.b = new lb3("", 0L, null);
        this.c = new ArrayList();
    }

    public final lb3 a() {
        return this.a;
    }

    public final lb3 b() {
        return this.b;
    }

    public final List c() {
        return this.c;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        ob3 ob3Var = new ob3(this.a.clone());
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ob3Var.c.add(((lb3) it.next()).clone());
        }
        return ob3Var;
    }

    public final void d(lb3 lb3Var) {
        this.a = lb3Var;
        this.b = lb3Var.clone();
        this.c.clear();
    }

    public final void e(String str, long j, Map map) {
        this.c.add(new lb3(str, j, map));
    }

    public final void f(lb3 lb3Var) {
        this.b = lb3Var;
    }

    public ob3(lb3 lb3Var) {
        this.a = lb3Var;
        this.b = lb3Var.clone();
        this.c = new ArrayList();
    }
}
