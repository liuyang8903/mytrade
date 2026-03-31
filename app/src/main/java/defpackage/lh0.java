package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class lh0 {
    private final long a;
    private cl0 b;
    private String c;
    private final List d;

    public lh0(long j, String str, List list) {
        this.a = j;
        this.c = str;
        if (list == null) {
            this.d = new ArrayList();
        } else {
            this.d = list;
        }
    }

    public List a() {
        return this.d;
    }

    public long b() {
        return this.a;
    }

    public String c() {
        return this.c;
    }

    public cl0 d() {
        return this.b;
    }

    public void e(String str) {
        this.c = str;
    }

    public void f(cl0 cl0Var) {
        this.b = cl0Var;
    }
}
