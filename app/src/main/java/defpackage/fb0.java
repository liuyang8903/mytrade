package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class fb0 {
    public static final void a(vg2 vg2Var) {
        k61.e(vg2Var, "connection");
        List c = j20.c();
        ci2 l0 = vg2Var.l0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (l0.k0()) {
            try {
                c.add(l0.Q(0));
            } finally {
            }
        }
        b83 b83Var = b83.a;
        q9.a(l0, null);
        for (String str : j20.a(c)) {
            if (vu2.H(str, "room_fts_content_sync_", false, 2, null)) {
                ug2.a(vg2Var, "DROP TRIGGER IF EXISTS " + str);
            }
        }
    }
}
