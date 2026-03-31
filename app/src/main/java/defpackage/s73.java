package defpackage;

import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class s73 {
    public static final void a(bw0 bw0Var, Object obj, s80 s80Var) {
        s80 a = jc0.a(s80Var);
        try {
            f90 context = a.getContext();
            Object i = g13.i(context, null);
            try {
                jc0.b(a);
                Object d = !(bw0Var instanceof hc) ? l61.d(bw0Var, obj, a) : ((bw0) j53.d(bw0Var, 2)).invoke(obj, a);
                g13.f(context, i);
                if (d != l61.e()) {
                    a.resumeWith(we2.b(d));
                }
            } catch (Throwable th) {
                g13.f(context, i);
                throw th;
            }
        } catch (Throwable th2) {
            we2.a aVar = we2.n;
            a.resumeWith(we2.b(bf2.a(th2)));
        }
    }

    public static final Object b(ok2 ok2Var, Object obj, bw0 bw0Var) {
        Object f40Var;
        try {
            f40Var = !(bw0Var instanceof hc) ? l61.d(bw0Var, obj, ok2Var) : ((bw0) j53.d(bw0Var, 2)).invoke(obj, ok2Var);
        } catch (Throwable th) {
            f40Var = new f40(th, false, 2, null);
        }
        if (f40Var == l61.e()) {
            return l61.e();
        }
        Object z0 = ok2Var.z0(f40Var);
        if (z0 == f81.b) {
            return l61.e();
        }
        if (z0 instanceof f40) {
            throw ((f40) z0).a;
        }
        return f81.h(z0);
    }

    public static final Object c(ok2 ok2Var, Object obj, bw0 bw0Var) {
        Object f40Var;
        try {
            f40Var = !(bw0Var instanceof hc) ? l61.d(bw0Var, obj, ok2Var) : ((bw0) j53.d(bw0Var, 2)).invoke(obj, ok2Var);
        } catch (Throwable th) {
            f40Var = new f40(th, false, 2, null);
        }
        if (f40Var == l61.e()) {
            return l61.e();
        }
        Object z0 = ok2Var.z0(f40Var);
        if (z0 == f81.b) {
            return l61.e();
        }
        if (z0 instanceof f40) {
            Throwable th2 = ((f40) z0).a;
            if (!(th2 instanceof e23)) {
                throw th2;
            }
            if (((e23) th2).m != ok2Var) {
                throw th2;
            }
            if (f40Var instanceof f40) {
                throw ((f40) f40Var).a;
            }
        } else {
            f40Var = f81.h(z0);
        }
        return f40Var;
    }
}
