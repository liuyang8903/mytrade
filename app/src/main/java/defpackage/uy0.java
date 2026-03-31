package defpackage;

import defpackage.vy0;
import java.util.UUID;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class uy0 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    private final String c(UUID uuid) {
        return "LEFT_GUIDE_PERCENT_" + uuid;
    }

    private final String d(UUID uuid) {
        return "LEFT_GUIDE_PERCENT_MIN_" + uuid;
    }

    public final vy0 a(UUID uuid) {
        k61.e(uuid, "screenId");
        float b = Settings.b(c(uuid), 0.0f);
        return b == 0.0f ? vy0.b.a : b < 0.0f ? new vy0.a(Math.abs(b)) : new vy0.c(b);
    }

    public final float b(UUID uuid) {
        k61.e(uuid, "screenId");
        return Settings.b(d(uuid), 0.01f);
    }

    public final void e(UUID uuid, vy0 vy0Var) {
        float a2;
        k61.e(uuid, "screenId");
        k61.e(vy0Var, "value");
        if (vy0Var instanceof vy0.b) {
            a2 = 0.0f;
        } else if (vy0Var instanceof vy0.c) {
            a2 = ((vy0.c) vy0Var).a();
        } else {
            if (!(vy0Var instanceof vy0.a)) {
                throw new yv1();
            }
            a2 = ((vy0.a) vy0Var).a() * (-1.0f);
        }
        Settings.n(c(uuid), a2);
    }

    public final void f(UUID uuid, float f) {
        k61.e(uuid, "screenId");
        Settings.n(d(uuid), f);
    }
}
