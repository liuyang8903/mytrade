package defpackage;

import defpackage.qu0;
import java.util.UUID;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pu0 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    private final String b(UUID uuid) {
        return "LEFT_GUIDE_PERCENT_" + uuid;
    }

    public final qu0 a(UUID uuid) {
        v11.e(uuid, "screenId");
        float b = Settings.b(b(uuid), 0.0f);
        return b == 0.0f ? qu0.b.a : b < 0.0f ? new qu0.a(Math.abs(b)) : new qu0.c(b);
    }

    public final void c(UUID uuid, qu0 qu0Var) {
        float a2;
        v11.e(uuid, "screenId");
        v11.e(qu0Var, "value");
        if (qu0Var instanceof qu0.b) {
            a2 = 0.0f;
        } else if (qu0Var instanceof qu0.c) {
            a2 = ((qu0.c) qu0Var).a();
        } else {
            if (!(qu0Var instanceof qu0.a)) {
                throw new bo1();
            }
            a2 = ((qu0.a) qu0Var).a() * (-1.0f);
        }
        Settings.n(b(uuid), a2);
    }
}
