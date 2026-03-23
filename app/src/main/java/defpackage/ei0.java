package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface ei0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public static m40 a(ei0 ei0Var, fc2 fc2Var, int i) {
            v11.e(fc2Var, "descriptor");
            return ei0Var.m(fc2Var);
        }

        public static void b(ei0 ei0Var, sc2 sc2Var, Object obj) {
            v11.e(sc2Var, "serializer");
            sc2Var.c(ei0Var, obj);
        }
    }

    void a(double d);

    void b(short s);

    void e(byte b);

    void f(boolean z);

    void h(float f);

    vc2 k();

    void l(char c);

    m40 m(fc2 fc2Var);

    void n(fc2 fc2Var, int i);

    void q(int i);

    void s(long j);

    void v(String str);

    m40 x(fc2 fc2Var, int i);
}
