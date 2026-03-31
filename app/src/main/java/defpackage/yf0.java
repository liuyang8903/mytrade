package defpackage;

import defpackage.we2;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class yf0 {
    private static final sw2 a = new sw2("UNDEFINED");
    public static final sw2 b = new sw2("REUSABLE_CLAIMED");

    public static final void b(s80 s80Var, Object obj) {
        if (!(s80Var instanceof xf0)) {
            s80Var.resumeWith(obj);
            return;
        }
        xf0 xf0Var = (xf0) s80Var;
        Object b2 = h40.b(obj);
        if (xf0Var.p.o0(xf0Var.getContext())) {
            xf0Var.r = b2;
            xf0Var.o = 1;
            xf0Var.p.m0(xf0Var.getContext(), xf0Var);
            return;
        }
        yl0 b3 = i13.a.b();
        if (b3.z0()) {
            xf0Var.r = b2;
            xf0Var.o = 1;
            b3.v0(xf0Var);
            return;
        }
        b3.x0(true);
        try {
            p71 p71Var = (p71) xf0Var.getContext().c(p71.d);
            if (p71Var == null || p71Var.b()) {
                s80 s80Var2 = xf0Var.q;
                Object obj2 = xf0Var.s;
                f90 context = s80Var2.getContext();
                Object i = g13.i(context, obj2);
                r73 m = i != g13.a ? j90.m(s80Var2, context, i) : null;
                try {
                    xf0Var.q.resumeWith(obj);
                    b83 b83Var = b83.a;
                } finally {
                    if (m == null || m.Z0()) {
                        g13.f(context, i);
                    }
                }
            } else {
                CancellationException v = p71Var.v();
                xf0Var.b(b2, v);
                we2.a aVar = we2.n;
                xf0Var.resumeWith(we2.b(bf2.a(v)));
            }
            while (b3.C0()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static final boolean c(xf0 xf0Var) {
        b83 b83Var = b83.a;
        yl0 b2 = i13.a.b();
        if (b2.A0()) {
            return false;
        }
        if (b2.z0()) {
            xf0Var.r = b83Var;
            xf0Var.o = 1;
            b2.v0(xf0Var);
            return true;
        }
        b2.x0(true);
        try {
            xf0Var.run();
            do {
            } while (b2.C0());
        } finally {
            try {
                return false;
            } finally {
            }
        }
        return false;
    }
}
