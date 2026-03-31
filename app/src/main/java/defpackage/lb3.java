package defpackage;

import java.io.Closeable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class lb3 {
    private final ob3 a = new ob3();

    public /* synthetic */ void b(Closeable closeable) {
        k61.e(closeable, "closeable");
        ob3 ob3Var = this.a;
        if (ob3Var != null) {
            ob3Var.d(closeable);
        }
    }

    public final void c(String str, AutoCloseable autoCloseable) {
        k61.e(str, "key");
        k61.e(autoCloseable, "closeable");
        ob3 ob3Var = this.a;
        if (ob3Var != null) {
            ob3Var.e(str, autoCloseable);
        }
    }

    public final void d() {
        ob3 ob3Var = this.a;
        if (ob3Var != null) {
            ob3Var.f();
        }
        f();
    }

    public final AutoCloseable e(String str) {
        k61.e(str, "key");
        ob3 ob3Var = this.a;
        if (ob3Var != null) {
            return ob3Var.h(str);
        }
        return null;
    }

    protected void f() {
    }
}
