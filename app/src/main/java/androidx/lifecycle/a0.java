package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import defpackage.ay2;
import defpackage.c41;
import defpackage.gy2;
import defpackage.j82;
import defpackage.k82;
import defpackage.p82;
import defpackage.s32;
import defpackage.tx2;
import defpackage.u82;
import defpackage.v11;
import defpackage.z80;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a0 {
    public static final z80.c a;
    public static final z80.c b;
    public static final z80.c c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements f0.c {
        a() {
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ tx2 a(Class cls) {
            return ay2.b(this, cls);
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ tx2 b(Class cls, z80 z80Var) {
            return ay2.c(this, cls, z80Var);
        }

        @Override // androidx.lifecycle.f0.c
        public tx2 c(c41 c41Var, z80 z80Var) {
            v11.e(c41Var, "modelClass");
            v11.e(z80Var, "extras");
            return new k82();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements z80.c {
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements z80.c {
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d implements z80.c {
    }

    static {
        z80.a aVar = z80.b;
        a = new b();
        b = new c();
        c = new d();
    }

    public static final x a(z80 z80Var) {
        v11.e(z80Var, "<this>");
        u82 u82Var = (u82) z80Var.a(a);
        if (u82Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        gy2 gy2Var = (gy2) z80Var.a(b);
        if (gy2Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) z80Var.a(c);
        String str = (String) z80Var.a(f0.c);
        if (str != null) {
            return b(u82Var, gy2Var, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    private static final x b(u82 u82Var, gy2 gy2Var, String str, Bundle bundle) {
        j82 d2 = d(u82Var);
        k82 e = e(gy2Var);
        x xVar = (x) e.m().get(str);
        if (xVar != null) {
            return xVar;
        }
        x a2 = x.c.a(d2.c(str), bundle);
        e.m().put(str, a2);
        return a2;
    }

    public static final void c(u82 u82Var) {
        v11.e(u82Var, "<this>");
        i.b b2 = u82Var.E().b();
        if (b2 != i.b.n && b2 != i.b.o) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (u82Var.u().b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            j82 j82Var = new j82(u82Var.u(), (gy2) u82Var);
            u82Var.u().c("androidx.lifecycle.internal.SavedStateHandlesProvider", j82Var);
            u82Var.E().a(new y(j82Var));
        }
    }

    public static final j82 d(u82 u82Var) {
        v11.e(u82Var, "<this>");
        p82.b b2 = u82Var.u().b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        j82 j82Var = b2 instanceof j82 ? (j82) b2 : null;
        if (j82Var != null) {
            return j82Var;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final k82 e(gy2 gy2Var) {
        v11.e(gy2Var, "<this>");
        return (k82) f0.b.d(f0.b, gy2Var, new a(), null, 4, null).c("androidx.lifecycle.internal.SavedStateHandlesVM", s32.b(k82.class));
    }
}
