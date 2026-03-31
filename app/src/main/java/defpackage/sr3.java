package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class sr3 {
    private pr3 a;
    private pr3 b;
    private final List c;

    public sr3() {
        this.a = new pr3("", 0L, null);
        this.b = new pr3("", 0L, null);
        this.c = new ArrayList();
    }

    public final pr3 a() {
        return this.a;
    }

    public final pr3 b() {
        return this.b;
    }

    public final List c() {
        return this.c;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        sr3 sr3Var = new sr3(this.a.clone());
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            sr3Var.c.add(((pr3) it.next()).clone());
        }
        return sr3Var;
    }

    public final void d(pr3 pr3Var) {
        this.a = pr3Var;
        this.b = pr3Var.clone();
        this.c.clear();
    }

    public final void e(String str, long j, Map map) {
        this.c.add(new pr3(str, j, map));
    }

    public final void f(pr3 pr3Var) {
        this.b = pr3Var;
    }

    public sr3(pr3 pr3Var) {
        this.a = pr3Var;
        this.b = pr3Var.clone();
        this.c = new ArrayList();
    }
}
