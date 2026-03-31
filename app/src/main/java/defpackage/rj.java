package defpackage;

import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class rj {
    private static final void a(s80 s80Var, Throwable th) {
        we2.a aVar = we2.n;
        s80Var.resumeWith(we2.b(bf2.a(th)));
        throw th;
    }

    public static final void b(s80 s80Var, s80 s80Var2) {
        try {
            s80 c = l61.c(s80Var);
            we2.a aVar = we2.n;
            yf0.b(c, we2.b(b83.a));
        } catch (Throwable th) {
            a(s80Var2, th);
        }
    }

    public static final void c(bw0 bw0Var, Object obj, s80 s80Var) {
        try {
            s80 c = l61.c(l61.a(bw0Var, obj, s80Var));
            we2.a aVar = we2.n;
            yf0.b(c, we2.b(b83.a));
        } catch (Throwable th) {
            a(s80Var, th);
        }
    }
}
