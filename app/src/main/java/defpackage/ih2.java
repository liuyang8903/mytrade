package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface ih2 {
    public static final a a = a.a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public static /* synthetic */ ih2 c(a aVar, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return aVar.b(z);
        }

        public final ih2 a() {
            return c(this, false, 1, null);
        }

        public final ih2 b(boolean z) {
            jh2 jh2Var = new jh2();
            return z ? new jl2(jh2Var) : jh2Var;
        }
    }

    gh2 a(a43 a43Var);

    gh2 b(x23 x23Var);

    gh2 c(x23 x23Var);

    boolean d(x23 x23Var);

    List remove(String str);
}
