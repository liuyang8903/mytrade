package defpackage;

import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ub0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        c a();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        c a();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c {
        private final Map a;
        private final vx2 b;

        c(Map map, vx2 vx2Var) {
            this.a = map;
            this.b = vx2Var;
        }

        private f0.c c(f0.c cVar) {
            return new qv0(this.a, (f0.c) mw1.b(cVar), this.b);
        }

        f0.c a(ComponentActivity componentActivity, f0.c cVar) {
            return c(cVar);
        }

        f0.c b(Fragment fragment, f0.c cVar) {
            return c(cVar);
        }
    }

    public static f0.c a(ComponentActivity componentActivity, f0.c cVar) {
        return ((a) vi0.a(componentActivity, a.class)).a().a(componentActivity, cVar);
    }

    public static f0.c b(Fragment fragment, f0.c cVar) {
        return ((b) vi0.a(fragment, b.class)).a().b(fragment, cVar);
    }
}
