package defpackage;

import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class sd0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        c a();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        c a();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c {
        private final Map a;
        private final nb3 b;

        c(Map map, nb3 nb3Var) {
            this.a = map;
            this.b = nb3Var;
        }

        private f0.c c(f0.c cVar) {
            return new e01(this.a, (f0.c) z42.b(cVar), this.b);
        }

        f0.c a(ComponentActivity componentActivity, f0.c cVar) {
            return c(cVar);
        }

        f0.c b(Fragment fragment, f0.c cVar) {
            return c(cVar);
        }
    }

    public static f0.c a(ComponentActivity componentActivity, f0.c cVar) {
        return ((a) il0.a(componentActivity, a.class)).a().a(componentActivity, cVar);
    }

    public static f0.c b(Fragment fragment, f0.c cVar) {
        return ((b) il0.a(fragment, b.class)).a().b(fragment, cVar);
    }
}
