package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ff0 {
    private final long a;
    private pi0 b;
    private String c;
    private final List d;

    public ff0(long j, String str, List list) {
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

    public pi0 d() {
        return this.b;
    }

    public void e(String str) {
        this.c = str;
    }

    public void f(pi0 pi0Var) {
        this.b = pi0Var;
    }
}
